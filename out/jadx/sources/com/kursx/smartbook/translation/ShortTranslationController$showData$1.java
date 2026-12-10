package com.kursx.smartbook.translation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.ShortTranslationController", m151441f = "ShortTranslationController.kt", m151442l = {262}, m151443m = "showData")
final class ShortTranslationController$showData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f119900l;

    /* JADX INFO: renamed from: m */
    Object f119901m;

    /* JADX INFO: renamed from: n */
    Object f119902n;

    /* JADX INFO: renamed from: o */
    Object f119903o;

    /* JADX INFO: renamed from: p */
    Object f119904p;

    /* JADX INFO: renamed from: q */
    Object f119905q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f119906r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ ShortTranslationController f119907s;

    /* JADX INFO: renamed from: t */
    int f119908t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ShortTranslationController$showData$1(ShortTranslationController shortTranslationController, Continuation continuation) {
        super(continuation);
        this.f119907s = shortTranslationController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f119906r = obj;
        this.f119908t |= Integer.MIN_VALUE;
        return this.f119907s.m110076v(null, null, null, null, this);
    }
}
