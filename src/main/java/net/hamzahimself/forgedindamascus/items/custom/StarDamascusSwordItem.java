package net.hamzahimself.forgedindamascus.items.custom;

import net.minecraft.world.item.Tier;
import java.util.List;
import net.minecraft.world.InteractionResultHolder;
import net.hamzahimself.forgedindamascus.Config;
import net.hamzahimself.forgedindamascus.data.ModDataComponents;
import net.hamzahimself.forgedindamascus.entities.StarProjectile;
import net.hamzahimself.forgedindamascus.items.ModSwordItem;
import net.hamzahimself.forgedindamascus.sounds.ModSounds;
import net.hamzahimself.forgedindamascus.tags.items.CommonItemTags;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

public class StarDamascusSwordItem extends ModSwordItem {

    public StarDamascusSwordItem(Tier tier, Properties properties) {
        super(tier, properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        ItemStack offhand = player.getOffhandItem();
        boolean holdingShield = offhand.is(CommonItemTags.SHIELDS) || offhand.is(Items.SHIELD);
        if (holdingShield && !player.isShiftKeyDown()) {
            return InteractionResultHolder.pass(itemstack);
        }

        if (player.getCooldowns().isOnCooldown(this)) {
            return InteractionResultHolder.fail(itemstack);
        }

        if (level.isClientSide()) {
            return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
        }

        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                ModSounds.STAR_SWORD_USE.get(), SoundSource.PLAYERS, 1.0F, 1.0F);

        StarProjectile projectile = new StarProjectile(level, player, itemstack);
        projectile.setPos(player.getX(), player.getEyeY() - 0.1, player.getZ());
        projectile.setBaseDamage(Config.STAR_SWORD_ARROW_DAMAGE.get());
        projectile.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 3.0F, 0.0F);
        level.addFreshEntity(projectile);

        int shots = itemstack.getOrDefault(ModDataComponents.STAR_SWORD_SHOTS.get(), 0) + 1;
        if (shots >= Config.STAR_SWORD_MAX_SHOTS_BEFORE_COOLDOWN.get()) {
            player.getCooldowns().addCooldown(this, Config.STAR_SWORD_COOLDOWN_TICKS.get());
            shots = 0;
        }
        itemstack.set(ModDataComponents.STAR_SWORD_SHOTS.get(), shots);

        return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, List<Component> lines, TooltipFlag tooltipFlag) {
        lines.add(Component.translatable("tooltip.forgedindamascus.stardamascussword"));
        super.appendHoverText(itemStack, context, lines, tooltipFlag);
    }
}