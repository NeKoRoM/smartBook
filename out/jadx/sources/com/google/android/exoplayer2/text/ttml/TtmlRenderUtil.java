package com.google.android.exoplayer2.text.ttml;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.span.HorizontalTextInVerticalContextSpan;
import com.google.android.exoplayer2.text.span.RubySpan;
import com.google.android.exoplayer2.text.span.SpanUtil;
import com.google.android.exoplayer2.text.span.TextEmphasisSpan;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
final class TtmlRenderUtil {
    /* JADX INFO: renamed from: a */
    public static void m72454a(Spannable spannable, int i3, int i4, TtmlStyle ttmlStyle, TtmlNode ttmlNode, Map map, int i5) {
        TtmlNode ttmlNodeM72458e;
        TtmlStyle ttmlStyleM72459f;
        int i6;
        if (ttmlStyle.m72483l() != -1) {
            spannable.setSpan(new StyleSpan(ttmlStyle.m72483l()), i3, i4, 33);
        }
        if (ttmlStyle.m72489s()) {
            spannable.setSpan(new StrikethroughSpan(), i3, i4, 33);
        }
        if (ttmlStyle.m72490t()) {
            spannable.setSpan(new UnderlineSpan(), i3, i4, 33);
        }
        if (ttmlStyle.m72488q()) {
            SpanUtil.m72387a(spannable, new ForegroundColorSpan(ttmlStyle.m72474c()), i3, i4, 33);
        }
        if (ttmlStyle.m72487p()) {
            SpanUtil.m72387a(spannable, new BackgroundColorSpan(ttmlStyle.m72473b()), i3, i4, 33);
        }
        if (ttmlStyle.m72475d() != null) {
            SpanUtil.m72387a(spannable, new TypefaceSpan(ttmlStyle.m72475d()), i3, i4, 33);
        }
        if (ttmlStyle.m72486o() != null) {
            TextEmphasis textEmphasis = (TextEmphasis) Assertions.m73586e(ttmlStyle.m72486o());
            int i7 = textEmphasis.f79075a;
            if (i7 == -1) {
                i7 = (i5 == 2 || i5 == 1) ? 3 : 1;
                i6 = 1;
            } else {
                i6 = textEmphasis.f79076b;
            }
            int i8 = textEmphasis.f79077c;
            if (i8 == -2) {
                i8 = 1;
            }
            SpanUtil.m72387a(spannable, new TextEmphasisSpan(i7, i6, i8), i3, i4, 33);
        }
        int iM72481j = ttmlStyle.m72481j();
        if (iM72481j == 2) {
            TtmlNode ttmlNodeM72457d = m72457d(ttmlNode, map);
            if (ttmlNodeM72457d != null && (ttmlNodeM72458e = m72458e(ttmlNodeM72457d, map)) != null) {
                if (ttmlNodeM72458e.m72449g() != 1 || ttmlNodeM72458e.m72448f(0).f79096b == null) {
                    Log.m73739f("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) Util.m74036j(ttmlNodeM72458e.m72448f(0).f79096b);
                    TtmlStyle ttmlStyleM72459f2 = m72459f(ttmlNodeM72458e.f79100f, ttmlNodeM72458e.m72452l(), map);
                    int iM72480i = ttmlStyleM72459f2 != null ? ttmlStyleM72459f2.m72480i() : -1;
                    if (iM72480i == -1 && (ttmlStyleM72459f = m72459f(ttmlNodeM72457d.f79100f, ttmlNodeM72457d.m72452l(), map)) != null) {
                        iM72480i = ttmlStyleM72459f.m72480i();
                    }
                    spannable.setSpan(new RubySpan(str, iM72480i), i3, i4, 33);
                }
            }
        } else if (iM72481j == 3 || iM72481j == 4) {
            spannable.setSpan(new DeleteTextSpan(), i3, i4, 33);
        }
        if (ttmlStyle.m72485n()) {
            SpanUtil.m72387a(spannable, new HorizontalTextInVerticalContextSpan(), i3, i4, 33);
        }
        int iM72477f = ttmlStyle.m72477f();
        if (iM72477f == 1) {
            SpanUtil.m72387a(spannable, new AbsoluteSizeSpan((int) ttmlStyle.m72476e(), true), i3, i4, 33);
        } else if (iM72477f == 2) {
            SpanUtil.m72387a(spannable, new RelativeSizeSpan(ttmlStyle.m72476e()), i3, i4, 33);
        } else {
            if (iM72477f != 3) {
                return;
            }
            SpanUtil.m72387a(spannable, new RelativeSizeSpan(ttmlStyle.m72476e() / 100.0f), i3, i4, 33);
        }
    }

    /* JADX INFO: renamed from: b */
    static String m72455b(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    /* JADX INFO: renamed from: c */
    static void m72456c(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || spannableStringBuilder.charAt(length) == '\n') {
            return;
        }
        spannableStringBuilder.append('\n');
    }

    /* JADX INFO: renamed from: d */
    private static TtmlNode m72457d(TtmlNode ttmlNode, Map map) {
        while (ttmlNode != null) {
            TtmlStyle ttmlStyleM72459f = m72459f(ttmlNode.f79100f, ttmlNode.m72452l(), map);
            if (ttmlStyleM72459f != null && ttmlStyleM72459f.m72481j() == 1) {
                return ttmlNode;
            }
            ttmlNode = ttmlNode.f79104j;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static TtmlNode m72458e(TtmlNode ttmlNode, Map map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(ttmlNode);
        while (!arrayDeque.isEmpty()) {
            TtmlNode ttmlNode2 = (TtmlNode) arrayDeque.pop();
            TtmlStyle ttmlStyleM72459f = m72459f(ttmlNode2.f79100f, ttmlNode2.m72452l(), map);
            if (ttmlStyleM72459f != null && ttmlStyleM72459f.m72481j() == 3) {
                return ttmlNode2;
            }
            for (int iM72449g = ttmlNode2.m72449g() - 1; iM72449g >= 0; iM72449g--) {
                arrayDeque.push(ttmlNode2.m72448f(iM72449g));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static TtmlStyle m72459f(TtmlStyle ttmlStyle, String[] strArr, Map map) {
        int i3 = 0;
        if (ttmlStyle == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (TtmlStyle) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                TtmlStyle ttmlStyle2 = new TtmlStyle();
                int length = strArr.length;
                while (i3 < length) {
                    ttmlStyle2.m72472a((TtmlStyle) map.get(strArr[i3]));
                    i3++;
                }
                return ttmlStyle2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return ttmlStyle.m72472a((TtmlStyle) map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i3 < length2) {
                    ttmlStyle.m72472a((TtmlStyle) map.get(strArr[i3]));
                    i3++;
                }
            }
        }
        return ttmlStyle;
    }
}
