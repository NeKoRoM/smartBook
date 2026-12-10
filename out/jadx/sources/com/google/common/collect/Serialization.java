package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class Serialization {

    static final class FieldSetter<T> {

        /* JADX INFO: renamed from: a */
        private final Field f87234a;

        private FieldSetter(Field field) {
            this.f87234a = field;
            field.setAccessible(true);
        }
    }

    /* JADX INFO: renamed from: a */
    static FieldSetter m80982a(Class cls, String str) {
        try {
            return new FieldSetter(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e3) {
            throw new AssertionError(e3);
        }
    }
}
