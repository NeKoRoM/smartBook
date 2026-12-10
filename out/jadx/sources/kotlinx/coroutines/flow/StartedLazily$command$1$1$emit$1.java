package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.StartedLazily$command$1$1", m151441f = "SharingStarted.kt", m151442l = {154}, m151443m = "emit")
final class StartedLazily$command$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f182022l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ StartedLazily$command$1.C252081 f182023m;

    /* JADX INFO: renamed from: n */
    int f182024n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StartedLazily$command$1$1$emit$1(StartedLazily$command$1.C252081 c252081, Continuation continuation) {
        super(continuation);
        this.f182023m = c252081;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f182022l = obj;
        this.f182024n |= Integer.MIN_VALUE;
        return this.f182023m.m159299a(0, this);
    }
}
