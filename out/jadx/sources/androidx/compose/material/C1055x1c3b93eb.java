package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", m151441f = "Drawer.kt", m151442l = {902}, m151443m = "onPostFling-RZ2iAVY")
final class C1055x1c3b93eb extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    long f13076l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f13077m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C1054xfccf8785 f13078n;

    /* JADX INFO: renamed from: o */
    int f13079o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1055x1c3b93eb(C1054xfccf8785 c1054xfccf8785, Continuation continuation) {
        super(continuation);
        this.f13078n = c1054xfccf8785;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13077m = obj;
        this.f13079o |= Integer.MIN_VALUE;
        return this.f13078n.mo4742Q(0L, 0L, this);
    }
}
