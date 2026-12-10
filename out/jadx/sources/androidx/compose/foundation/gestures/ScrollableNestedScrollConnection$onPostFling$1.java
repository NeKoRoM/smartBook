package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ScrollableNestedScrollConnection", m151441f = "Scrollable.kt", m151442l = {865}, m151443m = "onPostFling-RZ2iAVY")
final class ScrollableNestedScrollConnection$onPostFling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    long f6808l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f6809m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ScrollableNestedScrollConnection f6810n;

    /* JADX INFO: renamed from: o */
    int f6811o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollableNestedScrollConnection$onPostFling$1(ScrollableNestedScrollConnection scrollableNestedScrollConnection, Continuation continuation) {
        super(continuation);
        this.f6810n = scrollableNestedScrollConnection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6809m = obj;
        this.f6811o |= Integer.MIN_VALUE;
        return this.f6810n.mo4742Q(0L, 0L, this);
    }
}
