package io.ktor.util;

import com.google.protobuf.DescriptorProtos;
import io.appmetrica.analytics.impl.C24020c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.util.DeflaterKt", m151441f = "Deflater.kt", m151442l = {37, C24020c9.f164484K, DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "putGzipHeader")
final class DeflaterKt$putGzipHeader$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169167l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169168m;

    /* JADX INFO: renamed from: n */
    int f169169n;

    DeflaterKt$putGzipHeader$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169168m = obj;
        this.f169169n |= Integer.MIN_VALUE;
        return DeflaterKt.m148100h(null, this);
    }
}
