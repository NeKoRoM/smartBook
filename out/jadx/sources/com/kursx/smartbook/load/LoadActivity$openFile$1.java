package com.kursx.smartbook.load;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.load.LoadActivity", m151441f = "LoadActivity.kt", m151442l = {289, 299}, m151443m = "openFile")
final class LoadActivity$openFile$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f111064l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f111065m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ LoadActivity f111066n;

    /* JADX INFO: renamed from: o */
    int f111067o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoadActivity$openFile$1(LoadActivity loadActivity, Continuation continuation) {
        super(continuation);
        this.f111066n = loadActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f111065m = obj;
        this.f111067o |= Integer.MIN_VALUE;
        return this.f111066n.m103970b1(null, this);
    }
}
