package com.kursx.smartbook.translation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.BottomTranslationLayout", m151441f = "BottomTranslationLayout.kt", m151442l = {318}, m151443m = "showEmptyLayout")
final class BottomTranslationLayout$showEmptyLayout$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f119680l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f119681m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BottomTranslationLayout f119682n;

    /* JADX INFO: renamed from: o */
    int f119683o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BottomTranslationLayout$showEmptyLayout$1(BottomTranslationLayout bottomTranslationLayout, Continuation continuation) {
        super(continuation);
        this.f119682n = bottomTranslationLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f119681m = obj;
        this.f119683o |= Integer.MIN_VALUE;
        return this.f119682n.m109996Q(null, null, this);
    }
}
