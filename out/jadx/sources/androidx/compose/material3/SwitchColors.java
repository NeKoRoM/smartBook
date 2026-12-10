package androidx.compose.material3;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Immutable;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b!\b\u0007\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u0019J%\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u0019J%\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001c\u0010\u0019J\u001a\u0010\u001e\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u001b\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u001c\u0010#\u001a\u0004\b&\u0010%R\u001d\u0010\u0005\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0018\u0010#\u001a\u0004\b'\u0010%R\u001d\u0010\u0006\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b(\u0010%R\u001d\u0010\u0007\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b*\u0010%R\u001d\u0010\b\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b+\u0010#\u001a\u0004\b,\u0010%R\u001d\u0010\t\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b.\u0010%R\u001d\u0010\n\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b/\u0010#\u001a\u0004\b0\u0010%R\u001d\u0010\u000b\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b1\u0010#\u001a\u0004\b2\u0010%R\u001d\u0010\f\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b3\u0010#\u001a\u0004\b4\u0010%R\u001d\u0010\r\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b5\u0010#\u001a\u0004\b6\u0010%R\u001d\u0010\u000e\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b7\u0010#\u001a\u0004\b8\u0010%R\u001d\u0010\u000f\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b9\u0010#\u001a\u0004\b:\u0010%R\u001d\u0010\u0010\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b;\u0010#\u001a\u0004\b<\u0010%R\u001d\u0010\u0011\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b=\u0010#\u001a\u0004\b>\u0010%R\u001d\u0010\u0012\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b?\u0010#\u001a\u0004\b@\u0010%\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006A"}, m150671d2 = {"Landroidx/compose/material3/SwitchColors;", "", "Landroidx/compose/ui/graphics/Color;", "checkedThumbColor", "checkedTrackColor", "checkedBorderColor", "checkedIconColor", "uncheckedThumbColor", "uncheckedTrackColor", "uncheckedBorderColor", "uncheckedIconColor", "disabledCheckedThumbColor", "disabledCheckedTrackColor", "disabledCheckedBorderColor", "disabledCheckedIconColor", "disabledUncheckedThumbColor", "disabledUncheckedTrackColor", "disabledUncheckedBorderColor", "disabledUncheckedIconColor", "<init>", "(JJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "checked", "c", "(ZZ)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "getCheckedThumbColor-0d7_KjU", "()J", "getCheckedTrackColor-0d7_KjU", "getCheckedBorderColor-0d7_KjU", "getCheckedIconColor-0d7_KjU", "e", "getUncheckedThumbColor-0d7_KjU", "f", "getUncheckedTrackColor-0d7_KjU", "g", "getUncheckedBorderColor-0d7_KjU", "h", "getUncheckedIconColor-0d7_KjU", "i", "getDisabledCheckedThumbColor-0d7_KjU", "j", "getDisabledCheckedTrackColor-0d7_KjU", CampaignEx.JSON_KEY_AD_K, "getDisabledCheckedBorderColor-0d7_KjU", "l", "getDisabledCheckedIconColor-0d7_KjU", "m", "getDisabledUncheckedThumbColor-0d7_KjU", C13832nb.f102296q, "getDisabledUncheckedTrackColor-0d7_KjU", "o", "getDisabledUncheckedBorderColor-0d7_KjU", TtmlNode.TAG_P, "getDisabledUncheckedIconColor-0d7_KjU", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SwitchColors {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long checkedThumbColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long checkedTrackColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long checkedBorderColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long checkedIconColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long uncheckedThumbColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long uncheckedTrackColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long uncheckedBorderColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final long uncheckedIconColor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final long disabledCheckedThumbColor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final long disabledCheckedTrackColor;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final long disabledCheckedBorderColor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final long disabledCheckedIconColor;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final long disabledUncheckedThumbColor;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final long disabledUncheckedTrackColor;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final long disabledUncheckedBorderColor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final long disabledUncheckedIconColor;

    private SwitchColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18) {
        this.checkedThumbColor = j3;
        this.checkedTrackColor = j4;
        this.checkedBorderColor = j5;
        this.checkedIconColor = j6;
        this.uncheckedThumbColor = j7;
        this.uncheckedTrackColor = j8;
        this.uncheckedBorderColor = j9;
        this.uncheckedIconColor = j10;
        this.disabledCheckedThumbColor = j11;
        this.disabledCheckedTrackColor = j12;
        this.disabledCheckedBorderColor = j13;
        this.disabledCheckedIconColor = j14;
        this.disabledUncheckedThumbColor = j15;
        this.disabledUncheckedTrackColor = j16;
        this.disabledUncheckedBorderColor = j17;
        this.disabledUncheckedIconColor = j18;
    }

    public /* synthetic */ SwitchColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18);
    }

    /* JADX INFO: renamed from: a */
    public final long m12973a(boolean enabled, boolean checked) {
        if (enabled) {
            return checked ? this.checkedBorderColor : this.uncheckedBorderColor;
        }
        return checked ? this.disabledCheckedBorderColor : this.disabledUncheckedBorderColor;
    }

    /* JADX INFO: renamed from: b */
    public final long m12974b(boolean enabled, boolean checked) {
        if (enabled) {
            return checked ? this.checkedIconColor : this.uncheckedIconColor;
        }
        return checked ? this.disabledCheckedIconColor : this.disabledUncheckedIconColor;
    }

    /* JADX INFO: renamed from: c */
    public final long m12975c(boolean enabled, boolean checked) {
        if (enabled) {
            return checked ? this.checkedThumbColor : this.uncheckedThumbColor;
        }
        return checked ? this.disabledCheckedThumbColor : this.disabledUncheckedThumbColor;
    }

    /* JADX INFO: renamed from: d */
    public final long m12976d(boolean enabled, boolean checked) {
        if (enabled) {
            return checked ? this.checkedTrackColor : this.uncheckedTrackColor;
        }
        return checked ? this.disabledCheckedTrackColor : this.disabledUncheckedTrackColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof SwitchColors)) {
            return false;
        }
        SwitchColors switchColors = (SwitchColors) other;
        return Color.m17828n(this.checkedThumbColor, switchColors.checkedThumbColor) && Color.m17828n(this.checkedTrackColor, switchColors.checkedTrackColor) && Color.m17828n(this.checkedBorderColor, switchColors.checkedBorderColor) && Color.m17828n(this.checkedIconColor, switchColors.checkedIconColor) && Color.m17828n(this.uncheckedThumbColor, switchColors.uncheckedThumbColor) && Color.m17828n(this.uncheckedTrackColor, switchColors.uncheckedTrackColor) && Color.m17828n(this.uncheckedBorderColor, switchColors.uncheckedBorderColor) && Color.m17828n(this.uncheckedIconColor, switchColors.uncheckedIconColor) && Color.m17828n(this.disabledCheckedThumbColor, switchColors.disabledCheckedThumbColor) && Color.m17828n(this.disabledCheckedTrackColor, switchColors.disabledCheckedTrackColor) && Color.m17828n(this.disabledCheckedBorderColor, switchColors.disabledCheckedBorderColor) && Color.m17828n(this.disabledCheckedIconColor, switchColors.disabledCheckedIconColor) && Color.m17828n(this.disabledUncheckedThumbColor, switchColors.disabledUncheckedThumbColor) && Color.m17828n(this.disabledUncheckedTrackColor, switchColors.disabledUncheckedTrackColor) && Color.m17828n(this.disabledUncheckedBorderColor, switchColors.disabledUncheckedBorderColor) && Color.m17828n(this.disabledUncheckedIconColor, switchColors.disabledUncheckedIconColor);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((Color.m17834t(this.checkedThumbColor) * 31) + Color.m17834t(this.checkedTrackColor)) * 31) + Color.m17834t(this.checkedBorderColor)) * 31) + Color.m17834t(this.checkedIconColor)) * 31) + Color.m17834t(this.uncheckedThumbColor)) * 31) + Color.m17834t(this.uncheckedTrackColor)) * 31) + Color.m17834t(this.uncheckedBorderColor)) * 31) + Color.m17834t(this.uncheckedIconColor)) * 31) + Color.m17834t(this.disabledCheckedThumbColor)) * 31) + Color.m17834t(this.disabledCheckedTrackColor)) * 31) + Color.m17834t(this.disabledCheckedBorderColor)) * 31) + Color.m17834t(this.disabledCheckedIconColor)) * 31) + Color.m17834t(this.disabledUncheckedThumbColor)) * 31) + Color.m17834t(this.disabledUncheckedTrackColor)) * 31) + Color.m17834t(this.disabledUncheckedBorderColor)) * 31) + Color.m17834t(this.disabledUncheckedIconColor);
    }
}
