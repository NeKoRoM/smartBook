package io.ktor.network.tls;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.tls.TLSClientHandshake", m151441f = "TLSClientHandshake.kt", m151442l = {303, 307, 321, 323, 324}, m151443m = "handleServerDone")
final class TLSClientHandshake$handleServerDone$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168795l;

    /* JADX INFO: renamed from: m */
    Object f168796m;

    /* JADX INFO: renamed from: n */
    Object f168797n;

    /* JADX INFO: renamed from: o */
    Object f168798o;

    /* JADX INFO: renamed from: p */
    Object f168799p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f168800q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ TLSClientHandshake f168801r;

    /* JADX INFO: renamed from: s */
    int f168802s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLSClientHandshake$handleServerDone$1(TLSClientHandshake tLSClientHandshake, Continuation continuation) {
        super(continuation);
        this.f168801r = tLSClientHandshake;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168800q = obj;
        this.f168802s |= Integer.MIN_VALUE;
        return this.f168801r.m147887x(null, null, null, null, this);
    }
}
