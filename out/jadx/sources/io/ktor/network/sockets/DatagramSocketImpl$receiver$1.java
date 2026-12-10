package io.ktor.network.sockets;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lio/ktor/network/sockets/Datagram;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.sockets.DatagramSocketImpl$receiver$1", m151441f = "DatagramSocketImpl.kt", m151442l = {IronSourceConstants.SET_META_DATA_AFTER_INIT, IronSourceConstants.SET_META_DATA_AFTER_INIT}, m151443m = "invokeSuspend")
final class DatagramSocketImpl$receiver$1 extends SuspendLambda implements Function2<ProducerScope<? super Datagram>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f168563l;

    /* JADX INFO: renamed from: m */
    int f168564m;

    /* JADX INFO: renamed from: n */
    private /* synthetic */ Object f168565n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ DatagramSocketImpl f168566o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DatagramSocketImpl$receiver$1(DatagramSocketImpl datagramSocketImpl, Continuation continuation) {
        super(2, continuation);
        this.f168566o = datagramSocketImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DatagramSocketImpl$receiver$1 datagramSocketImpl$receiver$1 = new DatagramSocketImpl$receiver$1(this.f168566o, continuation);
        datagramSocketImpl$receiver$1.f168565n = obj;
        return datagramSocketImpl$receiver$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope producerScope, Continuation continuation) {
        return ((DatagramSocketImpl$receiver$1) create(producerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX WARN: Code duplicated, block: B:21:0x0055 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0056 -> B:15:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r1 = r7.f168564m
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2b
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r1 = r7.f168565n
            kotlinx.coroutines.channels.ProducerScope r1 = (kotlinx.coroutines.channels.ProducerScope) r1
            kotlin.ResultKt.m150695b(r8)     // Catch: java.nio.channels.ClosedChannelException -> L58
            r8 = r1
            goto L32
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1f:
            java.lang.Object r1 = r7.f168563l
            kotlinx.coroutines.channels.SendChannel r1 = (kotlinx.coroutines.channels.SendChannel) r1
            java.lang.Object r4 = r7.f168565n
            kotlinx.coroutines.channels.ProducerScope r4 = (kotlinx.coroutines.channels.ProducerScope) r4
            kotlin.ResultKt.m150695b(r8)     // Catch: java.nio.channels.ClosedChannelException -> L58
            goto L48
        L2b:
            kotlin.ResultKt.m150695b(r8)
            java.lang.Object r8 = r7.f168565n
            kotlinx.coroutines.channels.ProducerScope r8 = (kotlinx.coroutines.channels.ProducerScope) r8
        L32:
            kotlinx.coroutines.channels.SendChannel r1 = r8.mo158703y()     // Catch: java.nio.channels.ClosedChannelException -> L58
            io.ktor.network.sockets.DatagramSocketImpl r4 = r7.f168566o     // Catch: java.nio.channels.ClosedChannelException -> L58
            r7.f168565n = r8     // Catch: java.nio.channels.ClosedChannelException -> L58
            r7.f168563l = r1     // Catch: java.nio.channels.ClosedChannelException -> L58
            r7.f168564m = r3     // Catch: java.nio.channels.ClosedChannelException -> L58
            java.lang.Object r4 = io.ktor.network.sockets.DatagramSocketImpl.m147644s(r4, r7)     // Catch: java.nio.channels.ClosedChannelException -> L58
            if (r4 != r0) goto L45
            return r0
        L45:
            r6 = r4
            r4 = r8
            r8 = r6
        L48:
            r7.f168565n = r4     // Catch: java.nio.channels.ClosedChannelException -> L58
            r5 = 0
            r7.f168563l = r5     // Catch: java.nio.channels.ClosedChannelException -> L58
            r7.f168564m = r2     // Catch: java.nio.channels.ClosedChannelException -> L58
            java.lang.Object r8 = r1.mo147631H(r8, r7)     // Catch: java.nio.channels.ClosedChannelException -> L58
            if (r8 != r0) goto L56
            return r0
        L56:
            r8 = r4
            goto L32
        L58:
            kotlin.Unit r8 = kotlin.Unit.f175455a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.DatagramSocketImpl$receiver$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
