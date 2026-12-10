package com.google.android.exoplayer2.drm;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class UnsupportedDrmException extends Exception {

    /* JADX INFO: renamed from: b */
    public final int f75195b;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Reason {
    }

    public UnsupportedDrmException(int i3) {
        this.f75195b = i3;
    }

    public UnsupportedDrmException(int i3, Exception exc) {
        super(exc);
        this.f75195b = i3;
    }
}
