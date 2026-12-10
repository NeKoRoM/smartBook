package androidx.compose.material3.tokens;

import androidx.compose.material3.internal.DefaultPlatformTextStyle_androidKt;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.style.LineHeightStyle;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0005\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\n\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0001\u0010\t¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/ui/text/style/LineHeightStyle;", "a", "Landroidx/compose/ui/text/style/LineHeightStyle;", "getDefaultLineHeightStyle", "()Landroidx/compose/ui/text/style/LineHeightStyle;", "DefaultLineHeightStyle", "Landroidx/compose/ui/text/TextStyle;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/text/TextStyle;", "()Landroidx/compose/ui/text/TextStyle;", "DefaultTextStyle", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TypographyTokensKt {

    /* JADX INFO: renamed from: a */
    private static final LineHeightStyle f24569a;

    /* JADX INFO: renamed from: b */
    private static final TextStyle f24570b;

    static {
        LineHeightStyle lineHeightStyle = new LineHeightStyle(LineHeightStyle.Alignment.INSTANCE.m23391a(), LineHeightStyle.Trim.INSTANCE.m23405b(), null);
        f24569a = lineHeightStyle;
        TextStyle textStyleM22446a = TextStyle.INSTANCE.m22446a();
        f24570b = textStyleM22446a.m22422b((15695871 & 1) != 0 ? textStyleM22446a.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? textStyleM22446a.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? textStyleM22446a.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? textStyleM22446a.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM22446a.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM22446a.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM22446a.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM22446a.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? textStyleM22446a.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM22446a.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM22446a.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM22446a.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM22446a.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM22446a.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM22446a.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM22446a.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM22446a.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM22446a.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? textStyleM22446a.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM22446a.platformStyle : DefaultPlatformTextStyle_androidKt.m13766a(), (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM22446a.paragraphStyle.getLineHeightStyle() : lineHeightStyle, (15695871 & 2097152) != 0 ? textStyleM22446a.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM22446a.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM22446a.paragraphStyle.getTextMotion() : null);
    }

    /* JADX INFO: renamed from: a */
    public static final TextStyle m14835a() {
        return f24570b;
    }
}
