package androidx.compose.foundation.gestures;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u000bR$\u0010\u0012\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0015\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\"\u0010\u001b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"androidx/compose/foundation/gestures/AnchoredDraggableState$anchoredDragScope$1", "Landroidx/compose/foundation/gestures/AnchoredDragScope;", "", "newOffset", "lastKnownVelocity", "", "a", "(FF)V", "", "isMovingForward", "c", "(Z)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "getLeftBound", "()Ljava/lang/Object;", "setLeftBound", "(Ljava/lang/Object;)V", "leftBound", "getRightBound", "setRightBound", "rightBound", "F", "getDistance", "()F", "setDistance", "(F)V", "distance", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AnchoredDraggableState$anchoredDragScope$1 implements AnchoredDragScope {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Object leftBound;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Object rightBound;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private float distance = Float.NaN;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ AnchoredDraggableState f6325d;

    AnchoredDraggableState$anchoredDragScope$1(AnchoredDraggableState anchoredDraggableState) {
        this.f6325d = anchoredDraggableState;
    }

    @Override // androidx.compose.foundation.gestures.AnchoredDragScope
    /* JADX INFO: renamed from: a */
    public void mo4412a(float newOffset, float lastKnownVelocity) {
        float fM4483s = this.f6325d.m4483s();
        this.f6325d.m4460B(newOffset);
        this.f6325d.m4459A(lastKnownVelocity);
        if (Float.isNaN(fM4483s)) {
            return;
        }
        m4498c(newOffset >= fM4483s);
    }

    /* JADX INFO: renamed from: b */
    public final void m4497b(boolean isMovingForward) {
        if (this.f6325d.m4483s() == this.f6325d.m4478m().mo4667e(this.f6325d.m4480o())) {
            Object objMo4663a = this.f6325d.m4478m().mo4663a(this.f6325d.m4483s() + (isMovingForward ? 1.0f : -1.0f), isMovingForward);
            if (objMo4663a == null) {
                objMo4663a = this.f6325d.m4480o();
            }
            if (isMovingForward) {
                this.leftBound = this.f6325d.m4480o();
                this.rightBound = objMo4663a;
            } else {
                this.leftBound = objMo4663a;
                this.rightBound = this.f6325d.m4480o();
            }
        } else {
            Object objMo4663a2 = this.f6325d.m4478m().mo4663a(this.f6325d.m4483s(), false);
            if (objMo4663a2 == null) {
                objMo4663a2 = this.f6325d.m4480o();
            }
            Object objMo4663a3 = this.f6325d.m4478m().mo4663a(this.f6325d.m4483s(), true);
            if (objMo4663a3 == null) {
                objMo4663a3 = this.f6325d.m4480o();
            }
            this.leftBound = objMo4663a2;
            this.rightBound = objMo4663a3;
        }
        DraggableAnchors draggableAnchorsM4478m = this.f6325d.m4478m();
        Object obj = this.leftBound;
        Intrinsics.m151741g(obj);
        float fMo4667e = draggableAnchorsM4478m.mo4667e(obj);
        DraggableAnchors draggableAnchorsM4478m2 = this.f6325d.m4478m();
        Object obj2 = this.rightBound;
        Intrinsics.m151741g(obj2);
        this.distance = Math.abs(fMo4667e - draggableAnchorsM4478m2.mo4667e(obj2));
    }

    /* JADX INFO: renamed from: c */
    public final void m4498c(boolean isMovingForward) {
        m4497b(isMovingForward);
        if (Math.abs(this.f6325d.m4483s() - this.f6325d.m4478m().mo4667e(this.f6325d.m4480o())) >= this.distance / 2.0f) {
            Object objM4480o = isMovingForward ? this.rightBound : this.leftBound;
            if (objM4480o == null) {
                objM4480o = this.f6325d.m4480o();
            }
            if (((Boolean) this.f6325d.getConfirmValueChange().invoke(objM4480o)).booleanValue()) {
                this.f6325d.m4473y(objM4480o);
            }
        }
    }
}
