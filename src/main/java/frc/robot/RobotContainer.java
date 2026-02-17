// Main file — connects the drive system, joystick, and auto routine together

package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.Constants.DriveConstants;
import frc.robot.commands.Autos;
import frc.robot.subsystems.DriveSubsystem;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

public class RobotContainer {

  // The drive system (controls all 4 motors)
  private final DriveSubsystem m_driveSubsystem = new DriveSubsystem();

  // Xbox controller on USB port 0
  private final CommandXboxController m_driverController =
      new CommandXboxController(OperatorConstants.kDriverControllerPort);

  public RobotContainer() {
    configureDefaultDrive();
  }

  // Sets up joystick driving — left stick controls the robot
  // Left stick Y = forward/backward, Left stick X = turning
  private void configureDefaultDrive() {
    m_driveSubsystem.setDefaultCommand(
      m_driveSubsystem.run(() -> {
        // Negate Y because pushing stick UP gives negative value
        double speed = -MathUtil.applyDeadband(
            m_driverController.getLeftY(), OperatorConstants.kDeadband);
        double turn = MathUtil.applyDeadband(
            m_driverController.getLeftX(), OperatorConstants.kDeadband);

        // Apply max speed limit
        speed *= DriveConstants.kMaxSpeed;
        turn *= DriveConstants.kMaxSpeed;

        m_driveSubsystem.arcadeDrive(speed, turn);
      })
    );
  }

  // Returns the auto command — Robot.java calls this when auto starts
  public Command getAutonomousCommand() {
    return Autos.fullAuto(m_driveSubsystem);
  }
}
