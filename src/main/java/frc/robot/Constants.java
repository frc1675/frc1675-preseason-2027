// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class Drive {
    public static final double MAXIMUM_VELOCITY_METERS_PER_SECOND = 5.5;
    public static final double MAXIMUM_ANGULAR_VELOCITY_RADIANS_PER_SECOND = 8;

    public static final double MAXIMUM_VISION_POSE_OVERRIDE_DISTANCE_METERS = 1.0;

    public static final double ROTATION_P = 0.05;
    public static final double ROTATION_I = 0.001;
    public static final double ROTATION_D = 0;
    public static final double ROTATION_TARGET_RANGE_DEGREES = 1.5;
  }

  public static class Controller {
    public static final double DEADZONE_CONSTANT = 0.1675;
    public static final double SCALE_TRANSLATION = 1;
  }
}
