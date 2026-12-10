package androidx.compose.p005ui.platform;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollSource;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0000*\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\u0002\u001a\"\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0016\u0010\u0011\u001a\u00020\u0004*\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\"\u0018\u0010\u0015\u001a\u00020\u0004*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, m150671d2 = {"", "e", "(F)F", "offset", "", "f", "(F)I", "h", "(I)F", CampaignEx.JSON_KEY_AD_K, "", "consumed", "Landroidx/compose/ui/geometry/Offset;", "available", "i", "([IJ)J", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "j", "(I)I", "g", "(J)I", "scrollAxes", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class NestedScrollInteropConnectionKt {
    /* JADX INFO: renamed from: e */
    private static final float m21332e(float f3) {
        return (float) (f3 >= 0.0f ? Math.ceil(f3) : Math.floor(f3));
    }

    /* JADX INFO: renamed from: f */
    public static final int m21333f(float f3) {
        return ((int) m21332e(f3)) * (-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final int m21334g(long j3) {
        int i3 = Math.abs(Offset.m17462m(j3)) >= 0.5f ? 1 : 0;
        return Math.abs(Offset.m17463n(j3)) >= 0.5f ? i3 | 2 : i3;
    }

    /* JADX INFO: renamed from: h */
    private static final float m21335h(int i3) {
        return i3 * (-1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final long m21336i(int[] iArr, long j3) {
        return OffsetKt.m17475a(Offset.m17462m(j3) >= 0.0f ? RangesKt.m151906g(m21335h(iArr[0]), Offset.m17462m(j3)) : RangesKt.m151902c(m21335h(iArr[0]), Offset.m17462m(j3)), Offset.m17463n(j3) >= 0.0f ? RangesKt.m151906g(m21335h(iArr[1]), Offset.m17463n(j3)) : RangesKt.m151902c(m21335h(iArr[1]), Offset.m17463n(j3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final int m21337j(int i3) {
        return !NestedScrollSource.m19249e(i3, NestedScrollSource.INSTANCE.m19254b()) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final float m21338k(float f3) {
        return f3 * (-1.0f);
    }
}
