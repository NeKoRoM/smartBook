package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", m151441f = "ModalBottomSheet.kt", m151442l = {590}, m151443m = "onPostFling-RZ2iAVY")
final class C1077x8f227701 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    long f13457l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f13458m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C1076x58e3e91b f13459n;

    /* JADX INFO: renamed from: o */
    int f13460o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1077x8f227701(C1076x58e3e91b c1076x58e3e91b, Continuation continuation) {
        super(continuation);
        this.f13459n = c1076x58e3e91b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13458m = obj;
        this.f13460o |= Integer.MIN_VALUE;
        return this.f13459n.mo4742Q(0L, 0L, this);
    }
}
