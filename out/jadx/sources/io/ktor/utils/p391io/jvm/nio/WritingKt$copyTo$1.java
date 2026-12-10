package io.ktor.utils.p391io.jvm.nio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.jvm.nio.WritingKt", m151441f = "Writing.kt", m151442l = {46}, m151443m = "copyTo")
final class WritingKt$copyTo$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170325l;

    /* JADX INFO: renamed from: m */
    Object f170326m;

    /* JADX INFO: renamed from: n */
    Object f170327n;

    /* JADX INFO: renamed from: o */
    long f170328o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f170329p;

    /* JADX INFO: renamed from: q */
    int f170330q;

    WritingKt$copyTo$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170329p = obj;
        this.f170330q |= Integer.MIN_VALUE;
        return WritingKt.m149174a(null, null, 0L, this);
    }
}
