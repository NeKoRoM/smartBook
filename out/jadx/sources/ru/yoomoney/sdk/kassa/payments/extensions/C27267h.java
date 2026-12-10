package ru.yoomoney.sdk.kassa.payments.extensions;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.extensions.h */
/* JADX INFO: loaded from: classes14.dex */
public final class C27267h extends MetricAffectingSpan {

    /* JADX INFO: renamed from: b */
    public final Typeface f192605b;

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint tp) {
        Intrinsics.m151744j(tp, "tp");
        Typeface typeface = tp.getTypeface();
        int style = typeface != null ? typeface.getStyle() : 0;
        if ((style & 1) != 0) {
            tp.setFakeBoldText(true);
        }
        if ((style & 2) != 0) {
            tp.setTextSkewX(-0.25f);
        }
        tp.setTypeface(this.f192605b);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint p2) {
        Intrinsics.m151744j(p2, "p");
        Typeface typeface = p2.getTypeface();
        int style = typeface != null ? typeface.getStyle() : 0;
        if ((style & 1) != 0) {
            p2.setFakeBoldText(true);
        }
        if ((style & 2) != 0) {
            p2.setTextSkewX(-0.25f);
        }
        p2.setTypeface(this.f192605b);
    }
}
