package io.ktor.util;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.util.DeflaterKt", m151441f = "Deflater.kt", m151442l = {43, 44}, m151443m = "putGzipTrailer")
final class DeflaterKt$putGzipTrailer$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169170l;

    /* JADX INFO: renamed from: m */
    Object f169171m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169172n;

    /* JADX INFO: renamed from: o */
    int f169173o;

    DeflaterKt$putGzipTrailer$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169172n = obj;
        this.f169173o |= Integer.MIN_VALUE;
        return DeflaterKt.m148101i(null, null, null, this);
    }
}
