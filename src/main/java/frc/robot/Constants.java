// All the numbers and settings for the robot — change CAN IDs and speeds here

package frc.robot;

public final class Constants {

  // Controller settings
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0; // USB port for Xbox controller
    public static final double kDeadband = 0.05;       // Ignore tiny stick movements
  }

  // Drive motor CAN IDs — change these to match your motors
  public static class DriveConstants {
    public static final int kLeftLeaderCanId = 1;    // Left main motor (Spark MAX)
    public static final int kLeftFollowerCanId = 2;  // Left follower motor (Spark FLEX)
    public static final int kRightLeaderCanId = 3;   // Right main motor (Spark MAX)
    public static final int kRightFollowerCanId = 4; // Right follower motor (Spark FLEX)
    public static final double kMaxSpeed = 0.6;      // Max speed (1.0 = full speed)
  }

  // Autonomous settings — tweak these at comp to get timing right
  public static class AutoConstants {
    public static final double kAutoDriveSpeed = 0.5;  // Auto drive speed (50%)
    public static final double kAutoTurnSpeed = 0.5;   // Auto turn speed (50%)
    public static final double kDriveForwardTime = 5.0; // Seconds to drive forward
    public static final double kTurnTime = 1.0;         // Seconds to turn (adjust for 90°)
    public static final double kWaitTime = 2.0;         // Seconds to pause
  }
}
