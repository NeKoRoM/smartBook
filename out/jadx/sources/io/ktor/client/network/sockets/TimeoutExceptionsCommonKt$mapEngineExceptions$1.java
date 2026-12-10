package io.ktor.client.network.sockets;

import io.appmetrica.analytics.impl.C24020c9;
import io.ktor.utils.p391io.ByteChannel;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteReadChannelKt;
import io.ktor.utils.p391io.WriterScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.network.sockets.TimeoutExceptionsCommonKt$mapEngineExceptions$1", m151441f = "TimeoutExceptionsCommon.kt", m151442l = {C24020c9.f164484K}, m151443m = "invokeSuspend")
final class TimeoutExceptionsCommonKt$mapEngineExceptions$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f166690l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ByteReadChannel f166691m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteChannel f166692n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeoutExceptionsCommonKt$mapEngineExceptions$1(ByteReadChannel byteReadChannel, ByteChannel byteChannel, Continuation continuation) {
        super(2, continuation);
        this.f166691m = byteReadChannel;
        this.f166692n = byteChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TimeoutExceptionsCommonKt$mapEngineExceptions$1(this.f166691m, this.f166692n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(WriterScope writerScope, Continuation continuation) {
        return ((TimeoutExceptionsCommonKt$mapEngineExceptions$1) create(writerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166690l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                ByteReadChannel byteReadChannel = this.f166691m;
                ByteChannel byteChannel = this.f166692n;
                this.f166690l = 1;
                if (ByteReadChannelKt.m148615c(byteReadChannel, byteChannel, 0L, this, 2, null) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
        } catch (Throwable th) {
            this.f166691m.mo148462m(th);
        }
        return Unit.f175455a;
    }
}
