package io.ktor.client.engine.cio;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.cio.ConnectionPipeline$pipelineContext$1", m151441f = "ConnectionPipeline.kt", m151442l = {43, 48, 49, IronSourceConstants.REGISTER_TRIGGER_SUCCESS}, m151443m = "invokeSuspend")
final class ConnectionPipeline$pipelineContext$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f166543l;

    /* JADX INFO: renamed from: m */
    int f166544m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ long f166545n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ConnectionPipeline f166546o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ boolean f166547p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Channel f166548q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConnectionPipeline$pipelineContext$1(long j3, ConnectionPipeline connectionPipeline, boolean z2, Channel channel, Continuation continuation) {
        super(2, continuation);
        this.f166545n = j3;
        this.f166546o = connectionPipeline;
        this.f166547p = z2;
        this.f166548q = channel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ConnectionPipeline$pipelineContext$1(this.f166545n, this.f166546o, this.f166547p, this.f166548q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ConnectionPipeline$pipelineContext$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0060 A[Catch: all -> 0x002d, TRY_ENTER, TryCatch #2 {all -> 0x002d, blocks: (B:31:0x0060, B:34:0x0071, B:15:0x0029, B:20:0x0034), top: B:48:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0070 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [io.ktor.client.engine.cio.RequestTask, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00a5 -> B:40:0x00a8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:39:0x00a7
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r1 = r13.f166544m
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L3c
            if (r1 == r5) goto L38
            if (r1 == r4) goto L30
            if (r1 == r3) goto L25
            if (r1 != r2) goto L1d
            kotlin.ResultKt.m150695b(r14)     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56
            goto La8
        L1a:
            r14 = move-exception
            goto Lba
        L1d:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L25:
            java.lang.Object r1 = r13.f166543l
            io.ktor.client.engine.cio.RequestTask r1 = (io.ktor.client.engine.cio.RequestTask) r1
            kotlin.ResultKt.m150695b(r14)     // Catch: java.lang.Throwable -> L2d
            goto L8b
        L2d:
            r14 = move-exception
            goto Lb2
        L30:
            java.lang.Object r1 = r13.f166543l
            io.ktor.client.engine.cio.RequestTask r1 = (io.ktor.client.engine.cio.RequestTask) r1
            kotlin.ResultKt.m150695b(r14)     // Catch: java.lang.Throwable -> L2d
            goto L71
        L38:
            kotlin.ResultKt.m150695b(r14)     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            goto L51
        L3c:
            kotlin.ResultKt.m150695b(r14)
        L3f:
            long r7 = r13.f166545n     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            io.ktor.client.engine.cio.ConnectionPipeline$pipelineContext$1$task$1 r14 = new io.ktor.client.engine.cio.ConnectionPipeline$pipelineContext$1$task$1     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            kotlinx.coroutines.channels.Channel r1 = r13.f166548q     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            r14.<init>(r1, r6)     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            r13.f166544m = r5     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            java.lang.Object r14 = kotlinx.coroutines.TimeoutKt.m158663d(r7, r14, r13)     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            if (r14 != r0) goto L51
            return r0
        L51:
            r1 = r14
            io.ktor.client.engine.cio.RequestTask r1 = (io.ktor.client.engine.cio.RequestTask) r1     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            if (r1 != 0) goto L60
        L56:
            io.ktor.client.engine.cio.ConnectionPipeline r14 = r13.f166546o
            kotlinx.coroutines.channels.Channel r14 = io.ktor.client.engine.cio.ConnectionPipeline.m146193d(r14)
            kotlinx.coroutines.channels.SendChannel.DefaultImpls.m158990a(r14, r6, r5, r6)
            goto Lc4
        L60:
            io.ktor.client.engine.cio.ConnectionPipeline r14 = r13.f166546o     // Catch: java.lang.Throwable -> L2d
            kotlinx.coroutines.sync.Semaphore r14 = io.ktor.client.engine.cio.ConnectionPipeline.m146192c(r14)     // Catch: java.lang.Throwable -> L2d
            r13.f166543l = r1     // Catch: java.lang.Throwable -> L2d
            r13.f166544m = r4     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r14 = r14.mo159738c(r13)     // Catch: java.lang.Throwable -> L2d
            if (r14 != r0) goto L71
            return r0
        L71:
            io.ktor.client.engine.cio.ConnectionPipeline r14 = r13.f166546o     // Catch: java.lang.Throwable -> L2d
            kotlinx.coroutines.channels.Channel r14 = io.ktor.client.engine.cio.ConnectionPipeline.m146193d(r14)     // Catch: java.lang.Throwable -> L2d
            io.ktor.client.engine.cio.ConnectionResponseTask r7 = new io.ktor.client.engine.cio.ConnectionResponseTask     // Catch: java.lang.Throwable -> L2d
            io.ktor.util.date.GMTDate r8 = io.ktor.util.date.DateJvmKt.m148200c(r6, r5, r6)     // Catch: java.lang.Throwable -> L2d
            r7.<init>(r8, r1)     // Catch: java.lang.Throwable -> L2d
            r13.f166543l = r1     // Catch: java.lang.Throwable -> L2d
            r13.f166544m = r3     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r14 = r14.mo147631H(r7, r13)     // Catch: java.lang.Throwable -> L2d
            if (r14 != r0) goto L8b
            return r0
        L8b:
            io.ktor.client.request.HttpRequestData r7 = r1.getRequest()     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            io.ktor.client.engine.cio.ConnectionPipeline r14 = r13.f166546o     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            io.ktor.utils.io.ByteWriteChannel r8 = io.ktor.client.engine.cio.ConnectionPipeline.m146191b(r14)     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            kotlin.coroutines.CoroutineContext r9 = r1.getContext()     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            boolean r10 = r13.f166547p     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            r13.f166543l = r6     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            r13.f166544m = r2     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            r11 = 0
            r12 = r13
            java.lang.Object r14 = io.ktor.client.engine.cio.UtilsKt.m146245h(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            if (r14 != r0) goto La8
            return r0
        La8:
            io.ktor.client.engine.cio.ConnectionPipeline r14 = r13.f166546o     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            io.ktor.utils.io.ByteWriteChannel r14 = io.ktor.client.engine.cio.ConnectionPipeline.m146191b(r14)     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            r14.flush()     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            goto L3f
        Lb2:
            kotlinx.coroutines.CompletableDeferred r0 = r1.getResponse()     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            r0.mo158354e(r14)     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
            throw r14     // Catch: java.lang.Throwable -> L1a java.lang.Throwable -> L56 java.lang.Throwable -> L56 java.lang.Throwable -> L56
        Lba:
            io.ktor.client.engine.cio.ConnectionPipeline r0 = r13.f166546o
            kotlinx.coroutines.channels.Channel r0 = io.ktor.client.engine.cio.ConnectionPipeline.m146193d(r0)
            kotlinx.coroutines.channels.SendChannel.DefaultImpls.m158990a(r0, r6, r5, r6)
            throw r14
        Lc4:
            kotlin.Unit r14 = kotlin.Unit.f175455a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.cio.ConnectionPipeline$pipelineContext$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
