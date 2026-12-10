package com.fasterxml.jackson.annotation;

/* JADX INFO: loaded from: classes.dex */
public enum OptBoolean {
    TRUE,
    FALSE,
    DEFAULT;

    /* JADX INFO: renamed from: b */
    public static boolean m61839b(Boolean bool, Boolean bool2) {
        if (bool == null) {
            return bool2 == null;
        }
        return bool.equals(bool2);
    }

    /* JADX INFO: renamed from: a */
    public Boolean m61840a() {
        if (this == DEFAULT) {
            return null;
        }
        return this == TRUE ? Boolean.TRUE : Boolean.FALSE;
    }
}
