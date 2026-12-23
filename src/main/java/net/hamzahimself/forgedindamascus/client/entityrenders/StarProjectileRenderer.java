package net.hamzahimself.forgedindamascus.client.entityrenders;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.entities.StarProjectile;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class StarProjectileRenderer extends ArrowRenderer<StarProjectile> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            ForgedInDamascus.MOD_ID, "textures/entity/projectiles/star_projectile.png");

    public StarProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(StarProjectile entity) {
        return TEXTURE;
    }
}
