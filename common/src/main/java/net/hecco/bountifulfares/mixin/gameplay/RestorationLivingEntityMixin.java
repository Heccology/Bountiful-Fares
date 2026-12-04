package net.hecco.bountifulfares.mixin.gameplay;

import net.hecco.bountifulfares.definition.effect.RestorationMaxHealthAccessor;
import net.hecco.bountifulfares.registry.content.BFEffects;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;

@Mixin(LivingEntity.class)
public abstract class RestorationLivingEntityMixin extends Entity implements RestorationMaxHealthAccessor {
    @Shadow @Final private Map<Holder<MobEffect>, MobEffectInstance> activeEffects;
    @Unique
    private static final EntityDataAccessor<Float> bountifulfares$DATA_RESTORATION_MAX_HEALTH = SynchedEntityData.defineId(LivingEntity.class, EntityDataSerializers.FLOAT);

    public RestorationLivingEntityMixin(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void subterrous$defineSyncedData(SynchedEntityData.Builder builder, CallbackInfo ci) {
        builder.define(bountifulfares$DATA_RESTORATION_MAX_HEALTH, 0f);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void subterrous$addAdditionalSaveData(CompoundTag compound, CallbackInfo ci) {
        LivingEntity entity = ((LivingEntity) (Object) this);
        if (entity.getEntityData().get(bountifulfares$DATA_RESTORATION_MAX_HEALTH) != 0f) {
            compound.putFloat("bfRestorationMaxHealth", entity.getEntityData().get(bountifulfares$DATA_RESTORATION_MAX_HEALTH));
        }
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void subterrous$readAdditionalSaveData(CompoundTag compound, CallbackInfo ci) {
        LivingEntity entity = ((LivingEntity) (Object) this);
        if (compound.contains("bfRestorationMaxHealth")) {
            entity.getEntityData().set(bountifulfares$DATA_RESTORATION_MAX_HEALTH, compound.getFloat("bfRestorationMaxHealth"));
        }
    }

    @Override
    public float bountifulfares$getMaxHealth() {
        return ((LivingEntity) (Object) this).getEntityData().get(bountifulfares$DATA_RESTORATION_MAX_HEALTH);
    }

    @Override
    public void bountifulfares$setMaxHealth(float health) {
        ((LivingEntity) (Object) this).getEntityData().set(bountifulfares$DATA_RESTORATION_MAX_HEALTH, health);
    }

    @Inject(method = "tickEffects", at = @At("TAIL"))
    private void bountifulfares$restorationRemove(CallbackInfo ci) {
        if (bountifulfares$getMaxHealth() != 0f && !this.activeEffects.containsKey(BFEffects.RESTORATION)) {
            bountifulfares$setMaxHealth(0f);
        }
    }
}
