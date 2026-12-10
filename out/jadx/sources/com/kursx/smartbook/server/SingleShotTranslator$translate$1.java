package com.kursx.smartbook.server;

import com.google.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.SingleShotTranslator", m151441f = "SingleShotTranslator.kt", m151442l = {DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER, 43}, m151443m = "translate")
final class SingleShotTranslator$translate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f114569l;

    /* JADX INFO: renamed from: m */
    Object f114570m;

    /* JADX INFO: renamed from: n */
    Object f114571n;

    /* JADX INFO: renamed from: o */
    Object f114572o;

    /* JADX INFO: renamed from: p */
    Object f114573p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f114574q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ SingleShotTranslator f114575r;

    /* JADX INFO: renamed from: s */
    int f114576s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleShotTranslator$translate$1(SingleShotTranslator singleShotTranslator, Continuation continuation) {
        super(continuation);
        this.f114575r = singleShotTranslator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f114574q = obj;
        this.f114576s |= Integer.MIN_VALUE;
        return this.f114575r.m106119a(null, null, null, null, null, this);
    }
}
