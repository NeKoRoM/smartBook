package androidx.compose.material;

import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.Immutable;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes14.dex */
@Immutable
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001Bq\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011B\u0095\u0001\b\u0016\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b*\u0010\"R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b)\u0010\"R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b,\u0010\"R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\"R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010 \u001a\u0004\b\u001f\u0010\"R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010 \u001a\u0004\b#\u0010\"R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010 \u001a\u0004\b%\u0010\"R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010 \u001a\u0004\b'\u0010\"R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010 \u001a\u0004\b+\u0010\"¨\u00064"}, m150671d2 = {"Landroidx/compose/material/Typography;", "", "Landroidx/compose/ui/text/TextStyle;", "h1", "h2", "h3", "h4", "h5", "h6", "subtitle1", "subtitle2", "body1", "body2", "button", "caption", "overline", "<init>", "(Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;)V", "Landroidx/compose/ui/text/font/FontFamily;", "defaultFontFamily", "(Landroidx/compose/ui/text/font/FontFamily;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/text/TextStyle;", "getH1", "()Landroidx/compose/ui/text/TextStyle;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getH2", "c", "getH3", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getH4", "e", "getH5", "f", "g", "h", "getSubtitle2", "i", "j", CampaignEx.JSON_KEY_AD_K, "l", "m", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class Typography {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final TextStyle h1;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final TextStyle h2;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final TextStyle h3;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final TextStyle h4;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final TextStyle h5;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final TextStyle h6;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final TextStyle subtitle1;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final TextStyle subtitle2;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final TextStyle body1;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final TextStyle body2;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final TextStyle button;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final TextStyle caption;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private final TextStyle overline;

    public Typography(TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13) {
        this.h1 = textStyle;
        this.h2 = textStyle2;
        this.h3 = textStyle3;
        this.h4 = textStyle4;
        this.h5 = textStyle5;
        this.h6 = textStyle6;
        this.subtitle1 = textStyle7;
        this.subtitle2 = textStyle8;
        this.body1 = textStyle9;
        this.body2 = textStyle10;
        this.button = textStyle11;
        this.caption = textStyle12;
        this.overline = textStyle13;
    }

    public Typography(FontFamily fontFamily, TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13) {
        this(TypographyKt.m10499d(textStyle, fontFamily), TypographyKt.m10499d(textStyle2, fontFamily), TypographyKt.m10499d(textStyle3, fontFamily), TypographyKt.m10499d(textStyle4, fontFamily), TypographyKt.m10499d(textStyle5, fontFamily), TypographyKt.m10499d(textStyle6, fontFamily), TypographyKt.m10499d(textStyle7, fontFamily), TypographyKt.m10499d(textStyle8, fontFamily), TypographyKt.m10499d(textStyle9, fontFamily), TypographyKt.m10499d(textStyle10, fontFamily), TypographyKt.m10499d(textStyle11, fontFamily), TypographyKt.m10499d(textStyle12, fontFamily), TypographyKt.m10499d(textStyle13, fontFamily));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Typography(FontFamily fontFamily, TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        TextStyle textStyleM22422b;
        TextStyle textStyleM22422b2;
        TextStyle textStyleM22422b3;
        TextStyle textStyleM22422b4;
        TextStyle textStyleM22422b5;
        TextStyle textStyleM22422b6;
        TextStyle textStyleM22422b7;
        TextStyle textStyleM22422b8;
        TextStyle textStyleM22422b9;
        TextStyle textStyleM22422b10;
        TextStyle textStyleM22422b11;
        TextStyle textStyleM22422b12;
        TextStyle textStyleM22422b13;
        FontFamily fontFamilyM22793b = (i3 & 1) != 0 ? FontFamily.INSTANCE.m22793b() : fontFamily;
        if ((i3 & 2) != 0) {
            TextStyle textStyleM10497b = TypographyKt.m10497b();
            textStyleM22422b = textStyleM10497b.m22422b((15695871 & 1) != 0 ? textStyleM10497b.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? textStyleM10497b.spanStyle.getFontSize() : TextUnitKt.m23667f(96), (15695871 & 4) != 0 ? textStyleM10497b.spanStyle.getFontWeight() : FontWeight.INSTANCE.m22883b(), (15695871 & 8) != 0 ? textStyleM10497b.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM10497b.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM10497b.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM10497b.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM10497b.spanStyle.getLetterSpacing() : TextUnitKt.m23665d(-1.5d), (15695871 & 256) != 0 ? textStyleM10497b.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM10497b.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM10497b.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM10497b.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM10497b.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM10497b.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM10497b.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM10497b.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM10497b.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM10497b.paragraphStyle.getLineHeight() : TextUnitKt.m23667f(InterfaceC13347c3.d.b.INSTANCE_DESTROYED), (15695871 & 262144) != 0 ? textStyleM10497b.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM10497b.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM10497b.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyleM10497b.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM10497b.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM10497b.paragraphStyle.getTextMotion() : null);
        } else {
            textStyleM22422b = textStyle;
        }
        if ((i3 & 4) != 0) {
            TextStyle textStyleM10497b2 = TypographyKt.m10497b();
            textStyleM22422b2 = textStyleM10497b2.m22422b((15695871 & 1) != 0 ? textStyleM10497b2.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? textStyleM10497b2.spanStyle.getFontSize() : TextUnitKt.m23667f(60), (15695871 & 4) != 0 ? textStyleM10497b2.spanStyle.getFontWeight() : FontWeight.INSTANCE.m22883b(), (15695871 & 8) != 0 ? textStyleM10497b2.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM10497b2.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM10497b2.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM10497b2.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM10497b2.spanStyle.getLetterSpacing() : TextUnitKt.m23665d(-0.5d), (15695871 & 256) != 0 ? textStyleM10497b2.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM10497b2.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM10497b2.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM10497b2.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM10497b2.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM10497b2.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM10497b2.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM10497b2.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM10497b2.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM10497b2.paragraphStyle.getLineHeight() : TextUnitKt.m23667f(72), (15695871 & 262144) != 0 ? textStyleM10497b2.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM10497b2.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM10497b2.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyleM10497b2.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM10497b2.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM10497b2.paragraphStyle.getTextMotion() : null);
        } else {
            textStyleM22422b2 = textStyle2;
        }
        if ((i3 & 8) != 0) {
            TextStyle textStyleM10497b3 = TypographyKt.m10497b();
            textStyleM22422b3 = textStyleM10497b3.m22422b((15695871 & 1) != 0 ? textStyleM10497b3.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? textStyleM10497b3.spanStyle.getFontSize() : TextUnitKt.m23667f(48), (15695871 & 4) != 0 ? textStyleM10497b3.spanStyle.getFontWeight() : FontWeight.INSTANCE.m22885d(), (15695871 & 8) != 0 ? textStyleM10497b3.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM10497b3.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM10497b3.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM10497b3.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM10497b3.spanStyle.getLetterSpacing() : TextUnitKt.m23667f(0), (15695871 & 256) != 0 ? textStyleM10497b3.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM10497b3.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM10497b3.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM10497b3.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM10497b3.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM10497b3.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM10497b3.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM10497b3.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM10497b3.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM10497b3.paragraphStyle.getLineHeight() : TextUnitKt.m23667f(56), (15695871 & 262144) != 0 ? textStyleM10497b3.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM10497b3.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM10497b3.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyleM10497b3.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM10497b3.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM10497b3.paragraphStyle.getTextMotion() : null);
        } else {
            textStyleM22422b3 = textStyle3;
        }
        if ((i3 & 16) != 0) {
            TextStyle textStyleM10497b4 = TypographyKt.m10497b();
            textStyleM22422b4 = textStyleM10497b4.m22422b((15695871 & 1) != 0 ? textStyleM10497b4.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? textStyleM10497b4.spanStyle.getFontSize() : TextUnitKt.m23667f(34), (15695871 & 4) != 0 ? textStyleM10497b4.spanStyle.getFontWeight() : FontWeight.INSTANCE.m22885d(), (15695871 & 8) != 0 ? textStyleM10497b4.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM10497b4.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM10497b4.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM10497b4.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM10497b4.spanStyle.getLetterSpacing() : TextUnitKt.m23665d(0.25d), (15695871 & 256) != 0 ? textStyleM10497b4.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM10497b4.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM10497b4.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM10497b4.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM10497b4.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM10497b4.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM10497b4.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM10497b4.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM10497b4.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM10497b4.paragraphStyle.getLineHeight() : TextUnitKt.m23667f(36), (15695871 & 262144) != 0 ? textStyleM10497b4.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM10497b4.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM10497b4.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyleM10497b4.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM10497b4.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM10497b4.paragraphStyle.getTextMotion() : null);
        } else {
            textStyleM22422b4 = textStyle4;
        }
        if ((i3 & 32) != 0) {
            TextStyle textStyleM10497b5 = TypographyKt.m10497b();
            textStyleM22422b5 = textStyleM10497b5.m22422b((15695871 & 1) != 0 ? textStyleM10497b5.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? textStyleM10497b5.spanStyle.getFontSize() : TextUnitKt.m23667f(24), (15695871 & 4) != 0 ? textStyleM10497b5.spanStyle.getFontWeight() : FontWeight.INSTANCE.m22885d(), (15695871 & 8) != 0 ? textStyleM10497b5.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM10497b5.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM10497b5.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM10497b5.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM10497b5.spanStyle.getLetterSpacing() : TextUnitKt.m23667f(0), (15695871 & 256) != 0 ? textStyleM10497b5.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM10497b5.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM10497b5.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM10497b5.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM10497b5.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM10497b5.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM10497b5.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM10497b5.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM10497b5.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM10497b5.paragraphStyle.getLineHeight() : TextUnitKt.m23667f(24), (15695871 & 262144) != 0 ? textStyleM10497b5.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM10497b5.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM10497b5.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyleM10497b5.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM10497b5.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM10497b5.paragraphStyle.getTextMotion() : null);
        } else {
            textStyleM22422b5 = textStyle5;
        }
        if ((i3 & 64) != 0) {
            TextStyle textStyleM10497b6 = TypographyKt.m10497b();
            textStyleM22422b6 = textStyleM10497b6.m22422b((15695871 & 1) != 0 ? textStyleM10497b6.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? textStyleM10497b6.spanStyle.getFontSize() : TextUnitKt.m23667f(20), (15695871 & 4) != 0 ? textStyleM10497b6.spanStyle.getFontWeight() : FontWeight.INSTANCE.m22884c(), (15695871 & 8) != 0 ? textStyleM10497b6.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM10497b6.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM10497b6.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM10497b6.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM10497b6.spanStyle.getLetterSpacing() : TextUnitKt.m23665d(0.15d), (15695871 & 256) != 0 ? textStyleM10497b6.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM10497b6.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM10497b6.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM10497b6.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM10497b6.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM10497b6.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM10497b6.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM10497b6.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM10497b6.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM10497b6.paragraphStyle.getLineHeight() : TextUnitKt.m23667f(24), (15695871 & 262144) != 0 ? textStyleM10497b6.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM10497b6.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM10497b6.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyleM10497b6.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM10497b6.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM10497b6.paragraphStyle.getTextMotion() : null);
        } else {
            textStyleM22422b6 = textStyle6;
        }
        if ((i3 & 128) != 0) {
            TextStyle textStyleM10497b7 = TypographyKt.m10497b();
            textStyleM22422b7 = textStyleM10497b7.m22422b((15695871 & 1) != 0 ? textStyleM10497b7.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? textStyleM10497b7.spanStyle.getFontSize() : TextUnitKt.m23667f(16), (15695871 & 4) != 0 ? textStyleM10497b7.spanStyle.getFontWeight() : FontWeight.INSTANCE.m22885d(), (15695871 & 8) != 0 ? textStyleM10497b7.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM10497b7.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM10497b7.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM10497b7.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM10497b7.spanStyle.getLetterSpacing() : TextUnitKt.m23665d(0.15d), (15695871 & 256) != 0 ? textStyleM10497b7.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM10497b7.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM10497b7.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM10497b7.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM10497b7.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM10497b7.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM10497b7.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM10497b7.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM10497b7.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM10497b7.paragraphStyle.getLineHeight() : TextUnitKt.m23667f(24), (15695871 & 262144) != 0 ? textStyleM10497b7.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM10497b7.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM10497b7.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyleM10497b7.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM10497b7.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM10497b7.paragraphStyle.getTextMotion() : null);
        } else {
            textStyleM22422b7 = textStyle7;
        }
        if ((i3 & 256) != 0) {
            TextStyle textStyleM10497b8 = TypographyKt.m10497b();
            textStyleM22422b8 = textStyleM10497b8.m22422b((15695871 & 1) != 0 ? textStyleM10497b8.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? textStyleM10497b8.spanStyle.getFontSize() : TextUnitKt.m23667f(14), (15695871 & 4) != 0 ? textStyleM10497b8.spanStyle.getFontWeight() : FontWeight.INSTANCE.m22884c(), (15695871 & 8) != 0 ? textStyleM10497b8.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM10497b8.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM10497b8.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM10497b8.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM10497b8.spanStyle.getLetterSpacing() : TextUnitKt.m23665d(0.1d), (15695871 & 256) != 0 ? textStyleM10497b8.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM10497b8.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM10497b8.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM10497b8.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM10497b8.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM10497b8.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM10497b8.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM10497b8.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM10497b8.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM10497b8.paragraphStyle.getLineHeight() : TextUnitKt.m23667f(24), (15695871 & 262144) != 0 ? textStyleM10497b8.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM10497b8.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM10497b8.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyleM10497b8.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM10497b8.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM10497b8.paragraphStyle.getTextMotion() : null);
        } else {
            textStyleM22422b8 = textStyle8;
        }
        if ((i3 & 512) != 0) {
            TextStyle textStyleM10497b9 = TypographyKt.m10497b();
            textStyleM22422b9 = textStyleM10497b9.m22422b((15695871 & 1) != 0 ? textStyleM10497b9.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? textStyleM10497b9.spanStyle.getFontSize() : TextUnitKt.m23667f(16), (15695871 & 4) != 0 ? textStyleM10497b9.spanStyle.getFontWeight() : FontWeight.INSTANCE.m22885d(), (15695871 & 8) != 0 ? textStyleM10497b9.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM10497b9.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM10497b9.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM10497b9.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM10497b9.spanStyle.getLetterSpacing() : TextUnitKt.m23665d(0.5d), (15695871 & 256) != 0 ? textStyleM10497b9.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM10497b9.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM10497b9.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM10497b9.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM10497b9.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM10497b9.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM10497b9.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM10497b9.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM10497b9.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM10497b9.paragraphStyle.getLineHeight() : TextUnitKt.m23667f(24), (15695871 & 262144) != 0 ? textStyleM10497b9.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM10497b9.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM10497b9.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyleM10497b9.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM10497b9.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM10497b9.paragraphStyle.getTextMotion() : null);
        } else {
            textStyleM22422b9 = textStyle9;
        }
        if ((i3 & 1024) != 0) {
            TextStyle textStyleM10497b10 = TypographyKt.m10497b();
            textStyleM22422b10 = textStyleM10497b10.m22422b((15695871 & 1) != 0 ? textStyleM10497b10.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? textStyleM10497b10.spanStyle.getFontSize() : TextUnitKt.m23667f(14), (15695871 & 4) != 0 ? textStyleM10497b10.spanStyle.getFontWeight() : FontWeight.INSTANCE.m22885d(), (15695871 & 8) != 0 ? textStyleM10497b10.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM10497b10.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM10497b10.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM10497b10.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM10497b10.spanStyle.getLetterSpacing() : TextUnitKt.m23665d(0.25d), (15695871 & 256) != 0 ? textStyleM10497b10.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM10497b10.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM10497b10.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM10497b10.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM10497b10.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM10497b10.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM10497b10.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM10497b10.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM10497b10.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM10497b10.paragraphStyle.getLineHeight() : TextUnitKt.m23667f(20), (15695871 & 262144) != 0 ? textStyleM10497b10.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM10497b10.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM10497b10.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyleM10497b10.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM10497b10.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM10497b10.paragraphStyle.getTextMotion() : null);
        } else {
            textStyleM22422b10 = textStyle10;
        }
        if ((i3 & C13781a.f101803n) != 0) {
            TextStyle textStyleM10497b11 = TypographyKt.m10497b();
            textStyleM22422b11 = textStyleM10497b11.m22422b((15695871 & 1) != 0 ? textStyleM10497b11.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? textStyleM10497b11.spanStyle.getFontSize() : TextUnitKt.m23667f(14), (15695871 & 4) != 0 ? textStyleM10497b11.spanStyle.getFontWeight() : FontWeight.INSTANCE.m22884c(), (15695871 & 8) != 0 ? textStyleM10497b11.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM10497b11.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM10497b11.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM10497b11.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM10497b11.spanStyle.getLetterSpacing() : TextUnitKt.m23665d(1.25d), (15695871 & 256) != 0 ? textStyleM10497b11.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM10497b11.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM10497b11.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM10497b11.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM10497b11.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM10497b11.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM10497b11.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM10497b11.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM10497b11.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM10497b11.paragraphStyle.getLineHeight() : TextUnitKt.m23667f(16), (15695871 & 262144) != 0 ? textStyleM10497b11.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM10497b11.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM10497b11.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyleM10497b11.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM10497b11.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM10497b11.paragraphStyle.getTextMotion() : null);
        } else {
            textStyleM22422b11 = textStyle11;
        }
        if ((i3 & 4096) != 0) {
            TextStyle textStyleM10497b12 = TypographyKt.m10497b();
            textStyleM22422b12 = textStyleM10497b12.m22422b((15695871 & 1) != 0 ? textStyleM10497b12.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? textStyleM10497b12.spanStyle.getFontSize() : TextUnitKt.m23667f(12), (15695871 & 4) != 0 ? textStyleM10497b12.spanStyle.getFontWeight() : FontWeight.INSTANCE.m22885d(), (15695871 & 8) != 0 ? textStyleM10497b12.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM10497b12.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM10497b12.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM10497b12.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM10497b12.spanStyle.getLetterSpacing() : TextUnitKt.m23665d(0.4d), (15695871 & 256) != 0 ? textStyleM10497b12.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM10497b12.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM10497b12.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM10497b12.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM10497b12.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM10497b12.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM10497b12.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM10497b12.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM10497b12.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM10497b12.paragraphStyle.getLineHeight() : TextUnitKt.m23667f(16), (15695871 & 262144) != 0 ? textStyleM10497b12.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM10497b12.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM10497b12.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyleM10497b12.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM10497b12.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM10497b12.paragraphStyle.getTextMotion() : null);
        } else {
            textStyleM22422b12 = textStyle12;
        }
        if ((i3 & Segment.SIZE) != 0) {
            TextStyle textStyleM10497b13 = TypographyKt.m10497b();
            textStyleM22422b13 = textStyleM10497b13.m22422b((15695871 & 1) != 0 ? textStyleM10497b13.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? textStyleM10497b13.spanStyle.getFontSize() : TextUnitKt.m23667f(10), (15695871 & 4) != 0 ? textStyleM10497b13.spanStyle.getFontWeight() : FontWeight.INSTANCE.m22885d(), (15695871 & 8) != 0 ? textStyleM10497b13.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM10497b13.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM10497b13.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM10497b13.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM10497b13.spanStyle.getLetterSpacing() : TextUnitKt.m23665d(1.5d), (15695871 & 256) != 0 ? textStyleM10497b13.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM10497b13.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM10497b13.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM10497b13.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM10497b13.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM10497b13.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM10497b13.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM10497b13.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM10497b13.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM10497b13.paragraphStyle.getLineHeight() : TextUnitKt.m23667f(16), (15695871 & 262144) != 0 ? textStyleM10497b13.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM10497b13.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM10497b13.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyleM10497b13.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM10497b13.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM10497b13.paragraphStyle.getTextMotion() : null);
        } else {
            textStyleM22422b13 = textStyle13;
        }
        this(fontFamilyM22793b, textStyleM22422b, textStyleM22422b2, textStyleM22422b3, textStyleM22422b4, textStyleM22422b5, textStyleM22422b6, textStyleM22422b7, textStyleM22422b8, textStyleM22422b9, textStyleM22422b10, textStyleM22422b11, textStyleM22422b12, textStyleM22422b13);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextStyle getBody1() {
        return this.body1;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextStyle getBody2() {
        return this.body2;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextStyle getButton() {
        return this.button;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final TextStyle getCaption() {
        return this.caption;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final TextStyle getH6() {
        return this.h6;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Typography)) {
            return false;
        }
        Typography typography = (Typography) other;
        return Intrinsics.m151739e(this.h1, typography.h1) && Intrinsics.m151739e(this.h2, typography.h2) && Intrinsics.m151739e(this.h3, typography.h3) && Intrinsics.m151739e(this.h4, typography.h4) && Intrinsics.m151739e(this.h5, typography.h5) && Intrinsics.m151739e(this.h6, typography.h6) && Intrinsics.m151739e(this.subtitle1, typography.subtitle1) && Intrinsics.m151739e(this.subtitle2, typography.subtitle2) && Intrinsics.m151739e(this.body1, typography.body1) && Intrinsics.m151739e(this.body2, typography.body2) && Intrinsics.m151739e(this.button, typography.button) && Intrinsics.m151739e(this.caption, typography.caption) && Intrinsics.m151739e(this.overline, typography.overline);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final TextStyle getOverline() {
        return this.overline;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final TextStyle getSubtitle1() {
        return this.subtitle1;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.h1.hashCode() * 31) + this.h2.hashCode()) * 31) + this.h3.hashCode()) * 31) + this.h4.hashCode()) * 31) + this.h5.hashCode()) * 31) + this.h6.hashCode()) * 31) + this.subtitle1.hashCode()) * 31) + this.subtitle2.hashCode()) * 31) + this.body1.hashCode()) * 31) + this.body2.hashCode()) * 31) + this.button.hashCode()) * 31) + this.caption.hashCode()) * 31) + this.overline.hashCode();
    }

    public String toString() {
        return "Typography(h1=" + this.h1 + ", h2=" + this.h2 + ", h3=" + this.h3 + ", h4=" + this.h4 + ", h5=" + this.h5 + ", h6=" + this.h6 + ", subtitle1=" + this.subtitle1 + ", subtitle2=" + this.subtitle2 + ", body1=" + this.body1 + ", body2=" + this.body2 + ", button=" + this.button + ", caption=" + this.caption + ", overline=" + this.overline + ')';
    }
}
