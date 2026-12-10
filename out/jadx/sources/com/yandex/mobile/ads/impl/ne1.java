package com.yandex.mobile.ads.impl;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(m151440c = "com.monetization.ads.base.mediation.prefetch.PrefetchedMediationNetworksDataLoader", m151441f = "PrefetchedMediationNetworksDataLoader.kt", m151442l = {IronSourceConstants.SET_NETWORK_DATA, 61}, m151443m = "loadNetworksMediationDataInternal")
final class ne1 extends ContinuationImpl {

    /* JADX INFO: renamed from: b */
    me1 f155888b;

    /* JADX INFO: renamed from: c */
    /* synthetic */ Object f155889c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ me1 f155890d;

    /* JADX INFO: renamed from: e */
    int f155891e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ne1(me1 me1Var, Continuation<? super ne1> continuation) {
        super(continuation);
        this.f155890d = me1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f155889c = obj;
        this.f155891e |= Integer.MIN_VALUE;
        return me1.m138852a(0L, null, null, this.f155890d, null, this);
    }
}
