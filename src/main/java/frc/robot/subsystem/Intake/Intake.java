package frc.robot.subsystem.Intake;

import static frc.robot.subsystem.Intake.IntakeConstants.*;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase{
    private IntakeIO io;
    public Intake (IntakeIO io) {
        this.io=io;
    }
    public Command intake() {
        return runOnce(() -> this.io.runPercentSpeed(INTAKE_SPEED));
    }
    public Command stopIntake() {
        return runOnce(() -> this.io.stop());
    }
}
