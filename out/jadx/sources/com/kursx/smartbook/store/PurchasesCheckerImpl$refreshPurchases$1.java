package com.kursx.smartbook.store;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.PurchasesCheckerImpl", m151441f = "PurchasesCheckerImpl.kt", m151442l = {166, 170, 174, 176}, m151443m = "refreshPurchases")
final class PurchasesCheckerImpl$refreshPurchases$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f118984l;

    /* JADX INFO: renamed from: m */
    Object f118985m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f118986n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ PurchasesCheckerImpl f118987o;

    /* JADX INFO: renamed from: p */
    int f118988p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PurchasesCheckerImpl$refreshPurchases$1(PurchasesCheckerImpl purchasesCheckerImpl, Continuation continuation) {
        super(continuation);
        this.f118987o = purchasesCheckerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f118986n = obj;
        this.f118988p |= Integer.MIN_VALUE;
        return this.f118987o.m109330z(this);
    }
}
