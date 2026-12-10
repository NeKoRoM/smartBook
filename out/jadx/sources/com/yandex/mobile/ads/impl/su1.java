package com.yandex.mobile.ads.impl;

import android.text.SpannableStringBuilder;

/* JADX INFO: loaded from: classes2.dex */
public final class su1 {
    /* JADX INFO: renamed from: a */
    public static void m140878a(SpannableStringBuilder spannableStringBuilder, Object obj, int i3, int i4) {
        for (Object obj2 : spannableStringBuilder.getSpans(i3, i4, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i3 && spannableStringBuilder.getSpanEnd(obj2) == i4 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i3, i4, 33);
    }
}
