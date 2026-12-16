package com.azathorpe.cpr.utils;

import com.intellij.DynamicBundle;
import org.jetbrains.annotations.Nls;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.PropertyKey;

public final class Bundle {
    @NonNls
    private static final String BUNDLE = "messages.MyBundle";
    private static final DynamicBundle INSTANCE =
            new DynamicBundle(Bundle.class, BUNDLE);

    private Bundle() {
    }

    public static @Nls String message(
            @PropertyKey(resourceBundle = BUNDLE) String key,
            Object... params
    ) {
        return INSTANCE.getMessage(key, params);
    }
}
