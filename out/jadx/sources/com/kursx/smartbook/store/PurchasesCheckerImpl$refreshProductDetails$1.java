package com.kursx.smartbook.store;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.PurchasesCheckerImpl", m151441f = "PurchasesCheckerImpl.kt", m151442l = {211, 233}, m151443m = "refreshProductDetails")
final class PurchasesCheckerImpl$refreshProductDetails$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f118980l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f118981m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ PurchasesCheckerImpl f118982n;

    /* JADX INFO: renamed from: o */
    int f118983o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PurchasesCheckerImpl$refreshProductDetails$1(PurchasesCheckerImpl purchasesCheckerImpl, Continuation continuation) {
        super(continuation);
        this.f118982n = purchasesCheckerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f118981m = obj;
        this.f118983o |= Integer.MIN_VALUE;
        return this.f118982n.m109329y(this);
    }
}
