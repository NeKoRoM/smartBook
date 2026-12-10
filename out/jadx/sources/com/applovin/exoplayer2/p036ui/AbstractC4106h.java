package com.applovin.exoplayer2.p036ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import com.applovin.exoplayer2.common.base.Predicate;
import com.applovin.impl.AbstractC4198b1;
import com.applovin.impl.C4124a5;
import com.applovin.impl.InterfaceC5348zb;

/* JADX INFO: renamed from: com.applovin.exoplayer2.ui.h */
/* JADX INFO: loaded from: classes8.dex */
abstract class AbstractC4106h {
    /* JADX INFO: renamed from: a */
    public static float m45699a(int i3, float f3, int i4, int i5) {
        float f4;
        if (f3 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i3 == 0) {
            f4 = i5;
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    return -3.4028235E38f;
                }
                return f3;
            }
            f4 = i4;
        }
        return f3 * f4;
    }

    /* JADX INFO: renamed from: a */
    private static void m45700a(Spannable spannable, Predicate predicate) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (predicate.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45701a(C4124a5.b bVar) {
        bVar.m45782b();
        if (bVar.m45793e() instanceof Spanned) {
            if (!(bVar.m45793e() instanceof Spannable)) {
                bVar.m45780a(SpannableString.valueOf(bVar.m45793e()));
            }
            m45700a((Spannable) AbstractC4198b1.m46363a(bVar.m45793e()), new Predicate() { // from class: com.applovin.exoplayer2.ui.r
                @Override // com.applovin.exoplayer2.common.base.Predicate
                public final boolean apply(Object obj) {
                    return AbstractC4106h.m45702a(obj);
                }
            });
        }
        m45703b(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m45702a(Object obj) {
        return !(obj instanceof InterfaceC5348zb);
    }

    /* JADX INFO: renamed from: b */
    public static void m45703b(C4124a5.b bVar) {
        bVar.m45784b(-3.4028235E38f, Integer.MIN_VALUE);
        if (bVar.m45793e() instanceof Spanned) {
            if (!(bVar.m45793e() instanceof Spannable)) {
                bVar.m45780a(SpannableString.valueOf(bVar.m45793e()));
            }
            m45700a((Spannable) AbstractC4198b1.m46363a(bVar.m45793e()), new Predicate() { // from class: com.applovin.exoplayer2.ui.s
                @Override // com.applovin.exoplayer2.common.base.Predicate
                public final boolean apply(Object obj) {
                    return AbstractC4106h.m45704b(obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m45704b(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }
}
