package net.terrafirmainfinity.core.mixin.gtceu;

import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gregtechceu.gtceu.api.item.tool.ToolDefinitionBuilder;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(GTToolType.class)
public class GTToolTypeMixin {

    /**
     * Increase Scythe attackDamage to better match TFC Scythes
     */
    @Redirect(method = "lambda$static$7",
              at = @At(value = "INVOKE",
                       target = "Lcom/gregtechceu/gtceu/api/item/tool/ToolDefinitionBuilder;attackDamage(F)Lcom/gregtechceu/gtceu/api/item/tool/ToolDefinitionBuilder;"),
              remap = false)
    private static ToolDefinitionBuilder tfinfinity$clinit$scythe(ToolDefinitionBuilder instance, float attackDamage) {
        return instance.attackDamage(1.5F);
    }

    /**
     * Increase Hard Hammer attackDamage to better match TFC Hammers
     */
    @Redirect(method = "lambda$static$9",
              at = @At(value = "INVOKE",
                       target = "Lcom/gregtechceu/gtceu/api/item/tool/ToolDefinitionBuilder;attackDamage(F)Lcom/gregtechceu/gtceu/api/item/tool/ToolDefinitionBuilder;"),
              remap = false)
    private static ToolDefinitionBuilder tfinfinity$clinit$hardHammer(ToolDefinitionBuilder instance, float attackDamage) {
        return instance.attackDamage(2.5F);
    }

    /**
     * Reduce Knife attackSpeed to match TFC Knives
     */
    @Redirect(method = "lambda$static$17",
              at = @At(value = "INVOKE",
                       target = "Lcom/gregtechceu/gtceu/api/item/tool/ToolDefinitionBuilder;attackSpeed(F)Lcom/gregtechceu/gtceu/api/item/tool/ToolDefinitionBuilder;"),
              remap = false)
    private static ToolDefinitionBuilder tfinfinity$clinit$knife(ToolDefinitionBuilder instance, float attackSpeed) {
        return instance.attackSpeed(-2.0F);
    }

    /**
     * Reduce Butchery Knife attackSpeed to keep them slower than knives, but faster than swords
     */
    @Redirect(method = "lambda$static$18",
              at = @At(value = "INVOKE",
                       target = "Lcom/gregtechceu/gtceu/api/item/tool/ToolDefinitionBuilder;attackSpeed(F)Lcom/gregtechceu/gtceu/api/item/tool/ToolDefinitionBuilder;"),
              remap = false)
    private static ToolDefinitionBuilder tfinfinity$clinit$butcheryKnife(ToolDefinitionBuilder instance, float attackSpeed) {
        return instance.attackSpeed(-2.2F);
    }
}
