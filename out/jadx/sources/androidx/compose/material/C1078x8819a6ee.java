package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", m151441f = "ModalBottomSheet.kt", m151442l = {581}, m151443m = "onPreFling-QWom1Mo")
final class C1078x8819a6ee extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    long f13461l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f13462m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C1076x58e3e91b f13463n;

    /* JADX INFO: renamed from: o */
    int f13464o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1078x8819a6ee(C1076x58e3e91b c1076x58e3e91b, Continuation continuation) {
        super(continuation);
        this.f13463n = c1076x58e3e91b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13462m = obj;
        this.f13464o |= Integer.MIN_VALUE;
        return this.f13463n.mo4741D0(0L, this);
    }
}
