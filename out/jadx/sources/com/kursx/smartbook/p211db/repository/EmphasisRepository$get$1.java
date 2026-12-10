package com.kursx.smartbook.p211db.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.EmphasisRepository", m151441f = "EmphasisRepository.kt", m151442l = {25}, m151443m = "get")
final class EmphasisRepository$get$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f108004l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f108005m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ EmphasisRepository f108006n;

    /* JADX INFO: renamed from: o */
    int f108007o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EmphasisRepository$get$1(EmphasisRepository emphasisRepository, Continuation continuation) {
        super(continuation);
        this.f108006n = emphasisRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f108005m = obj;
        this.f108007o |= Integer.MIN_VALUE;
        return this.f108006n.m101583d(null, this);
    }
}
