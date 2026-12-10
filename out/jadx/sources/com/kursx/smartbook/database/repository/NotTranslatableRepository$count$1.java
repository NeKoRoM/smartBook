package com.kursx.smartbook.database.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.repository.NotTranslatableRepository", m151441f = "NotTranslatableRepository.kt", m151442l = {41, 45}, m151443m = "count")
final class NotTranslatableRepository$count$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107554l;

    /* JADX INFO: renamed from: m */
    Object f107555m;

    /* JADX INFO: renamed from: n */
    Object f107556n;

    /* JADX INFO: renamed from: o */
    Object f107557o;

    /* JADX INFO: renamed from: p */
    int f107558p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f107559q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ NotTranslatableRepository f107560r;

    /* JADX INFO: renamed from: s */
    int f107561s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotTranslatableRepository$count$1(NotTranslatableRepository notTranslatableRepository, Continuation continuation) {
        super(continuation);
        this.f107560r = notTranslatableRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107559q = obj;
        this.f107561s |= Integer.MIN_VALUE;
        return this.f107560r.m101307a(null, null, null, this);
    }
}
