package com.kursx.smartbook.p211db.repository;

import io.appmetrica.analytics.impl.C24020c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.EmphasisRepository", m151441f = "EmphasisRepository.kt", m151442l = {C24020c9.f164483J}, m151443m = "getForEditing")
final class EmphasisRepository$getForEditing$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f108008l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f108009m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ EmphasisRepository f108010n;

    /* JADX INFO: renamed from: o */
    int f108011o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EmphasisRepository$getForEditing$1(EmphasisRepository emphasisRepository, Continuation continuation) {
        super(continuation);
        this.f108010n = emphasisRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f108009m = obj;
        this.f108011o |= Integer.MIN_VALUE;
        return this.f108010n.m101584e(this);
    }
}
