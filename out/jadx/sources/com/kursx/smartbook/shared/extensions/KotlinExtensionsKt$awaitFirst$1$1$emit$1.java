package com.kursx.smartbook.shared.extensions;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.extensions.KotlinExtensionsKt$awaitFirst$1$1", m151441f = "KotlinExtensions.kt", m151442l = {67}, m151443m = "emit")
public final class KotlinExtensionsKt$awaitFirst$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f118154l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f118155m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ KotlinExtensionsKt$awaitFirst$1.C156321 f118156n;

    /* JADX INFO: renamed from: o */
    int f118157o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinExtensionsKt$awaitFirst$1$1$emit$1(KotlinExtensionsKt$awaitFirst$1.C156321 c156321, Continuation continuation) {
        super(continuation);
        this.f118156n = c156321;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f118155m = obj;
        this.f118157o |= Integer.MIN_VALUE;
        return this.f118156n.emit(null, this);
    }
}
