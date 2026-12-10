package com.kursx.smartbook.p211db.repository;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.EmphasisRepository", m151441f = "EmphasisRepository.kt", m151442l = {IronSourceConstants.SET_WATERFALL_CONFIGURATION}, m151443m = "insert")
final class EmphasisRepository$insert$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f108012l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f108013m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ EmphasisRepository f108014n;

    /* JADX INFO: renamed from: o */
    int f108015o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EmphasisRepository$insert$1(EmphasisRepository emphasisRepository, Continuation continuation) {
        super(continuation);
        this.f108014n = emphasisRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f108013m = obj;
        this.f108015o |= Integer.MIN_VALUE;
        return this.f108014n.m101585f(null, this);
    }
}
