// Controls all 4 drive motors (2 left, 2 right) using Spark MAX + Spark FLEX

package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkFlexConfig;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.DriveConstants;

public class DriveSubsystem extends SubsystemBase {

  // 4 motors — 2 per side (leader + follower)
  private final SparkMax m_leftLeader;
  private final SparkFlex m_leftFollower;
  private final SparkMax m_rightLeader;
  private final SparkFlex m_rightFollower;

  // Handles arcade drive 
  private final DifferentialDrive m_drive;

  public DriveSubsystem() {
    //  all 4 motors with their CAN IDs (brushless = NEO motors)
    m_leftLeader = new SparkMax(DriveConstants.kLeftLeaderCanId, MotorType.kBrushless);
    m_leftFollower = new SparkFlex(DriveConstants.kLeftFollowerCanId, MotorType.kBrushless);
    m_rightLeader = new SparkMax(DriveConstants.kRightLeaderCanId, MotorType.kBrushless);
    m_rightFollower = new SparkFlex(DriveConstants.kRightFollowerCanId, MotorType.kBrushless);

    // Left follower copies the left leader
    SparkFlexConfig leftFollowerConfig = new SparkFlexConfig();
    leftFollowerConfig.follow(m_leftLeader);
    m_leftFollower.configure(leftFollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    // Right side is inverted (motors face opposite direction)
    SparkMaxConfig rightLeaderConfig = new SparkMaxConfig();
    rightLeaderConfig.inverted(true);
    m_rightLeader.configure(rightLeaderConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    // Right follower copies the right leader
    SparkFlexConfig rightFollowerConfig = new SparkFlexConfig();
    rightFollowerConfig.follow(m_rightLeader);
    m_rightFollower.configure(rightFollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    // DifferentialDrive only needs the leaders — followers 
    m_drive = new DifferentialDrive(m_leftLeader, m_rightLeader);
  }

  // Arcade drive: speed = forward/back, rotation = turn left/right
  public void arcadeDrive(double speed, double rotation) {
    m_drive.arcadeDrive(speed, rotation);
  }

  // Stop all motors
  public void stop() {
    m_drive.stopMotor();
  }

  @Override
  public void periodic() {
    // For later
  }
}

