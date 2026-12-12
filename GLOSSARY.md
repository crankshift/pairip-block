# PairIP Block

A Vector (Xposed) module that keeps Play apps usable when Play licensing fails on a modified device, by stopping PairIP's License screen from opening.

## Language

**PairIP**:
Google's automatic integrity protection code, bundled into Play-distributed apps, that verifies the app is licensed for this device and account.
_Avoid_: Play Integrity (that is the verdict service PairIP consults, not PairIP itself)

**License screen**:
PairIP's full-screen "Get this app from Play" prompt shown when licensing fails.
_Avoid_: license check, paywall, Play dialog

**Block**:
Refusing to open the License screen while letting the app itself keep running; the underlying licensing failure is untouched.
_Avoid_: bypass, crack, fix, license check
