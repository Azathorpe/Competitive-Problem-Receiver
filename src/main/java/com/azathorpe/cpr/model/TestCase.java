package com.azathorpe.cpr.model;

public class TestCase {
    String input;
    String output;

    private transient boolean waitingDel = false;

    public TestCase() {
        this.input = "";
        this.output = "";
    }

    public TestCase(String input, String output) {
        this.input = input;
        this.output = output;
    }

    public String getInput() {
        return input;
    }

    public void setInput(String input) {
        this.input = input;
    }

    public String getOutput() {
        return output;
    }

    public void setOutput(String output) {
        this.output = output;
    }

    /**
     * 将这个测试样例挂起  等待删除
     */
    public void pendingDel(){
        this.waitingDel = true;
    }

    public boolean isWaitingDel() {
        return waitingDel;
    }

    @Override
    public String toString() {
        return "TestCase{" +
                "input='" + input + '\'' +
                ", output='" + output + '\'' +
                '}';
    }
}