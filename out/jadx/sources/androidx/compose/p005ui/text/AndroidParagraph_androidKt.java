package androidx.compose.p005ui.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.compose.p005ui.text.android.TextLayout;
import androidx.compose.p005ui.text.android.style.IndentationFixSpan;
import androidx.compose.p005ui.text.platform.extensions.SpannableExtensions_androidKt;
import androidx.compose.p005ui.text.style.Hyphens;
import androidx.compose.p005ui.text.style.LineBreak;
import androidx.compose.p005ui.text.style.TextAlign;
import androidx.compose.p005ui.unit.TextUnit;
import androidx.compose.p005ui.unit.TextUnitKt;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001a\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0004\u001a\u001a\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0004\u001a\u001a\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u0004\u001a\u001a\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0004\u001a\u001b\u0010\u0013\u001a\u00020\u0002*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0016\u0010\u001f\u001a\u00020\u0002*\u00020\u001eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, m150671d2 = {"Landroidx/compose/ui/text/style/TextAlign;", "align", "", "m", "(I)I", "Landroidx/compose/ui/text/style/Hyphens;", "hyphens", "o", "Landroidx/compose/ui/text/style/LineBreak$Strategy;", "breakStrategy", C13832nb.f102296q, "Landroidx/compose/ui/text/style/LineBreak$Strictness;", "lineBreakStrictness", TtmlNode.TAG_P, "Landroidx/compose/ui/text/style/LineBreak$WordBreak;", "lineBreakWordStyle", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/ui/text/android/TextLayout;", "maxHeight", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/text/android/TextLayout;I)I", "Landroidx/compose/ui/text/TextStyle;", "textStyle", "", "ellipsis", "l", "(Landroidx/compose/ui/text/TextStyle;Z)Z", "", "j", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "Landroidx/compose/ui/text/TextGranularity;", "r", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidParagraph_androidKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final CharSequence m21977j(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return charSequence;
        }
        Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
        SpannableExtensions_androidKt.m23272u(spannableString, new IndentationFixSpan(), spannableString.length() - 1, spannableString.length() - 1);
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final int m21978k(TextLayout textLayout, int i3) {
        int lineCount = textLayout.getLineCount();
        for (int i4 = 0; i4 < lineCount; i4++) {
            if (textLayout.m22587l(i4) > i3) {
                return i4;
            }
        }
        return textLayout.getLineCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final boolean m21979l(TextStyle textStyle, boolean z2) {
        if (!z2 || TextUnit.m23654e(textStyle.m22436q(), TextUnitKt.m23667f(0)) || TextUnit.m23654e(textStyle.m22436q(), TextUnit.INSTANCE.m23661a())) {
            return false;
        }
        int iM22445z = textStyle.m22445z();
        TextAlign.Companion companion = TextAlign.INSTANCE;
        return (TextAlign.m23417k(iM22445z, companion.m23427g()) || TextAlign.m23417k(textStyle.m22445z(), companion.m23426f()) || TextAlign.m23417k(textStyle.m22445z(), companion.m23423c())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final int m21980m(int i3) {
        TextAlign.Companion companion = TextAlign.INSTANCE;
        if (TextAlign.m23417k(i3, companion.m23424d())) {
            return 3;
        }
        if (TextAlign.m23417k(i3, companion.m23425e())) {
            return 4;
        }
        if (TextAlign.m23417k(i3, companion.m23421a())) {
            return 2;
        }
        return (!TextAlign.m23417k(i3, companion.m23426f()) && TextAlign.m23417k(i3, companion.m23422b())) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final int m21981n(int i3) {
        LineBreak.Strategy.Companion companion = LineBreak.Strategy.INSTANCE;
        if (LineBreak.Strategy.m23341f(i3, companion.m23347c())) {
            return 0;
        }
        if (LineBreak.Strategy.m23341f(i3, companion.m23346b())) {
            return 1;
        }
        return LineBreak.Strategy.m23341f(i3, companion.m23345a()) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final int m21982o(int i3) {
        Hyphens.Companion companion = Hyphens.INSTANCE;
        if (Hyphens.m23315g(i3, companion.m23319a())) {
            return Build.VERSION.SDK_INT <= 32 ? 2 : 4;
        }
        Hyphens.m23315g(i3, companion.m23320b());
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final int m21983p(int i3) {
        LineBreak.Strictness.Companion companion = LineBreak.Strictness.INSTANCE;
        if (LineBreak.Strictness.m23354g(i3, companion.m23358a())) {
            return 0;
        }
        if (LineBreak.Strictness.m23354g(i3, companion.m23359b())) {
            return 1;
        }
        if (LineBreak.Strictness.m23354g(i3, companion.m23360c())) {
            return 2;
        }
        return LineBreak.Strictness.m23354g(i3, companion.m23361d()) ? 3 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final int m21984q(int i3) {
        LineBreak.WordBreak.Companion companion = LineBreak.WordBreak.INSTANCE;
        return (!LineBreak.WordBreak.m23366e(i3, companion.m23370a()) && LineBreak.WordBreak.m23366e(i3, companion.m23371b())) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final int m21985r(int i3) {
        TextGranularity.Companion companion = TextGranularity.INSTANCE;
        return (!TextGranularity.m22317e(i3, companion.m22321a()) && TextGranularity.m22317e(i3, companion.m22322b())) ? 1 : 0;
    }
}
