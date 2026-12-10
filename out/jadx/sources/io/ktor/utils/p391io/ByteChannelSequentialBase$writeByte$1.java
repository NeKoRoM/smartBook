package io.ktor.utils.p391io;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED}, m151443m = "writeByte$suspendImpl")
final class ByteChannelSequentialBase$writeByte$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169861l;

    /* JADX INFO: renamed from: m */
    byte f169862m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169863n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteChannelSequentialBase f169864o;

    /* JADX INFO: renamed from: p */
    int f169865p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$writeByte$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169864o = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169863n = obj;
        this.f169865p |= Integer.MIN_VALUE;
        return ByteChannelSequentialBase.m148567z1(this.f169864o, (byte) 0, this);
    }
}
