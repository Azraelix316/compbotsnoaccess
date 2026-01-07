package frc.robot.subsystem.Intake;

public interface IntakeIO {
    /*
     * Runs the IntakeIO motor at a specific percentage of speed, from -1.0 to 1.0
     */
    public void runPercentSpeed(double percent);
    public void stop();

}
