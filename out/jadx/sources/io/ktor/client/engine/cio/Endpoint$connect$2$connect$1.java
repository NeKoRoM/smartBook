package io.ktor.client.engine.cio;

import io.ktor.network.sockets.InetSocketAddress;
import io.ktor.network.sockets.Socket;
import io.ktor.network.sockets.SocketOptions;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Lio/ktor/network/sockets/Socket;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.cio.Endpoint$connect$2$connect$1", m151441f = "Endpoint.kt", m151442l = {156}, m151443m = "invokeSuspend")
final class Endpoint$connect$2$connect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Socket>, Object> {

    /* JADX INFO: renamed from: l */
    int f166598l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Endpoint f166599m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ InetSocketAddress f166600n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ long f166601o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Endpoint$connect$2$connect$1(Endpoint endpoint, InetSocketAddress inetSocketAddress, long j3, Continuation continuation) {
        super(2, continuation);
        this.f166599m = endpoint;
        this.f166600n = inetSocketAddress;
        this.f166601o = j3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Endpoint$connect$2$connect$1(this.f166599m, this.f166600n, this.f166601o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((Endpoint$connect$2$connect$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166598l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ConnectionFactory connectionFactory = this.f166599m.connectionFactory;
            InetSocketAddress inetSocketAddress = this.f166600n;
            final long j3 = this.f166601o;
            Function1<SocketOptions.TCPClientSocketOptions, Unit> function1 = new Function1<SocketOptions.TCPClientSocketOptions, Unit>() { // from class: io.ktor.client.engine.cio.Endpoint$connect$2$connect$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m146219b(SocketOptions.TCPClientSocketOptions connect) {
                    Intrinsics.m151744j(connect, "$this$connect");
                    connect.m147703r(j3);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m146219b((SocketOptions.TCPClientSocketOptions) obj2);
                    return Unit.f175455a;
                }
            };
            this.f166598l = 1;
            obj = connectionFactory.m146186b(inetSocketAddress, function1, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}
