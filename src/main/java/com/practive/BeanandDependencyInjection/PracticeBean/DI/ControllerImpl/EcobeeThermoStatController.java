package com.practive.BeanandDependencyInjection.PracticeBean.DI.ControllerImpl;

import com.practive.BeanandDependencyInjection.PracticeBean.DI.Controller.ThermoStatController;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "temp.type",havingValue = "Ecobee")
public class EcobeeThermoStatController implements ThermoStatController {
    @Override
    public void setTemperature() {
        System.out.println("Ecobee Temprature working");
    }
}
