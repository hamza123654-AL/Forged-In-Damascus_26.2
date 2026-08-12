package net.hamzahimself.forgedindamascus.client.entityrenders;

import net.hamzahimself.forgedindamascus.ForgedInDamascus;
import net.hamzahimself.forgedindamascus.entities.StarProjectile;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.TippableArrowRenderState;
import net.minecraft.resources.Identifier;


public class StarProjectileRenderer extends ArrowRenderer<StarProjectile, TippableArrowRenderState> {

    public static final Identifier STAR_PROJECTILE_LOCATION = Identifier.fromNamespaceAndPath(
            ForgedInDamascus.MOD_ID, "textures/entity/projectiles/star_projectile.png");

    public StarProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    protected Identifier getTextureLocation(TippableArrowRenderState state) {
        return STAR_PROJECTILE_LOCATION;
    }

    @Override
    public TippableArrowRenderState createRenderState() {
        return new TippableArrowRenderState();
    }

    @Override
    public void extractRenderState(StarProjectile entity, TippableArrowRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.isTipped = false;
    }
}