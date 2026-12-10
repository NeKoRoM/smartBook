package io.ktor.utils.p391io;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialJVM", m151441f = "ByteChannelSequentialJVM.kt", m151442l = {IronSourceConstants.SET_WATERFALL_CONFIGURATION}, m151443m = "writeFullySuspend")
final class ByteChannelSequentialJVM$writeFullySuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169945l;

    /* JADX INFO: renamed from: m */
    Object f169946m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169947n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteChannelSequentialJVM f169948o;

    /* JADX INFO: renamed from: p */
    int f169949p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialJVM$writeFullySuspend$1(ByteChannelSequentialJVM byteChannelSequentialJVM, Continuation continuation) {
        super(continuation);
        this.f169948o = byteChannelSequentialJVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169947n = obj;
        this.f169949p |= Integer.MIN_VALUE;
        return this.f169948o.m148603V1(null, this);
    }
}
