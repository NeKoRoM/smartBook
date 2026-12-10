package io.ktor.utils.p391io;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT}, m151443m = "awaitAtLeastNBytesAvailableForWrite$ktor_io")
final class ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169729l;

    /* JADX INFO: renamed from: m */
    int f169730m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169731n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteChannelSequentialBase f169732o;

    /* JADX INFO: renamed from: p */
    int f169733p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169732o = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169731n = obj;
        this.f169733p |= Integer.MIN_VALUE;
        return this.f169732o.m148582p0(0, this);
    }
}
