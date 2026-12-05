package first.robot.opmodes.auto;

import org.wpilib.command3.Command;
import org.wpilib.command3.Scheduler;
import org.wpilib.opmode.Autonomous;
import org.wpilib.opmode.PeriodicOpMode;

import first.robot.Robot;

@Autonomous 
public class MoveArmAuto extends PeriodicOpMode {
    private Robot robot;
    // This will be our autonomous command that we run
    private Command autonomous;

    public MoveArmAuto(Robot robot) {
        this.robot = robot;
        // Auto essentially consists of a sequence of commands that we run one after another
        autonomous = Command.sequence(
            robot.arm.moveCompletelyToPositionCommand(0),
            robot.arm.moveCompletelyToPositionCommand(-45),
            robot.arm.moveCompletelyToPositionCommand(45),
            robot.arm.moveCompletelyToPositionCommand(-45)
        )
        .named("MoveArmAutoAutonomous");
    }

    @Override
    public void start() {
        // Arm should be at 0 position when we start auto
        robot.arm.initPosition(0);
        // Schedule our autonomous when we start auto
        Scheduler.getDefault().schedule(autonomous);
    }

    @Override
    public void periodic() {
        robot.arm.periodic();
    }
}
