package com.github.averageexoliteenjoyer.piscillium.client.renderer;

import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;

import org.lwjgl.opengl.GL11;

import com.github.averageexoliteenjoyer.piscillium.client.model.ModelAtlanticSalmon;

public class RenderAtlanticSalmon extends RenderLiving {

    private static final ResourceLocation TEXTURE = new ResourceLocation(
        "piscillium",
        "textures/entity/AtlanticSalmon.png");

    public RenderAtlanticSalmon() {
        super(new ModelAtlanticSalmon(), 0.3F);
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity entity) {
        return TEXTURE;
    }

    @Override
    protected void rotateCorpse(EntityLivingBase entity, float ageInTicks, float rotationYaw, float partialTicks) {
        super.rotateCorpse(entity, ageInTicks, rotationYaw, partialTicks);

        if (!entity.isInWater()) {
            GL11.glTranslatef(0.2F, 0.1F, 0.0F);
            GL11.glRotatef(90.0F, 0.0F, 0.0F, 1.0F);
        }
    }
}
