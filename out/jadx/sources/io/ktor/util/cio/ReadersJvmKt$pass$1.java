package io.ktor.util.cio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 176)
@DebugMetadata(m151440c = "io.ktor.util.cio.ReadersJvmKt", m151441f = "ReadersJvm.kt", m151442l = {18}, m151443m = "pass")
final class ReadersJvmKt$pass$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169277l;

    /* JADX INFO: renamed from: m */
    Object f169278m;

    /* JADX INFO: renamed from: n */
    Object f169279n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f169280o;

    /* JADX INFO: renamed from: p */
    int f169281p;

    ReadersJvmKt$pass$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169280o = obj;
        this.f169281p |= Integer.MIN_VALUE;
        return ReadersJvmKt.m148183a(null, null, null, this);
    }
}
