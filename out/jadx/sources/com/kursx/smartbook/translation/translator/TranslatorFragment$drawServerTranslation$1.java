package com.kursx.smartbook.translation.translator;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.translator.TranslatorFragment", m151441f = "TranslatorFragment.kt", m151442l = {436}, m151443m = "drawServerTranslation")
final class TranslatorFragment$drawServerTranslation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f120857l;

    /* JADX INFO: renamed from: m */
    Object f120858m;

    /* JADX INFO: renamed from: n */
    Object f120859n;

    /* JADX INFO: renamed from: o */
    Object f120860o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f120861p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ TranslatorFragment f120862q;

    /* JADX INFO: renamed from: r */
    int f120863r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslatorFragment$drawServerTranslation$1(TranslatorFragment translatorFragment, Continuation continuation) {
        super(continuation);
        this.f120862q = translatorFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f120861p = obj;
        this.f120863r |= Integer.MIN_VALUE;
        return this.f120862q.mo110536f(null, null, this);
    }
}
