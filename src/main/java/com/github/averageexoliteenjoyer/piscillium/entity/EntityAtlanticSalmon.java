package com.github.averageexoliteenjoyer.piscillium.entity;

import net.minecraft.block.material.Material;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.world.World;

public class EntityAtlanticSalmon extends EntityWaterMob {

    public EntityAtlanticSalmon(World world) {
        super(world);
        this.setSize(0.7F, 0.4F);
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth)
            .setBaseValue(3.0D);
    }

    protected boolean canTriggerWalking() {
        return false;
    }

}
