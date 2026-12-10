package com.kursx.smartbook.server;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.ServerImplKt", m151441f = "ServerImpl.kt", m151442l = {328, 336, 350}, m151443m = "handleAppException")
final class ServerImplKt$handleAppException$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f114551l;

    /* JADX INFO: renamed from: m */
    Object f114552m;

    /* JADX INFO: renamed from: n */
    Object f114553n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f114554o;

    /* JADX INFO: renamed from: p */
    int f114555p;

    ServerImplKt$handleAppException$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f114554o = obj;
        this.f114555p |= Integer.MIN_VALUE;
        return ServerImplKt.m106105b(null, null, null, null, this);
    }
}
