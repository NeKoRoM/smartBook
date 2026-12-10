package io.ktor.client.engine.cio;

import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.cio.UtilsKt", m151441f = "utils.kt", m151442l = {191, 194, InterfaceC13347c3.c.b.INSTANCE_LOAD}, m151443m = "startTunnel")
final class UtilsKt$startTunnel$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f166661l;

    /* JADX INFO: renamed from: m */
    Object f166662m;

    /* JADX INFO: renamed from: n */
    Object f166663n;

    /* JADX INFO: renamed from: o */
    int f166664o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f166665p;

    /* JADX INFO: renamed from: q */
    int f166666q;

    UtilsKt$startTunnel$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f166665p = obj;
        this.f166666q |= Integer.MIN_VALUE;
        return UtilsKt.m146241d(null, null, null, this);
    }
}
