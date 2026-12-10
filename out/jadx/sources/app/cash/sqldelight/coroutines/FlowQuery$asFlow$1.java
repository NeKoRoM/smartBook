package app.cash.sqldelight.coroutines;

import app.cash.sqldelight.Query;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lapp/cash/sqldelight/Query;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "app.cash.sqldelight.coroutines.FlowQuery$asFlow$1", m151441f = "FlowExtensions.kt", m151442l = {47, 48}, m151443m = "invokeSuspend")
final class FlowQuery$asFlow$1 extends SuspendLambda implements Function2<FlowCollector<? super Query<Object>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f49522l;

    /* JADX INFO: renamed from: m */
    Object f49523m;

    /* JADX INFO: renamed from: n */
    int f49524n;

    /* JADX INFO: renamed from: o */
    private /* synthetic */ Object f49525o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Query f49526p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowQuery$asFlow$1(Query query, Continuation continuation) {
        super(2, continuation);
        this.f49526p = query;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m42625i(Channel channel) {
        channel.mo147629A(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlowQuery$asFlow$1 flowQuery$asFlow$1 = new FlowQuery$asFlow$1(this.f49526p, continuation);
        flowQuery$asFlow$1.f49525o = obj;
        return flowQuery$asFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector flowCollector, Continuation continuation) {
        return ((FlowQuery$asFlow$1) create(flowCollector, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0074 A[Catch: all -> 0x001f, TRY_LEAVE, TryCatch #0 {all -> 0x001f, blocks: (B:7:0x001a, B:18:0x005a, B:22:0x006c, B:24:0x0074, B:14:0x0035, B:17:0x0056), top: B:31:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0088  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0085 -> B:8:0x001d). Please report as a decompilation issue!!! */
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
            int r1 = r7.f49524n
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L39
            if (r1 == r3) goto L29
            if (r1 != r2) goto L21
            java.lang.Object r1 = r7.f49523m
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r4 = r7.f49522l
            app.cash.sqldelight.Query$Listener r4 = (app.cash.sqldelight.Query.Listener) r4
            java.lang.Object r5 = r7.f49525o
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            kotlin.ResultKt.m150695b(r8)     // Catch: java.lang.Throwable -> L1f
        L1d:
            r8 = r5
            goto L5a
        L1f:
            r8 = move-exception
            goto L90
        L21:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L29:
            java.lang.Object r1 = r7.f49523m
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r4 = r7.f49522l
            app.cash.sqldelight.Query$Listener r4 = (app.cash.sqldelight.Query.Listener) r4
            java.lang.Object r5 = r7.f49525o
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            kotlin.ResultKt.m150695b(r8)     // Catch: java.lang.Throwable -> L1f
            goto L6c
        L39:
            kotlin.ResultKt.m150695b(r8)
            java.lang.Object r8 = r7.f49525o
            kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
            r1 = -1
            r4 = 6
            r5 = 0
            kotlinx.coroutines.channels.Channel r1 = kotlinx.coroutines.channels.ChannelKt.m158891b(r1, r5, r5, r4, r5)
            kotlin.Unit r4 = kotlin.Unit.f175455a
            r1.mo147629A(r4)
            app.cash.sqldelight.coroutines.a r4 = new app.cash.sqldelight.coroutines.a
            r4.<init>()
            app.cash.sqldelight.Query r5 = r7.f49526p
            r5.mo42587f(r4)
            kotlinx.coroutines.channels.ChannelIterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1f
        L5a:
            r7.f49525o = r8     // Catch: java.lang.Throwable -> L1f
            r7.f49522l = r4     // Catch: java.lang.Throwable -> L1f
            r7.f49523m = r1     // Catch: java.lang.Throwable -> L1f
            r7.f49524n = r3     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r5 = r1.mo158840a(r7)     // Catch: java.lang.Throwable -> L1f
            if (r5 != r0) goto L69
            return r0
        L69:
            r6 = r5
            r5 = r8
            r8 = r6
        L6c:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L1f
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L1f
            if (r8 == 0) goto L88
            r1.next()     // Catch: java.lang.Throwable -> L1f
            app.cash.sqldelight.Query r8 = r7.f49526p     // Catch: java.lang.Throwable -> L1f
            r7.f49525o = r5     // Catch: java.lang.Throwable -> L1f
            r7.f49522l = r4     // Catch: java.lang.Throwable -> L1f
            r7.f49523m = r1     // Catch: java.lang.Throwable -> L1f
            r7.f49524n = r2     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r8 = r5.emit(r8, r7)     // Catch: java.lang.Throwable -> L1f
            if (r8 != r0) goto L1d
            return r0
        L88:
            app.cash.sqldelight.Query r8 = r7.f49526p
            r8.mo42588g(r4)
            kotlin.Unit r8 = kotlin.Unit.f175455a
            return r8
        L90:
            app.cash.sqldelight.Query r0 = r7.f49526p
            r0.mo42588g(r4)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: app.cash.sqldelight.coroutines.FlowQuery$asFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
