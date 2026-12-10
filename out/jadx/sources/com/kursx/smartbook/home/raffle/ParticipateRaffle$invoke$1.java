package com.kursx.smartbook.home.raffle;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.raffle.ParticipateRaffle", m151441f = "ParticipateRaffle.kt", m151442l = {14}, m151443m = "invoke-BWLJW6A")
final class ParticipateRaffle$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f110088l;

    /* JADX INFO: renamed from: m */
    Object f110089m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f110090n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ParticipateRaffle f110091o;

    /* JADX INFO: renamed from: p */
    int f110092p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ParticipateRaffle$invoke$1(ParticipateRaffle participateRaffle, Continuation continuation) {
        super(continuation);
        this.f110091o = participateRaffle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f110090n = obj;
        this.f110092p |= Integer.MIN_VALUE;
        return this.f110091o.mo2346z(null, null, null, this);
    }
}
