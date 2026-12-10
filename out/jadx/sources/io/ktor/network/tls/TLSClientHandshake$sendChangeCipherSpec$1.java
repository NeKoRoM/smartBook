package io.ktor.network.tls;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.tls.TLSClientHandshake", m151441f = "TLSClientHandshake.kt", m151442l = {TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME}, m151443m = "sendChangeCipherSpec")
final class TLSClientHandshake$sendChangeCipherSpec$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168835l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168836m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TLSClientHandshake f168837n;

    /* JADX INFO: renamed from: o */
    int f168838o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLSClientHandshake$sendChangeCipherSpec$1(TLSClientHandshake tLSClientHandshake, Continuation continuation) {
        super(continuation);
        this.f168837n = tLSClientHandshake;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168836m = obj;
        this.f168838o |= Integer.MIN_VALUE;
        return this.f168837n.m147861C(this);
    }
}
