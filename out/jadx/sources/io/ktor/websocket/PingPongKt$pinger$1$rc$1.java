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

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.PingPongKt$pinger$1$rc$1", m151441f = "PingPong.kt", m151442l = {75, 79}, m151443m = "invokeSuspend")
final class PingPongKt$pinger$1$rc$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f170481l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SendChannel f170482m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f170483n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Channel f170484o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PingPongKt$pinger$1$rc$1(SendChannel sendChannel, String str, Channel channel, Continuation continuation) {
        super(2, continuation);
        this.f170482m = sendChannel;
        this.f170483n = str;
        this.f170484o = channel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PingPongKt$pinger$1$rc$1(this.f170482m, this.f170483n, this.f170484o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PingPongKt$pinger$1$rc$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0067 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x007e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0099  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0065 -> B:20:0x0068). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r1 = r8.f170481l
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L13
            kotlin.ResultKt.m150695b(r9)
            goto L68
        L13:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1b:
            kotlin.ResultKt.m150695b(r9)
            goto L5d
        L1f:
            kotlin.ResultKt.m150695b(r9)
            org.slf4j.Logger r9 = io.ktor.websocket.DefaultWebSocketSessionKt.m149233e()
            java.lang.String r1 = "WebSocket Pinger: sending ping frame"
            r9.mo165246i(r1)
            kotlinx.coroutines.channels.SendChannel r9 = r8.f170482m
            io.ktor.websocket.Frame$Ping r1 = new io.ktor.websocket.Frame$Ping
            java.lang.String r5 = r8.f170483n
            java.nio.charset.Charset r6 = kotlin.text.Charsets.ISO_8859_1
            java.nio.charset.Charset r7 = kotlin.text.Charsets.UTF_8
            boolean r7 = kotlin.jvm.internal.Intrinsics.m151739e(r6, r7)
            if (r7 == 0) goto L40
            byte[] r5 = kotlin.text.StringsKt.m157978x(r5)
            goto L51
        L40:
            java.nio.charset.CharsetEncoder r6 = r6.newEncoder()
            java.lang.String r7 = "charset.newEncoder()"
            kotlin.jvm.internal.Intrinsics.m151743i(r6, r7)
            int r7 = r5.length()
            byte[] r5 = io.ktor.utils.p391io.charsets.CharsetJVMKt.m148731g(r6, r5, r2, r7)
        L51:
            r1.<init>(r5)
            r8.f170481l = r4
            java.lang.Object r9 = r9.mo147631H(r1, r8)
            if (r9 != r0) goto L5d
            return r0
        L5d:
            kotlinx.coroutines.channels.Channel r9 = r8.f170484o
            r8.f170481l = r3
            java.lang.Object r9 = r9.mo158816G(r8)
            if (r9 != r0) goto L68
            return r0
        L68:
            io.ktor.websocket.Frame$Pong r9 = (io.ktor.websocket.Frame.Pong) r9
            byte[] r1 = r9.getData()
            java.nio.charset.Charset r4 = kotlin.text.Charsets.ISO_8859_1
            int r5 = r1.length
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2, r5, r4)
            java.lang.String r1 = r8.f170483n
            boolean r1 = kotlin.jvm.internal.Intrinsics.m151739e(r6, r1)
            if (r1 == 0) goto L99
            org.slf4j.Logger r0 = io.ktor.websocket.DefaultWebSocketSessionKt.m149233e()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "WebSocket Pinger: received valid pong frame "
            r1.append(r2)
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            r0.mo165246i(r9)
            kotlin.Unit r9 = kotlin.Unit.f175455a
            return r9
        L99:
            org.slf4j.Logger r1 = io.ktor.websocket.DefaultWebSocketSessionKt.m149233e()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "WebSocket Pinger: received invalid pong frame "
            r4.append(r5)
            r4.append(r9)
            java.lang.String r9 = ", continue waiting"
            r4.append(r9)
            java.lang.String r9 = r4.toString()
            r1.mo165246i(r9)
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.PingPongKt$pinger$1$rc$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
