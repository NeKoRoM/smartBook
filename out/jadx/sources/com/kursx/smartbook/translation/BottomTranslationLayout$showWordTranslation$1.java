package com.kursx.smartbook.translation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.BottomTranslationLayout", m151441f = "BottomTranslationLayout.kt", m151442l = {437}, m151443m = "showWordTranslation$suspendImpl")
final class BottomTranslationLayout$showWordTranslation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f119684l;

    /* JADX INFO: renamed from: m */
    Object f119685m;

    /* JADX INFO: renamed from: n */
    Object f119686n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f119687o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ BottomTranslationLayout f119688p;

    /* JADX INFO: renamed from: q */
    int f119689q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BottomTranslationLayout$showWordTranslation$1(BottomTranslationLayout bottomTranslationLayout, Continuation continuation) {
        super(continuation);
        this.f119688p = bottomTranslationLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f119687o = obj;
        this.f119689q |= Integer.MIN_VALUE;
        return BottomTranslationLayout.m109998T(this.f119688p, null, null, null, this);
    }
}
