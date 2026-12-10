package com.kursx.smartbook.home.p216vm.processor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.processor.RafflesProcessor", m151441f = "RafflesProcessor.kt", m151442l = {78}, m151443m = "startRafflesReceiving")
final class RafflesProcessor$startRafflesReceiving$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f110438l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f110439m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RafflesProcessor f110440n;

    /* JADX INFO: renamed from: o */
    int f110441o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RafflesProcessor$startRafflesReceiving$1(RafflesProcessor rafflesProcessor, Continuation continuation) {
        super(continuation);
        this.f110440n = rafflesProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f110439m = obj;
        this.f110441o |= Integer.MIN_VALUE;
        return this.f110440n.m103545k(this);
    }
}
