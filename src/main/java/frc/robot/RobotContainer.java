// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.drive.DriveSubsystem;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Intake;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import swervelib.SwerveInputStream;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems and commands are defined here...
  private final DriveSubsystem drive =
      new DriveSubsystem.DriveSubsystemBuilder()
          .withMaxVelocities(
              Constants.Drive.MAXIMUM_VELOCITY_METERS_PER_SECOND,
              Constants.Drive.MAXIMUM_ANGULAR_VELOCITY_RADIANS_PER_SECOND)
          .withPointingPID(
              Constants.Drive.ROTATION_P,
              Constants.Drive.ROTATION_I,
              Constants.Drive.ROTATION_D,
              Constants.Drive.ROTATION_TARGET_RANGE_DEGREES)
          .withVisionProperties(Constants.Drive.MAXIMUM_VISION_POSE_OVERRIDE_DISTANCE_METERS)
          .build();
  private final Intake intake = new Intake();
  private Elevator elevator;

  // Replace with CommandPS4Controller or CommandJoystick if needed
  private final CommandXboxController driverController = new CommandXboxController(0);

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    // Configure the trigger bindings
    configureBindings();
    elevator = new Elevator();
  }

  /**
   * Use this method to define your trigger->command mappings. Triggers can be created via the
   * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with an arbitrary
   * predicate, or via the named factories in {@link
   * edu.wpi.first.wpilibj2.command.button.CommandGenericHID}'s subclasses for {@link
   * CommandXboxController Xbox}/{@link edu.wpi.first.wpilibj2.command.button.CommandPS4Controller
   * PS4} controllers or {@link edu.wpi.first.wpilibj2.command.button.CommandJoystick Flight
   * joysticks}.
   */
  private void configureBindings() {
    SwerveInputStream driveAngularVelocity =
        SwerveInputStream.of(
                drive.getSwerveDrive(),
                driverController::getLeftY,
                driverController::getLeftX)
            .withControllerRotationAxis(driverController::getRightX)
            .deadband(Constants.Controller.DEADZONE_CONSTANT)
            .scaleTranslation(Constants.Controller.SCALE_TRANSLATION)
            .allianceRelativeControl(false);
    drive.setDefaultCommand(drive.driveFieldOriented(driveAngularVelocity));

    driverController.start().onTrue(new InstantCommand(drive::zeroGyroscope, drive));

    driverController.leftTrigger().onTrue(new InstantCommand(() -> intake.intake()));
    driverController.rightTrigger().onTrue(new InstantCommand(() -> intake.outtake()));
    
    driverController.rightTrigger().onFalse(new InstantCommand(() -> intake.off()));
    driverController.leftTrigger().onFalse(new InstantCommand(() -> intake.off()));

    driverController.a().onTrue(new InstantCommand(() -> elevator.setTarget(Elevator.ElevatorLevel.LEVEL_1)));
    driverController.b().onTrue(new InstantCommand(() -> elevator.setTarget(Elevator.ElevatorLevel.LEVEL_2)));
    driverController.y().onTrue(new InstantCommand(() -> elevator.setTarget(Elevator.ElevatorLevel.LEVEL_3)));

    // Configure your controls here! Example:
    // driverController.a().onTrue(new InstantCommand(() -> subsystem.doAction()));
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    // An example command will be run in autonomous
    return null;
  }
}
