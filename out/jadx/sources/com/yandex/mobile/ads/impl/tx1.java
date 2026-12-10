package com.yandex.mobile.ads.impl;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class tx1 extends Spannable.Factory {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final Drawable f159020a;

    /* JADX INFO: renamed from: b */
    private final int f159021b;

    /* JADX INFO: renamed from: c */
    private final int f159022c;

    public tx1(@Nullable Drawable drawable, int i3, int i4) {
        this.f159020a = drawable;
        this.f159021b = i3;
        this.f159022c = i4;
    }

    @Override // android.text.Spannable.Factory
    @NotNull
    public final Spannable newSpannable(@NotNull CharSequence source) {
        Intrinsics.m151744j(source, "source");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.f159020a != null && this.f159021b > 0) {
            spannableStringBuilder.append((CharSequence) "  ");
            Drawable drawable = this.f159020a;
            int i3 = this.f159021b;
            drawable.setBounds(0, 0, i3, i3);
            C22173ob c22173ob = new C22173ob(drawable);
            ColorDrawable colorDrawable = new ColorDrawable(0);
            int i4 = this.f159022c;
            colorDrawable.setBounds(0, 0, i4, i4);
            C22173ob c22173ob2 = new C22173ob(colorDrawable);
            spannableStringBuilder.setSpan(c22173ob, 0, 1, 33);
            spannableStringBuilder.setSpan(c22173ob2, 1, 2, 33);
        }
        spannableStringBuilder.append(source);
        return spannableStringBuilder;
    }
}
