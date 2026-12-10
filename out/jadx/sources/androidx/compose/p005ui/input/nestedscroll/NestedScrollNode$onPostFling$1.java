package androidx.compose.p005ui.input.nestedscroll;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", m151441f = "NestedScrollNode.kt", m151442l = {104, 105}, m151443m = "onPostFling-RZ2iAVY")
final class NestedScrollNode$onPostFling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f27752l;

    /* JADX INFO: renamed from: m */
    long f27753m;

    /* JADX INFO: renamed from: n */
    long f27754n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f27755o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ NestedScrollNode f27756p;

    /* JADX INFO: renamed from: q */
    int f27757q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NestedScrollNode$onPostFling$1(NestedScrollNode nestedScrollNode, Continuation continuation) {
        super(continuation);
        this.f27756p = nestedScrollNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f27755o = obj;
        this.f27757q |= Integer.MIN_VALUE;
        return this.f27756p.mo4742Q(0L, 0L, this);
    }
}
