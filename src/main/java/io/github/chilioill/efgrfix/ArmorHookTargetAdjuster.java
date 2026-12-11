package io.github.chilioill.efgrfix;

import com.bawnorton.mixinsquared.adjuster.tools.AdjustableAnnotationNode;
import com.bawnorton.mixinsquared.adjuster.tools.AdjustableWrapOperationNode;
import com.bawnorton.mixinsquared.api.MixinAnnotationAdjuster;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import org.objectweb.asm.tree.MethodNode;

import java.util.List;

/**
 * RevelationFix wraps a draw call inside WearableItemLayer.renderLayer, but Epic Fight 20.15
 * makes that call from renderPiece and drawUnrecorded. Only the injector's target method list
 * is changed here; the code that runs is still RevelationFix's own, from its own jar.
 */
public class ArmorHookTargetAdjuster implements MixinAnnotationAdjuster {
    private static final String MIXIN = "com.mega.revelationfix.mixin.epicfight.WearableItemLayerMixin";

    @Override
    public AdjustableAnnotationNode adjust(List<String> targetClassNames, String mixinClassName,
            MethodNode handlerNode, AdjustableAnnotationNode annotation) {
        if (!MIXIN.equals(mixinClassName) || !annotation.is(WrapOperation.class)) {
            return annotation;
        }
        return annotation.as(AdjustableWrapOperationNode.class).withMethod(methods ->
                methods.size() == 1 && methods.get(0).startsWith("renderLayer(")
                        ? List.of("renderPiece", "drawUnrecorded")
                        : methods);
    }
}
