package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;

import frc.robot.subsystems.DriveSubsystem;
import frc.robot.subsystems.IntakeSubsystem;
import frc.robot.subsystems.ShootSubsystem;

import edu.wpi.first.wpilibj.XboxController;

public class DriveCommand extends Command {
    private double rollerLimit = 1.0;
    private double driveSpeed = 1.0;
    
    private final XboxController gamepad0 = new XboxController(0);
    
    private final DriveSubsystem m_driveSubsystem;
    private final IntakeSubsystem m_intakeSubsystem;
    private final ShootSubsystem m_shootSubsystem;
    
    public DriveCommand(DriveSubsystem driveSubsystem, IntakeSubsystem intakeSubsystem, ShootSubsystem shootSubsystem) {
        m_driveSubsystem = driveSubsystem;
        m_intakeSubsystem = intakeSubsystem;
        m_shootSubsystem = shootSubsystem;
        addRequirements(driveSubsystem, intakeSubsystem, shootSubsystem);
    }

    @Override
    public void execute() {
        if (gamepad0.getXButton()) {
            driveSpeed = 0.425;
        }

        if (gamepad0.getBButton()) {
            driveSpeed = 1.0;
        }

        double forward = gamepad0.getLeftY() * driveSpeed;
        double turn = gamepad0.getRightX() * driveSpeed;

        double leftPower  = forward + turn;
        double rightPower = forward - turn;

        leftPower  = Math.max(-1, Math.min(1, leftPower));
        rightPower = Math.max(-1, Math.min(1, rightPower));

        m_driveSubsystem.tankDrive(leftPower, rightPower);
        
        if (gamepad0.getLeftBumper()) {
            m_shootSubsystem.setRoller(rollerLimit);
        }
        
        else if (gamepad0.getRightBumper()) {
            m_shootSubsystem.setRoller(-rollerLimit);
        }
        
        else {
            m_shootSubsystem.setRoller(0);
        }

        double leftTrigger = gamepad0.getLeftTriggerAxis();
        double rightTrigger = gamepad0.getRightTriggerAxis();
        if (leftTrigger > 0.1) {
            m_intakeSubsystem.setRoller(leftTrigger * rollerLimit);
        }
        
        else if (rightTrigger > 0.1) {
            m_intakeSubsystem.setRoller(-rightTrigger * rollerLimit);
        }
        
        else {
            m_intakeSubsystem.setRoller(0);
        }
    }
    
    @Override
    public void end(boolean interrupted) {
        m_driveSubsystem.tankDrive(0, 0); 
        m_intakeSubsystem.setRoller(0);
        m_shootSubsystem.setRoller(0);
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
