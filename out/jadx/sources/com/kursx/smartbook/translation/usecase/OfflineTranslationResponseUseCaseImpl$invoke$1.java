package com.kursx.smartbook.translation.usecase;

import com.google.api.Service;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.usecase.OfflineTranslationResponseUseCaseImpl", m151441f = "OfflineTranslationResponseuseCase.kt", m151442l = {24, Service.MONITORING_FIELD_NUMBER}, m151443m = "invoke")
final class OfflineTranslationResponseUseCaseImpl$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f120956l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ OfflineTranslationResponseUseCaseImpl f120957m;

    /* JADX INFO: renamed from: n */
    int f120958n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfflineTranslationResponseUseCaseImpl$invoke$1(OfflineTranslationResponseUseCaseImpl offlineTranslationResponseUseCaseImpl, Continuation continuation) {
        super(continuation);
        this.f120957m = offlineTranslationResponseUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f120956l = obj;
        this.f120958n |= Integer.MIN_VALUE;
        return this.f120957m.mo2346z(null, null, null, this);
    }
}
