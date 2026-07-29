package com.example.instantdetonate;

import ballistix.common.entity.EntityExplosive;
import net.minecraft.world.entity.Entity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@EventBusSubscriber(modid="instantdetonate")
public class ExplosiveHandler {
    @SubscribeEvent
    public static void onTick(EntityTickEvent.Post event) {
        Entity entity = event.getEntity();
        if (entity instanceof EntityExplosive) {
            EntityExplosive explosive = (EntityExplosive)entity;
            explosive.fuse = 0;
        }
    }
}
