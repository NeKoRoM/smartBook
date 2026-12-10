package com.kursx.smartbook.shared.extensions;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.extensions.ExtensionsKt", m151441f = "Extensions.kt", m151442l = {80}, m151443m = "suspendMap")
final class ExtensionsKt$suspendMap$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f118132l;

    /* JADX INFO: renamed from: m */
    Object f118133m;

    /* JADX INFO: renamed from: n */
    Object f118134n;

    /* JADX INFO: renamed from: o */
    Object f118135o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f118136p;

    /* JADX INFO: renamed from: q */
    int f118137q;

    ExtensionsKt$suspendMap$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f118136p = obj;
        this.f118137q |= Integer.MIN_VALUE;
        return ExtensionsKt.m108741m(null, null, this);
    }
}
