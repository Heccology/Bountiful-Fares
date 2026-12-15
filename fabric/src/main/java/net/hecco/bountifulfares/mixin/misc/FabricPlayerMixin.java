package net.hecco.bountifulfares.mixin.misc;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.hecco.bountifulfares.registry.misc.BFAttributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Player.class)
public class FabricPlayerMixin {

	@ModifyReturnValue(at = @At("RETURN"), method = "createAttributes")
	private static AttributeSupplier.Builder bountifulfares$createPlayerAttributes(AttributeSupplier.Builder original) {
		return original
				.add(BFAttributes.EXHAUSTION_NEGATION)
				.add(BFAttributes.EATING_SPEED)
				;
	}
}
