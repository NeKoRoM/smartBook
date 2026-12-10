package androidx.compose.p005ui.text;

import androidx.compose.p005ui.text.style.TextDirection;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\"\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m150671d2 = {"Landroidx/compose/ui/text/TextStyle;", "start", "stop", "", "fraction", "c", "(Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;F)Landroidx/compose/ui/text/TextStyle;", TtmlNode.TAG_STYLE, "Landroidx/compose/ui/unit/LayoutDirection;", "direction", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/text/TextStyle;", "layoutDirection", "Landroidx/compose/ui/text/style/TextDirection;", "textDirection", "e", "(Landroidx/compose/ui/unit/LayoutDirection;I)I", "Landroidx/compose/ui/text/PlatformSpanStyle;", "platformSpanStyle", "Landroidx/compose/ui/text/PlatformParagraphStyle;", "platformParagraphStyle", "Landroidx/compose/ui/text/PlatformTextStyle;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/text/PlatformSpanStyle;Landroidx/compose/ui/text/PlatformParagraphStyle;)Landroidx/compose/ui/text/PlatformTextStyle;", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextStyleKt {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f29904a;

        static {
            int[] iArr = new int[LayoutDirection.values().length];
            try {
                iArr[LayoutDirection.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutDirection.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f29904a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final PlatformTextStyle m22448b(PlatformSpanStyle platformSpanStyle, PlatformParagraphStyle platformParagraphStyle) {
        if (platformSpanStyle == null && platformParagraphStyle == null) {
            return null;
        }
        return AndroidTextStyle_androidKt.m21986a(platformSpanStyle, platformParagraphStyle);
    }

    /* JADX INFO: renamed from: c */
    public static final TextStyle m22449c(TextStyle textStyle, TextStyle textStyle2, float f3) {
        return new TextStyle(SpanStyleKt.m22298c(textStyle.getSpanStyle(), textStyle2.getSpanStyle(), f3), ParagraphStyleKt.m22161b(textStyle.getParagraphStyle(), textStyle2.getParagraphStyle(), f3));
    }

    /* JADX INFO: renamed from: d */
    public static final TextStyle m22450d(TextStyle textStyle, LayoutDirection layoutDirection) {
        return new TextStyle(SpanStyleKt.m22303h(textStyle.m22444y()), ParagraphStyleKt.m22164e(textStyle.m22441v(), layoutDirection), textStyle.getPlatformStyle());
    }

    /* JADX INFO: renamed from: e */
    public static final int m22451e(LayoutDirection layoutDirection, int i3) {
        TextDirection.Companion companion = TextDirection.INSTANCE;
        if (TextDirection.m23446j(i3, companion.m23450a())) {
            int i4 = WhenMappings.f29904a[layoutDirection.ordinal()];
            if (i4 == 1) {
                return companion.m23451b();
            }
            if (i4 == 2) {
                return companion.m23452c();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!TextDirection.m23446j(i3, companion.m23455f())) {
            return i3;
        }
        int i5 = WhenMappings.f29904a[layoutDirection.ordinal()];
        if (i5 == 1) {
            return companion.m23453d();
        }
        if (i5 == 2) {
            return companion.m23454e();
        }
        throw new NoWhenBranchMatchedException();
    }
}
