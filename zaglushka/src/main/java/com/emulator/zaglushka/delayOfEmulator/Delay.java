package com.emulator.zaglushka.delayOfEmulator;

import org.springframework.stereotype.Component;

@Component
public class Delay {


    public long delay;

    public Delay() {
        this.delay = 1000;
    }

    public long getDelay() {
        return delay;
    }

    public void setDelay(long delay) {
        this.delay = delay;
    }
}
