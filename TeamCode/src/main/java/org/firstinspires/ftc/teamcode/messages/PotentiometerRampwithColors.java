package org.firstinspires.ftc.teamcode.messages;

import android.graphics.Color;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.SwitchableLight;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

@TeleOp(name = "PotentiometerColorRamp")

public class PotentiometerRampwithColors extends LinearOpMode {
        // Define variables for our potentiometer and motor
        AnalogInput potentiometer;

        double gain = 31;


    // Define variable for the current voltage
        double currentVoltage;

        @Override
        public void runOpMode() {
            ColorSensor colorSensor = (ColorSensor) hardwareMap.get(NormalizedColorSensor.class, "sensor_color");
            NormalizedRGBA colors;

            final float[] hsvValues = new float[3];
            potentiometer = hardwareMap.get(AnalogInput.class, "potentiometer");
            DcMotor motor = hardwareMap.get(DcMotor.class, "left_drive");

            /* If this color sensor also has a distance sensor, display the measured distance.
             * Note that the reported distance is only useful at very close range, and is impacted by
             * ambient light and surface reflectivity. */
            if (colorSensor instanceof DistanceSensor) {
                telemetry.addData("Distance (cm)", "%.3f", ((DistanceSensor) colorSensor).getDistance(DistanceUnit.CM));
            }

            // Get the potentiometer and motor from hardwareMap


            // Loop while the Op Mode is running
            waitForStart();
            while (opModeIsActive()) {
                // Color information
                colors = ((NormalizedColorSensor) colorSensor).getNormalizedColors();
                Color.colorToHSV(colors.toColor(), hsvValues);

                telemetry.addLine()
                        .addData("Red", "%.3f", colors.red)
                        .addData("Green", "%.3f", colors.green)
                        .addData("Blue", "%.3f", colors.blue);
                telemetry.addLine()
                        .addData("Hue", "%.3f", hsvValues[0])
                        .addData("Saturation", "%.3f", hsvValues[1])
                        .addData("Value", "%.3f", hsvValues[2]);
                telemetry.addData("Alpha", "%.3f", colors.alpha);

                // Show the gain value via telemetry
                telemetry.addData("Gain", gain);
                telemetry.addData("Potentiometer voltage", currentVoltage);

                telemetry.update();

                // Update currentVoltage from the potentiometer
                currentVoltage = potentiometer.getVoltage();
                if(currentVoltage>2.5){
                    currentVoltage=2.5;
                }
                else currentVoltage=currentVoltage;

                // Turn the motor on or off based on the potentiometer’s position
                if(colors.green >= 0.2 & colors.red <= 0.5 || hsvValues[0] < 200 & hsvValues[0] > 150){
                    motor.setPower(currentVoltage/2.5);
                }
                else if ((colors.blue >= 0.2 & colors.red >= 0.5 || hsvValues[0] >= 200 & hsvValues[0] <= 250)) {
                    motor.setPower(-currentVoltage/2.5);
                }
                else {
                    motor.setPower(0);
                }


             {
                // If possible, turn the light on in the beginning (it might already be on anyway,
                // we just make sure it is if we can).
                if (colorSensor instanceof SwitchableLight) {
                    ((SwitchableLight)colorSensor).enableLight(true);
                }

                // Wait for the start button to be pressed.
                waitForStart();
            }
        }
            }
        }

