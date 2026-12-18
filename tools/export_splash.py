"""Rasterize the launcher artwork for Android's 288 dp splash canvas."""
from pathlib import Path
from subprocess import run
from xml.etree import ElementTree as ET

root = Path(__file__).resolve().parents[1]
namespace = "http://www.w3.org/2000/svg"
ET.register_namespace("", namespace)
mark = ET.parse(root / "icons/journal.svg").getroot()
# Keep the rounded tile inside the circular safe area, including its corners.
mark.attrib.update(x="80", y="80", width="128", height="128")
mark.find(f"{{{namespace}}}rect").set("rx", "25")
canvas = ET.Element(f"{{{namespace}}}svg", viewBox="0 0 288 288")
canvas.append(mark)

for density, size in (("mdpi", 288), ("hdpi", 432), ("xhdpi", 576),
                      ("xxhdpi", 864), ("xxxhdpi", 1152)):
    directory = root / "src/main/res" / f"drawable-{density}"
    directory.mkdir(exist_ok=True)
    run(["rsvg-convert", "-w", str(size), "-h", str(size),
         "-o", directory / "splash_mark.png"], input=ET.tostring(canvas), check=True)
