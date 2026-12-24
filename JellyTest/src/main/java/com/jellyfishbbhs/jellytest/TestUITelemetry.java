package com.jellyfishbbhs.jellytest;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class TestUITelemetry {
    Telemetry telemetry;
    private String header;
    private String body;
    private String footer;

    public TestUITelemetry(Telemetry telemetry){
        this.telemetry = telemetry;
    }

    public void updateTelemetry(){
        for(String headerLine : header.split("\n")){
            telemetry.addLine(headerLine);
        }
        telemetry.addLine("------------");
        for(String bodyLine : body.split("\n")){
            telemetry.addLine(bodyLine);
        }
        telemetry.addLine("------------");
        for(String footerLine : footer.split("\n")){
            telemetry.addLine(footerLine);
        }
        telemetry.update();
    }

    public void setFooterControls(String[] controls, String[] actions){
        if(controls.length==actions.length) {
            StringBuilder footerBuilder = new StringBuilder();
            for (int key = 0;key < controls.length;key++) {
                footerBuilder.append(controls[key]).append("-").append(actions[key]).append("\n");
            }
            footer = footerBuilder.toString();
        }
    }
    public void setBody(String body){this.body = body;}
    public void addBodyLine(String line){
        body+=line+"\n";
    }
    public void addBodyLine(){
        body+="\n";
    }
    public void setHeader(String header){this.header = header;}
    public void addHeaderLine(String line){
        header+=line+"\n";
    }
    public void addHeaderLine(){header+="\n";}
    public void setFooter(String footer){this.footer = footer;}
    public void addFooterLine(String line){
        footer+=line+"\n";
    }
    public synchronized void addFooterLine(){
        footer+="\n";
    }

    public void clearAll(){
        body = "";
        header = "";
        footer = "";
    }



}
