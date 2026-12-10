package io.ktor.websocket;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.PingPongKt$ponger$1", m151441f = "PingPong.kt", m151442l = {120, 32}, m151443m = "invokeSuspend")
final class PingPongKt$ponger$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f170486l;

    /* JADX INFO: renamed from: m */
    Object f170487m;

    /* JADX INFO: renamed from: n */
    Object f170488n;

    /* JADX INFO: renamed from: o */
    int f170489o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Channel f170490p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ SendChannel f170491q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PingPongKt$ponger$1(Channel channel, SendChannel sendChannel, Continuation continuation) {
        super(2, continuation);
        this.f170490p = channel;
        this.f170491q = sendChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PingPongKt$ponger$1(this.f170490p, this.f170491q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PingPongKt$ponger$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f A[Catch: all -> 0x001f, TRY_LEAVE, TryCatch #2 {all -> 0x001f, blocks: (B:7:0x001a, B:19:0x0044, B:23:0x0056, B:25:0x005f, B:14:0x0035, B:18:0x0040), top: B:37:0x0008, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0086 A[Catch: ClosedSendChannelException -> 0x0090, TRY_ENTER, TRY_LEAVE, TryCatch #0 {ClosedSendChannelException -> 0x0090, blocks: (B:28:0x0086, B:32:0x008c, B:33:0x008f, B:17:0x003c, B:30:0x008a, B:7:0x001a, B:19:0x0044, B:23:0x0056, B:25:0x005f, B:14:0x0035, B:18:0x0040), top: B:37:0x0008, inners: #1, #2 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0083 -> B:8:0x001d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r1 = r10.f170489o
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L39
            if (r1 == r2) goto L29
            if (r1 != r3) goto L21
            java.lang.Object r1 = r10.f170488n
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r4 = r10.f170487m
            kotlinx.coroutines.channels.ReceiveChannel r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4
            java.lang.Object r5 = r10.f170486l
            kotlinx.coroutines.channels.SendChannel r5 = (kotlinx.coroutines.channels.SendChannel) r5
            kotlin.ResultKt.m150695b(r11)     // Catch: java.lang.Throwable -> L1f
        L1d:
            r11 = r5
            goto L44
        L1f:
            r11 = move-exception
            goto L8a
        L21:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L29:
            java.lang.Object r1 = r10.f170488n
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r4 = r10.f170487m
            kotlinx.coroutines.channels.ReceiveChannel r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4
            java.lang.Object r5 = r10.f170486l
            kotlinx.coroutines.channels.SendChannel r5 = (kotlinx.coroutines.channels.SendChannel) r5
            kotlin.ResultKt.m150695b(r11)     // Catch: java.lang.Throwable -> L1f
            goto L56
        L39:
            kotlin.ResultKt.m150695b(r11)
            kotlinx.coroutines.channels.Channel r4 = r10.f170490p     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L90
            kotlinx.coroutines.channels.SendChannel r11 = r10.f170491q     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L90
            kotlinx.coroutines.channels.ChannelIterator r1 = r4.iterator()     // Catch: java.lang.Throwable -> L1f
        L44:
            r10.f170486l = r11     // Catch: java.lang.Throwable -> L1f
            r10.f170487m = r4     // Catch: java.lang.Throwable -> L1f
            r10.f170488n = r1     // Catch: java.lang.Throwable -> L1f
            r10.f170489o = r2     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r5 = r1.mo158840a(r10)     // Catch: java.lang.Throwable -> L1f
            if (r5 != r0) goto L53
            return r0
        L53:
            r9 = r5
            r5 = r11
            r11 = r9
        L56:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1f
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1f
            r6 = 0
            if (r11 == 0) goto L86
            java.lang.Object r11 = r1.next()     // Catch: java.lang.Throwable -> L1f
            io.ktor.websocket.Frame$Ping r11 = (io.ktor.websocket.Frame.Ping) r11     // Catch: java.lang.Throwable -> L1f
            org.slf4j.Logger r7 = io.ktor.websocket.DefaultWebSocketSessionKt.m149233e()     // Catch: java.lang.Throwable -> L1f
            java.lang.String r8 = "Received ping message, sending pong message"
            r7.mo165246i(r8)     // Catch: java.lang.Throwable -> L1f
            io.ktor.websocket.Frame$Pong r7 = new io.ktor.websocket.Frame$Pong     // Catch: java.lang.Throwable -> L1f
            byte[] r11 = r11.getData()     // Catch: java.lang.Throwable -> L1f
            r7.<init>(r11, r6, r3, r6)     // Catch: java.lang.Throwable -> L1f
            r10.f170486l = r5     // Catch: java.lang.Throwable -> L1f
            r10.f170487m = r4     // Catch: java.lang.Throwable -> L1f
            r10.f170488n = r1     // Catch: java.lang.Throwable -> L1f
            r10.f170489o = r3     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r11 = r5.mo147631H(r7, r10)     // Catch: java.lang.Throwable -> L1f
            if (r11 != r0) goto L1d
            return r0
        L86:
            kotlinx.coroutines.channels.ChannelsKt.m158923b(r4, r6)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L90
            goto L90
        L8a:
            throw r11     // Catch: java.lang.Throwable -> L8b
        L8b:
            r0 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.m158923b(r4, r11)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L90
            throw r0     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L90
        L90:
            kotlin.Unit r11 = kotlin.Unit.f175455a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.PingPongKt$ponger$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
