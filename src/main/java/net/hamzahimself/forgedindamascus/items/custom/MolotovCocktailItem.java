package net.hamzahimself.forgedindamascus.items.custom;

import net.hamzahimself.forgedindamascus.entities.MolotovCocktailEntity;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;

import java.util.function.Consumer;

public class MolotovCocktailItem extends Item {

    public MolotovCocktailItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.SPLASH_POTION_THROW, SoundSource.PLAYERS, 0.6F, 0.4F / (player.getRandom().nextFloat() * 0.4F + 0.8F));

        if (!level.isClientSide()) {
            MolotovCocktailEntity entity = new MolotovCocktailEntity(level, player, itemstack.copyWithCount(1));
            entity.shootFromRotation(player, player.getXRot(), player.getYRot(), -10.0F, 0.8F, 1.0F);
            level.addFreshEntity(entity);
        }

        if (!player.getAbilities().instabuild) {
            itemstack.shrink(1);
        }

        player.awardStat(Stats.ITEM_USED.get(this));

        return InteractionResult.SUCCESS.heldItemTransformedTo(itemstack);
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        builder.accept(Component.translatable("tooltip.forgedindamascus.molotov"));
        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
    }
}
