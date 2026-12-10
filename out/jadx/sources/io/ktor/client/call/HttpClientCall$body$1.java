package io.ktor.client.call;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.call.HttpClientCall", m151441f = "HttpClientCall.kt", m151442l = {IronSourceConstants.FIRST_INSTANCE_RESULT}, m151443m = "body")
final class HttpClientCall$body$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f166399l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ HttpClientCall f166400m;

    /* JADX INFO: renamed from: n */
    int f166401n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpClientCall$body$1(HttpClientCall httpClientCall, Continuation continuation) {
        super(continuation);
        this.f166400m = httpClientCall;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f166399l = obj;
        this.f166401n |= Integer.MIN_VALUE;
        return this.f166400m.m146105a(null, this);
    }
}
