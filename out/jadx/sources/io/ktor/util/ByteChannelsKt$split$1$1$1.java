package io.ktor.util;

import io.ktor.utils.p391io.ByteChannel;
import io.ktor.utils.p391io.core.ByteReadPacket;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.util.ByteChannelsKt$split$1$1$1", m151441f = "ByteChannels.kt", m151442l = {26}, m151443m = "invokeSuspend")
final class ByteChannelsKt$split$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f169115l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ByteChannel f169116m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteReadPacket f169117n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelsKt$split$1$1$1(ByteChannel byteChannel, ByteReadPacket byteReadPacket, Continuation continuation) {
        super(2, continuation);
        this.f169116m = byteChannel;
        this.f169117n = byteReadPacket;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ByteChannelsKt$split$1$1$1(this.f169116m, this.f169117n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ByteChannelsKt$split$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f169115l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ByteChannel byteChannel = this.f169116m;
            ByteReadPacket byteReadPacketM148832X0 = this.f169117n.m148832X0();
            this.f169115l = 1;
            if (byteChannel.mo148455i(byteReadPacketM148832X0, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
