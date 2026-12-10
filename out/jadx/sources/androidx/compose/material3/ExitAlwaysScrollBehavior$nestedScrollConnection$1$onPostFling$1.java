package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.ExitAlwaysScrollBehavior$nestedScrollConnection$1", m151441f = "AppBar.kt", m151442l = {1769, 1771}, m151443m = "onPostFling-RZ2iAVY")
final class ExitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f17836l;

    /* JADX INFO: renamed from: m */
    long f17837m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f17838n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ExitAlwaysScrollBehavior$nestedScrollConnection$1 f17839o;

    /* JADX INFO: renamed from: p */
    int f17840p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ExitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1(ExitAlwaysScrollBehavior$nestedScrollConnection$1 exitAlwaysScrollBehavior$nestedScrollConnection$1, Continuation continuation) {
        super(continuation);
        this.f17839o = exitAlwaysScrollBehavior$nestedScrollConnection$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f17838n = obj;
        this.f17840p |= Integer.MIN_VALUE;
        return this.f17839o.mo4742Q(0L, 0L, this);
    }
}
