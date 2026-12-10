package com.kursx.smartbook.home.raffle;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.raffle.RafflesRepository", m151441f = "RafflesRepository.kt", m151442l = {33}, m151443m = "receive")
final class RafflesRepository$receive$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f110102l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f110103m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RafflesRepository f110104n;

    /* JADX INFO: renamed from: o */
    int f110105o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RafflesRepository$receive$1(RafflesRepository rafflesRepository, Continuation continuation) {
        super(continuation);
        this.f110104n = rafflesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f110103m = obj;
        this.f110105o |= Integer.MIN_VALUE;
        return this.f110104n.m103344b(null, null, this);
    }
}
