"""Generate Android vectors and the complete PNG archive with rsvg-convert."""
from pathlib import Path
from subprocess import run
from xml.etree import ElementTree as ET
from zipfile import ZipFile

root = Path(__file__).resolve().parents[1]
res = root / 'src/main/res'
icons = root / 'icons'
output = root / 'design'
output.mkdir(parents=True, exist_ok=True)
for source in icons.glob('*.svg'):
    svg = ET.parse(source).getroot()
    size = svg.attrib['viewBox'].split()[-1]
    vector = ET.Element('vector', {
        'xmlns:android': 'http://schemas.android.com/apk/res/android',
        'android:width': size+'dp', 'android:height': size+'dp',
        'android:viewportWidth': size, 'android:viewportHeight': size,
        'android:autoMirrored': str(source.stem == 'arrow').lower()
    })
    for path in svg.findall('{http://www.w3.org/2000/svg}path'):
        ET.SubElement(vector, 'path', {
            'android:pathData': path.attrib['d'],
            'android:strokeColor': '#FFFFFF',
            'android:strokeWidth': svg.attrib['stroke-width'],
            'android:strokeLineCap': 'round', 'android:strokeLineJoin': 'round'
        })
    ET.indent(vector)
    ET.ElementTree(vector).write(res / f'drawable/ic_{source.stem}.xml', encoding='unicode')
    if source.stem == 'journal':
        blue = svg[0].attrib['fill']
        (res / "values/launcher.xml").write_text(f'<resources><color name="launcher_blue">{blue}</color></resources>\n')
        (res / 'mipmap-anydpi-v26/ic_launcher.xml').write_text(f'''<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">
    <background android:drawable="@color/launcher_blue"/>
    <foreground android:drawable="@drawable/ic_journal"/>
    <monochrome android:drawable="@drawable/ic_journal"/>
</adaptive-icon>
''')

with ZipFile(output / 'Journey-icons.zip', 'w') as archive:
    for n in (32, 48, 64, 72, 96, 98, 120, 128, 144, 152, 180, 192, 256, 384, 512, 1024):
        png = run(['rsvg-convert', '-w', str(n), '-h', str(n), icons / 'journal.svg'],
                  check=True, capture_output=True).stdout
        assert png[16:24] == n.to_bytes(4, 'big') * 2
        archive.writestr(f'Journey-{n}x{n}.png', png)
        if n == 1024:
            (output / 'Journey-1024.png').write_bytes(png)
