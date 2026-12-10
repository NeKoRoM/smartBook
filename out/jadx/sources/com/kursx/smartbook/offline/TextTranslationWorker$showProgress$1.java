package com.kursx.smartbook.offline;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.offline.TextTranslationWorker", m151441f = "TextTranslationWorker.kt", m151442l = {243}, m151443m = "showProgress")
final class TextTranslationWorker$showProgress$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f111814l;

    /* JADX INFO: renamed from: m */
    float f111815m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f111816n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ TextTranslationWorker f111817o;

    /* JADX INFO: renamed from: p */
    int f111818p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextTranslationWorker$showProgress$1(TextTranslationWorker textTranslationWorker, Continuation continuation) {
        super(continuation);
        this.f111817o = textTranslationWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f111816n = obj;
        this.f111818p |= Integer.MIN_VALUE;
        return this.f111817o.m104393O(0.0f, this);
    }
}
