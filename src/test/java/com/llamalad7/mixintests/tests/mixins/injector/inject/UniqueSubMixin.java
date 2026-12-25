package com.llamalad7.mixintests.tests.mixins.injector.inject;

import com.llamalad7.mixintests.ap.annotations.MixinTest;
import com.llamalad7.mixintests.ap.annotations.TestOption;
import com.llamalad7.mixintests.harness.tests.TestBox;
import com.llamalad7.mixintests.tests.targets.inherit.ChildClassTarget;
import com.llamalad7.mixintests.tests.targets.inherit.ParentClassTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@MixinTest(box = ChildClassTarget.class, fabricMixin = TestOption.ON, testBytecode = true)
public class UniqueSubMixin {
    @Mixin(ParentClassTarget.class)
    static abstract class ParentMixin extends TestBox {
        @Inject(method = "doThing", at = @At("TAIL"))
        private void inject(Integer a, CallbackInfo ci) {
            doThing(a);
        }
        @Unique
        protected void doThing(Integer s) {
            print("Parent");
        }
    }

    @Mixin(ChildClassTarget.class)
    static abstract class ChildMixin extends ParentMixin {
        @Unique
        @Override
        protected void doThing(Integer s) {
            print("Child");
        }
    }
}
