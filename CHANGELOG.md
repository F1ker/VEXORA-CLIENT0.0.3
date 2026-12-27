# VEXORA 0.0.3 FULL PREVIEW — update

- Restored visual sliders in ClickGUI. Sliders now use a custom rounded track, filled progress, and draggable thumb; plus/minus controls removed.
- Added VexoraSplashScreen, a branded startup transition with animated progress bar, percentage, stage labels, and automatic handoff to the VEXORA title screen.
- Routed the initial vanilla title-screen event through the VEXORA splash screen.
- Added the splash screen class to CI artifact verification.

Note: splash percentage tracks the branded transition animation, not Minecraft's internal resource-reload progress. Actual Gradle compilation and in-game behavior still require GitHub Actions and Minecraft testing.
