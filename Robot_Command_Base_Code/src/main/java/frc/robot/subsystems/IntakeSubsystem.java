package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

public class IntakeSubsystem extends SubsystemBase {
    private final SparkMax intakeRollerMotor = new SparkMax(5, MotorType.kBrushed);
    
    public IntakeSubsystem() {
        SparkMaxConfig intakeRollerconfig = (SparkMaxConfig) new SparkMaxConfig();
        intakeRollerconfig.smartCurrentLimit(20, 30);
        intakeRollerMotor.configure(intakeRollerconfig, com.revrobotics.ResetMode.kNoResetSafeParameters, com.revrobotics.PersistMode.kNoPersistParameters);
    }
    
    public void setRoller(double speed) {
        intakeRollerMotor.set(speed);
    }
    
    public void stop() {
        intakeRollerMotor.set(0);
    }
}
