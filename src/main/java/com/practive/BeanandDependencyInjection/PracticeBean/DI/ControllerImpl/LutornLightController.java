package com.practive.BeanandDependencyInjection.PracticeBean.DI.ControllerImpl;

import com.practive.BeanandDependencyInjection.PracticeBean.DI.Controller.LightController;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "light.type",havingValue = "Lutorn")
public class LutornLightController implements LightController {
    @Override
    public void setLightStatus() {
        System.out.println("Lutorn Light Working");
    }
}
