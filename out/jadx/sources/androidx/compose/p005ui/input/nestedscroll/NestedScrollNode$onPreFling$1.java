package androidx.compose.p005ui.input.nestedscroll;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", m151441f = "NestedScrollNode.kt", m151442l = {97, 98}, m151443m = "onPreFling-QWom1Mo")
final class NestedScrollNode$onPreFling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f27758l;

    /* JADX INFO: renamed from: m */
    long f27759m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f27760n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ NestedScrollNode f27761o;

    /* JADX INFO: renamed from: p */
    int f27762p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NestedScrollNode$onPreFling$1(NestedScrollNode nestedScrollNode, Continuation continuation) {
        super(continuation);
        this.f27761o = nestedScrollNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f27760n = obj;
        this.f27762p |= Integer.MIN_VALUE;
        return this.f27761o.mo4741D0(0L, this);
    }
}
