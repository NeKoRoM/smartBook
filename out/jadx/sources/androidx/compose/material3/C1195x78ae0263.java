package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1", m151441f = "AppBar.kt", m151442l = {2467, 2469}, m151443m = "onPostFling-RZ2iAVY")
final class C1195x78ae0263 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f17848l;

    /* JADX INFO: renamed from: m */
    long f17849m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f17850n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 f17851o;

    /* JADX INFO: renamed from: p */
    int f17852p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1195x78ae0263(ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 exitUntilCollapsedScrollBehavior$nestedScrollConnection$1, Continuation continuation) {
        super(continuation);
        this.f17851o = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f17850n = obj;
        this.f17852p |= Integer.MIN_VALUE;
        return this.f17851o.mo4742Q(0L, 0L, this);
    }
}
