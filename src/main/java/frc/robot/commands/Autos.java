// Autonomous routine — robot runs this by itself at the start of the match
// Route: forward 5s - turn right - forward 5s - wait 2s - turn left - forward 5s - stop

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.Constants.AutoConstants;
import frc.robot.subsystems.DriveSubsystem;

public final class Autos {

  // The full auto routine — each step runs one after another
  public static Command fullAuto(DriveSubsystem drive) {
    return Commands.sequence(
      // Step 1: Drive forward for 5 seconds
      Commands.run(() -> drive.arcadeDrive(AutoConstants.kAutoDriveSpeed, 0), drive)
        .withTimeout(AutoConstants.kDriveForwardTime),

      // Step 2: Turn right
      Commands.run(() -> drive.arcadeDrive(0, AutoConstants.kAutoTurnSpeed), drive)
        .withTimeout(AutoConstants.kTurnTime),

      // Step 3: Drive forward for 5 seconds
      Commands.run(() -> drive.arcadeDrive(AutoConstants.kAutoDriveSpeed, 0), drive)
        .withTimeout(AutoConstants.kDriveForwardTime),

      // Step 4: Stop and wait 2 seconds
      Commands.runOnce(() -> drive.stop(), drive),
      Commands.waitSeconds(AutoConstants.kWaitTime),

      // Step 5: Turn left (negative = left)
      Commands.run(() -> drive.arcadeDrive(0, -AutoConstants.kAutoTurnSpeed), drive)
        .withTimeout(AutoConstants.kTurnTime),

      // Step 6: Drive forward for 5 seconds
      Commands.run(() -> drive.arcadeDrive(AutoConstants.kAutoDriveSpeed, 0), drive)
        .withTimeout(AutoConstants.kDriveForwardTime),

      // Step 7: Stop — done!
      Commands.runOnce(() -> drive.stop(), drive)
    );
  }

  private Autos() {
    throw new UnsupportedOperationException("This is a utility class");
  }
}
