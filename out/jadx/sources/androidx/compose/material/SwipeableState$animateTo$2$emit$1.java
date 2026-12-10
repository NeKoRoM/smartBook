package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.SwipeableState$animateTo$2", m151441f = "Swipeable.kt", m151442l = {341}, m151443m = "emit")
final class SwipeableState$animateTo$2$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f14685l;

    /* JADX INFO: renamed from: m */
    Object f14686m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f14687n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ SwipeableState$animateTo$2 f14688o;

    /* JADX INFO: renamed from: p */
    int f14689p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SwipeableState$animateTo$2$emit$1(SwipeableState$animateTo$2 swipeableState$animateTo$2, Continuation continuation) {
        super(continuation);
        this.f14688o = swipeableState$animateTo$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14687n = obj;
        this.f14689p |= Integer.MIN_VALUE;
        return this.f14688o.emit(null, this);
    }
}
