# Mac Input Fixes

A client-side Fabric mod for macOS.

## Fixes

- **Inventory jamming**: Keys held when you close a menu take effect immediately. For example, you can keep holding W through inventory without pressing it again.
- **Cursor Warp**: Moving the cursor as you close a menu no longer makes the camera snap. The cursor still recenters normally.
- **Missed shortcuts**: Minecraft receives Control+Tab, Control+Escape and Command+Escape. The Control shortcuts also work with Shift.

## Minecraft versions

| Minecraft | JAR suffix | Fixes |
| --- | --- | --- |
| 1.14–1.21.8 | `mc1.14-1.21.8.jar` | All three |
| 1.21.9–1.21.11 | `mc1.21.9-1.21.11.jar` | All three |
| 26.1–26.2 | `mc26.1-26.2.jar` | All three |
| 26.3–26.4 | `mc26.3-26.4.jar` | Inventory jamming only |

Minecraft switched from GLFW to SDL in 26.3. Those builds only fix Inventory jamming because the remaining quirks have been fixed in those versions.
