package com.kursx.smartbook.settings.translators.comparing;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.translators.comparing.ComparingFragment", m151441f = "ComparingFragment.kt", m151442l = {153, 165}, m151443m = "showDropDown")
final class ComparingFragment$showDropDown$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f116700l;

    /* JADX INFO: renamed from: m */
    Object f116701m;

    /* JADX INFO: renamed from: n */
    Object f116702n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f116703o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ComparingFragment f116704p;

    /* JADX INFO: renamed from: q */
    int f116705q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ComparingFragment$showDropDown$1(ComparingFragment comparingFragment, Continuation continuation) {
        super(continuation);
        this.f116704p = comparingFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f116703o = obj;
        this.f116705q |= Integer.MIN_VALUE;
        return this.f116704p.m107802c0(this);
    }
}
