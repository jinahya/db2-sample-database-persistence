package com.github.jinahya.db2.sample.database.persistence;

/*-
 * #%L
 * db2-sample-database-persistence
 * %%
 * Copyright (C) 2026 Jinahya, Inc.
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */

import com.github.jinahya.object.randomizer.PodamObjectRandomizer;

import java.util.List;

/**
 * Randomizes a new {@link Empprojact}, whose identifier it sets itself, within the lengths of its
 * columns, since Podam does not reach its setters, which are not public. It leaves out the
 * associations, which its persister sets.
 */
@SuppressWarnings({
        "java:S101" // Class names should comply with a naming convention
})
class Empprojact_Randomizer
        extends PodamObjectRandomizer<Empprojact> {

    Empprojact_Randomizer() {
        super(Empprojact.class, List.of(
                "projAct",
                "employee",
                "project",
                "act",
                Empprojact.ATTRIBUTE_NAME_EMPNO,
                Empprojact.ATTRIBUTE_NAME_PROJNO,
                Empprojact.ATTRIBUTE_NAME_ACTNO,
                Empprojact.ATTRIBUTE_NAME_EMSTDATE
        ));
    }

    // ---------------------------------------------------------------------------------------------
    @Override
    public Empprojact get() {
        final var instance = super.get();
        instance.setEmpno(__Randomizer_Utils.string(6));
        instance.setProjno(__Randomizer_Utils.string(6));
        instance.setActno(__Randomizer_Utils.positiveSmallint());
        instance.setEmstdate(__Randomizer_Utils.localDate());
        return instance;
    }
}

