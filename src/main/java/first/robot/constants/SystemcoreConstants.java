package first.robot.constants;

import org.wpilib.hardware.bus.CANPort;

import com.ctre.phoenix6.CANBus;

public final class SystemcoreConstants {
    // The port of bus0
    public static final CANBus bus0 = new CANBus(CANPort.CAN_S0);
}
