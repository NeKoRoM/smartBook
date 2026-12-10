package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.TimeoutKt", m151441f = "Timeout.kt", m151442l = {101}, m151443m = "withTimeoutOrNull")
final class TimeoutKt$withTimeoutOrNull$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    long f180818l;

    /* JADX INFO: renamed from: m */
    Object f180819m;

    /* JADX INFO: renamed from: n */
    Object f180820n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f180821o;

    /* JADX INFO: renamed from: p */
    int f180822p;

    TimeoutKt$withTimeoutOrNull$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f180821o = obj;
        this.f180822p |= Integer.MIN_VALUE;
        return TimeoutKt.m158663d(0L, null, this);
    }
}
