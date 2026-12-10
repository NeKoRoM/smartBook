package com.kursx.smartbook.database.repository;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.repository.OfflineTranslationRepository", m151441f = "OfflineTranslationRepository.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_FAIL}, m151443m = "translation")
final class OfflineTranslationRepository$translation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107607l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f107608m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ OfflineTranslationRepository f107609n;

    /* JADX INFO: renamed from: o */
    int f107610o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfflineTranslationRepository$translation$1(OfflineTranslationRepository offlineTranslationRepository, Continuation continuation) {
        super(continuation);
        this.f107609n = offlineTranslationRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107608m = obj;
        this.f107610o |= Integer.MIN_VALUE;
        return this.f107609n.m101326o(null, null, null, this);
    }
}
