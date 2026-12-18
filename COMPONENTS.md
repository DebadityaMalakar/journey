# Journey component design

The writing area leads. A continuous line links moments in the day, with a filled marker for the newest entry. Removing the individual card outlines makes timestamps easier to scan. This is a Journey design choice.

## Layout

Compact layouts use 20 dp side insets. Wider layouts center the same column at a maximum of 640 dp. The sheet peeks at 32% of available height up to 264 dp.

```text
Compact               Regular
Journey                    Journey
Date                       Date
[Draft       ]             [Draft               ]
[Time    Save]             [Time            Save]
─── handle ───             ────── handle ───────
Today                      Today
● Time                     ● Time
│ Text                     │ Text
○ Time                     ○ Time
```

Inter Regular, Inter SemiBold and Inter Display Bold ship with the app. The type scale uses 34 sp for the main heading, 22 sp for section titles, 17 sp for prose, 16 sp for actions and 14 sp for timestamps. The composer wraps actions when space runs out. List changes use Compose item animation.

## Palette

Ratios are computed against the corresponding surface.

| Role | Light | Ratio | Dark | Ratio |
| --- | --- | --- | --- | --- |
| Surface | #FFFFFF | — | #1C1D26 | — |
| Background | #F3F4FA | 1.10 | #101118 | 1.12 |
| Text | #181B2A | 17.09 | #F3F3FA | 15.17 |
| Secondary text | #585D70 | 6.53 | #BABDD0 | 9.00 |
| Accent | #0064D6 | 5.54 | #64B5FF | 7.66 |
| Destructive action | #B32238 | 6.56 | #FF929C | 7.86 |

## Design references

The Apple Design skill informed the hierarchy and accessibility choices. Native Android controls handle picking dates and times. The dimensions and palette are project choices.

- accessibility.md › Vision — “Support larger text sizes.”
- layout.md › Visual hierarchy — “Align elements to make them easier to scan”
- alerts.md › Best practices — “Use alerts sparingly.” Only deletion uses a confirmation alert.
- dark-mode.md › Best practices — “Avoid offering an app-specific appearance setting.”
