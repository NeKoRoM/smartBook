package io.ktor.util.cio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.util.cio.ReadersKt", m151441f = "Readers.kt", m151442l = {15}, m151443m = "toByteArray")
final class ReadersKt$toByteArray$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f169282l;

    /* JADX INFO: renamed from: m */
    int f169283m;

    ReadersKt$toByteArray$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169282l = obj;
        this.f169283m |= Integer.MIN_VALUE;
        return ReadersKt.m148184a(null, 0, this);
    }
}
