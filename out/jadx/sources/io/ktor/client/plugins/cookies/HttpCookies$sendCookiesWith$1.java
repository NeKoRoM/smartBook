package io.ktor.client.plugins.cookies;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cookies.HttpCookies", m151441f = "HttpCookies.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_SUCCESS}, m151443m = "sendCookiesWith$ktor_client_core")
final class HttpCookies$sendCookiesWith$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167264l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f167265m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ HttpCookies f167266n;

    /* JADX INFO: renamed from: o */
    int f167267o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCookies$sendCookiesWith$1(HttpCookies httpCookies, Continuation continuation) {
        super(continuation);
        this.f167266n = httpCookies;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167265m = obj;
        this.f167267o |= Integer.MIN_VALUE;
        return this.f167266n.m146593g(null, this);
    }
}
