package net.hecco.bountifulfares.mixin.misc;

import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.structure.structures.WoodlandMansionPieces;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WoodlandMansionPieces.FirstFloorRoomCollection.class)
public abstract class WoodlandMansionFirstFloorMixin {
    @Inject(method = "get2x2", at = @At("HEAD"), cancellable = true)
    public void bountifulfares$addGoldenTreeRoom(RandomSource random, CallbackInfoReturnable<String> cir) {
        if (random.nextFloat() < 0.3) {
            cir.setReturnValue("bountifulfares_golden_tree");
        }
    }

    @Inject(method = "get1x2Secret", at = @At("HEAD"), cancellable = true)
    public void bountifulfares$addSaplingNursery1x2S(RandomSource random, CallbackInfoReturnable<String> cir) {
        if (random.nextFloat() < 0.4) {
            cir.setReturnValue("bountifulfares_1x2_s1");
        }
    }

    @Inject(method = "get1x1", at = @At("HEAD"), cancellable = true)
    public void bountifulfares$addSaplingNursery1x1(RandomSource random, CallbackInfoReturnable<String> cir) {
        if (random.nextFloat() < 0.25) {
            String str = (random.nextFloat() < 0.5) ? "bountifulfares_1x1_a1" : "bountifulfares_1x1_a2";
            cir.setReturnValue(str);
        }
    }
}