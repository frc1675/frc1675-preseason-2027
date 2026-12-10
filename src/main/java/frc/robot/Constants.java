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

  public static class Elevator {
        public static final int ELEVATOR_MOTOR = 13;
        public static final int ENCODER_A = 9;
        public static final int ENCODER_B = 8;
        public static final int ELEVATOR_HOMESWITCH = 7;

        // elevator power/voltage to go up and down
        public static final double ELEVATOR_MANUAL_UP = 0.1; // positive is up
        public static final double ELEVATOR_MANUAL_DOWN = -0.1;

        // max voltage that can be provided to the robot
        public static final double MAX_VOLTAGE = 12.0;

        public static final double ELEVATOR_MAX_ACCELERATION = 4800; // Highest amount of degrees per second square
        public static final double ELEVATOR_MAX_VELOCITY = 3500; // Degrees per second

        public static final double ELEVATOR_PID_P_COEFFICIENT = 0.002;
        public static final double ELEVATOR_PID_I_COEFFICIENT = 0;
        public static final double ELEVATOR_PID_D_COEFFICIENT = 0;

        public static final double LEVEL_ONE_ANGLE = 30;
        public static final double LEVEL_TWO_ANGLE = 200;
        public static final double LEVEL_THREE_ANGLE = 1000; // 414
        public static final double MAX_LIMIT = 1600; // 5.530 inches per revolution
  }

}
