// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.subsystems.drivetrain.SwerveDriveTrain;

import com.pathplanner.lib.auto.AutoBuilder;

import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import edu.wpi.first.math.MathUtil;
import frc.robot.Constants.OIConstants;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.RunCommand;

public class RobotContainer {
  private final SwerveDriveTrain driveTrain = new SwerveDriveTrain();

  private final SendableChooser<Command> autoChooser;
  private final CommandXboxController controller =
      new CommandXboxController(0);

  public RobotContainer() {

    driveTrain.setDefaultCommand(
        // The left stick controls translation of the robot.
        // Turning is controlled by the X axis of the right stick.
        new RunCommand(
            () -> driveTrain.drive(
                -MathUtil.applyDeadband(controller.getLeftY(), OIConstants.kDriveDeadband),
                -MathUtil.applyDeadband(controller.getLeftX(), OIConstants.kDriveDeadband),
                -MathUtil.applyDeadband(controller.getRightX(), OIConstants.kDriveDeadband),
                true),
            driveTrain));

    autoChooser = AutoBuilder.buildAutoChooser();
    SmartDashboard.putData("Auto", autoChooser);
    configureBindings();
  }


  private void configureBindings() {
    new Trigger(controller.back())
        .whileTrue(new RunCommand(
            () -> driveTrain.setX(),
            driveTrain));

    new Trigger(controller.start())
        .onTrue(new InstantCommand(
            () -> driveTrain.zeroHeading(),
            driveTrain));
  }

  public Command getAutonomousCommand() {
    return autoChooser.getSelected();
  }
}
