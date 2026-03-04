package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;

public class Robot extends TimedRobot {
    private Command m_autonomousCommand;
    
    private RobotContainer m_robotContainer;
    
    @Override
    public void robotInit() {
        m_robotContainer = new RobotContainer();
        System.out.println("The Robot Has Started");
    }
    
    @Override
    public void robotPeriodic() {
        CommandScheduler.getInstance().run();
    }
    
    @Override
    public void teleopInit() {
        if (m_autonomousCommand != null) {
            m_autonomousCommand.cancel();
        }
        System.out.println("Teleop Mode Activated");
    }
    
    @Override
    public void autonomousInit() {
        m_autonomousCommand = m_robotContainer.getAutonomousCommand();
        if (m_autonomousCommand != null) {
            m_autonomousCommand.schedule();
        }
        System.out.println("Autonomous Mode Activated");
    }

    @Override
    public void testInit() {
        CommandScheduler.getInstance().cancelAll();
        System.out.println("Test Mode Activated");
    }

    @Override
    public void disabledInit() {
        System.out.println("Robot Disabled");
    }
}
