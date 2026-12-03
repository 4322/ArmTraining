// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.opmodes.teleop;

import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.opmode.Teleop;

// We need this to let the program know this is a Teleop OpMode
@Teleop

// Regular OpMode doesn't have the periodic() method, that's why we need to extend PeriodicOpMode
public class MoveArmTeleop extends PeriodicOpMode {
  // Teleop code here
}
