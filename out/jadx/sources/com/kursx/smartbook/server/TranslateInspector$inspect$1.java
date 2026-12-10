package com.kursx.smartbook.server;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.TranslateInspector", m151441f = "TranslateInspector.kt", m151442l = {49}, m151443m = "inspect")
final class TranslateInspector$inspect$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f114625l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ TranslateInspector f114626m;

    /* JADX INFO: renamed from: n */
    int f114627n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslateInspector$inspect$1(TranslateInspector translateInspector, Continuation continuation) {
        super(continuation);
        this.f114626m = translateInspector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f114625l = obj;
        this.f114627n |= Integer.MIN_VALUE;
        return this.f114626m.m106126c(null, null, this);
    }
}
