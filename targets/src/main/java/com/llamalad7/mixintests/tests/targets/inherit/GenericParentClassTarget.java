package com.llamalad7.mixintests.tests.targets.inherit;

import com.llamalad7.mixintests.harness.tests.TestBox;

public class GenericParentClassTarget<S> extends TestBox {
    @Override
    protected void box() {
        S a = null;
        doThing(a);
    }

    private void doThing(S a) {

    }
}
