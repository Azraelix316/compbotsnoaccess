package frc.robot.subsystem.Intake;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.can.VictorSPX;
import com.ctre.phoenix.motorcontrol.can.VictorSPXConfiguration;
import static frc.robot.subsystem.Intake.IntakeConstants.*;
public class IntakeIOMiniSim implements IntakeIO {
    private static VictorSPX motorController;
    private static VictorSPXConfiguration motorConfig;
    public IntakeIOMiniSim() {
    motorConfig=new VictorSPXConfiguration();
    //do all config above
    motorController=new VictorSPX(INTAKE_ID);
    }

    public void runPercentSpeed(double percent) {
    motorController.set(ControlMode.PercentOutput, percent);
    }
    public void stop() {
        motorController.set(ControlMode.PercentOutput, 0);
    }
}
