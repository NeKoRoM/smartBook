package com.kursx.smartbook.p225ui;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.runtime.Immutable;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.impl.C23480G2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\bq\b\u0017\u0018\u00002\u00020\u0001Bµ\u0003\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0002\u0012\b\b\u0002\u0010 \u001a\u00020\u0002\u0012\b\b\u0002\u0010!\u001a\u00020\u0002\u0012\b\b\u0002\u0010\"\u001a\u00020\u0002\u0012\b\b\u0002\u0010#\u001a\u00020\u0002\u0012\b\b\u0002\u0010$\u001a\u00020\u0002\u0012\b\b\u0002\u0010%\u001a\u00020\u0002\u0012\b\b\u0002\u0010&\u001a\u00020\u0002\u0012\b\b\u0002\u0010'\u001a\u00020\u0002\u0012\b\b\u0002\u0010(\u001a\u00020\u0002\u0012\b\b\u0002\u0010)\u001a\u00020\u0002\u0012\b\b\u0002\u0010*\u001a\u00020\u0002\u0012\b\b\u0002\u0010+\u001a\u00020\u0002\u0012\b\b\u0002\u0010,\u001a\u00020\u0002\u0012\b\b\u0002\u0010-\u001a\u00020\u0002¢\u0006\u0004\b.\u0010/R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b5\u00103R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b7\u00103R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00101\u001a\u0004\b9\u00103R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u00101\u001a\u0004\b;\u00103R\u001a\u0010\b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u00101\u001a\u0004\b4\u00103R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u00101\u001a\u0004\b0\u00103R\u001a\u0010\n\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u00101\u001a\u0004\b?\u00103R\u001a\u0010\u000b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u00101\u001a\u0004\bA\u00103R\u001a\u0010\f\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u00101\u001a\u0004\bC\u00103R\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bD\u00101\u001a\u0004\bE\u00103R\u001a\u0010\u000e\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bF\u00101\u001a\u0004\bG\u00103R\u001a\u0010\u000f\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u00101\u001a\u0004\bI\u00103R\u001a\u0010\u0010\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u00101\u001a\u0004\bK\u00103R\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u00101\u001a\u0004\bM\u00103R\u001a\u0010\u0012\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u00101\u001a\u0004\bO\u00103R\u001a\u0010\u0013\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u00101\u001a\u0004\bQ\u00103R\u001a\u0010\u0014\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u00101\u001a\u0004\bS\u00103R\u001a\u0010\u0015\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u00101\u001a\u0004\bT\u00103R\u001a\u0010\u0016\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u00101\u001a\u0004\bB\u00103R\u001a\u0010\u0017\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u00101\u001a\u0004\bP\u00103R\u001a\u0010\u0018\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u00101\u001a\u0004\bJ\u00103R\u001a\u0010\u0019\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bW\u00101\u001a\u0004\b6\u00103R\u001a\u0010\u001a\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bX\u00101\u001a\u0004\b@\u00103R\u001a\u0010\u001b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u00101\u001a\u0004\bR\u00103R\u001a\u0010\u001c\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bZ\u00101\u001a\u0004\bD\u00103R\u001a\u0010\u001d\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u00101\u001a\u0004\b:\u00103R\u001a\u0010\u001e\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\\\u00101\u001a\u0004\bF\u00103R\u001a\u0010\u001f\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u00101\u001a\u0004\b^\u00103R\u001a\u0010 \u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u00101\u001a\u0004\bN\u00103R\u001a\u0010!\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b`\u00101\u001a\u0004\ba\u00103R\u001a\u0010\"\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bb\u00101\u001a\u0004\bc\u00103R\u001a\u0010#\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bd\u00101\u001a\u0004\be\u00103R\u001a\u0010$\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bf\u00101\u001a\u0004\b<\u00103R\u001a\u0010%\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bg\u00101\u001a\u0004\bh\u00103R\u001a\u0010&\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00101\u001a\u0004\b=\u00103R\u001a\u0010'\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bi\u00101\u001a\u0004\bj\u00103R\u001a\u0010(\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bk\u00101\u001a\u0004\b8\u00103R\u001a\u0010)\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bl\u00101\u001a\u0004\bm\u00103R\u001a\u0010*\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bn\u00101\u001a\u0004\bL\u00103R\u001a\u0010+\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bo\u00101\u001a\u0004\bp\u00103R\u001a\u0010,\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bq\u00101\u001a\u0004\bH\u00103R\u001a\u0010-\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\br\u00101\u001a\u0004\b>\u00103¨\u0006s"}, m150671d2 = {"Lcom/kursx/smartbook/ui/Colors;", "", "Landroidx/compose/ui/graphics/Color;", "white", "black", "color1", "lightBackground", "color2", C23480G2.f163257g, "actionBar", "color3", "color4", "color5", "color6", "color7", "color8", "color9", "color10", "themeColor", "transparentThemeColor", "lightGrey", "grayBackground", "gray", "strongGray", "orange", "blackTextColor", "figmaText", "strongGrayTextColor", "grayTextColor", "buttonsGrayColor", "line", "figmaSecondColor", "spinner", "statusBar", "antiActionBar", "antiBackground", "dialogBackground", "buttonBorder", "emptyButtonBackground", "cardViewBackground", "buttonText", "comparingTranslatorBackground", "softLine", "headerBackground", "menuButtonColor", "figmaInactiveIcons", "<init>", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "J", "getWhite-0d7_KjU", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getBlack-0d7_KjU", "c", "getColor1-0d7_KjU", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getLightBackground-0d7_KjU", "e", "getColor2-0d7_KjU", "f", "g", "h", "getColor3-0d7_KjU", "i", "getColor4-0d7_KjU", "j", "getColor5-0d7_KjU", CampaignEx.JSON_KEY_AD_K, "getColor6-0d7_KjU", "l", "getColor7-0d7_KjU", "m", "getColor8-0d7_KjU", C13832nb.f102296q, "getColor9-0d7_KjU", "o", "getColor10-0d7_KjU", TtmlNode.TAG_P, "s", CampaignEx.JSON_KEY_AD_Q, "t", "r", "getLightGrey-0d7_KjU", "getGrayBackground-0d7_KjU", "u", "v", "w", "x", "y", "z", "A", "B", "C", "getFigmaSecondColor-0d7_KjU", "D", "E", "getStatusBar-0d7_KjU", "F", "getAntiActionBar-0d7_KjU", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "getAntiBackground-0d7_KjU", "H", "I", "getButtonBorder-0d7_KjU", "K", "getCardViewBackground-0d7_KjU", "L", "M", "getComparingTranslatorBackground-0d7_KjU", "N", "O", "getHeaderBackground-0d7_KjU", "P", "Q", "ui_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public class Colors {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final long buttonsGrayColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final long line;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final long figmaSecondColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final long spinner;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final long statusBar;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final long antiActionBar;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final long antiBackground;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final long dialogBackground;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final long buttonBorder;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final long emptyButtonBackground;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final long cardViewBackground;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final long buttonText;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final long comparingTranslatorBackground;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final long softLine;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final long headerBackground;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final long menuButtonColor;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final long figmaInactiveIcons;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long white;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long black;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long color1;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long lightBackground;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long color2;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long background;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long actionBar;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final long color3;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final long color4;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final long color5;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final long color6;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final long color7;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final long color8;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final long color9;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final long color10;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final long themeColor;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final long transparentThemeColor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final long lightGrey;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final long grayBackground;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final long gray;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final long strongGray;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final long orange;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final long blackTextColor;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final long figmaText;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final long strongGrayTextColor;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final long grayTextColor;

    private Colors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45) {
        this.white = j3;
        this.black = j4;
        this.color1 = j5;
        this.lightBackground = j6;
        this.color2 = j7;
        this.background = j8;
        this.actionBar = j9;
        this.color3 = j10;
        this.color4 = j11;
        this.color5 = j12;
        this.color6 = j13;
        this.color7 = j14;
        this.color8 = j15;
        this.color9 = j16;
        this.color10 = j17;
        this.themeColor = j18;
        this.transparentThemeColor = j19;
        this.lightGrey = j20;
        this.grayBackground = j21;
        this.gray = j22;
        this.strongGray = j23;
        this.orange = j24;
        this.blackTextColor = j25;
        this.figmaText = j26;
        this.strongGrayTextColor = j27;
        this.grayTextColor = j28;
        this.buttonsGrayColor = j29;
        this.line = j30;
        this.figmaSecondColor = j31;
        this.spinner = j32;
        this.statusBar = j33;
        this.antiActionBar = j34;
        this.antiBackground = j35;
        this.dialogBackground = j36;
        this.buttonBorder = j37;
        this.emptyButtonBackground = j38;
        this.cardViewBackground = j39;
        this.buttonText = j40;
        this.comparingTranslatorBackground = j41;
        this.softLine = j42;
        this.headerBackground = j43;
        this.menuButtonColor = j44;
        this.figmaInactiveIcons = j45;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Colors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        long jM17843g = (i3 & 1) != 0 ? Color.INSTANCE.m17843g() : j3;
        long jM17837a = (i3 & 2) != 0 ? Color.INSTANCE.m17837a() : j4;
        long j46 = (i3 & 4) != 0 ? jM17843g : j5;
        long jM17850d = (i3 & 8) != 0 ? ColorKt.m17850d(4294638330L) : j6;
        long j47 = (i3 & 16) != 0 ? jM17850d : j7;
        long j48 = (i3 & 32) != 0 ? jM17843g : j8;
        long j49 = (i3 & 64) != 0 ? j48 : j9;
        long j50 = (i3 & 128) != 0 ? j49 : j10;
        long jM17850d2 = (i3 & 256) != 0 ? ColorKt.m17850d(4294638330L) : j11;
        long jM17850d3 = (i3 & 512) != 0 ? ColorKt.m17850d(4294506744L) : j12;
        long jM17850d4 = (i3 & 1024) != 0 ? ColorKt.m17850d(4285756275L) : j13;
        long j51 = (i3 & C13781a.f101803n) != 0 ? jM17837a : j14;
        long j52 = (i3 & 4096) != 0 ? jM17837a : j15;
        long j53 = (i3 & Segment.SIZE) != 0 ? jM17837a : j16;
        long jM17850d5 = (i3 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? ColorKt.m17850d(4280887593L) : j17;
        long jM17850d6 = (32768 & i3) != 0 ? ColorKt.m17850d(4281898993L) : j18;
        long jM17848b = (65536 & i3) != 0 ? ColorKt.m17848b(439916529) : j19;
        long jM17850d7 = (131072 & i3) != 0 ? ColorKt.m17850d(4293848814L) : j20;
        long jM17850d8 = (262144 & i3) != 0 ? ColorKt.m17850d(4294506744L) : j21;
        long jM17850d9 = (524288 & i3) != 0 ? ColorKt.m17850d(4290822336L) : j22;
        long j54 = (1048576 & i3) != 0 ? jM17850d4 : j23;
        long jM17850d10 = (2097152 & i3) != 0 ? ColorKt.m17850d(4294687749L) : j24;
        long jM17850d11 = (4194304 & i3) != 0 ? ColorKt.m17850d(4280427042L) : j25;
        long jM17850d12 = (8388608 & i3) != 0 ? ColorKt.m17850d(4284045657L) : j26;
        this(jM17843g, jM17837a, j46, jM17850d, j47, j48, j49, j50, jM17850d2, jM17850d3, jM17850d4, j51, j52, j53, jM17850d5, jM17850d6, jM17848b, jM17850d7, jM17850d8, jM17850d9, j54, jM17850d10, jM17850d11, jM17850d12, (16777216 & i3) != 0 ? jM17850d12 : j27, (33554432 & i3) != 0 ? ColorKt.m17850d(4286680215L) : j28, (67108864 & i3) != 0 ? ColorKt.m17850d(4287667113L) : j29, (134217728 & i3) != 0 ? ColorKt.m17850d(4292467161L) : j30, (268435456 & i3) != 0 ? ColorKt.m17850d(4287927444L) : j31, (536870912 & i3) != 0 ? ColorKt.m17850d(4294112245L) : j32, (1073741824 & i3) != 0 ? ColorKt.m17850d(4291348680L) : j33, (i3 & Integer.MIN_VALUE) != 0 ? ColorKt.m17850d(4280887593L) : j34, (i4 & 1) != 0 ? jM17837a : j35, (i4 & 2) != 0 ? jM17850d : j36, (i4 & 4) != 0 ? jM17850d6 : j37, (i4 & 8) != 0 ? jM17843g : j38, (i4 & 16) != 0 ? jM17843g : j39, (i4 & 32) != 0 ? jM17850d6 : j40, (i4 & 64) != 0 ? ColorKt.m17850d(4294506744L) : j41, (i4 & 128) != 0 ? ColorKt.m17850d(4294046193L) : j42, (i4 & 256) != 0 ? j49 : j43, (i4 & 512) != 0 ? ColorKt.m17850d(4291085508L) : j44, (i4 & 1024) != 0 ? ColorKt.m17850d(4288258733L) : j45, null);
    }

    public /* synthetic */ Colors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j40, j41, j42, j43, j44, j45);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getActionBar() {
        return this.actionBar;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public long getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public long getBlackTextColor() {
        return this.blackTextColor;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public long getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getButtonsGrayColor() {
        return this.buttonsGrayColor;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public long getDialogBackground() {
        return this.dialogBackground;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public long getEmptyButtonBackground() {
        return this.emptyButtonBackground;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public long getFigmaInactiveIcons() {
        return this.figmaInactiveIcons;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public long getFigmaText() {
        return this.figmaText;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public long getGray() {
        return this.gray;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public long getGrayTextColor() {
        return this.grayTextColor;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public long getLine() {
        return this.line;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public long getMenuButtonColor() {
        return this.menuButtonColor;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public long getOrange() {
        return this.orange;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public long getSoftLine() {
        return this.softLine;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public long getSpinner() {
        return this.spinner;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public long getStrongGray() {
        return this.strongGray;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public long getStrongGrayTextColor() {
        return this.strongGrayTextColor;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public long getThemeColor() {
        return this.themeColor;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public long getTransparentThemeColor() {
        return this.transparentThemeColor;
    }
}
