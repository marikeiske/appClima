# Automotive Weather UI Prototype

Java demonstration of an in-car weather interface using the Android for Cars App Library.

## Implementation

- `MeuAppService.java`: CarAppService and session creation.
- `TelaDeClima.java`: PaneTemplate with location, weather rows and a refresh action.
- Gradle configuration: Android SDK 34, minimum API 29, AndroidX Car App 1.7.0.

## Development

Open the project in Android Studio, configure the local SDK and synchronize Gradle. Test with a compatible automotive emulator or host.

## Limitations

Weather information is simulated: the city, condition and wind are fixed, while temperature is randomized on refresh. No live weather API is implemented in the inspected screen. The service currently allows all hosts, which is suitable only for controlled development and requires restrictive host validation before distribution. Build success and automotive distribution compliance have not been verified.
