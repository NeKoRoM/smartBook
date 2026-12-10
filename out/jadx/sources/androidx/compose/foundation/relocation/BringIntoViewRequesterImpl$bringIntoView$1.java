package androidx.compose.foundation.relocation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.relocation.BringIntoViewRequesterImpl", m151441f = "BringIntoViewRequester.kt", m151442l = {116}, m151443m = "bringIntoView")
final class BringIntoViewRequesterImpl$bringIntoView$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f9397l;

    /* JADX INFO: renamed from: m */
    Object f9398m;

    /* JADX INFO: renamed from: n */
    int f9399n;

    /* JADX INFO: renamed from: o */
    int f9400o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f9401p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ BringIntoViewRequesterImpl f9402q;

    /* JADX INFO: renamed from: r */
    int f9403r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BringIntoViewRequesterImpl$bringIntoView$1(BringIntoViewRequesterImpl bringIntoViewRequesterImpl, Continuation continuation) {
        super(continuation);
        this.f9402q = bringIntoViewRequesterImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f9401p = obj;
        this.f9403r |= Integer.MIN_VALUE;
        return this.f9402q.mo6801a(null, this);
    }
}
