package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;

import frc.robot.subsystems.DriveSubsystem;
import frc.robot.subsystems.ShootSubsystem;

import edu.wpi.first.wpilibj.Timer;

public class AutonomousCommand extends Command {
    private final Timer m_timer = new Timer();

    private String m_autoSelected;

    private final DriveSubsystem m_driveSubsystem;
    private final ShootSubsystem m_shootSubsystem;

    public AutonomousCommand(DriveSubsystem driveSubsystem, ShootSubsystem shootSubsystem, String selection) {
        m_driveSubsystem = driveSubsystem;
        m_shootSubsystem = shootSubsystem;
        m_autoSelected = selection;
        addRequirements(driveSubsystem, shootSubsystem);
    }

    @Override
    public void initialize() {
        m_timer.reset();
        m_timer.start();
    }

    @Override
    public void execute() {
        double timer1 = m_timer.get();
        if (timer1 < 1.0) {
            m_driveSubsystem.tankDrive(0.5, 0.5);
        }

        else if (timer1 < 2.5) {
            m_driveSubsystem.tankDrive(0, 0);
            m_shootSubsystem.setRoller(0.5);
        }
    }

    @Override
    public void end(boolean interrupted) {
        m_driveSubsystem.tankDrive(0, 0);
    }
}