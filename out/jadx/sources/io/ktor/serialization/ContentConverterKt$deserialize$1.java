package io.ktor.serialization;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.serialization.ContentConverterKt", m151441f = "ContentConverter.kt", m151442l = {128}, m151443m = "deserialize")
final class ContentConverterKt$deserialize$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169085l;

    /* JADX INFO: renamed from: m */
    Object f169086m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169087n;

    /* JADX INFO: renamed from: o */
    int f169088o;

    ContentConverterKt$deserialize$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169087n = obj;
        this.f169088o |= Integer.MIN_VALUE;
        return ContentConverterKt.m148036a(null, null, null, null, this);
    }
}
