package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;

import frc.robot.subsystems.DriveSubsystem;
import frc.robot.subsystems.IntakeSubsystem;
import frc.robot.subsystems.ShootSubsystem;

import frc.robot.commands.DriveCommand;
import frc.robot.commands.AutonomousCommand;

import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;

public class RobotContainer {
    private final DriveSubsystem m_driveSubsystem = new DriveSubsystem();
    private final IntakeSubsystem m_intakeSubsystem = new IntakeSubsystem();
    private final ShootSubsystem m_shootSubsystem = new ShootSubsystem();
    
    public final SendableChooser<String> autoChooser = new SendableChooser<>();
    
    public RobotContainer() {
        autoChooser.setDefaultOption("ForwardAutonomous", "ForwardAutonomous");
        autoChooser.addOption("LeftAutonomous", "LeftAutonomous");
        autoChooser.addOption("RightAutonomous", "RightAutonomous");
        autoChooser.addOption("ParkAutonomous", "ParkAutonomous");        
        configureBindings();
    }

    private void configureBindings() {
        m_driveSubsystem.setDefaultCommand(new DriveCommand(m_driveSubsystem, m_intakeSubsystem, m_shootSubsystem));
    }
    
    public Command getAutonomousCommand() {
        String selectedAuto = autoChooser.getSelected();
        return new AutonomousCommand(m_driveSubsystem, m_shootSubsystem, selectedAuto);
    }
}
