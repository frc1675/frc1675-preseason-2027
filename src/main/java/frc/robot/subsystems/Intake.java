// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase {
  /** Creates a new Intake. */
  public Intake() {}

  
    // This method will be called once per scheduler run
  
 private double motorPower=0;
  private final double INTAKE_POWER = 12 * 0.2;
  private final double OUTTAKE_POWER = -12 * 0.2;
  private final double IDLE_POWER = 0;
  private SparkMax motorLeft = new SparkMax(31, MotorType.kBrushless);
  private SparkMax motorRight = new SparkMax(32, MotorType.kBrushless);
private State currentState=State.IDLE;

  enum State{
    IDLE,
    INTAKEING,
    OUTTAKING
  }
   @Override
  public void periodic() {
    if (currentState==State.INTAKEING){
       motorLeft.setVoltage(INTAKE_POWER);
    motorRight.setVoltage(-INTAKE_POWER);
    }
    if (currentState==State.OUTTAKING){
      motorLeft.setVoltage(OUTTAKE_POWER);
      motorRight.setVoltage(-OUTTAKE_POWER);
    }
    if (currentState==State.IDLE){
      motorLeft.setVoltage(IDLE_POWER);
      motorRight.setVoltage(IDLE_POWER);
    }
}
public void intake() {
    currentState=State.INTAKEING;
  }


public void outtake(){
currentState=State.OUTTAKING;
}


public void inert(){
  currentState=State.IDLE;
}
}

