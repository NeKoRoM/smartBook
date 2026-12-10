package io.ktor.utils.p391io.jvm.javaio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.jvm.javaio.WritingKt", m151441f = "Writing.kt", m151442l = {22}, m151443m = "copyTo")
final class WritingKt$copyTo$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170305l;

    /* JADX INFO: renamed from: m */
    Object f170306m;

    /* JADX INFO: renamed from: n */
    Object f170307n;

    /* JADX INFO: renamed from: o */
    long f170308o;

    /* JADX INFO: renamed from: p */
    long f170309p;

    /* JADX INFO: renamed from: q */
    long f170310q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f170311r;

    /* JADX INFO: renamed from: s */
    int f170312s;

    WritingKt$copyTo$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170311r = obj;
        this.f170312s |= Integer.MIN_VALUE;
        return WritingKt.m149170a(null, null, 0L, this);
    }
}
