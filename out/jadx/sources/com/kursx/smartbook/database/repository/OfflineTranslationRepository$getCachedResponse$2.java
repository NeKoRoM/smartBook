package com.kursx.smartbook.database.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.repository.OfflineTranslationRepository", m151441f = "OfflineTranslationRepository.kt", m151442l = {75}, m151443m = "getCachedResponse")
final class OfflineTranslationRepository$getCachedResponse$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f107595l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ OfflineTranslationRepository f107596m;

    /* JADX INFO: renamed from: n */
    int f107597n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfflineTranslationRepository$getCachedResponse$2(OfflineTranslationRepository offlineTranslationRepository, Continuation continuation) {
        super(continuation);
        this.f107596m = offlineTranslationRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107595l = obj;
        this.f107597n |= Integer.MIN_VALUE;
        return this.f107596m.m101318e(null, null, null, this);
    }
}
