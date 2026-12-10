package androidx.media3.extractor.text.ttml;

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
import androidx.media3.common.text.HorizontalTextInVerticalContextSpan;
import androidx.media3.common.text.RubySpan;
import androidx.media3.common.text.SpanUtil;
import androidx.media3.common.text.TextEmphasisSpan;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import java.util.ArrayDeque;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
final class TtmlRenderUtil {
    /* JADX INFO: renamed from: a */
    public static void m38120a(Spannable spannable, int i3, int i4, TtmlStyle ttmlStyle, TtmlNode ttmlNode, Map map, int i5) {
        TtmlNode ttmlNodeM38124e;
        TtmlStyle ttmlStyleM38125f;
        int i6;
        if (ttmlStyle.m38149l() != -1) {
            spannable.setSpan(new StyleSpan(ttmlStyle.m38149l()), i3, i4, 33);
        }
        if (ttmlStyle.m38155s()) {
            spannable.setSpan(new StrikethroughSpan(), i3, i4, 33);
        }
        if (ttmlStyle.m38156t()) {
            spannable.setSpan(new UnderlineSpan(), i3, i4, 33);
        }
        if (ttmlStyle.m38154q()) {
            SpanUtil.m32639a(spannable, new ForegroundColorSpan(ttmlStyle.m38140c()), i3, i4, 33);
        }
        if (ttmlStyle.m38153p()) {
            SpanUtil.m32639a(spannable, new BackgroundColorSpan(ttmlStyle.m38139b()), i3, i4, 33);
        }
        if (ttmlStyle.m38141d() != null) {
            SpanUtil.m32639a(spannable, new TypefaceSpan(ttmlStyle.m38141d()), i3, i4, 33);
        }
        if (ttmlStyle.m38152o() != null) {
            TextEmphasis textEmphasis = (TextEmphasis) Assertions.m32644e(ttmlStyle.m38152o());
            int i7 = textEmphasis.f45089a;
            if (i7 == -1) {
                i7 = (i5 == 2 || i5 == 1) ? 3 : 1;
                i6 = 1;
            } else {
                i6 = textEmphasis.f45090b;
            }
            int i8 = textEmphasis.f45091c;
            if (i8 == -2) {
                i8 = 1;
            }
            SpanUtil.m32639a(spannable, new TextEmphasisSpan(i7, i6, i8), i3, i4, 33);
        }
        int iM38147j = ttmlStyle.m38147j();
        if (iM38147j == 2) {
            TtmlNode ttmlNodeM38123d = m38123d(ttmlNode, map);
            if (ttmlNodeM38123d != null && (ttmlNodeM38124e = m38124e(ttmlNodeM38123d, map)) != null) {
                if (ttmlNodeM38124e.m38100g() != 1 || ttmlNodeM38124e.m38099f(0).f45093b == null) {
                    Log.m32764f("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) Util.m32999i(ttmlNodeM38124e.m38099f(0).f45093b);
                    TtmlStyle ttmlStyleM38125f2 = m38125f(ttmlNodeM38124e.f45097f, ttmlNodeM38124e.m38103l(), map);
                    int iM38146i = ttmlStyleM38125f2 != null ? ttmlStyleM38125f2.m38146i() : -1;
                    if (iM38146i == -1 && (ttmlStyleM38125f = m38125f(ttmlNodeM38123d.f45097f, ttmlNodeM38123d.m38103l(), map)) != null) {
                        iM38146i = ttmlStyleM38125f.m38146i();
                    }
                    spannable.setSpan(new RubySpan(str, iM38146i), i3, i4, 33);
                }
            }
        } else if (iM38147j == 3 || iM38147j == 4) {
            spannable.setSpan(new DeleteTextSpan(), i3, i4, 33);
        }
        if (ttmlStyle.m38151n()) {
            SpanUtil.m32639a(spannable, new HorizontalTextInVerticalContextSpan(), i3, i4, 33);
        }
        int iM38143f = ttmlStyle.m38143f();
        if (iM38143f == 1) {
            SpanUtil.m32639a(spannable, new AbsoluteSizeSpan((int) ttmlStyle.m38142e(), true), i3, i4, 33);
        } else if (iM38143f == 2) {
            SpanUtil.m32639a(spannable, new RelativeSizeSpan(ttmlStyle.m38142e()), i3, i4, 33);
        } else {
            if (iM38143f != 3) {
                return;
            }
            SpanUtil.m32639a(spannable, new RelativeSizeSpan(ttmlStyle.m38142e() / 100.0f), i3, i4, 33);
        }
    }

    /* JADX INFO: renamed from: b */
    static String m38121b(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    /* JADX INFO: renamed from: c */
    static void m38122c(SpannableStringBuilder spannableStringBuilder) {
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
    private static TtmlNode m38123d(TtmlNode ttmlNode, Map map) {
        while (ttmlNode != null) {
            TtmlStyle ttmlStyleM38125f = m38125f(ttmlNode.f45097f, ttmlNode.m38103l(), map);
            if (ttmlStyleM38125f != null && ttmlStyleM38125f.m38147j() == 1) {
                return ttmlNode;
            }
            ttmlNode = ttmlNode.f45101j;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static TtmlNode m38124e(TtmlNode ttmlNode, Map map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(ttmlNode);
        while (!arrayDeque.isEmpty()) {
            TtmlNode ttmlNode2 = (TtmlNode) arrayDeque.pop();
            TtmlStyle ttmlStyleM38125f = m38125f(ttmlNode2.f45097f, ttmlNode2.m38103l(), map);
            if (ttmlStyleM38125f != null && ttmlStyleM38125f.m38147j() == 3) {
                return ttmlNode2;
            }
            for (int iM38100g = ttmlNode2.m38100g() - 1; iM38100g >= 0; iM38100g--) {
                arrayDeque.push(ttmlNode2.m38099f(iM38100g));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static TtmlStyle m38125f(TtmlStyle ttmlStyle, String[] strArr, Map map) {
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
                    ttmlStyle2.m38138a((TtmlStyle) map.get(strArr[i3]));
                    i3++;
                }
                return ttmlStyle2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return ttmlStyle.m38138a((TtmlStyle) map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i3 < length2) {
                    ttmlStyle.m38138a((TtmlStyle) map.get(strArr[i3]));
                    i3++;
                }
            }
        }
        return ttmlStyle;
    }
}
