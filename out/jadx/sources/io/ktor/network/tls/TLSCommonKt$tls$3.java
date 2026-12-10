package io.ktor.network.tls;

import io.appmetrica.analytics.impl.C24020c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.tls.TLSCommonKt", m151441f = "TLSCommon.kt", m151442l = {C24020c9.f164484K}, m151443m = "tls")
final class TLSCommonKt$tls$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168860l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168861m;

    /* JADX INFO: renamed from: n */
    int f168862n;

    TLSCommonKt$tls$3(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168861m = obj;
        this.f168862n |= Integer.MIN_VALUE;
        return TLSCommonKt.m147905a(null, null, null, this);
    }
}
