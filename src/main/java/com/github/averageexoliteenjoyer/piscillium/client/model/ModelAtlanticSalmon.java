package com.github.averageexoliteenjoyer.piscillium.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelAtlanticSalmon extends ModelBase {

    private final ModelRenderer front;
    private final ModelRenderer cube_r1;
    private final ModelRenderer cube_r2;
    private final ModelRenderer cube_r3;
    private final ModelRenderer cube_r4;
    private final ModelRenderer back;
    private final ModelRenderer cube_r5;
    private final ModelRenderer cube_r6;

    public ModelAtlanticSalmon() {
        textureWidth = 64;
        textureHeight = 64;

        front = new ModelRenderer(this);
        front.setRotationPoint(-0.5F, 21.5F, 0.0F);
        front.cubeList.add(new ModelBox(front, 0, 13, -1.5F, -2.5F, -8.0F, 3, 5, 8, 0.0F));
        front.cubeList.add(new ModelBox(front, 0, 27, -1.0F, -1.5F, -12.0F, 2, 3, 4, 0.001F));
        front.cubeList.add(new ModelBox(front, 19, 11, 0.0F, -4.5F, -4.0F, 0, 2, 4, 0.0F));

        cube_r1 = new ModelRenderer(this);
        cube_r1.setRotationPoint(1.5F, 3.0F, -6.0F);
        front.addChild(cube_r1);
        setRotationAngle(cube_r1, 0.0F, 0.0F, -0.7854F);
        cube_r1.cubeList.add(new ModelBox(cube_r1, 2, 3, 1.0F, -1.0F, -1.0F, 0, 2, 2, 0.0F));

        cube_r2 = new ModelRenderer(this);
        cube_r2.setRotationPoint(-2.875F, 1.5F, -6.0F);
        front.addChild(cube_r2);
        setRotationAngle(cube_r2, 0.0F, 0.0F, 0.7854F);
        cube_r2.cubeList.add(new ModelBox(cube_r2, 2, 0, 1.0F, -1.0F, -1.0F, 0, 2, 2, 0.0F));

        cube_r3 = new ModelRenderer(this);
        cube_r3.setRotationPoint(0.0F, 1.51F, -12.0F);
        front.addChild(cube_r3);
        setRotationAngle(cube_r3, -0.2147F, 0.0F, 0.0F);
        cube_r3.cubeList.add(new ModelBox(cube_r3, 19, 29, -1.0F, -1.0F, 0.0F, 2, 1, 4, -0.01F));

        cube_r4 = new ModelRenderer(this);
        cube_r4.setRotationPoint(0.0F, -0.535F, -11.77F);
        front.addChild(cube_r4);
        setRotationAngle(cube_r4, 0.2182F, 0.0F, 0.0F);
        cube_r4.cubeList.add(new ModelBox(cube_r4, 19, 24, -1.0F, -1.0F, 0.0F, 2, 1, 4, 0.0F));

        back = new ModelRenderer(this);
        back.setRotationPoint(-0.5F, 21.5F, 0.0F);
        back.cubeList.add(new ModelBox(back, 0, 0, -1.5F, -2.5F, 0.0F, 3, 5, 8, 0.0F));
        back.cubeList.add(new ModelBox(back, 16, -8, 0.0F, -3.5F, 8.0F, 0, 6, 8, 0.0F));
        back.cubeList.add(new ModelBox(back, 23, 7, 0.0F, -4.5F, 0.0F, 0, 2, 4, 0.0F));
        back.cubeList.add(new ModelBox(back, 21, 17, 0.0F, -3.5F, 5.0F, 0, 1, 2, 0.0F));
        back.cubeList.add(new ModelBox(back, 15, 17, 0.0F, 2.5F, 4.5F, 0, 1, 2, 0.0F));

        cube_r5 = new ModelRenderer(this);
        cube_r5.setRotationPoint(1.5F, 3.0F, 3.0F);
        back.addChild(cube_r5);
        setRotationAngle(cube_r5, 0.0F, 0.0F, -0.7854F);
        cube_r5.cubeList.add(new ModelBox(cube_r5, 2, 14, 1.0F, -1.0F, -1.0F, 0, 1, 2, 0.0F));

        cube_r6 = new ModelRenderer(this);
        cube_r6.setRotationPoint(-2.875F, 1.5F, 3.0F);
        back.addChild(cube_r6);
        setRotationAngle(cube_r6, 0.0F, 0.0F, 0.7854F);
        cube_r6.cubeList.add(new ModelBox(cube_r6, 25, 17, 1.0F, -1.0F, -1.0F, 0, 1, 2, 0.0F));
    }

    @Override
    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        front.render(f5);
        back.render(f5);
    }

    @Override
    public void setRotationAngles(float f, float f1, float ageInTicks, float f3, float f4, float f5, Entity entity) {
        float wave = MathHelper.sin(ageInTicks * 0.6283F);
        front.rotateAngleY = wave * 0.0349F; // 2 degrees
        back.rotateAngleY = wave * 0.2618F; // 15 degrees
    }

    public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }
}
