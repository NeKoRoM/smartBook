package io.ktor.utils.p391io.jvm.nio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.jvm.nio.ReadingKt", m151441f = "Reading.kt", m151442l = {40}, m151443m = "copyTo")
final class ReadingKt$copyTo$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170313l;

    /* JADX INFO: renamed from: m */
    Object f170314m;

    /* JADX INFO: renamed from: n */
    Object f170315n;

    /* JADX INFO: renamed from: o */
    Object f170316o;

    /* JADX INFO: renamed from: p */
    long f170317p;

    /* JADX INFO: renamed from: q */
    int f170318q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f170319r;

    /* JADX INFO: renamed from: s */
    int f170320s;

    ReadingKt$copyTo$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170319r = obj;
        this.f170320s |= Integer.MIN_VALUE;
        return ReadingKt.m149172a(null, null, 0L, this);
    }
}
