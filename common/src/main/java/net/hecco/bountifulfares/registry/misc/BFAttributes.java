package net.hecco.bountifulfares.registry.misc;

import net.hecco.bountifulfares.BountifulFares;
import net.hecco.bountifulfares.definition.entity.PercentageRangedAttribute;
import net.hecco.nexuslib.platform.NLServices;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.attributes.Attribute;

import java.util.function.Supplier;

public class BFAttributes {
    public static final Holder<Attribute> EXHAUSTION_NEGATION = registerAttributes("exhaustion_negation",
            () -> new PercentageRangedAttribute("attribute.bountifulfares.exhaustion_negation", 0, 0, 1, 100f)
                    .setSyncable(true));
    public static final Holder<Attribute> EATING_SPEED = registerAttributes("eating_speed",
            () -> new PercentageRangedAttribute("attribute.bountifulfares.eating_speed", 0, -1024, 1, 100f)
                    .setSyncable(true));

    private static Holder<Attribute> registerAttributes(String id, Supplier<Attribute> attribute) {
        return NLServices.REGISTRY.registerForHolder(BountifulFares.MOD_ID, id, BuiltInRegistries.ATTRIBUTE, attribute);
    }

    public static void registerAttributes() {
    }
}
