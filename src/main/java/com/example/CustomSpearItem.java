package net.fabricmc.example;


import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TridentItem;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

public class CustomSpearItem extends TridentItem {

    public CustomSpearItem(Settings settings) {
        super(settings);
    }

    // Cơ chế phóng lực (Riptide) mọi lúc mọi nơi
    @Override
    public void onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks) {
        if (user instanceof PlayerEntity player) {
            int i = this.getMaxUseTime(stack, user) - remainingUseTicks;
            if (i >= 10) {
                if (!world.isClient) {
                    float yaw = player.getYaw();
                    float pitch = player.getPitch();
                    
                    float f = -MathHelper.sin(yaw * ((float)Math.PI / 180F)) * MathHelper.cos(pitch * ((float)Math.PI / 180F));
                    float g = -MathHelper.sin(pitch * ((float)Math.PI / 180F));
                    float h = MathHelper.cos(yaw * ((float)Math.PI / 180F)) * MathHelper.cos(pitch * ((float)Math.PI / 180F));
                    
                    float speed = 3.5F; // Độ mạnh lực phóng
                    player.addVelocity(f * speed, g * speed, h * speed);
                    player.velocityModified = true;

                    world.playSoundFromEntity(null, player, SoundEvents.ITEM_TRIDENT_RIPTIDE_3.value(), SoundCategory.PLAYERS, 1.0F, 1.0F);
                }
            }
        }
    }

    // Sát thương vô hạn khi đánh trúng
    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        target.damage(attacker.getDamageSources().generic(), Float.MAX_VALUE);
        return super.postHit(stack, target, attacker);
    }
}
