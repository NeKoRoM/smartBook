package com.kursx.smartbook.home.raffle;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.raffle.RafflesRepository", m151441f = "RafflesRepository.kt", m151442l = {23}, m151443m = "participate")
final class RafflesRepository$participate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f110099l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ RafflesRepository f110100m;

    /* JADX INFO: renamed from: n */
    int f110101n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RafflesRepository$participate$1(RafflesRepository rafflesRepository, Continuation continuation) {
        super(continuation);
        this.f110100m = rafflesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f110099l = obj;
        this.f110101n |= Integer.MIN_VALUE;
        return this.f110100m.m103343a(null, null, null, this);
    }
}
