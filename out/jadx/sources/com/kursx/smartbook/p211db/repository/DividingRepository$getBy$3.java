package com.kursx.smartbook.p211db.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.DividingRepository", m151441f = "DividingRepository.kt", m151442l = {64}, m151443m = "getBy")
final class DividingRepository$getBy$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107986l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f107987m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DividingRepository f107988n;

    /* JADX INFO: renamed from: o */
    int f107989o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DividingRepository$getBy$3(DividingRepository dividingRepository, Continuation continuation) {
        super(continuation);
        this.f107988n = dividingRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107987m = obj;
        this.f107989o |= Integer.MIN_VALUE;
        return this.f107988n.m101575f(null, null, this);
    }
}
