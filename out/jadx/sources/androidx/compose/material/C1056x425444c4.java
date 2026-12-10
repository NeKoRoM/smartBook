package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", m151441f = "Drawer.kt", m151442l = {893}, m151443m = "onPreFling-QWom1Mo")
final class C1056x425444c4 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    long f13080l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f13081m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C1054xfccf8785 f13082n;

    /* JADX INFO: renamed from: o */
    int f13083o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1056x425444c4(C1054xfccf8785 c1054xfccf8785, Continuation continuation) {
        super(continuation);
        this.f13082n = c1054xfccf8785;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13081m = obj;
        this.f13083o |= Integer.MIN_VALUE;
        return this.f13082n.mo4741D0(0L, this);
    }
}
