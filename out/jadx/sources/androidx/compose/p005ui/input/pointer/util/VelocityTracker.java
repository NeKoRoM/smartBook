package androidx.compose.p005ui.input.pointer.util;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.unit.Velocity;
import androidx.compose.p005ui.unit.VelocityKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\u000bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0003R\u001a\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u0012\u0004\b\u0014\u0010\u0003R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R(\u0010\u001e\u001a\u00020\u00068\u0000@\u0000X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001c\u0010\u001dR\"\u0010!\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010\u001d\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, m150671d2 = {"Landroidx/compose/ui/input/pointer/util/VelocityTracker;", "", "<init>", "()V", "", "timeMillis", "Landroidx/compose/ui/geometry/Offset;", C14170v8.h.f104147L, "", "a", "(JJ)V", "Landroidx/compose/ui/unit/Velocity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "maximumVelocity", "c", "(J)J", "f", "Landroidx/compose/ui/input/pointer/util/VelocityTracker1D$Strategy;", "Landroidx/compose/ui/input/pointer/util/VelocityTracker1D$Strategy;", "getStrategy$annotations", "strategy", "Landroidx/compose/ui/input/pointer/util/VelocityTracker1D;", "Landroidx/compose/ui/input/pointer/util/VelocityTracker1D;", "xVelocityTracker", "yVelocityTracker", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "g", "(J)V", "currentPointerPositionAccumulator", "e", "h", "lastMoveEventTimeStamp", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class VelocityTracker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final VelocityTracker1D.Strategy strategy;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final VelocityTracker1D xVelocityTracker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final VelocityTracker1D yVelocityTracker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private long currentPointerPositionAccumulator;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private long lastMoveEventTimeStamp;

    public VelocityTracker() {
        VelocityTracker1D.Strategy strategy = VelocityTrackerKt.m19558h() ? VelocityTracker1D.Strategy.Impulse : VelocityTracker1D.Strategy.Lsq2;
        this.strategy = strategy;
        boolean z2 = false;
        int i3 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.xVelocityTracker = new VelocityTracker1D(z2, strategy, i3, defaultConstructorMarker);
        this.yVelocityTracker = new VelocityTracker1D(z2, strategy, i3, defaultConstructorMarker);
        this.currentPointerPositionAccumulator = Offset.INSTANCE.m17474c();
    }

    /* JADX INFO: renamed from: a */
    public final void m19537a(long timeMillis, long position) {
        this.xVelocityTracker.m19546a(timeMillis, Offset.m17462m(position));
        this.yVelocityTracker.m19546a(timeMillis, Offset.m17463n(position));
    }

    /* JADX INFO: renamed from: b */
    public final long m19538b() {
        return m19539c(VelocityKt.m23700a(Float.MAX_VALUE, Float.MAX_VALUE));
    }

    /* JADX INFO: renamed from: c */
    public final long m19539c(long maximumVelocity) {
        if (!(Velocity.m23691h(maximumVelocity) > 0.0f && Velocity.m23692i(maximumVelocity) > 0.0f)) {
            InlineClassHelperKt.m19569b("maximumVelocity should be a positive value. You specified=" + ((Object) Velocity.m23697n(maximumVelocity)));
        }
        return VelocityKt.m23700a(this.xVelocityTracker.m19548d(Velocity.m23691h(maximumVelocity)), this.yVelocityTracker.m19548d(Velocity.m23692i(maximumVelocity)));
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getCurrentPointerPositionAccumulator() {
        return this.currentPointerPositionAccumulator;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getLastMoveEventTimeStamp() {
        return this.lastMoveEventTimeStamp;
    }

    /* JADX INFO: renamed from: f */
    public final void m19542f() {
        this.xVelocityTracker.m19549e();
        this.yVelocityTracker.m19549e();
        this.lastMoveEventTimeStamp = 0L;
    }

    /* JADX INFO: renamed from: g */
    public final void m19543g(long j3) {
        this.currentPointerPositionAccumulator = j3;
    }

    /* JADX INFO: renamed from: h */
    public final void m19544h(long j3) {
        this.lastMoveEventTimeStamp = j3;
    }
}
