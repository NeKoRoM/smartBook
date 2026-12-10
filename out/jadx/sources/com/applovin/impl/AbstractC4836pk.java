package com.applovin.impl;

import android.text.Spannable;

/* JADX INFO: renamed from: com.applovin.impl.pk */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC4836pk {
    /* JADX INFO: renamed from: a */
    public static void m50699a(Spannable spannable, Object obj, int i3, int i4, int i5) {
        for (Object obj2 : spannable.getSpans(i3, i4, obj.getClass())) {
            if (spannable.getSpanStart(obj2) == i3 && spannable.getSpanEnd(obj2) == i4 && spannable.getSpanFlags(obj2) == i5) {
                spannable.removeSpan(obj2);
            }
        }
        spannable.setSpan(obj, i3, i4, i5);
    }
}
