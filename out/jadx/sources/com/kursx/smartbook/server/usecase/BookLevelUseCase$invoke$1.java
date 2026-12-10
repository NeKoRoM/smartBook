package com.kursx.smartbook.server.usecase;

import com.google.api.Service;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.usecase.BookLevelUseCase", m151441f = "BookLevelUseCase.kt", m151442l = {23, Service.MONITORING_FIELD_NUMBER, 36}, m151443m = "invoke")
final class BookLevelUseCase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f115139l;

    /* JADX INFO: renamed from: m */
    Object f115140m;

    /* JADX INFO: renamed from: n */
    Object f115141n;

    /* JADX INFO: renamed from: o */
    Object f115142o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f115143p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ BookLevelUseCase f115144q;

    /* JADX INFO: renamed from: r */
    int f115145r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookLevelUseCase$invoke$1(BookLevelUseCase bookLevelUseCase, Continuation continuation) {
        super(continuation);
        this.f115144q = bookLevelUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f115143p = obj;
        this.f115145r |= Integer.MIN_VALUE;
        return this.f115144q.mo2346z(null, null, null, this);
    }
}
