package com.practive.BeanandDependencyInjection.PracticeBean.DI.ControllerImpl;

import com.practive.BeanandDependencyInjection.PracticeBean.DI.Controller.ThermoStatController;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "temp.type",havingValue = "Nest")
public class NestThermoStatController implements ThermoStatController {
    @Override
    public void setTemperature() {
        System.out.println("Nest Temperature Working");
    }
}
