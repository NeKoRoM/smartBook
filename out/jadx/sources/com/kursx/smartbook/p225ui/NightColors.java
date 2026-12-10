package com.kursx.smartbook.p225ui;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.runtime.Immutable;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.drive.DriveFile;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.impl.C23480G2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\bq\b\u0007\u0018\u00002\u00020\u0001Bï\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0002\u0012\b\b\u0002\u0010 \u001a\u00020\u0002\u0012\b\b\u0002\u0010!\u001a\u00020\u0002\u0012\b\b\u0002\u0010\"\u001a\u00020\u0002\u0012\b\b\u0002\u0010#\u001a\u00020\u0002\u0012\b\b\u0002\u0010$\u001a\u00020\u0002\u0012\b\b\u0002\u0010%\u001a\u00020\u0002\u0012\b\b\u0002\u0010&\u001a\u00020\u0002¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010*\u001a\u0004\b2\u0010,R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u0010*\u001a\u0004\b4\u0010,R\u001a\u0010\b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u0010*\u001a\u0004\b6\u0010,R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u0010*\u001a\u0004\b8\u0010,R\u001a\u0010\n\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010*\u001a\u0004\b:\u0010,R\u001a\u0010\u000b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010*\u001a\u0004\b<\u0010,R\u001a\u0010\f\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010*\u001a\u0004\b>\u0010,R\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010*\u001a\u0004\b@\u0010,R\u001a\u0010\u000e\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010*\u001a\u0004\bB\u0010,R\u001a\u0010\u000f\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010*\u001a\u0004\bD\u0010,R\u001a\u0010\u0010\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010*\u001a\u0004\bF\u0010,R\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010*\u001a\u0004\bH\u0010,R\u001a\u0010\u0012\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010*\u001a\u0004\bJ\u0010,R\u001a\u0010\u0013\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010*\u001a\u0004\bL\u0010,R\u001a\u0010\u0014\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010*\u001a\u0004\bN\u0010,R\u001a\u0010\u0015\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u0010*\u001a\u0004\bP\u0010,R\u001a\u0010\u0016\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u0010*\u001a\u0004\bR\u0010,R\u001a\u0010\u0017\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010*\u001a\u0004\bT\u0010,R\u001a\u0010\u0018\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u0010*\u001a\u0004\bV\u0010,R\u001a\u0010\u0019\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bW\u0010*\u001a\u0004\bX\u0010,R\u001a\u0010\u001a\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010*\u001a\u0004\bZ\u0010,R\u001a\u0010\u001b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010*\u001a\u0004\b\\\u0010,R\u001a\u0010\u001c\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010*\u001a\u0004\b^\u0010,R\u001a\u0010\u001d\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010*\u001a\u0004\b`\u0010,R\u001a\u0010\u001e\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\ba\u0010*\u001a\u0004\bb\u0010,R\u001a\u0010\u001f\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bc\u0010*\u001a\u0004\bd\u0010,R\u001a\u0010 \u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\be\u0010*\u001a\u0004\bf\u0010,R\u001a\u0010!\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bg\u0010*\u001a\u0004\bh\u0010,R\u001a\u0010\"\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bi\u0010*\u001a\u0004\bj\u0010,R\u001a\u0010#\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bk\u0010*\u001a\u0004\bl\u0010,R\u001a\u0010$\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bm\u0010*\u001a\u0004\bn\u0010,R\u001a\u0010%\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bo\u0010*\u001a\u0004\bp\u0010,R\u001a\u0010&\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bq\u0010*\u001a\u0004\br\u0010,¨\u0006s"}, m150671d2 = {"Lcom/kursx/smartbook/ui/NightColors;", "Lcom/kursx/smartbook/ui/Colors;", "Landroidx/compose/ui/graphics/Color;", "black", "white", "color1", "color2", "color3", "color4", "color5", "color6", "color7", "color8", "color9", "color10", "strongGray", "gray", "lightGrey", "grayBackground", "lightBackground", "headerBackground", "dialogBackground", "antiBackground", "strongGrayTextColor", "grayTextColor", C23480G2.f163257g, "statusBar", "actionBar", "antiActionBar", "blackTextColor", "buttonBorder", "emptyButtonBackground", "cardViewBackground", "buttonText", "spinner", "comparingTranslatorBackground", "line", "softLine", "themeColor", "<init>", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "R", "J", "getBlack-0d7_KjU", "()J", "S", "getWhite-0d7_KjU", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "getColor1-0d7_KjU", "U", "getColor2-0d7_KjU", "V", "getColor3-0d7_KjU", "W", "getColor4-0d7_KjU", "X", "getColor5-0d7_KjU", "Y", "getColor6-0d7_KjU", "Z", "getColor7-0d7_KjU", "a0", "getColor8-0d7_KjU", "b0", "getColor9-0d7_KjU", "c0", "getColor10-0d7_KjU", "d0", CampaignEx.JSON_KEY_AD_Q, "e0", "j", "f0", "getLightGrey-0d7_KjU", "g0", "getGrayBackground-0d7_KjU", "h0", "getLightBackground-0d7_KjU", "i0", "getHeaderBackground-0d7_KjU", "j0", "f", "k0", "getAntiBackground-0d7_KjU", "l0", "r", "m0", CampaignEx.JSON_KEY_AD_K, "n0", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "o0", "getStatusBar-0d7_KjU", "p0", "a", "q0", "getAntiActionBar-0d7_KjU", "r0", "c", "s0", "getButtonBorder-0d7_KjU", "t0", "g", "u0", "getCardViewBackground-0d7_KjU", "v0", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "w0", TtmlNode.TAG_P, "x0", "getComparingTranslatorBackground-0d7_KjU", "y0", "l", "z0", "o", "A0", "s", "ui_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class NightColors extends Colors {

    /* JADX INFO: renamed from: A0, reason: from kotlin metadata */
    private final long themeColor;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private final long black;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private final long white;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private final long color1;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private final long color2;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final long color3;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final long color4;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final long color5;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final long color6;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final long color7;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    private final long color8;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    private final long color9;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    private final long color10;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    private final long strongGray;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    private final long gray;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    private final long lightGrey;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    private final long grayBackground;

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    private final long lightBackground;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private final long headerBackground;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    private final long dialogBackground;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    private final long antiBackground;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    private final long strongGrayTextColor;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    private final long grayTextColor;

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    private final long background;

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    private final long statusBar;

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    private final long actionBar;

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
    private final long antiActionBar;

    /* JADX INFO: renamed from: r0, reason: from kotlin metadata */
    private final long blackTextColor;

    /* JADX INFO: renamed from: s0, reason: from kotlin metadata */
    private final long buttonBorder;

    /* JADX INFO: renamed from: t0, reason: from kotlin metadata */
    private final long emptyButtonBackground;

    /* JADX INFO: renamed from: u0, reason: from kotlin metadata */
    private final long cardViewBackground;

    /* JADX INFO: renamed from: v0, reason: from kotlin metadata */
    private final long buttonText;

    /* JADX INFO: renamed from: w0, reason: from kotlin metadata */
    private final long spinner;

    /* JADX INFO: renamed from: x0, reason: from kotlin metadata */
    private final long comparingTranslatorBackground;

    /* JADX INFO: renamed from: y0, reason: from kotlin metadata */
    private final long line;

    /* JADX INFO: renamed from: z0, reason: from kotlin metadata */
    private final long softLine;

    private NightColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38) {
        super(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 2047, null);
        this.black = j3;
        this.white = j4;
        this.color1 = j5;
        this.color2 = j6;
        this.color3 = j7;
        this.color4 = j8;
        this.color5 = j9;
        this.color6 = j10;
        this.color7 = j11;
        this.color8 = j12;
        this.color9 = j13;
        this.color10 = j14;
        this.strongGray = j15;
        this.gray = j16;
        this.lightGrey = j17;
        this.grayBackground = j18;
        this.lightBackground = j19;
        this.headerBackground = j20;
        this.dialogBackground = j21;
        this.antiBackground = j22;
        this.strongGrayTextColor = j23;
        this.grayTextColor = j24;
        this.background = j25;
        this.statusBar = j26;
        this.actionBar = j27;
        this.antiActionBar = j28;
        this.blackTextColor = j29;
        this.buttonBorder = j30;
        this.emptyButtonBackground = j31;
        this.cardViewBackground = j32;
        this.buttonText = j33;
        this.spinner = j34;
        this.comparingTranslatorBackground = j35;
        this.line = j36;
        this.softLine = j37;
        this.themeColor = j38;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ NightColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        long jM17837a = (i3 & 1) != 0 ? Color.INSTANCE.m17837a() : j3;
        long jM17843g = (i3 & 2) != 0 ? Color.INSTANCE.m17843g() : j4;
        long j39 = (i3 & 4) != 0 ? jM17837a : j5;
        long jM17850d = (i3 & 8) != 0 ? ColorKt.m17850d(4279834905L) : j6;
        long jM17850d2 = (i3 & 16) != 0 ? ColorKt.m17850d(4280492835L) : j7;
        long jM17850d3 = (i3 & 32) != 0 ? ColorKt.m17850d(4281150765L) : j8;
        long jM17850d4 = (i3 & 64) != 0 ? ColorKt.m17850d(4281808695L) : j9;
        long jM17850d5 = (i3 & 128) != 0 ? ColorKt.m17850d(4283124555L) : j10;
        long jM17850d6 = (i3 & 256) != 0 ? ColorKt.m17850d(4283782485L) : j11;
        long jM17850d7 = (i3 & 512) != 0 ? ColorKt.m17850d(4284440415L) : j12;
        long jM17850d8 = (i3 & 1024) != 0 ? ColorKt.m17850d(4293651435L) : j13;
        long jM17850d9 = (i3 & C13781a.f101803n) != 0 ? ColorKt.m17850d(4293980400L) : j14;
        long j40 = (i3 & 4096) != 0 ? jM17850d5 : j15;
        long j41 = (i3 & Segment.SIZE) != 0 ? jM17850d7 : j16;
        long j42 = (i3 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? jM17850d8 : j17;
        long j43 = (i3 & 32768) != 0 ? jM17850d4 : j18;
        long j44 = (i3 & 65536) != 0 ? jM17850d3 : j19;
        long j45 = (i3 & 131072) != 0 ? j39 : j20;
        long j46 = (i3 & 262144) != 0 ? jM17850d : j21;
        long j47 = (i3 & 524288) != 0 ? jM17843g : j22;
        long j48 = (i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? j47 : j23;
        long j49 = (i3 & 2097152) != 0 ? j42 : j24;
        long j50 = (i3 & 4194304) != 0 ? jM17837a : j25;
        long j51 = (i3 & 8388608) != 0 ? jM17837a : j26;
        long j52 = (i3 & 16777216) != 0 ? j50 : j27;
        long j53 = (i3 & 33554432) != 0 ? jM17850d9 : j28;
        long j54 = (i3 & 67108864) != 0 ? j47 : j29;
        long j55 = (i3 & 134217728) != 0 ? j43 : j30;
        long j56 = (i3 & DriveFile.MODE_READ_ONLY) != 0 ? j43 : j31;
        long j57 = (i3 & DriveFile.MODE_WRITE_ONLY) != 0 ? j43 : j32;
        long j58 = (i3 & 1073741824) != 0 ? jM17850d8 : j33;
        long j59 = (i3 & Integer.MIN_VALUE) != 0 ? j43 : j34;
        long j60 = (i4 & 1) != 0 ? j45 : j35;
        long j61 = (i4 & 2) != 0 ? jM17850d6 : j36;
        this(jM17837a, jM17843g, j39, jM17850d, jM17850d2, jM17850d3, jM17850d4, jM17850d5, jM17850d6, jM17850d7, jM17850d8, jM17850d9, j40, j41, j42, j43, j44, j45, j46, j47, j48, j49, j50, j51, j52, j53, j54, j55, j56, j57, j58, j59, j60, j61, (i4 & 4) != 0 ? j61 : j37, (i4 & 8) != 0 ? ColorKt.m17850d(4285375187L) : j38, null);
    }

    public /* synthetic */ NightColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38);
    }

    @Override // com.kursx.smartbook.p225ui.Colors
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getActionBar() {
        return this.actionBar;
    }

    @Override // com.kursx.smartbook.p225ui.Colors
    /* JADX INFO: renamed from: b, reason: from getter */
    public long getBackground() {
        return this.background;
    }

    @Override // com.kursx.smartbook.p225ui.Colors
    /* JADX INFO: renamed from: c, reason: from getter */
    public long getBlackTextColor() {
        return this.blackTextColor;
    }

    @Override // com.kursx.smartbook.p225ui.Colors
    /* JADX INFO: renamed from: d, reason: from getter */
    public long getButtonText() {
        return this.buttonText;
    }

    @Override // com.kursx.smartbook.p225ui.Colors
    /* JADX INFO: renamed from: f, reason: from getter */
    public long getDialogBackground() {
        return this.dialogBackground;
    }

    @Override // com.kursx.smartbook.p225ui.Colors
    /* JADX INFO: renamed from: g, reason: from getter */
    public long getEmptyButtonBackground() {
        return this.emptyButtonBackground;
    }

    @Override // com.kursx.smartbook.p225ui.Colors
    /* JADX INFO: renamed from: j, reason: from getter */
    public long getGray() {
        return this.gray;
    }

    @Override // com.kursx.smartbook.p225ui.Colors
    /* JADX INFO: renamed from: k, reason: from getter */
    public long getGrayTextColor() {
        return this.grayTextColor;
    }

    @Override // com.kursx.smartbook.p225ui.Colors
    /* JADX INFO: renamed from: l, reason: from getter */
    public long getLine() {
        return this.line;
    }

    @Override // com.kursx.smartbook.p225ui.Colors
    /* JADX INFO: renamed from: o, reason: from getter */
    public long getSoftLine() {
        return this.softLine;
    }

    @Override // com.kursx.smartbook.p225ui.Colors
    /* JADX INFO: renamed from: p, reason: from getter */
    public long getSpinner() {
        return this.spinner;
    }

    @Override // com.kursx.smartbook.p225ui.Colors
    /* JADX INFO: renamed from: q, reason: from getter */
    public long getStrongGray() {
        return this.strongGray;
    }

    @Override // com.kursx.smartbook.p225ui.Colors
    /* JADX INFO: renamed from: r, reason: from getter */
    public long getStrongGrayTextColor() {
        return this.strongGrayTextColor;
    }

    @Override // com.kursx.smartbook.p225ui.Colors
    /* JADX INFO: renamed from: s, reason: from getter */
    public long getThemeColor() {
        return this.themeColor;
    }
}
