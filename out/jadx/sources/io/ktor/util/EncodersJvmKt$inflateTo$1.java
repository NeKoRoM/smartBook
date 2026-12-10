package io.ktor.util;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.util.EncodersJvmKt", m151441f = "EncodersJvm.kt", m151442l = {159}, m151443m = "inflateTo")
final class EncodersJvmKt$inflateTo$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    int f169198l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169199m;

    /* JADX INFO: renamed from: n */
    int f169200n;

    EncodersJvmKt$inflateTo$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169199m = obj;
        this.f169200n |= Integer.MIN_VALUE;
        return EncodersJvmKt.m148118d(null, null, null, null, this);
    }
}
