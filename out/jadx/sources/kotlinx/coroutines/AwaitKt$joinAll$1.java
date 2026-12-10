package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.AwaitKt", m151441f = "Await.kt", m151442l = {47}, m151443m = "joinAll")
final class AwaitKt$joinAll$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f180675l;

    /* JADX INFO: renamed from: m */
    int f180676m;

    /* JADX INFO: renamed from: n */
    int f180677n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f180678o;

    /* JADX INFO: renamed from: p */
    int f180679p;

    AwaitKt$joinAll$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f180678o = obj;
        this.f180679p |= Integer.MIN_VALUE;
        return AwaitKt.m158277d(null, this);
    }
}
