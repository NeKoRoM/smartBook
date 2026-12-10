package androidx.compose.material3;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Immutable;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0015J%\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u001a\u0010\u001a\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b\"\u0010!R\u001d\u0010\u0005\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b#\u0010!R\u001d\u0010\u0006\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!R\u001d\u0010\u0007\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!R\u001d\u0010\b\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b)\u0010!R\u001d\u0010\t\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!R\u001d\u0010\n\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b,\u0010\u001f\u001a\u0004\b-\u0010!R\u001d\u0010\u000b\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b.\u0010\u001f\u001a\u0004\b/\u0010!R\u001d\u0010\f\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b0\u0010\u001f\u001a\u0004\b1\u0010!R\u001d\u0010\r\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b2\u0010\u001f\u001a\u0004\b3\u0010!R\u001d\u0010\u000e\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b4\u0010\u001f\u001a\u0004\b5\u0010!\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00066"}, m150671d2 = {"Landroidx/compose/material3/SegmentedButtonColors;", "", "Landroidx/compose/ui/graphics/Color;", "activeContainerColor", "activeContentColor", "activeBorderColor", "inactiveContainerColor", "inactiveContentColor", "inactiveBorderColor", "disabledActiveContainerColor", "disabledActiveContentColor", "disabledActiveBorderColor", "disabledInactiveContainerColor", "disabledInactiveContentColor", "disabledInactiveBorderColor", "<init>", "(JJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "a", "(ZZ)J", "checked", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "getActiveContainerColor-0d7_KjU", "()J", "getActiveContentColor-0d7_KjU", "getActiveBorderColor-0d7_KjU", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getInactiveContainerColor-0d7_KjU", "e", "getInactiveContentColor-0d7_KjU", "f", "getInactiveBorderColor-0d7_KjU", "g", "getDisabledActiveContainerColor-0d7_KjU", "h", "getDisabledActiveContentColor-0d7_KjU", "i", "getDisabledActiveBorderColor-0d7_KjU", "j", "getDisabledInactiveContainerColor-0d7_KjU", CampaignEx.JSON_KEY_AD_K, "getDisabledInactiveContentColor-0d7_KjU", "l", "getDisabledInactiveBorderColor-0d7_KjU", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SegmentedButtonColors {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long activeContainerColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long activeContentColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long activeBorderColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long inactiveContainerColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long inactiveContentColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long inactiveBorderColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long disabledActiveContainerColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final long disabledActiveContentColor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final long disabledActiveBorderColor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final long disabledInactiveContainerColor;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final long disabledInactiveContentColor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final long disabledInactiveBorderColor;

    private SegmentedButtonColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14) {
        this.activeContainerColor = j3;
        this.activeContentColor = j4;
        this.activeBorderColor = j5;
        this.inactiveContainerColor = j6;
        this.inactiveContentColor = j7;
        this.inactiveBorderColor = j8;
        this.disabledActiveContainerColor = j9;
        this.disabledActiveContentColor = j10;
        this.disabledActiveBorderColor = j11;
        this.disabledInactiveContainerColor = j12;
        this.disabledInactiveContentColor = j13;
        this.disabledInactiveBorderColor = j14;
    }

    public /* synthetic */ SegmentedButtonColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14);
    }

    /* JADX INFO: renamed from: a */
    public final long m12617a(boolean enabled, boolean active) {
        if (enabled && active) {
            return this.activeBorderColor;
        }
        if (!enabled || active) {
            return (enabled || !active) ? this.disabledInactiveBorderColor : this.disabledActiveBorderColor;
        }
        return this.inactiveBorderColor;
    }

    /* JADX INFO: renamed from: b */
    public final long m12618b(boolean enabled, boolean active) {
        if (enabled && active) {
            return this.activeContainerColor;
        }
        if (!enabled || active) {
            return (enabled || !active) ? this.disabledInactiveContainerColor : this.disabledActiveContainerColor;
        }
        return this.inactiveContainerColor;
    }

    /* JADX INFO: renamed from: c */
    public final long m12619c(boolean enabled, boolean checked) {
        if (enabled && checked) {
            return this.activeContentColor;
        }
        if (!enabled || checked) {
            return (enabled || !checked) ? this.disabledInactiveContentColor : this.disabledActiveContentColor;
        }
        return this.inactiveContentColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || SegmentedButtonColors.class != other.getClass()) {
            return false;
        }
        SegmentedButtonColors segmentedButtonColors = (SegmentedButtonColors) other;
        return Color.m17828n(this.activeBorderColor, segmentedButtonColors.activeBorderColor) && Color.m17828n(this.activeContentColor, segmentedButtonColors.activeContentColor) && Color.m17828n(this.activeContainerColor, segmentedButtonColors.activeContainerColor) && Color.m17828n(this.inactiveBorderColor, segmentedButtonColors.inactiveBorderColor) && Color.m17828n(this.inactiveContentColor, segmentedButtonColors.inactiveContentColor) && Color.m17828n(this.inactiveContainerColor, segmentedButtonColors.inactiveContainerColor) && Color.m17828n(this.disabledActiveBorderColor, segmentedButtonColors.disabledActiveBorderColor) && Color.m17828n(this.disabledActiveContentColor, segmentedButtonColors.disabledActiveContentColor) && Color.m17828n(this.disabledActiveContainerColor, segmentedButtonColors.disabledActiveContainerColor) && Color.m17828n(this.disabledInactiveBorderColor, segmentedButtonColors.disabledInactiveBorderColor) && Color.m17828n(this.disabledInactiveContentColor, segmentedButtonColors.disabledInactiveContentColor) && Color.m17828n(this.disabledInactiveContainerColor, segmentedButtonColors.disabledInactiveContainerColor);
    }

    public int hashCode() {
        return (((((((((((((((((((((Color.m17834t(this.activeBorderColor) * 31) + Color.m17834t(this.activeContentColor)) * 31) + Color.m17834t(this.activeContainerColor)) * 31) + Color.m17834t(this.inactiveBorderColor)) * 31) + Color.m17834t(this.inactiveContentColor)) * 31) + Color.m17834t(this.inactiveContainerColor)) * 31) + Color.m17834t(this.disabledActiveBorderColor)) * 31) + Color.m17834t(this.disabledActiveContentColor)) * 31) + Color.m17834t(this.disabledActiveContainerColor)) * 31) + Color.m17834t(this.disabledInactiveBorderColor)) * 31) + Color.m17834t(this.disabledInactiveContentColor)) * 31) + Color.m17834t(this.disabledInactiveContainerColor);
    }
}
