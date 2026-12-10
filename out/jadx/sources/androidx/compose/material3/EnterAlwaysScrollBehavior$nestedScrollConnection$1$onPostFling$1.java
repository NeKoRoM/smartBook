package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.EnterAlwaysScrollBehavior$nestedScrollConnection$1", m151441f = "AppBar.kt", m151442l = {2386, 2388}, m151443m = "onPostFling-RZ2iAVY")
final class EnterAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f17822l;

    /* JADX INFO: renamed from: m */
    long f17823m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f17824n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ EnterAlwaysScrollBehavior$nestedScrollConnection$1 f17825o;

    /* JADX INFO: renamed from: p */
    int f17826p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EnterAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1(EnterAlwaysScrollBehavior$nestedScrollConnection$1 enterAlwaysScrollBehavior$nestedScrollConnection$1, Continuation continuation) {
        super(continuation);
        this.f17825o = enterAlwaysScrollBehavior$nestedScrollConnection$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f17824n = obj;
        this.f17826p |= Integer.MIN_VALUE;
        return this.f17825o.mo4742Q(0L, 0L, this);
    }
}
