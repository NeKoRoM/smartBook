package com.kursx.smartbook.server.p220ai;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.ai.AiTextTranslator", m151441f = "AiTextTranslator.kt", m151442l = {IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN}, m151443m = "translate")
final class AiTextTranslator$translate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f114652l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AiTextTranslator f114653m;

    /* JADX INFO: renamed from: n */
    int f114654n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AiTextTranslator$translate$1(AiTextTranslator aiTextTranslator, Continuation continuation) {
        super(continuation);
        this.f114653m = aiTextTranslator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f114652l = obj;
        this.f114654n |= Integer.MIN_VALUE;
        return this.f114653m.mo106015b(null, null, null, null, this);
    }
}
