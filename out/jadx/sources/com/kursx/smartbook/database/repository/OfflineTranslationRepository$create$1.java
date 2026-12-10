package com.kursx.smartbook.database.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.repository.OfflineTranslationRepository", m151441f = "OfflineTranslationRepository.kt", m151442l = {61}, m151443m = "create")
final class OfflineTranslationRepository$create$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107591l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f107592m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ OfflineTranslationRepository f107593n;

    /* JADX INFO: renamed from: o */
    int f107594o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfflineTranslationRepository$create$1(OfflineTranslationRepository offlineTranslationRepository, Continuation continuation) {
        super(continuation);
        this.f107593n = offlineTranslationRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107592m = obj;
        this.f107594o |= Integer.MIN_VALUE;
        return this.f107593n.m101316c(null, this);
    }
}
