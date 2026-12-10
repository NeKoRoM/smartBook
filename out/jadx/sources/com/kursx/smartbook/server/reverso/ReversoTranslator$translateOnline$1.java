package com.kursx.smartbook.server.reverso;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.reverso.ReversoTranslator", m151441f = "ReversoTranslator.kt", m151442l = {108, 153, 184}, m151443m = "translateOnline")
final class ReversoTranslator$translateOnline$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f114968l;

    /* JADX INFO: renamed from: m */
    Object f114969m;

    /* JADX INFO: renamed from: n */
    Object f114970n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f114971o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ReversoTranslator f114972p;

    /* JADX INFO: renamed from: q */
    int f114973q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReversoTranslator$translateOnline$1(ReversoTranslator reversoTranslator, Continuation continuation) {
        super(continuation);
        this.f114972p = reversoTranslator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f114971o = obj;
        this.f114973q |= Integer.MIN_VALUE;
        return this.f114972p.m106492u(null, null, null, null, this);
    }
}
