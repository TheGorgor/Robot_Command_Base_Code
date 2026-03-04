package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.Command;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;

public class DriveSubsystem extends SubsystemBase {
    public final SparkMax leftLeader = new SparkMax(1, MotorType.kBrushed);
    public final SparkMax leftFollower = new SparkMax(2, MotorType.kBrushed);
    
    public final SparkMax rightLeader = new SparkMax(3, MotorType.kBrushed);
    public final SparkMax rightFollower = new SparkMax(4, MotorType.kBrushed);
    
    private final DifferentialDrive myDrive;
    
    public DriveSubsystem() {
        SparkMaxConfig leftLeaderConfig = (SparkMaxConfig) new SparkMaxConfig();
        SparkMaxConfig rightLeaderConfig = (SparkMaxConfig) new SparkMaxConfig();

        leftLeaderConfig.inverted(true);
        rightLeaderConfig.inverted(false);
        
        leftLeaderConfig.smartCurrentLimit(40, 50);
        rightLeaderConfig.smartCurrentLimit(40, 50);

        leftLeaderConfig.openLoopRampRate(1);
        rightLeaderConfig.openLoopRampRate(1);
        
        leftLeader.configure(leftLeaderConfig, com.revrobotics.ResetMode.kNoResetSafeParameters, com.revrobotics.PersistMode.kNoPersistParameters);
        rightLeader.configure(rightLeaderConfig, com.revrobotics.ResetMode.kNoResetSafeParameters, com.revrobotics.PersistMode.kNoPersistParameters);
        
        SparkMaxConfig leftFollowConfig = (SparkMaxConfig) new SparkMaxConfig();
        SparkMaxConfig rightFollowConfig = (SparkMaxConfig) new SparkMaxConfig();

        leftFollowConfig.smartCurrentLimit(50, 25);
        rightFollowConfig.smartCurrentLimit(50, 25);
        
        leftFollowConfig.follow(leftLeader);
        rightFollowConfig.follow(rightLeader);
        
        leftFollower.configure(leftFollowConfig, com.revrobotics.ResetMode.kNoResetSafeParameters, com.revrobotics.PersistMode.kNoPersistParameters);
        rightFollower.configure(rightFollowConfig, com.revrobotics.ResetMode.kNoResetSafeParameters, com.revrobotics.PersistMode.kNoPersistParameters);
        
        myDrive = new DifferentialDrive(leftLeader, rightLeader);
    }
    
    public Command exampleMethodCommand() {
        return run(() -> this.tankDrive(0, 0));
    }
    
    public boolean exampleCondition() {
        return false;
    }
    
    public void arcadeDrive(double forward, double rotation) {
        myDrive.arcadeDrive(forward, rotation);
    }

    public void tankDrive(double leftSpeed, double rightSpeed) {
        myDrive.tankDrive(leftSpeed, rightSpeed);
    }
}
