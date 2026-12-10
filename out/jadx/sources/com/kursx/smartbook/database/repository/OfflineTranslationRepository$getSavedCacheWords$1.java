package com.kursx.smartbook.database.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.repository.OfflineTranslationRepository", m151441f = "OfflineTranslationRepository.kt", m151442l = {104, 108}, m151443m = "getSavedCacheWords")
final class OfflineTranslationRepository$getSavedCacheWords$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107598l;

    /* JADX INFO: renamed from: m */
    Object f107599m;

    /* JADX INFO: renamed from: n */
    Object f107600n;

    /* JADX INFO: renamed from: o */
    Object f107601o;

    /* JADX INFO: renamed from: p */
    Object f107602p;

    /* JADX INFO: renamed from: q */
    Object f107603q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f107604r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ OfflineTranslationRepository f107605s;

    /* JADX INFO: renamed from: t */
    int f107606t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfflineTranslationRepository$getSavedCacheWords$1(OfflineTranslationRepository offlineTranslationRepository, Continuation continuation) {
        super(continuation);
        this.f107605s = offlineTranslationRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107604r = obj;
        this.f107606t |= Integer.MIN_VALUE;
        return this.f107605s.m101321h(null, null, null, this);
    }
}
