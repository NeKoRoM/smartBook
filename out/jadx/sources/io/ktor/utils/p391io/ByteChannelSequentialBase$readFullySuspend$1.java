package io.ktor.utils.p391io;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {IronSourceConstants.SDK_INIT_SUCCESS, IronSourceConstants.INIT_DEFERRED_DATA}, m151443m = "readFullySuspend")
final class ByteChannelSequentialBase$readFullySuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169799l;

    /* JADX INFO: renamed from: m */
    Object f169800m;

    /* JADX INFO: renamed from: n */
    int f169801n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f169802o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ByteChannelSequentialBase f169803p;

    /* JADX INFO: renamed from: q */
    int f169804q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$readFullySuspend$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169803p = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169802o = obj;
        this.f169804q |= Integer.MIN_VALUE;
        return this.f169803p.m148525Z0(null, 0, this);
    }
}
