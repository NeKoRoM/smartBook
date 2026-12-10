package com.kursx.smartbook.server.p220ai;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.ai.AiWordTranslator", m151441f = "AiWordTranslator.kt", m151442l = {66}, m151443m = "translate")
final class AiWordTranslator$translate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f114679l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f114680m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AiWordTranslator f114681n;

    /* JADX INFO: renamed from: o */
    int f114682o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AiWordTranslator$translate$1(AiWordTranslator aiWordTranslator, Continuation continuation) {
        super(continuation);
        this.f114681n = aiWordTranslator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f114680m = obj;
        this.f114682o |= Integer.MIN_VALUE;
        return this.f114681n.mo106015b(null, null, null, null, this);
    }
}
