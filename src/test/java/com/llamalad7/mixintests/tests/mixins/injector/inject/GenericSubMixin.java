package com.llamalad7.mixintests.tests.mixins.injector.inject;

import com.llamalad7.mixintests.ap.annotations.MixinTest;
import com.llamalad7.mixintests.ap.annotations.TestOption;
import com.llamalad7.mixintests.harness.tests.TestBox;
import com.llamalad7.mixintests.tests.targets.inherit.GenericChildClassTarget;
import com.llamalad7.mixintests.tests.targets.inherit.GenericParentClassTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@MixinTest(box = GenericChildClassTarget.class, fabricMixin = TestOption.ON, testBytecode = true)
public class GenericSubMixin {
    @Mixin(GenericParentClassTarget.class)
    static abstract class ParentMixin<S> extends TestBox {
        @Inject(method = "doThing", at = @At("TAIL"))
        protected void inject(S s, CallbackInfo info) {

        }
    }

    @Mixin(GenericChildClassTarget.class)
    static abstract class ChildMixin<S extends String> extends ParentMixin<S> {
        @Override
        protected void inject(S s, CallbackInfo info) {
            print("adasd");
        }
    }
}
