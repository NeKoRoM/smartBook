package com.kursx.smartbook.server;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.AutomaticTextTranslator", m151441f = "AutomaticTextTranslator.kt", m151442l = {67, IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY, IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD}, m151443m = "translate$suspendImpl")
final class AutomaticTextTranslator$translate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f114443l;

    /* JADX INFO: renamed from: m */
    Object f114444m;

    /* JADX INFO: renamed from: n */
    Object f114445n;

    /* JADX INFO: renamed from: o */
    Object f114446o;

    /* JADX INFO: renamed from: p */
    Object f114447p;

    /* JADX INFO: renamed from: q */
    Object f114448q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f114449r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ AutomaticTextTranslator f114450s;

    /* JADX INFO: renamed from: t */
    int f114451t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AutomaticTextTranslator$translate$1(AutomaticTextTranslator automaticTextTranslator, Continuation continuation) {
        super(continuation);
        this.f114450s = automaticTextTranslator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f114449r = obj;
        this.f114451t |= Integer.MIN_VALUE;
        return AutomaticTextTranslator.m106014h(this.f114450s, null, null, null, null, this);
    }
}
