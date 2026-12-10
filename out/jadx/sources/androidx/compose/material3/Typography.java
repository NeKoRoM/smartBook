package androidx.compose.material3;

import androidx.compose.material3.tokens.TypographyTokens;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.runtime.Immutable;
import com.json.C13832nb;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes6.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b&\u0010!R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b'\u0010!R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b(\u0010!R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b)\u0010!R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b*\u0010!R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b+\u0010!R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001f\u001a\u0004\b\u001e\u0010!R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001f\u001a\u0004\b\"\u0010!R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\u001f\u001a\u0004\b$\u0010!R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b,\u0010!R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b-\u0010!R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u001f\u001a\u0004\b.\u0010!¨\u0006/"}, m150671d2 = {"Landroidx/compose/material3/Typography;", "", "Landroidx/compose/ui/text/TextStyle;", "displayLarge", "displayMedium", "displaySmall", "headlineLarge", "headlineMedium", "headlineSmall", "titleLarge", "titleMedium", "titleSmall", "bodyLarge", "bodyMedium", "bodySmall", "labelLarge", "labelMedium", "labelSmall", "<init>", "(Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/text/TextStyle;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/ui/text/TextStyle;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "c", "f", "g", "h", "i", "m", C13832nb.f102296q, "o", "j", CampaignEx.JSON_KEY_AD_K, "l", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class Typography {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final TextStyle displayLarge;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final TextStyle displayMedium;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TextStyle displaySmall;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final TextStyle headlineLarge;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final TextStyle headlineMedium;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final TextStyle headlineSmall;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final TextStyle titleLarge;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final TextStyle titleMedium;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final TextStyle titleSmall;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final TextStyle bodyLarge;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final TextStyle bodyMedium;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final TextStyle bodySmall;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private final TextStyle labelLarge;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private final TextStyle labelMedium;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    private final TextStyle labelSmall;

    public Typography(TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13, TextStyle textStyle14, TextStyle textStyle15) {
        this.displayLarge = textStyle;
        this.displayMedium = textStyle2;
        this.displaySmall = textStyle3;
        this.headlineLarge = textStyle4;
        this.headlineMedium = textStyle5;
        this.headlineSmall = textStyle6;
        this.titleLarge = textStyle7;
        this.titleMedium = textStyle8;
        this.titleSmall = textStyle9;
        this.bodyLarge = textStyle10;
        this.bodyMedium = textStyle11;
        this.bodySmall = textStyle12;
        this.labelLarge = textStyle13;
        this.labelMedium = textStyle14;
        this.labelSmall = textStyle15;
    }

    public /* synthetic */ Typography(TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13, TextStyle textStyle14, TextStyle textStyle15, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? TypographyTokens.f24553a.m14823d() : textStyle, (i3 & 2) != 0 ? TypographyTokens.f24553a.m14824e() : textStyle2, (i3 & 4) != 0 ? TypographyTokens.f24553a.m14825f() : textStyle3, (i3 & 8) != 0 ? TypographyTokens.f24553a.m14826g() : textStyle4, (i3 & 16) != 0 ? TypographyTokens.f24553a.m14827h() : textStyle5, (i3 & 32) != 0 ? TypographyTokens.f24553a.m14828i() : textStyle6, (i3 & 64) != 0 ? TypographyTokens.f24553a.m14832m() : textStyle7, (i3 & 128) != 0 ? TypographyTokens.f24553a.m14833n() : textStyle8, (i3 & 256) != 0 ? TypographyTokens.f24553a.m14834o() : textStyle9, (i3 & 512) != 0 ? TypographyTokens.f24553a.m14820a() : textStyle10, (i3 & 1024) != 0 ? TypographyTokens.f24553a.m14821b() : textStyle11, (i3 & C13781a.f101803n) != 0 ? TypographyTokens.f24553a.m14822c() : textStyle12, (i3 & 4096) != 0 ? TypographyTokens.f24553a.m14829j() : textStyle13, (i3 & Segment.SIZE) != 0 ? TypographyTokens.f24553a.m14830k() : textStyle14, (i3 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? TypographyTokens.f24553a.m14831l() : textStyle15);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextStyle getBodyLarge() {
        return this.bodyLarge;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextStyle getBodyMedium() {
        return this.bodyMedium;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextStyle getBodySmall() {
        return this.bodySmall;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final TextStyle getDisplayLarge() {
        return this.displayLarge;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final TextStyle getDisplayMedium() {
        return this.displayMedium;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Typography)) {
            return false;
        }
        Typography typography = (Typography) other;
        return Intrinsics.m151739e(this.displayLarge, typography.displayLarge) && Intrinsics.m151739e(this.displayMedium, typography.displayMedium) && Intrinsics.m151739e(this.displaySmall, typography.displaySmall) && Intrinsics.m151739e(this.headlineLarge, typography.headlineLarge) && Intrinsics.m151739e(this.headlineMedium, typography.headlineMedium) && Intrinsics.m151739e(this.headlineSmall, typography.headlineSmall) && Intrinsics.m151739e(this.titleLarge, typography.titleLarge) && Intrinsics.m151739e(this.titleMedium, typography.titleMedium) && Intrinsics.m151739e(this.titleSmall, typography.titleSmall) && Intrinsics.m151739e(this.bodyLarge, typography.bodyLarge) && Intrinsics.m151739e(this.bodyMedium, typography.bodyMedium) && Intrinsics.m151739e(this.bodySmall, typography.bodySmall) && Intrinsics.m151739e(this.labelLarge, typography.labelLarge) && Intrinsics.m151739e(this.labelMedium, typography.labelMedium) && Intrinsics.m151739e(this.labelSmall, typography.labelSmall);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final TextStyle getDisplaySmall() {
        return this.displaySmall;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final TextStyle getHeadlineLarge() {
        return this.headlineLarge;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final TextStyle getHeadlineMedium() {
        return this.headlineMedium;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.displayLarge.hashCode() * 31) + this.displayMedium.hashCode()) * 31) + this.displaySmall.hashCode()) * 31) + this.headlineLarge.hashCode()) * 31) + this.headlineMedium.hashCode()) * 31) + this.headlineSmall.hashCode()) * 31) + this.titleLarge.hashCode()) * 31) + this.titleMedium.hashCode()) * 31) + this.titleSmall.hashCode()) * 31) + this.bodyLarge.hashCode()) * 31) + this.bodyMedium.hashCode()) * 31) + this.bodySmall.hashCode()) * 31) + this.labelLarge.hashCode()) * 31) + this.labelMedium.hashCode()) * 31) + this.labelSmall.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final TextStyle getHeadlineSmall() {
        return this.headlineSmall;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final TextStyle getLabelLarge() {
        return this.labelLarge;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final TextStyle getLabelMedium() {
        return this.labelMedium;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final TextStyle getLabelSmall() {
        return this.labelSmall;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final TextStyle getTitleLarge() {
        return this.titleLarge;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final TextStyle getTitleMedium() {
        return this.titleMedium;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final TextStyle getTitleSmall() {
        return this.titleSmall;
    }

    public String toString() {
        return "Typography(displayLarge=" + this.displayLarge + ", displayMedium=" + this.displayMedium + ",displaySmall=" + this.displaySmall + ", headlineLarge=" + this.headlineLarge + ", headlineMedium=" + this.headlineMedium + ", headlineSmall=" + this.headlineSmall + ", titleLarge=" + this.titleLarge + ", titleMedium=" + this.titleMedium + ", titleSmall=" + this.titleSmall + ", bodyLarge=" + this.bodyLarge + ", bodyMedium=" + this.bodyMedium + ", bodySmall=" + this.bodySmall + ", labelLarge=" + this.labelLarge + ", labelMedium=" + this.labelMedium + ", labelSmall=" + this.labelSmall + ')';
    }
}
