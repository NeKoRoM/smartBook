package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.runtime.Recomposer", m151441f = "Recomposer.kt", m151442l = {921, 928}, m151443m = "runFrameLoop")
final class Recomposer$runFrameLoop$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f24951l;

    /* JADX INFO: renamed from: m */
    Object f24952m;

    /* JADX INFO: renamed from: n */
    Object f24953n;

    /* JADX INFO: renamed from: o */
    Object f24954o;

    /* JADX INFO: renamed from: p */
    Object f24955p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f24956q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Recomposer f24957r;

    /* JADX INFO: renamed from: s */
    int f24958s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Recomposer$runFrameLoop$1(Recomposer recomposer, Continuation continuation) {
        super(continuation);
        this.f24957r = recomposer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f24956q = obj;
        this.f24958s |= Integer.MIN_VALUE;
        return this.f24957r.m15454K0(null, null, this);
    }
}
