package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;

import frc.robot.subsystems.DriveSubsystem;
import frc.robot.subsystems.ShootSubsystem;

public final class Autos {
  public static Command exampleMethodCommand(DriveSubsystem driveSubsystem, ShootSubsystem shootSubsystem) {
    return new AutonomousCommand(driveSubsystem, shootSubsystem, "ForwardAutonomous");
  }

  private Autos() {
    throw new UnsupportedOperationException("Utility class!");
  }
}
