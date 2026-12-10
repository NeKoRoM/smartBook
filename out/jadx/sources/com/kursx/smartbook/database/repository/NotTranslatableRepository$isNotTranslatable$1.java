package com.kursx.smartbook.database.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.repository.NotTranslatableRepository", m151441f = "NotTranslatableRepository.kt", m151442l = {17}, m151443m = "isNotTranslatable")
final class NotTranslatableRepository$isNotTranslatable$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f107579l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ NotTranslatableRepository f107580m;

    /* JADX INFO: renamed from: n */
    int f107581n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotTranslatableRepository$isNotTranslatable$1(NotTranslatableRepository notTranslatableRepository, Continuation continuation) {
        super(continuation);
        this.f107580m = notTranslatableRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107579l = obj;
        this.f107581n |= Integer.MIN_VALUE;
        return this.f107580m.m101311e(null, null, null, this);
    }
}
