package io.github.chilioill.efgrfix.mixin;

import com.mega.revelationfix.client.compat.epicfight.ApocalyptiumArmorTransformer;
import com.mega.revelationfix.client.model.armor.ApocalyptiumArmorModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yesman.epicfight.api.client.model.SkinnedMesh;
import yesman.epicfight.client.renderer.patched.layer.WearableItemLayer;

/**
 * Epic Fight 20.15 rebakes armor itself and no longer asks registered transformers,
 * so hand Apocalyptium armor to RevelationFix's own converter.
 */
@Pseudo
@Mixin(targets = "yesman.epicfight.client.renderer.patched.layer.WearableItemLayer", remap = false)
public abstract class ApocalyptiumMeshMixin {
    @Inject(method = "getArmorModel", at = @At("HEAD"), cancellable = true, require = 0)
    private void efgrfix$apocalyptiumMesh(HumanoidArmorLayer<?, ?, ?> layer, HumanoidModel<?> defaultModel, Model armorModel,
            LivingEntity entity, ArmorItem item, ItemStack stack, EquipmentSlot slot,
            CallbackInfoReturnable<SkinnedMesh> cir) {
        if (!(armorModel instanceof ApocalyptiumArmorModel model)) {
            return;
        }
        // Kept in Epic Fight's cache: the cape looks it up there, and a resource reload frees it.
        SkinnedMesh mesh = WearableItemLayer.getCachedModel(item, slot);
        if (mesh == null) {
            mesh = new ApocalyptiumArmorTransformer().transformArmorModel(model);
            ResourceLocation id = ForgeRegistries.ITEMS.getKey(item);
            if (mesh == null || id == null) {
                return;
            }
            mesh.initialize();
            WearableItemLayer.putModel(id, slot, 0, mesh);
        }
        cir.setReturnValue(mesh);
    }
}
