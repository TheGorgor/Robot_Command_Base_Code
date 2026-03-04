package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

public class ShootSubsystem extends SubsystemBase {
    private final SparkMax shootRollerMotor = new SparkMax(6, MotorType.kBrushless);
    
    public ShootSubsystem() {
        SparkMaxConfig shootRollerConfig = (SparkMaxConfig) new SparkMaxConfig();
        shootRollerConfig.smartCurrentLimit(30, 40);
        shootRollerConfig.voltageCompensation(10);
        shootRollerMotor.configure(shootRollerConfig, com.revrobotics.ResetMode.kNoResetSafeParameters, com.revrobotics.PersistMode.kNoPersistParameters);
    }
    
    public void setRoller(double speed) {
        shootRollerMotor.set(speed);
    }
    
    public void stop() {
        shootRollerMotor.set(0);
    }
}
