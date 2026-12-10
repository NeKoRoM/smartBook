package com.kursx.smartbook.p211db.repository;

import com.json.C13864o6;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.DividingRepository", m151441f = "DividingRepository.kt", m151442l = {C13864o6.f102389f}, m151443m = "getBy")
final class DividingRepository$getBy$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107982l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f107983m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DividingRepository f107984n;

    /* JADX INFO: renamed from: o */
    int f107985o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DividingRepository$getBy$1(DividingRepository dividingRepository, Continuation continuation) {
        super(continuation);
        this.f107984n = dividingRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107983m = obj;
        this.f107985o |= Integer.MIN_VALUE;
        return this.f107984n.m101574e(null, null, this);
    }
}
