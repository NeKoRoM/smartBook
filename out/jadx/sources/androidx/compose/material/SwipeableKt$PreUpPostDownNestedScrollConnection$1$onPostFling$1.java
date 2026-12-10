package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.SwipeableKt$PreUpPostDownNestedScrollConnection$1", m151441f = "Swipeable.kt", m151442l = {897}, m151443m = "onPostFling-RZ2iAVY")
final class SwipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    long f14598l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f14599m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SwipeableKt$PreUpPostDownNestedScrollConnection$1 f14600n;

    /* JADX INFO: renamed from: o */
    int f14601o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SwipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1(SwipeableKt$PreUpPostDownNestedScrollConnection$1 swipeableKt$PreUpPostDownNestedScrollConnection$1, Continuation continuation) {
        super(continuation);
        this.f14600n = swipeableKt$PreUpPostDownNestedScrollConnection$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14599m = obj;
        this.f14601o |= Integer.MIN_VALUE;
        return this.f14600n.mo4742Q(0L, 0L, this);
    }
}
