package com.kursx.smartbook.load;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.load.LoadActivity", m151441f = "LoadActivity.kt", m151442l = {160}, m151443m = "redirect")
final class LoadActivity$redirect$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f111071l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f111072m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ LoadActivity f111073n;

    /* JADX INFO: renamed from: o */
    int f111074o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoadActivity$redirect$1(LoadActivity loadActivity, Continuation continuation) {
        super(continuation);
        this.f111073n = loadActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f111072m = obj;
        this.f111074o |= Integer.MIN_VALUE;
        return this.f111073n.m103973e1(null, this);
    }
}
