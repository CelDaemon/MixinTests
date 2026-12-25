package com.llamalad7.mixintests.tests.targets.inherit;

import com.llamalad7.mixintests.harness.tests.TestBox;

public class ParentClassTarget extends TestBox {
    @Override
    protected void box() {
        Integer a = null;
        doThing(a);
    }

    private void doThing(Integer a) {
        print("Number: " + a);
    }
}