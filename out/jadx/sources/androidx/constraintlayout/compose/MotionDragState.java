package androidx.constraintlayout.compose;

import androidx.compose.animation.AbstractC0536a;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.unit.Velocity;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0080\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019R\u001d\u0010\u0007\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, m150671d2 = {"Landroidx/constraintlayout/compose/MotionDragState;", "", "", "isDragging", "Landroidx/compose/ui/geometry/Offset;", "dragAmount", "Landroidx/compose/ui/unit/Velocity;", "velocity", "<init>", "(ZJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "c", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class MotionDragState {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean isDragging;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final long dragAmount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final long velocity;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, m150671d2 = {"Landroidx/constraintlayout/compose/MotionDragState$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/geometry/Offset;", "dragAmount", "Landroidx/constraintlayout/compose/MotionDragState;", "a", "(J)Landroidx/constraintlayout/compose/MotionDragState;", "Landroidx/compose/ui/unit/Velocity;", "velocity", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final MotionDragState m24180a(long dragAmount) {
            return new MotionDragState(true, dragAmount, Velocity.INSTANCE.m23699a(), null);
        }

        /* JADX INFO: renamed from: b */
        public final MotionDragState m24181b(long velocity) {
            return new MotionDragState(false, Offset.INSTANCE.m17473b(), velocity, null);
        }
    }

    private MotionDragState(boolean z2, long j3, long j4) {
        this.isDragging = z2;
        this.dragAmount = j3;
        this.velocity = j4;
    }

    public /* synthetic */ MotionDragState(boolean z2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, j3, j4);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getDragAmount() {
        return this.dragAmount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getVelocity() {
        return this.velocity;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsDragging() {
        return this.isDragging;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MotionDragState)) {
            return false;
        }
        MotionDragState motionDragState = (MotionDragState) other;
        return this.isDragging == motionDragState.isDragging && Offset.m17459j(this.dragAmount, motionDragState.dragAmount) && Velocity.m23690g(this.velocity, motionDragState.velocity);
    }

    public int hashCode() {
        return (((AbstractC0536a.m3176a(this.isDragging) * 31) + Offset.m17464o(this.dragAmount)) * 31) + Velocity.m23693j(this.velocity);
    }

    public String toString() {
        return "MotionDragState(isDragging=" + this.isDragging + ", dragAmount=" + ((Object) Offset.m17469t(this.dragAmount)) + ", velocity=" + ((Object) Velocity.m23697n(this.velocity)) + ')';
    }
}
