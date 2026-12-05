package first.robot.opmodes.teleop;

import org.wpilib.command3.Command;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.opmode.Teleop;
import org.wpilib.tunable.TunableDouble;
import org.wpilib.tunable.Tunables;

import first.robot.Robot;

// We need this to let the program know this is a Teleop OpMode
@Teleop

// Regular OpMode doesn't have the periodic() method, that's why we need to extend PeriodicOpMode
public class MoveArmTeleop extends PeriodicOpMode {
  // A tunable is a value we can edit while running the code, usually in Elastic
  // We want to be able to dynamically edit the setpoint when the program is running
  public TunableDouble targetPosDeg = Tunables.addDouble("arm/targetPosDeg", 0);

  // Robot so we can access our subsystems
  private Robot robot;

  public MoveArmTeleop(Robot robot) {
    this.robot = robot;
    // controller.a() is a trigger. When that trigger becomes true, .onTrue(),
    // we run the setTargetPositionCommand() command
    robot.controller.a().onTrue(robot.arm.setTargetPositionCommand(targetPosDeg.get()));
    
    // rehome arm
    robot.controller.dpadDown().onTrue(Command.noRequirements(coroutine -> robot.arm.initPosition(0))
    .named("Init arm position")
    );
  }

  @Override
  public void start() {
    // Arm should be in 0 position before starting teleop
    robot.arm.initPosition(0);
  }

  // We need the @Override since PeriodicOpMode already has its own periodic(), and we want to replace it
  @Override
  // Runs every 20 ms
  public void periodic() {
    // Call the arm's periodic()
    robot.arm.periodic();
  }
}
