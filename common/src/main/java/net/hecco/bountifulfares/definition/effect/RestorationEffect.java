package net.hecco.bountifulfares.definition.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class RestorationEffect extends MobEffect {
    public RestorationEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public void onEffectStarted(LivingEntity entity, int amplifier) {
        float health = entity.getHealth();
        if (entity instanceof RestorationMaxHealthAccessor accessor) {
            if (accessor.bountifulfares$getMaxHealth() == 0f) {
                accessor.bountifulfares$setMaxHealth((float) Math.ceil(health));
            }
        }
        super.onEffectStarted(entity, amplifier);
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        if (entity instanceof RestorationMaxHealthAccessor accessor) {
            float health = entity.getHealth();
            float maxHealth = entity.getMaxHealth();
            if (health < accessor.bountifulfares$getMaxHealth() && health < maxHealth) {
                entity.heal(0.1f * (amplifier + 1));
            }
        }
        super.applyEffectTick(entity, amplifier);
        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }
}
