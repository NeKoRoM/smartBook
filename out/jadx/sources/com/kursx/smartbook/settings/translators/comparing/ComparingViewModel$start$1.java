package com.kursx.smartbook.settings.translators.comparing;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.translators.comparing.ComparingViewModel", m151441f = "ComparingViewModel.kt", m151442l = {91, 104}, m151443m = "start")
final class ComparingViewModel$start$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f116755l;

    /* JADX INFO: renamed from: m */
    Object f116756m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f116757n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ComparingViewModel f116758o;

    /* JADX INFO: renamed from: p */
    int f116759p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ComparingViewModel$start$1(ComparingViewModel comparingViewModel, Continuation continuation) {
        super(continuation);
        this.f116758o = comparingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f116757n = obj;
        this.f116759p |= Integer.MIN_VALUE;
        return this.f116758o.m107838D(this);
    }
}
