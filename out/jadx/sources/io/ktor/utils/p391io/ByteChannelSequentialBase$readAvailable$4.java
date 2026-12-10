package io.ktor.utils.p391io;

import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {IronSourceError.ERROR_NON_EXISTENT_INSTANCE}, m151443m = "readAvailable$suspendImpl")
final class ByteChannelSequentialBase$readAvailable$4 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169769l;

    /* JADX INFO: renamed from: m */
    Object f169770m;

    /* JADX INFO: renamed from: n */
    int f169771n;

    /* JADX INFO: renamed from: o */
    int f169772o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f169773p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ByteChannelSequentialBase f169774q;

    /* JADX INFO: renamed from: r */
    int f169775r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$readAvailable$4(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169774q = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169773p = obj;
        this.f169775r |= Integer.MIN_VALUE;
        return ByteChannelSequentialBase.m148509N0(this.f169774q, null, 0, 0, this);
    }
}
