package org.tlhstudio.fdcompatibilityfix.mixins;

import org.spongepowered.asm.mixin.Implements;
import org.spongepowered.asm.mixin.Interface;
import org.spongepowered.asm.mixin.Mixin;
import org.tlhstudio.fdcompatibilityfix.api.OldModTags;
import vectorwing.farmersdelight.common.tag.ModTags;

@Implements(
        @Interface(
                iface = OldModTags.class,
                prefix = "oldModTags$"
        )
)
@Mixin(ModTags.class)
public class FDModTagMixin {
}
