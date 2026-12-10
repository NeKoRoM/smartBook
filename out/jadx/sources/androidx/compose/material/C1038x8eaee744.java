package androidx.compose.material;

import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", m151441f = "BottomSheetScaffold.kt", m151442l = {IronSourceError.ERROR_BN_INSTANCE_INIT_TIMEOUT}, m151443m = "onPostFling-RZ2iAVY")
final class C1038x8eaee744 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    long f12599l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f12600m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C1037x7deaba9e f12601n;

    /* JADX INFO: renamed from: o */
    int f12602o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1038x8eaee744(C1037x7deaba9e c1037x7deaba9e, Continuation continuation) {
        super(continuation);
        this.f12601n = c1037x7deaba9e;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12600m = obj;
        this.f12602o |= Integer.MIN_VALUE;
        return this.f12601n.mo4742Q(0L, 0L, this);
    }
}
