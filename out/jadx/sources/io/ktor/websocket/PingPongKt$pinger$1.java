package io.ktor.websocket;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.PingPongKt$pinger$1", m151441f = "PingPong.kt", m151442l = {64, IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY, 96}, m151443m = "invokeSuspend")
final class PingPongKt$pinger$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f170471l;

    /* JADX INFO: renamed from: m */
    Object f170472m;

    /* JADX INFO: renamed from: n */
    int f170473n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ long f170474o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ long f170475p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function2 f170476q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Channel f170477r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ SendChannel f170478s;

    /* JADX INFO: renamed from: io.ktor.websocket.PingPongKt$pinger$1$1 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "io.ktor.websocket.PingPongKt$pinger$1$1", m151441f = "PingPong.kt", m151442l = {66}, m151443m = "invokeSuspend")
    static final class C247571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f170479l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Channel f170480m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C247571(Channel channel, Continuation continuation) {
            super(2, continuation);
            this.f170480m = channel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C247571(this.f170480m, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C247571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Channel channel;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f170479l;
            if (i3 != 0 && i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            do {
                channel = this.f170480m;
                this.f170479l = 1;
            } while (channel.mo158816G(this) != objF);
            return objF;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PingPongKt$pinger$1(long j3, long j4, Function2 function2, Channel channel, SendChannel sendChannel, Continuation continuation) {
        super(2, continuation);
        this.f170474o = j3;
        this.f170475p = j4;
        this.f170476q = function2;
        this.f170477r = channel;
        this.f170478s = sendChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PingPongKt$pinger$1(this.f170474o, this.f170475p, this.f170476q, this.f170477r, this.f170478s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PingPongKt$pinger$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0086  */
    /* JADX WARN: Code duplicated, block: B:24:0x00bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00c9 A[Catch: CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e3, CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e3, CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e3, TRY_LEAVE, TryCatch #0 {CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e3, blocks: (B:7:0x0012, B:12:0x0027, B:12:0x0027, B:12:0x0027, B:25:0x00bc, B:25:0x00bc, B:25:0x00bc, B:27:0x00c9, B:27:0x00c9, B:27:0x00c9, B:18:0x0070, B:18:0x0070, B:18:0x0070, B:22:0x0087, B:22:0x0087, B:22:0x0087, B:15:0x0034, B:15:0x0034, B:15:0x0034), top: B:34:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00e0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00e1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00b9 -> B:25:0x00bc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.PingPongKt$pinger$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
