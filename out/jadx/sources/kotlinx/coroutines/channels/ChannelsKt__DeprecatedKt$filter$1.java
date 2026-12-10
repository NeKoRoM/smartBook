package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "E", "Lkotlinx/coroutines/channels/ProducerScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filter$1", m151441f = "Deprecated.kt", m151442l = {228, 229, 229}, m151443m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$filter$1 extends SuspendLambda implements Function2<ProducerScope<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f181001l;

    /* JADX INFO: renamed from: m */
    Object f181002m;

    /* JADX INFO: renamed from: n */
    int f181003n;

    /* JADX INFO: renamed from: o */
    private /* synthetic */ Object f181004o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ReceiveChannel f181005p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function2 f181006q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelsKt__DeprecatedKt$filter$1(ReceiveChannel receiveChannel, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f181005p = receiveChannel;
        this.f181006q = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ChannelsKt__DeprecatedKt$filter$1 channelsKt__DeprecatedKt$filter$1 = new ChannelsKt__DeprecatedKt$filter$1(this.f181005p, this.f181006q, continuation);
        channelsKt__DeprecatedKt$filter$1.f181004o = obj;
        return channelsKt__DeprecatedKt$filter$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope producerScope, Continuation continuation) {
        return ((ChannelsKt__DeprecatedKt$filter$1) create(producerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0068  */
    /* JADX WARN: Code duplicated, block: B:20:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x007d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0089  */
    /* JADX WARN: Code duplicated, block: B:26:0x0097 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0098  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r1 = r9.f181003n
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L43
            if (r1 == r5) goto L37
            if (r1 == r4) goto L26
            if (r1 != r3) goto L1e
            java.lang.Object r1 = r9.f181001l
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r6 = r9.f181004o
            kotlinx.coroutines.channels.ProducerScope r6 = (kotlinx.coroutines.channels.ProducerScope) r6
            kotlin.ResultKt.m150695b(r10)
            goto L51
        L1e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L26:
            java.lang.Object r1 = r9.f181002m
            java.lang.Object r6 = r9.f181001l
            kotlinx.coroutines.channels.ChannelIterator r6 = (kotlinx.coroutines.channels.ChannelIterator) r6
            java.lang.Object r7 = r9.f181004o
            kotlinx.coroutines.channels.ProducerScope r7 = (kotlinx.coroutines.channels.ProducerScope) r7
            kotlin.ResultKt.m150695b(r10)
            r8 = r6
            r6 = r1
            r1 = r8
            goto L81
        L37:
            java.lang.Object r1 = r9.f181001l
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r6 = r9.f181004o
            kotlinx.coroutines.channels.ProducerScope r6 = (kotlinx.coroutines.channels.ProducerScope) r6
            kotlin.ResultKt.m150695b(r10)
            goto L60
        L43:
            kotlin.ResultKt.m150695b(r10)
            java.lang.Object r10 = r9.f181004o
            kotlinx.coroutines.channels.ProducerScope r10 = (kotlinx.coroutines.channels.ProducerScope) r10
            kotlinx.coroutines.channels.ReceiveChannel r1 = r9.f181005p
            kotlinx.coroutines.channels.ChannelIterator r1 = r1.iterator()
            r6 = r10
        L51:
            r9.f181004o = r6
            r9.f181001l = r1
            r9.f181002m = r2
            r9.f181003n = r5
            java.lang.Object r10 = r1.mo158840a(r9)
            if (r10 != r0) goto L60
            return r0
        L60:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L9a
            java.lang.Object r10 = r1.next()
            kotlin.jvm.functions.Function2 r7 = r9.f181006q
            r9.f181004o = r6
            r9.f181001l = r1
            r9.f181002m = r10
            r9.f181003n = r4
            java.lang.Object r7 = r7.invoke(r10, r9)
            if (r7 != r0) goto L7d
            return r0
        L7d:
            r8 = r6
            r6 = r10
            r10 = r7
            r7 = r8
        L81:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L98
            r9.f181004o = r7
            r9.f181001l = r1
            r9.f181002m = r2
            r9.f181003n = r3
            java.lang.Object r10 = r7.mo147631H(r6, r9)
            if (r10 != r0) goto L98
            return r0
        L98:
            r6 = r7
            goto L51
        L9a:
            kotlin.Unit r10 = kotlin.Unit.f175455a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filter$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
