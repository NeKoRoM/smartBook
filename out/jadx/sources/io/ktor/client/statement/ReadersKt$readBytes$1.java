package io.ktor.client.statement;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.statement.ReadersKt", m151441f = "Readers.kt", m151442l = {16}, m151443m = "readBytes")
final class ReadersKt$readBytes$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167570l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f167571m;

    /* JADX INFO: renamed from: n */
    int f167572n;

    ReadersKt$readBytes$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167571m = obj;
        this.f167572n |= Integer.MIN_VALUE;
        return ReadersKt.m146816a(null, 0, this);
    }
}
