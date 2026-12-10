package com.kursx.smartbook.server;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.AutomaticTextTranslator", m151441f = "AutomaticTextTranslator.kt", m151442l = {120}, m151443m = "findOfflineTranslation")
final class AutomaticTextTranslator$findOfflineTranslation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f114439l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f114440m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AutomaticTextTranslator f114441n;

    /* JADX INFO: renamed from: o */
    int f114442o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AutomaticTextTranslator$findOfflineTranslation$1(AutomaticTextTranslator automaticTextTranslator, Continuation continuation) {
        super(continuation);
        this.f114441n = automaticTextTranslator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f114440m = obj;
        this.f114442o |= Integer.MIN_VALUE;
        return this.f114441n.m106018e(null, null, this);
    }
}
