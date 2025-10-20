package com.pi.MapWebService;

import com.pi.MapWebService.Controller.MapController;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JerseyConfig extends ResourceConfig {
    public JerseyConfig() {
        register(MapController.class);
    }

}
