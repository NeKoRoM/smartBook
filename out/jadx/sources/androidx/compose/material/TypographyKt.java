package androidx.compose.material;

import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.style.LineHeightStyle;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\n\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u001a\u0010\u000e\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\" \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Landroidx/compose/ui/text/TextStyle;", "Landroidx/compose/ui/text/font/FontFamily;", "default", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily;)Landroidx/compose/ui/text/TextStyle;", "Landroidx/compose/ui/text/style/LineHeightStyle;", "a", "Landroidx/compose/ui/text/style/LineHeightStyle;", "getDefaultLineHeightStyle", "()Landroidx/compose/ui/text/style/LineHeightStyle;", "DefaultLineHeightStyle", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/text/TextStyle;", "()Landroidx/compose/ui/text/TextStyle;", "DefaultTextStyle", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/material/Typography;", "c", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalTypography", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TypographyKt {

    /* JADX INFO: renamed from: a */
    private static final LineHeightStyle f15437a;

    /* JADX INFO: renamed from: b */
    private static final TextStyle f15438b;

    /* JADX INFO: renamed from: c */
    private static final ProvidableCompositionLocal f15439c;

    static {
        LineHeightStyle lineHeightStyle = new LineHeightStyle(LineHeightStyle.Alignment.INSTANCE.m23391a(), LineHeightStyle.Trim.INSTANCE.m23405b(), null);
        f15437a = lineHeightStyle;
        TextStyle textStyleM22446a = TextStyle.INSTANCE.m22446a();
        f15438b = textStyleM22446a.m22422b((15695871 & 1) != 0 ? textStyleM22446a.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? textStyleM22446a.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? textStyleM22446a.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? textStyleM22446a.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM22446a.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM22446a.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM22446a.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM22446a.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? textStyleM22446a.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM22446a.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM22446a.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM22446a.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM22446a.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM22446a.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM22446a.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM22446a.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM22446a.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM22446a.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? textStyleM22446a.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM22446a.platformStyle : DefaultPlatformTextStyle_androidKt.m9496a(), (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM22446a.paragraphStyle.getLineHeightStyle() : lineHeightStyle, (15695871 & 2097152) != 0 ? textStyleM22446a.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM22446a.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM22446a.paragraphStyle.getTextMotion() : null);
        f15439c = CompositionLocalKt.m15174g(new Function0<Typography>() { // from class: androidx.compose.material.TypographyKt$LocalTypography$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Typography invoke() {
                return new Typography(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static final TextStyle m10497b() {
        return f15438b;
    }

    /* JADX INFO: renamed from: c */
    public static final ProvidableCompositionLocal m10498c() {
        return f15439c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final TextStyle m10499d(TextStyle textStyle, FontFamily fontFamily) {
        return textStyle.m22429j() != null ? textStyle : textStyle.m22422b((15695871 & 1) != 0 ? textStyle.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : fontFamily, (15695871 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyle.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyle.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyle.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null);
    }
}
