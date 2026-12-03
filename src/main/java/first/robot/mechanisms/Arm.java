package first.robot.mechanisms;

import org.littletonrobotics.junction.Logger;
import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.driverstation.DriverStationErrors;
import org.wpilib.math.util.Units;
import org.wpilib.tunable.TunableDouble;
import org.wpilib.tunable.Tunables;

import com.ctre.phoenix6.StatusCode;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

import first.robot.constants.ArmConstants;
import first.robot.constants.SystemcoreConstants;

public class Arm implements Mechanism {
    private TalonFX motor;
    // This is an object that we create to edit the settings of the motor.
    // We'll first edit the settings of the config, then apply the config to the motor.
    private TalonFXConfiguration motorConfig = new TalonFXConfiguration();
    private double targetPosDeg = 0;

    public Arm() {
        // Create the actual motor object
        motor = new TalonFX(ArmConstants.motorID, SystemcoreConstants.bus0);

        // Set limits on the motor to make sure the arm doesn't go past the limits we set
        motorConfig.SoftwareLimitSwitch.ForwardSoftLimitEnable = true;
        motorConfig.SoftwareLimitSwitch.ReverseSoftLimitEnable = true;
        motorConfig.SoftwareLimitSwitch.ForwardSoftLimitThreshold = ArmConstants.forwardLimitRot;
        motorConfig.SoftwareLimitSwitch.ReverseSoftLimitThreshold = ArmConstants.reverseLimitRot;

        // To make motor not blow up because too much electricity
        motorConfig.CurrentLimits.StatorCurrentLimitEnable = true;
        motorConfig.CurrentLimits.SupplyCurrentLimitEnable = true;

        motorConfig.CurrentLimits.StatorCurrentLimit = ArmConstants.statorCurrentLimit;
        motorConfig.CurrentLimits.SupplyCurrentLimit = ArmConstants.supplyCurrentLimit;

        // Whether to run the motor in reverse or not
        motorConfig.MotorOutput.Inverted = ArmConstants.inverted;
        // What the motor does when we aren't applying power to it (do we want it to try to stay in place (brake) or be loose (coast))
        motorConfig.MotorOutput.NeutralMode = ArmConstants.neutralMode;

        // PID constants
        motorConfig.Slot0.kP = ArmConstants.kP;
        motorConfig.Slot0.kI = ArmConstants.kI;
        motorConfig.Slot0.kD = ArmConstants.kD;
        motorConfig.Slot0.kG = ArmConstants.kG;

        // Apply the config to the motor
        StatusCode configStatus = motor.getConfigurator().apply(motorConfig);
        
        // If there's an error in configuring the motor we report it
        if (configStatus != StatusCode.OK) {
            DriverStationErrors.reportError(
                "Talon "
                 + motor.getDeviceID()
                 + " error (Arm): "
                 + configStatus.getDescription(),
             false);
        }
    }

    /**
     * Called every 20 ms in the opmode periodic
    */
    public void periodic() {
        // Logging to record the position/target position
        Logger.recordOutput("arm/position", motor.getPosition().getValueAsDouble());
        Logger.recordOutput("arm/targetPosDeg", targetPosDeg);
    }

    /**
     * Returns a command that sets the target position of the arm to posDeg
     * @param posDeg Target position in degrees
     * @return Command to set target position
     */
    public Command setTargetPositionCommand(double posDeg) {
        return run(coroutine -> {
            targetPosDeg = posDeg;

            // Tell the motor to set its target as targetPosDeg
            motor.setControl(new MotionMagicVoltage(Units.degreesToRotations(targetPosDeg)));
        })
        // Every command needs a name (it will break without)
        .named("Set Arm Target Position Command");
    }

    /**
     * Returns a command to move the arm to a position. Ends when the arm is at the position
     * @param posDeg Target position in degrees
     * @return Command to move arm to position
     */
    public Command moveCompletelyToPositionCommand(double posDeg) {
        return run(coroutine -> {
            // Run the setTargetPositionCommand (await() waits until it's finished before 
            // continuing with the rest of the code)
            coroutine.await(setTargetPositionCommand(posDeg));

            // Repeat until motor is within tolerance of the target position
            while(!motor.getControlMode().isNear(targetPosDeg, ArmConstants.posToleranceDeg)) {
                // This is needed in loops to prevent the code from breaking
                coroutine.yield();
            }
        })
        .named("Arm Move Completely to Position Command");
    }

    /**
     * Stops the motor
     */
    public void stop() {
        motor.stopMotor();
    }

    /**
     * Set the motor's internal encoder position.
     * Ex. If you set it to 0, motor.getPosition() will return 0.
     * @param posDeg Position (degrees) to set encoder position to
     */
    public void initPosition(double posDeg) {
        motor.setPosition(posDeg);  
    }

}
