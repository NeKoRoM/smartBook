package coil.fetch;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "coil.fetch.HttpUriFetcher", m151441f = "HttpUriFetcher.kt", m151442l = {224}, m151443m = "executeNetworkRequest")
final class HttpUriFetcher$executeNetworkRequest$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f50074l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ HttpUriFetcher f50075m;

    /* JADX INFO: renamed from: n */
    int f50076n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpUriFetcher$executeNetworkRequest$1(HttpUriFetcher httpUriFetcher, Continuation continuation) {
        super(continuation);
        this.f50075m = httpUriFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f50074l = obj;
        this.f50076n |= Integer.MIN_VALUE;
        return this.f50075m.m43000c(null, this);
    }
}
