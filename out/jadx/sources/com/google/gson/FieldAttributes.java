package com.google.gson;

import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class FieldAttributes {

    /* JADX INFO: renamed from: a */
    private final Field f92594a;

    public FieldAttributes(Field field) {
        Objects.requireNonNull(field);
        this.f92594a = field;
    }

    public String toString() {
        return this.f92594a.toString();
    }
}
