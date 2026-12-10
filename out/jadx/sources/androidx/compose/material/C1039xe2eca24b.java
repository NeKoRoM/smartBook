package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1 */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", m151441f = "BottomSheetScaffold.kt", m151442l = {598}, m151443m = "onPreFling-QWom1Mo")
final class C1039xe2eca24b extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    long f12603l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f12604m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C1037x7deaba9e f12605n;

    /* JADX INFO: renamed from: o */
    int f12606o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1039xe2eca24b(C1037x7deaba9e c1037x7deaba9e, Continuation continuation) {
        super(continuation);
        this.f12605n = c1037x7deaba9e;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12604m = obj;
        this.f12606o |= Integer.MIN_VALUE;
        return this.f12605n.mo4741D0(0L, this);
    }
}
