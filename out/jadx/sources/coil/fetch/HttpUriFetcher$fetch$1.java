package coil.fetch;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "coil.fetch.HttpUriFetcher", m151441f = "HttpUriFetcher.kt", m151442l = {77, 106}, m151443m = "fetch")
final class HttpUriFetcher$fetch$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f50077l;

    /* JADX INFO: renamed from: m */
    Object f50078m;

    /* JADX INFO: renamed from: n */
    Object f50079n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f50080o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ HttpUriFetcher f50081p;

    /* JADX INFO: renamed from: q */
    int f50082q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpUriFetcher$fetch$1(HttpUriFetcher httpUriFetcher, Continuation continuation) {
        super(continuation);
        this.f50081p = httpUriFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f50080o = obj;
        this.f50082q |= Integer.MIN_VALUE;
        return this.f50081p.mo42984a(this);
    }
}
