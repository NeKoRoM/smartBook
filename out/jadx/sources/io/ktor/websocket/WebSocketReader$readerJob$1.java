package io.ktor.websocket;

import io.ktor.util.cio.ChannelIOException;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.WebSocketReader$readerJob$1", m151441f = "WebSocketReader.kt", m151442l = {40}, m151443m = "invokeSuspend")
final class WebSocketReader$readerJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f170608l;

    /* JADX INFO: renamed from: m */
    int f170609m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ObjectPool f170610n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ WebSocketReader f170611o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebSocketReader$readerJob$1(ObjectPool objectPool, WebSocketReader webSocketReader, Continuation continuation) {
        super(2, continuation);
        this.f170610n = objectPool;
        this.f170611o = webSocketReader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WebSocketReader$readerJob$1(this.f170610n, this.f170611o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WebSocketReader$readerJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX INFO: Infinite loop detected, blocks: 4, insns: 0 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        ByteBuffer byteBuffer;
        FrameTooBigException e3;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f170609m;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                ByteBuffer byteBuffer2 = (ByteBuffer) this.f170610n.mo147450E1();
                try {
                    WebSocketReader webSocketReader = this.f170611o;
                    this.f170608l = byteBuffer2;
                    this.f170609m = 1;
                    if (webSocketReader.m149332g(byteBuffer2, this) == objF) {
                        return objF;
                    }
                } catch (ChannelIOException unused) {
                    byteBuffer = byteBuffer2;
                    ReceiveChannel.DefaultImpls.m158988a(this.f170611o.queue, null, 1, null);
                    this.f170610n.mo148996J0(byteBuffer);
                    SendChannel.DefaultImpls.m158990a(this.f170611o.queue, null, 1, null);
                    return Unit.f175455a;
                } catch (FrameTooBigException e4) {
                    byteBuffer = byteBuffer2;
                    e3 = e4;
                    this.f170611o.queue.mo147634f(e3);
                    this.f170610n.mo148996J0(byteBuffer);
                    SendChannel.DefaultImpls.m158990a(this.f170611o.queue, null, 1, null);
                    return Unit.f175455a;
                } catch (ClosedChannelException | CancellationException unused2) {
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
                byteBuffer = byteBuffer2;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                byteBuffer = (ByteBuffer) this.f170608l;
                try {
                    ResultKt.m150695b(obj);
                } catch (ChannelIOException unused3) {
                    ReceiveChannel.DefaultImpls.m158988a(this.f170611o.queue, null, 1, null);
                } catch (FrameTooBigException e5) {
                    e3 = e5;
                    this.f170611o.queue.mo147634f(e3);
                } catch (ClosedChannelException | CancellationException unused4) {
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            }
            this.f170610n.mo148996J0(byteBuffer);
            SendChannel.DefaultImpls.m158990a(this.f170611o.queue, null, 1, null);
            return Unit.f175455a;
        } catch (Throwable th4) {
            this.f170610n.mo148996J0(objF);
            SendChannel.DefaultImpls.m158990a(this.f170611o.queue, null, 1, null);
            throw th4;
        }
    }
}
