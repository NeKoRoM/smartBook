package com.kursx.smartbook.p211db;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.OfflineTranslationMigration", m151441f = "OfflineTranslationMigration.kt", m151442l = {23}, m151443m = "recommendationsForMigration")
final class OfflineTranslationMigration$recommendationsForMigration$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107727l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f107728m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ OfflineTranslationMigration f107729n;

    /* JADX INFO: renamed from: o */
    int f107730o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfflineTranslationMigration$recommendationsForMigration$1(OfflineTranslationMigration offlineTranslationMigration, Continuation continuation) {
        super(continuation);
        this.f107729n = offlineTranslationMigration;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107728m = obj;
        this.f107730o |= Integer.MIN_VALUE;
        return this.f107729n.m101374c(null, this);
    }
}
