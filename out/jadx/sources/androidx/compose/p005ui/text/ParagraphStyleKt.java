package androidx.compose.p005ui.text;

import androidx.compose.p005ui.text.style.Hyphens;
import androidx.compose.p005ui.text.style.LineBreak;
import androidx.compose.p005ui.text.style.LineHeightStyle;
import androidx.compose.p005ui.text.style.TextAlign;
import androidx.compose.p005ui.text.style.TextDirection;
import androidx.compose.p005ui.text.style.TextIndent;
import androidx.compose.p005ui.text.style.TextIndentKt;
import androidx.compose.p005ui.text.style.TextMotion;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.p005ui.unit.TextUnit;
import androidx.compose.p005ui.unit.TextUnitKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00072\b\u0010\u0002\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001af\u0010 \u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0000ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a\u001f\u0010#\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b#\u0010$\"\u0014\u0010&\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006'"}, m150671d2 = {"Landroidx/compose/ui/text/ParagraphStyle;", "start", "stop", "", "fraction", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/text/ParagraphStyle;Landroidx/compose/ui/text/ParagraphStyle;F)Landroidx/compose/ui/text/ParagraphStyle;", "Landroidx/compose/ui/text/PlatformParagraphStyle;", "c", "(Landroidx/compose/ui/text/PlatformParagraphStyle;Landroidx/compose/ui/text/PlatformParagraphStyle;F)Landroidx/compose/ui/text/PlatformParagraphStyle;", TtmlNode.TAG_STYLE, "Landroidx/compose/ui/unit/LayoutDirection;", "direction", "e", "(Landroidx/compose/ui/text/ParagraphStyle;Landroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/text/ParagraphStyle;", "Landroidx/compose/ui/text/style/TextAlign;", TtmlNode.ATTR_TTS_TEXT_ALIGN, "Landroidx/compose/ui/text/style/TextDirection;", "textDirection", "Landroidx/compose/ui/unit/TextUnit;", "lineHeight", "Landroidx/compose/ui/text/style/TextIndent;", "textIndent", "platformStyle", "Landroidx/compose/ui/text/style/LineHeightStyle;", "lineHeightStyle", "Landroidx/compose/ui/text/style/LineBreak;", "lineBreak", "Landroidx/compose/ui/text/style/Hyphens;", "hyphens", "Landroidx/compose/ui/text/style/TextMotion;", "textMotion", "a", "(Landroidx/compose/ui/text/ParagraphStyle;IIJLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformParagraphStyle;Landroidx/compose/ui/text/style/LineHeightStyle;IILandroidx/compose/ui/text/style/TextMotion;)Landroidx/compose/ui/text/ParagraphStyle;", "other", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/text/ParagraphStyle;Landroidx/compose/ui/text/PlatformParagraphStyle;)Landroidx/compose/ui/text/PlatformParagraphStyle;", "J", "DefaultLineHeight", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ParagraphStyleKt {

    /* JADX INFO: renamed from: a */
    private static final long f29743a = TextUnit.INSTANCE.m23661a();

    /* JADX INFO: renamed from: a */
    public static final ParagraphStyle m22160a(ParagraphStyle paragraphStyle, int i3, int i4, long j3, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i5, int i6, TextMotion textMotion) {
        long j4;
        int textAlign = i3;
        TextIndent textIndent2 = textIndent;
        TextAlign.Companion companion = TextAlign.INSTANCE;
        if (TextAlign.m23417k(textAlign, companion.m23427g()) || TextAlign.m23417k(textAlign, paragraphStyle.getTextAlign())) {
            if (TextUnitKt.m23668g(j3)) {
                j4 = j3;
            } else {
                j4 = j3;
                if (TextUnit.m23654e(j4, paragraphStyle.getLineHeight())) {
                }
            }
            if ((textIndent2 == null || Intrinsics.m151739e(textIndent2, paragraphStyle.getTextIndent())) && ((TextDirection.m23446j(i4, TextDirection.INSTANCE.m23455f()) || TextDirection.m23446j(i4, paragraphStyle.getTextDirection())) && ((platformParagraphStyle == null || Intrinsics.m151739e(platformParagraphStyle, paragraphStyle.getPlatformStyle())) && ((lineHeightStyle == null || Intrinsics.m151739e(lineHeightStyle, paragraphStyle.getLineHeightStyle())) && ((LineBreak.m23327f(i5, LineBreak.INSTANCE.m23335b()) || LineBreak.m23327f(i5, paragraphStyle.getLineBreak())) && ((Hyphens.m23315g(i6, Hyphens.INSTANCE.m23321c()) || Hyphens.m23315g(i6, paragraphStyle.getHyphens())) && (textMotion == null || Intrinsics.m151739e(textMotion, paragraphStyle.getTextMotion())))))))) {
                return paragraphStyle;
            }
        } else {
            j4 = j3;
        }
        long lineHeight = TextUnitKt.m23668g(j3) ? paragraphStyle.getLineHeight() : j4;
        if (textIndent2 == null) {
            textIndent2 = paragraphStyle.getTextIndent();
        }
        TextIndent textIndent3 = textIndent2;
        if (TextAlign.m23417k(textAlign, companion.m23427g())) {
            textAlign = paragraphStyle.getTextAlign();
        }
        return new ParagraphStyle(textAlign, !TextDirection.m23446j(i4, TextDirection.INSTANCE.m23455f()) ? i4 : paragraphStyle.getTextDirection(), lineHeight, textIndent3, m22163d(paragraphStyle, platformParagraphStyle), lineHeightStyle == null ? paragraphStyle.getLineHeightStyle() : lineHeightStyle, !LineBreak.m23327f(i5, LineBreak.INSTANCE.m23335b()) ? i5 : paragraphStyle.getLineBreak(), !Hyphens.m23315g(i6, Hyphens.INSTANCE.m23321c()) ? i6 : paragraphStyle.getHyphens(), textMotion == null ? paragraphStyle.getTextMotion() : textMotion, null);
    }

    /* JADX INFO: renamed from: b */
    public static final ParagraphStyle m22161b(ParagraphStyle paragraphStyle, ParagraphStyle paragraphStyle2, float f3) {
        int value = ((TextAlign) SpanStyleKt.m22299d(TextAlign.m23414h(paragraphStyle.getTextAlign()), TextAlign.m23414h(paragraphStyle2.getTextAlign()), f3)).getValue();
        int value2 = ((TextDirection) SpanStyleKt.m22299d(TextDirection.m23443g(paragraphStyle.getTextDirection()), TextDirection.m23443g(paragraphStyle2.getTextDirection()), f3)).getValue();
        long jM22301f = SpanStyleKt.m22301f(paragraphStyle.getLineHeight(), paragraphStyle2.getLineHeight(), f3);
        TextIndent textIndent = paragraphStyle.getTextIndent();
        if (textIndent == null) {
            textIndent = TextIndent.INSTANCE.m23474a();
        }
        TextIndent textIndent2 = paragraphStyle2.getTextIndent();
        if (textIndent2 == null) {
            textIndent2 = TextIndent.INSTANCE.m23474a();
        }
        return new ParagraphStyle(value, value2, jM22301f, TextIndentKt.m23475a(textIndent, textIndent2, f3), m22162c(paragraphStyle.getPlatformStyle(), paragraphStyle2.getPlatformStyle(), f3), (LineHeightStyle) SpanStyleKt.m22299d(paragraphStyle.getLineHeightStyle(), paragraphStyle2.getLineHeightStyle(), f3), ((LineBreak) SpanStyleKt.m22299d(LineBreak.m23324c(paragraphStyle.getLineBreak()), LineBreak.m23324c(paragraphStyle2.getLineBreak()), f3)).getMask(), ((Hyphens) SpanStyleKt.m22299d(Hyphens.m23312d(paragraphStyle.getHyphens()), Hyphens.m23312d(paragraphStyle2.getHyphens()), f3)).getValue(), (TextMotion) SpanStyleKt.m22299d(paragraphStyle.getTextMotion(), paragraphStyle2.getTextMotion(), f3), null);
    }

    /* JADX INFO: renamed from: c */
    private static final PlatformParagraphStyle m22162c(PlatformParagraphStyle platformParagraphStyle, PlatformParagraphStyle platformParagraphStyle2, float f3) {
        if (platformParagraphStyle == null && platformParagraphStyle2 == null) {
            return null;
        }
        if (platformParagraphStyle == null) {
            platformParagraphStyle = PlatformParagraphStyle.INSTANCE.m22192a();
        }
        if (platformParagraphStyle2 == null) {
            platformParagraphStyle2 = PlatformParagraphStyle.INSTANCE.m22192a();
        }
        return AndroidTextStyle_androidKt.m21987b(platformParagraphStyle, platformParagraphStyle2, f3);
    }

    /* JADX INFO: renamed from: d */
    private static final PlatformParagraphStyle m22163d(ParagraphStyle paragraphStyle, PlatformParagraphStyle platformParagraphStyle) {
        if (paragraphStyle.getPlatformStyle() == null) {
            return platformParagraphStyle;
        }
        return platformParagraphStyle == null ? paragraphStyle.getPlatformStyle() : paragraphStyle.getPlatformStyle().m22191d(platformParagraphStyle);
    }

    /* JADX INFO: renamed from: e */
    public static final ParagraphStyle m22164e(ParagraphStyle paragraphStyle, LayoutDirection layoutDirection) {
        int textAlign = paragraphStyle.getTextAlign();
        TextAlign.Companion companion = TextAlign.INSTANCE;
        int iM23426f = TextAlign.m23417k(textAlign, companion.m23427g()) ? companion.m23426f() : paragraphStyle.getTextAlign();
        int iM22451e = TextStyleKt.m22451e(layoutDirection, paragraphStyle.getTextDirection());
        long lineHeight = TextUnitKt.m23668g(paragraphStyle.getLineHeight()) ? f29743a : paragraphStyle.getLineHeight();
        TextIndent textIndent = paragraphStyle.getTextIndent();
        if (textIndent == null) {
            textIndent = TextIndent.INSTANCE.m23474a();
        }
        TextIndent textIndent2 = textIndent;
        PlatformParagraphStyle platformStyle = paragraphStyle.getPlatformStyle();
        LineHeightStyle lineHeightStyle = paragraphStyle.getLineHeightStyle();
        int lineBreak = paragraphStyle.getLineBreak();
        LineBreak.Companion companion2 = LineBreak.INSTANCE;
        int iM23334a = LineBreak.m23327f(lineBreak, companion2.m23335b()) ? companion2.m23334a() : paragraphStyle.getLineBreak();
        int hyphens = paragraphStyle.getHyphens();
        Hyphens.Companion companion3 = Hyphens.INSTANCE;
        int iM23320b = Hyphens.m23315g(hyphens, companion3.m23321c()) ? companion3.m23320b() : paragraphStyle.getHyphens();
        TextMotion textMotion = paragraphStyle.getTextMotion();
        if (textMotion == null) {
            textMotion = TextMotion.INSTANCE.m23479a();
        }
        return new ParagraphStyle(iM23426f, iM22451e, lineHeight, textIndent2, platformStyle, lineHeightStyle, iM23334a, iM23320b, textMotion, null);
    }
}
