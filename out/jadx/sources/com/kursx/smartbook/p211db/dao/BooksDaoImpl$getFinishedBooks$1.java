package com.kursx.smartbook.p211db.dao;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.dao.BooksDaoImpl", m151441f = "BooksDaoImpl.kt", m151442l = {198}, m151443m = "getFinishedBooks")
final class BooksDaoImpl$getFinishedBooks$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107824l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f107825m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BooksDaoImpl f107826n;

    /* JADX INFO: renamed from: o */
    int f107827o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BooksDaoImpl$getFinishedBooks$1(BooksDaoImpl booksDaoImpl, Continuation continuation) {
        super(continuation);
        this.f107826n = booksDaoImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107825m = obj;
        this.f107827o |= Integer.MIN_VALUE;
        return this.f107826n.mo101437c(this);
    }
}
