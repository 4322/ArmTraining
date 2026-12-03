// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.constants;

import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

/** Constants for the {@link Arm}. */
public final class ArmConstants {
    // The id of the arm motor (set in Phoenix Tuner)
    public static final int motorID = 0;

    // Maximum rotations the arm can go forward
    public static final double forwardLimitRot = 0.5;
    // Maximum rotations the arm can go backwards
    public static final double reverseLimitRot = -0.5;

    // Current limits
    public static final double statorCurrentLimit = 120;
    public static final double supplyCurrentLimit = 40;

    // Which way "forward" is for the motor
    public static final InvertedValue inverted = InvertedValue.Clockwise_Positive;

    // What to do when we don't apply power to the motor
    public static final NeutralModeValue neutralMode = NeutralModeValue.Brake;

    // PID values that we find by tuning
    public static final double kP = 0;
    public static final double kI = 0;
    public static final double kD = 0;
    public static final double kG = 0;

    // How close does the arm need to be to the setpoint to be considered
    // at the target position
    public static final double posToleranceDeg = 1;

}
