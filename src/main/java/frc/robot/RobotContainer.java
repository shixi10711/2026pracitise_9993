// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.MetersPerSecond;
import static edu.wpi.first.units.Units.RadiansPerSecond;
import static edu.wpi.first.units.Units.RotationsPerSecond;

import com.ctre.phoenix6.swerve.SwerveModule.DriveRequestType;
import com.ctre.phoenix6.swerve.SwerveRequest;
import com.pathplanner.lib.auto.AutoBuilder;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.commands.PutCoral;
import frc.robot.commands.L3;
import frc.robot.commands.L4;
import frc.robot.commands.IntakeInCommand;
import frc.robot.commands.L2;
import frc.robot.commands.L2Back;
import frc.robot.generated.TunerConstants;
import frc.robot.subsystems.CommandSwerveDrivetrain;
import frc.robot.subsystems.extension.Extension;
import frc.robot.subsystems.pivot.Pivot;

import org.littletonrobotics.junction.networktables.LoggedDashboardChooser;

public class RobotContainer {
  public final CommandSwerveDrivetrain drivetrain = TunerConstants.createDrivetrain();
  public final CommandXboxController controller = new CommandXboxController(0);

  private static final double MAX_SPEED = TunerConstants.kSpeedAt12Volts.in(MetersPerSecond);
  private static final double MAX_ANGULAR_RATE = RotationsPerSecond.of(0.75).in(RadiansPerSecond);

  private static final double TRANSLATION_DEADBAND = 0.1;
  private static final double ROTATION_DEADBAND = 0.1;

  private final SwerveRequest.FieldCentric drive =
      new SwerveRequest.FieldCentric()
          .withDriveRequestType(DriveRequestType.Velocity);

  public final LoggedDashboardChooser<Command> autoChooser;

  public RobotContainer() {
    configureBindings();
    autoChooser = new LoggedDashboardChooser<>("Auto Choices", AutoBuilder.buildAutoChooser());
  }

  private void configureBindings() {
    drivetrain.setDefaultCommand(
        drivetrain.applyRequest(
            () -> {
                double rawX = controller.getLeftX();
                double rawY = controller.getLeftY();
                double[] left = applyCircularDeadband(rawX, rawY, TRANSLATION_DEADBAND);
                double rot = applyDeadbandWithRescale(controller.getRightX(), ROTATION_DEADBAND);

                return drive
                    .withVelocityX(-left[1] * MAX_SPEED)
                    .withVelocityY(-left[0] * MAX_SPEED)
                    .withRotationalRate(-rot * MAX_ANGULAR_RATE);
            }));

    // controller.b().onTrue(drivetrain.runOnce(() -> drivetrain.resetPose(Pose2d.kZero)));
    
    // controller.a().onTrue(Wrist.mInstance.runOnce(() -> Wrist.mInstance.setAngle(0.35 * 360)));
    // controller.a().onFalse(Wrist.mInstance.runOnce(() -> Wrist.mInstance.setAngle(0)));

    // controller.a().whileTrue(IntakeLeft.mInstance.runOnce(() -> IntakeLeft.mInstance.set(7)));
    // controller.a().whileFalse(IntakeLeft.mInstance.runOnce(() -> IntakeLeft.mInstance.stop()));

    // controller.a().whileTrue(IntakeRight.mInstance.runOnce(() -> IntakeRight.mInstance.set(7)));
    // controller.a().whileFalse(IntakeRight.mInstance.runOnce(() -> IntakeRight.mInstance.stop()));
    // controller.y().whileTrue(Extension.mInstance.runOnce(() -> Extension.mInstance.set(0.7)));
    // controller.y().whileFalse(Extension.mInstance.runOnce(() -> Extension.mInstance.set(0)));

    controller.povUp().onTrue(drivetrain.runOnce(() -> drivetrain.resetPose(new Pose2d(drivetrain.getPose().getTranslation(), Rotation2d.k180deg))));


    controller.leftBumper().whileTrue(new IntakeInCommand());
    controller.rightBumper().whileTrue(new PutCoral());
    controller.b().whileTrue(new L3());
    controller.y().whileTrue(new L4());
    controller.a().whileTrue(new L2());
    controller.x().whileTrue(new L2Back());
    // controller.x().whileTrue(new HorizontalToVertical(drivetrain));

    // controller.leftBumper().onTrue(Pivot.mInstance.runOnce(() -> Pivot.mInstance.setAngle(45)));
    // controller.leftBumper().onFalse(Pivot.mInstance.runOnce(() -> Pivot.mInstance.setAngle(0.105469 * 360)));

    //controller.rightBumper().whileTrue(new PivotBack(drivetrain));
    
}

  private static double[] applyCircularDeadband(double x, double y, double radius) {
    double magnitude = Math.sqrt(x * x + y * y);
    if (magnitude < radius) {
      return new double[]{0.0, 0.0};
    }
    double scaled = (magnitude - radius) / (1.0 - radius);
    double scale = scaled / magnitude;
    return new double[]{x * scale, y * scale};
  }

  private static double applyDeadbandWithRescale(double value, double deadband) {
    double magnitude = Math.abs(value);
    if (magnitude < deadband) {
      return 0.0;
    }
    double scaled = (magnitude - deadband) / (1.0 - deadband);
    return Math.signum(value) * scaled;
  }

  public Command getAutonomousCommand() {
    return autoChooser.get();
  }
}
