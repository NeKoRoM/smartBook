package com.kursx.smartbook.reader.holder.fb2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.holder.fb2.TitleHolder", m151441f = "TitleHolder.kt", m151442l = {50}, m151443m = "initText")
final class TitleHolder$initText$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f113586l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f113587m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TitleHolder f113588n;

    /* JADX INFO: renamed from: o */
    int f113589o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TitleHolder$initText$1(TitleHolder titleHolder, Continuation continuation) {
        super(continuation);
        this.f113588n = titleHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f113587m = obj;
        this.f113589o |= Integer.MIN_VALUE;
        return this.f113588n.mo105526m0(null, 0, null, false, null, this);
    }
}
