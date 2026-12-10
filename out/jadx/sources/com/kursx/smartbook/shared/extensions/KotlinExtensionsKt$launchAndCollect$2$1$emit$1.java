package com.kursx.smartbook.shared.extensions;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
public final class KotlinExtensionsKt$launchAndCollect$2$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f118182l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ KotlinExtensionsKt$launchAndCollect$2.C156341 f118183m;

    /* JADX INFO: renamed from: n */
    int f118184n;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f118182l = obj;
        this.f118184n |= Integer.MIN_VALUE;
        return this.f118183m.emit(null, this);
    }
}
