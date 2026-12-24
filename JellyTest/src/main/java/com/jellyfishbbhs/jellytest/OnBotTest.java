package com.jellyfishbbhs.jellytest;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public abstract class OnBotTest {
    public TestTelemetry telemetry;
    public HardwareMap hardwareMap;
    public Gamepad gamepad;
    public boolean done = false;
    public boolean passed = false;
    public int runIndex = 0;
    public boolean acceptingManualApproval = false;

    public final void passTest(){
        done = true;
        passed = true;
    }
    public final void failTest(){
        done = true;
        passed = false;
    }
    protected final void acceptManualApproval(){
        acceptingManualApproval = true;
    }

    public void preRun(){};

    public abstract void loop();

    public void postRun(){};

    public String getName(){
        String name = this.getClass().getAnnotation(OnBotTestInfo.class).testName();
        if(name.isEmpty()){
            return this.getClass().getSimpleName();
        }else{
            return name;
        }
    }

    public int getRepeats(){
        return this.getClass().getAnnotation(OnBotTestInfo.class).repeats();
    }

    public String getTestSetName(){
        return this.getClass().getAnnotation(OnBotTestInfo.class).testSetName();
    }
}
