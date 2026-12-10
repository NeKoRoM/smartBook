package com.google.android.exoplayer2.p198ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.span.LanguageFeatureSpan;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Predicate;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
final class SubtitleViewUtils {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m73178c(Object obj) {
        return !(obj instanceof LanguageFeatureSpan);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m73179d(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }

    /* JADX INFO: renamed from: e */
    public static void m73180e(Cue.Builder builder) {
        builder.m72210b();
        if (builder.m72213e() instanceof Spanned) {
            if (!(builder.m72213e() instanceof Spannable)) {
                builder.m72223o(SpannableString.valueOf(builder.m72213e()));
            }
            m73182g((Spannable) Assertions.m73586e(builder.m72213e()), new Predicate() { // from class: com.google.android.exoplayer2.ui.i
                @Override // com.google.common.base.Predicate
                public final boolean apply(Object obj) {
                    return SubtitleViewUtils.m73178c(obj);
                }
            });
        }
        m73181f(builder);
    }

    /* JADX INFO: renamed from: f */
    public static void m73181f(Cue.Builder builder) {
        builder.m72225q(-3.4028235E38f, Integer.MIN_VALUE);
        if (builder.m72213e() instanceof Spanned) {
            if (!(builder.m72213e() instanceof Spannable)) {
                builder.m72223o(SpannableString.valueOf(builder.m72213e()));
            }
            m73182g((Spannable) Assertions.m73586e(builder.m72213e()), new Predicate() { // from class: com.google.android.exoplayer2.ui.j
                @Override // com.google.common.base.Predicate
                public final boolean apply(Object obj) {
                    return SubtitleViewUtils.m73179d(obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m73182g(Spannable spannable, Predicate predicate) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (predicate.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static float m73183h(int i3, float f3, int i4, int i5) {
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
}
