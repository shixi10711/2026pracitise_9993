# 2026 Swerve Template

FRC 10711 starter project: Phoenix 6 swerve drivetrain plus the shared libraries used on the 2026 offseason robot.

Use **Use this template** on GitHub when starting a new robot project.

## Included

- CTRE Phoenix 6 swerve (`CommandSwerveDrivetrain`, `TunerConstants`)
- PathPlanner AutoBuilder + Choreo `followTrajectory` hook
- maple-sim swerve simulation
- AdvantageKit logging
- Shared mechanism layer: `MotorSubsystem`, `MotorIO` / `SensorIO`
- Helpers: `PhoenixUtil`, `LoggedTunableNumber`, `LimelightHelpers`

## Vendor libraries

Phoenix 6, PathPlanner, Choreo, Autopilot, maple-sim, AdvantageKit, DogLog, WPILib New Commands.

## Controls

- Left stick: field-centric translation
- Right stick X: rotation
- B: reset pose to origin
- Y: zero heading

Regenerate `TunerConstants` from Tuner X for a new robot.
