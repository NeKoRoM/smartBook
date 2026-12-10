package com.kursx.smartbook.shared.extensions;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
public final class KotlinExtensionsKt$launchAndCollect$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f118173l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ KotlinExtensionsKt$launchAndCollect$1.C156331 f118174m;

    /* JADX INFO: renamed from: n */
    int f118175n;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f118173l = obj;
        this.f118175n |= Integer.MIN_VALUE;
        return this.f118174m.emit(null, this);
    }
}
