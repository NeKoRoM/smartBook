package com.kursx.smartbook.translation.translator;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.translator.TranslatorFragment", m151441f = "TranslatorFragment.kt", m151442l = {492}, m151443m = "updateScreen")
final class TranslatorFragment$updateScreen$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f120872l;

    /* JADX INFO: renamed from: m */
    Object f120873m;

    /* JADX INFO: renamed from: n */
    Object f120874n;

    /* JADX INFO: renamed from: o */
    Object f120875o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f120876p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ TranslatorFragment f120877q;

    /* JADX INFO: renamed from: r */
    int f120878r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslatorFragment$updateScreen$1(TranslatorFragment translatorFragment, Continuation continuation) {
        super(continuation);
        this.f120877q = translatorFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f120876p = obj;
        this.f120878r |= Integer.MIN_VALUE;
        return this.f120877q.m110734t1(null, null, this);
    }
}
