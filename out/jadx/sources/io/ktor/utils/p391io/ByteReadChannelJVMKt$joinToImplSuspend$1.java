package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteReadChannelJVMKt", m151441f = "ByteReadChannelJVM.kt", m151442l = {261}, m151443m = "joinToImplSuspend")
final class ByteReadChannelJVMKt$joinToImplSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169969l;

    /* JADX INFO: renamed from: m */
    boolean f169970m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169971n;

    /* JADX INFO: renamed from: o */
    int f169972o;

    ByteReadChannelJVMKt$joinToImplSuspend$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169971n = obj;
        this.f169972o |= Integer.MIN_VALUE;
        return ByteReadChannelJVMKt.m148612e(null, null, false, this);
    }
}
