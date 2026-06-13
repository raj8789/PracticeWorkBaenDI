package com.practive.BeanandDependencyInjection.PracticeBean.DI.runner;

import com.practive.BeanandDependencyInjection.PracticeBean.DI.Controller.LightController;
import com.practive.BeanandDependencyInjection.PracticeBean.DI.Controller.ThermoStatController;
import org.springframework.stereotype.Component;

@Component
public class SmartHub {
    final LightController lightController;
    final ThermoStatController thermoStatController;
    public SmartHub(LightController lightController, ThermoStatController thermoStatController) {
        this.lightController = lightController;
        this.thermoStatController = thermoStatController;
    }
    public void activateWelcomeScene(){
        System.out.println("Welcome to Active Scene");
        lightController.setLightStatus();
        thermoStatController.setTemperature();
    }
}
