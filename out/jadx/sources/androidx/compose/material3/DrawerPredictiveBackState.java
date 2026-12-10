package androidx.compose.material3;

import androidx.compose.p005ui.util.MathHelpersKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Stable
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0003R+\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R+\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR+\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001b¨\u0006 "}, m150671d2 = {"Landroidx/compose/material3/DrawerPredictiveBackState;", "", "<init>", "()V", "", NotificationCompat.CATEGORY_PROGRESS, "", "swipeEdgeLeft", "isRtl", "maxScaleXDistanceGrow", "maxScaleXDistanceShrink", "maxScaleYDistance", "", "h", "(FZZFFF)V", "a", "<set-?>", "Landroidx/compose/runtime/MutableState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "g", "(Z)V", "swipeEdgeMatchesDrawer", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/MutableFloatState;", "()F", "e", "(F)V", "scaleXDistance", "c", "f", "scaleYDistance", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DrawerPredictiveBackState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableState swipeEdgeMatchesDrawer = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.TRUE, null, 2, null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableFloatState scaleXDistance = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableFloatState scaleYDistance = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: a */
    public final void m11653a() {
        m11659g(true);
        m11657e(0.0f);
        m11658f(0.0f);
    }

    /* JADX INFO: renamed from: b */
    public final float m11654b() {
        return this.scaleXDistance.mo15227c();
    }

    /* JADX INFO: renamed from: c */
    public final float m11655c() {
        return this.scaleYDistance.mo15227c();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m11656d() {
        return ((Boolean) this.swipeEdgeMatchesDrawer.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: e */
    public final void m11657e(float f3) {
        this.scaleXDistance.mo15325o(f3);
    }

    /* JADX INFO: renamed from: f */
    public final void m11658f(float f3) {
        this.scaleYDistance.mo15325o(f3);
    }

    /* JADX INFO: renamed from: g */
    public final void m11659g(boolean z2) {
        this.swipeEdgeMatchesDrawer.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: h */
    public final void m11660h(float progress, boolean swipeEdgeLeft, boolean isRtl, float maxScaleXDistanceGrow, float maxScaleXDistanceShrink, float maxScaleYDistance) {
        m11659g(swipeEdgeLeft != isRtl);
        if (!m11656d()) {
            maxScaleXDistanceGrow = maxScaleXDistanceShrink;
        }
        m11657e(MathHelpersKt.m23731b(0.0f, maxScaleXDistanceGrow, progress));
        m11658f(MathHelpersKt.m23731b(0.0f, maxScaleYDistance, progress));
    }
}
