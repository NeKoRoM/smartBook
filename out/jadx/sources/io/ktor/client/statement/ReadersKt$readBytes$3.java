package io.ktor.client.statement;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.statement.ReadersKt", m151441f = "Readers.kt", m151442l = {24}, m151443m = "readBytes")
final class ReadersKt$readBytes$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f167573l;

    /* JADX INFO: renamed from: m */
    int f167574m;

    ReadersKt$readBytes$3(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167573l = obj;
        this.f167574m |= Integer.MIN_VALUE;
        return ReadersKt.m146817b(null, this);
    }
}
