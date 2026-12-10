package com.kursx.smartbook.store;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.PurchasesCheckerImpl", m151441f = "PurchasesCheckerImpl.kt", m151442l = {288, 292}, m151443m = "onQueryPurchasesFinished")
final class PurchasesCheckerImpl$onQueryPurchasesFinished$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f118973l;

    /* JADX INFO: renamed from: m */
    Object f118974m;

    /* JADX INFO: renamed from: n */
    Object f118975n;

    /* JADX INFO: renamed from: o */
    Object f118976o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f118977p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ PurchasesCheckerImpl f118978q;

    /* JADX INFO: renamed from: r */
    int f118979r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PurchasesCheckerImpl$onQueryPurchasesFinished$1(PurchasesCheckerImpl purchasesCheckerImpl, Continuation continuation) {
        super(continuation);
        this.f118978q = purchasesCheckerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f118977p = obj;
        this.f118979r |= Integer.MIN_VALUE;
        return this.f118978q.m109327w(null, null, this);
    }
}
