package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.SwipeableState$snapTo$2", m151441f = "Swipeable.kt", m151442l = {322}, m151443m = "emit")
final class SwipeableState$snapTo$2$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f14706l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f14707m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SwipeableState$snapTo$2 f14708n;

    /* JADX INFO: renamed from: o */
    int f14709o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SwipeableState$snapTo$2$emit$1(SwipeableState$snapTo$2 swipeableState$snapTo$2, Continuation continuation) {
        super(continuation);
        this.f14708n = swipeableState$snapTo$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14707m = obj;
        this.f14709o |= Integer.MIN_VALUE;
        return this.f14708n.emit(null, this);
    }
}
