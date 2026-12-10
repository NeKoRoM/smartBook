package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 176)
@DebugMetadata(m151440c = "io.ktor.utils.io.ReadSessionKt", m151441f = "ReadSession.kt", m151442l = {23, 27, 30}, m151443m = "read")
final class ReadSessionKt$read$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170069l;

    /* JADX INFO: renamed from: m */
    Object f170070m;

    /* JADX INFO: renamed from: n */
    int f170071n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f170072o;

    /* JADX INFO: renamed from: p */
    int f170073p;

    ReadSessionKt$read$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170072o = obj;
        this.f170073p |= Integer.MIN_VALUE;
        return ReadSessionKt.m148694d(null, 0, null, this);
    }
}
