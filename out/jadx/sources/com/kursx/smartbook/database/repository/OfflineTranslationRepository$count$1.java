package com.kursx.smartbook.database.repository;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.repository.OfflineTranslationRepository", m151441f = "OfflineTranslationRepository.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST, 88}, m151443m = "count")
final class OfflineTranslationRepository$count$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107583l;

    /* JADX INFO: renamed from: m */
    Object f107584m;

    /* JADX INFO: renamed from: n */
    Object f107585n;

    /* JADX INFO: renamed from: o */
    Object f107586o;

    /* JADX INFO: renamed from: p */
    int f107587p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f107588q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ OfflineTranslationRepository f107589r;

    /* JADX INFO: renamed from: s */
    int f107590s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfflineTranslationRepository$count$1(OfflineTranslationRepository offlineTranslationRepository, Continuation continuation) {
        super(continuation);
        this.f107589r = offlineTranslationRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107588q = obj;
        this.f107590s |= Integer.MIN_VALUE;
        return this.f107589r.m101315b(null, null, null, this);
    }
}
