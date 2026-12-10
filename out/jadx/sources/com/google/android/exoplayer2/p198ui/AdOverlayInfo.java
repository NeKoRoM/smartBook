package com.google.android.exoplayer2.p198ui;

import android.view.View;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class AdOverlayInfo {

    /* JADX INFO: renamed from: a */
    public final View f79488a;

    /* JADX INFO: renamed from: b */
    public final int f79489b;

    /* JADX INFO: renamed from: c */
    public final String f79490c;

    public static final class Builder {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Purpose {
    }

    public AdOverlayInfo(View view, int i3) {
        this(view, i3, null);
    }

    public AdOverlayInfo(View view, int i3, String str) {
        this.f79488a = view;
        this.f79489b = i3;
        this.f79490c = str;
    }
}
