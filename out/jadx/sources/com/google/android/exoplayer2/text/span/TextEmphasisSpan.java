package com.google.android.exoplayer2.text.span;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class TextEmphasisSpan implements LanguageFeatureSpan {

    /* JADX INFO: renamed from: a */
    public int f79021a;

    /* JADX INFO: renamed from: b */
    public int f79022b;

    /* JADX INFO: renamed from: c */
    public final int f79023c;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MarkFill {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MarkShape {
    }

    public TextEmphasisSpan(int i3, int i4, int i5) {
        this.f79021a = i3;
        this.f79022b = i4;
        this.f79023c = i5;
    }
}
