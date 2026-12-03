// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.wpilib.command3.Scheduler;
import org.wpilib.command3.button.CommandXboxController;
import org.wpilib.framework.OpModeRobot;
import first.robot.constants.DriverConstants;
import first.robot.mechanisms.Arm;

public class Robot extends OpModeRobot {
  // Create the arm
  public final Arm arm = new Arm();
  // Create our controller
  public final CommandXboxController controller =
      new CommandXboxController(DriverConstants.DRIVER_CONTROLLER_PORT);

  public Robot() {}

  @Override
  public void robotPeriodic() {
    // We need to call this every loop to make commands work
    Scheduler.getDefault().run();
  }
}
