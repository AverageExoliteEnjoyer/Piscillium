package com.github.averageexoliteenjoyer.piscillium;

import com.github.averageexoliteenjoyer.piscillium.client.renderer.RenderAtlanticSalmon;
import com.github.averageexoliteenjoyer.piscillium.entity.EntityAtlanticSalmon;

import cpw.mods.fml.client.registry.RenderingRegistry;
import cpw.mods.fml.common.event.FMLInitializationEvent;

public class ClientProxy extends CommonProxy {

    // Override CommonProxy methods here, if you want a different behaviour on the client (e.g. registering renders).
    // Don't forget to call the super methods as well.
    @Override
    public void init(FMLInitializationEvent event) {
        super.init(event);
        RenderingRegistry.registerEntityRenderingHandler(EntityAtlanticSalmon.class, new RenderAtlanticSalmon());
    }
}
