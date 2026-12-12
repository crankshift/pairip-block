# Block the License screen at launch in system_server, not inside each app

PairIP Block hooks `ActivityStarter.executeRequest` in system_server and drops any launch of `com.pairip.licensecheck.LicenseActivity`, the same seam Infinity-X ROM uses for its "Block PairIP license verification" toggle. Existing modules (pairipfix, skipParip, FuckGoogleLicense) hook PairIP classes inside each protected app, which means per-app scoping and chasing PairIP's internals as they change. One `system` scope covers every app and depends only on a stable AOSP method (present Android 11–17) and one class name.

## Consequences

- We return `START_ABORTED` (silent, caller sees success) instead of the ROM's `START_CANCELED`, which is a fatal start code that makes `startActivity` throw in the caller. `START_CANCELED` is the fallback if apps misbehave.
- Enabling or disabling the module needs a reboot.
- Apps whose PairIP code exits on its own, without showing the License screen, are not helped. This module is a Block, not a bypass.
