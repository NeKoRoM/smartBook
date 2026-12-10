package com.kursx.smartbook.home.p216vm.processor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.processor.RafflesProcessor", m151441f = "RafflesProcessor.kt", m151442l = {125}, m151443m = "startRaffleParticipation")
final class RafflesProcessor$startRaffleParticipation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f110433l;

    /* JADX INFO: renamed from: m */
    Object f110434m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f110435n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ RafflesProcessor f110436o;

    /* JADX INFO: renamed from: p */
    int f110437p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RafflesProcessor$startRaffleParticipation$1(RafflesProcessor rafflesProcessor, Continuation continuation) {
        super(continuation);
        this.f110436o = rafflesProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f110435n = obj;
        this.f110437p |= Integer.MIN_VALUE;
        return this.f110436o.m103538j(null, null, null, null, this);
    }
}
