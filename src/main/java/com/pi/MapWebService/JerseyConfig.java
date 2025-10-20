package com.pi.MapWebService;

import com.pi.MapWebService.Controller.MapController;
import com.pi.MapWebService.Exceptions.ItemNotFoundException;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JerseyConfig extends ResourceConfig {
    public JerseyConfig() {
        packages("com.pi.MapWebService.Exceptions", "com.pi.MapWebService.Controller");
    }

}
