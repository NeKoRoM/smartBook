package com.kursx.smartbook.home.p216vm.processor;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.processor.RafflesProcessor", m151441f = "RafflesProcessor.kt", m151442l = {IronSourceConstants.RETRY_LIMIT, 67}, m151443m = "initRaffles")
final class RafflesProcessor$initRaffles$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f110428l;

    /* JADX INFO: renamed from: m */
    Object f110429m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f110430n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ RafflesProcessor f110431o;

    /* JADX INFO: renamed from: p */
    int f110432p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RafflesProcessor$initRaffles$1(RafflesProcessor rafflesProcessor, Continuation continuation) {
        super(continuation);
        this.f110431o = rafflesProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f110430n = obj;
        this.f110432p |= Integer.MIN_VALUE;
        return this.f110431o.m103543g(this);
    }
}
