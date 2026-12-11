package io.github.chilioill.efgrfix.mixin;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import yesman.epicfight.api.client.model.SkinnedMesh;
import yesman.epicfight.client.renderer.patched.layer.WearableItemLayer;

/** getCachedModel(Item) no longer exists in Epic Fight 20.15; look up the chest model instead. */
@Pseudo
@Mixin(targets = "com.mega.revelationfix.client.compat.epicfight.EpicFightArmorCompat", remap = false)
public abstract class CapeModelLookupMixin {
    @Redirect(method = "renderCape", require = 0,
            at = @At(value = "INVOKE", target = "Lyesman/epicfight/client/renderer/patched/layer/WearableItemLayer;getCachedModel(Lnet/minecraft/world/item/Item;)Lyesman/epicfight/api/client/model/SkinnedMesh;"))
    private static SkinnedMesh efgrfix$chestModel(Item item) {
        return WearableItemLayer.getCachedModel(item, EquipmentSlot.CHEST);
    }
}
