/*
 * This file is part of SpongeAPI, licensed under the MIT License (MIT).
 *
 * Copyright (c) SpongePowered <https://www.spongepowered.org>
 * Copyright (c) contributors
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */
package org.spongepowered.api.util.weighted;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class TestWeightedTable {

    @Test
    public void testContainsAllObjects() {
        final WeightedTable<String> table = new WeightedTable<>();
        final WeightedObject<String> apple = new WeightedObject<>("apple", 2);
        table.add(apple);
        table.add("bread", 1);

        Assertions.assertTrue(table.containsAllObjects(List.of(apple, "bread")));
        Assertions.assertFalse(table.containsAllObjects(List.of("bread", "carrot")));
        Assertions.assertFalse(table.containsAll(List.of(apple, "bread")));
    }

    @Test
    public void test() {
        final RiggedRandom rand = new RiggedRandom();
        final WeightedTable<Object> table = new WeightedTable<>();
        table.add(new WeightedObject<>(this, 4));
        rand.enqueue(0);
        final List<Object> results = table.get(rand);
        Assertions.assertEquals(this, results.get(0));
    }

}
