package com.emulator.zaglushka.delayOfEmulator;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/delay")
public class DelayController {

    public Delay delay;

    public DelayController(Delay delay) {
        this.delay = delay;
    }

    @PutMapping
    public String createDelay(@RequestBody Delay setDelay) {
        long updatedDelay = setDelay.getDelay();
        if (updatedDelay >= 0) {
            delay.setDelay(updatedDelay);
            return "Вы изменили delay на: " + updatedDelay;
        } else {
            return "Вы хотите поставить отрицательное значение delay!";
        }
    }

    @GetMapping
    public String getDelay (){
        return "Сейчас delay = " + delay.getDelay();
    }

}
