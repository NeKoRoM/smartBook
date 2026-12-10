package com.google.android.gms.internal.ads;

import android.text.Spannable;
import android.text.style.RelativeSizeSpan;

/* JADX INFO: loaded from: classes5.dex */
public final class zzcy {
    public static void zza(Spannable spannable, float f3, int i3, int i4, int i5) {
        for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) spannable.getSpans(i3, i4, RelativeSizeSpan.class)) {
            if (spannable.getSpanStart(relativeSizeSpan) <= i3 && spannable.getSpanEnd(relativeSizeSpan) >= i4) {
                f3 *= relativeSizeSpan.getSizeChange();
            }
            zzc(spannable, relativeSizeSpan, i3, i4, 33);
        }
        spannable.setSpan(new RelativeSizeSpan(f3), i3, i4, 33);
    }

    public static void zzb(Spannable spannable, Object obj, int i3, int i4, int i5) {
        for (Object obj2 : spannable.getSpans(i3, i4, obj.getClass())) {
            zzc(spannable, obj2, i3, i4, 33);
        }
        spannable.setSpan(obj, i3, i4, 33);
    }

    private static void zzc(Spannable spannable, Object obj, int i3, int i4, int i5) {
        if (spannable.getSpanStart(obj) == i3 && spannable.getSpanEnd(obj) == i4 && spannable.getSpanFlags(obj) == 33) {
            spannable.removeSpan(obj);
        }
    }
}
