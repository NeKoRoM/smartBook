package io.ktor.client.engine.cio;

import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.cio.ConnectionPipelineKt$skipCancels$1", m151441f = "ConnectionPipeline.kt", m151442l = {159, 164, 167}, m151443m = "invokeSuspend")
final class ConnectionPipelineKt$skipCancels$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f166563l;

    /* JADX INFO: renamed from: m */
    Object f166564m;

    /* JADX INFO: renamed from: n */
    Object f166565n;

    /* JADX INFO: renamed from: o */
    Object f166566o;

    /* JADX INFO: renamed from: p */
    Object f166567p;

    /* JADX INFO: renamed from: q */
    int f166568q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ ByteWriteChannel f166569r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ ByteReadChannel f166570s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConnectionPipelineKt$skipCancels$1(ByteWriteChannel byteWriteChannel, ByteReadChannel byteReadChannel, Continuation continuation) {
        super(2, continuation);
        this.f166569r = byteWriteChannel;
        this.f166570s = byteReadChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ConnectionPipelineKt$skipCancels$1(this.f166569r, this.f166570s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ConnectionPipelineKt$skipCancels$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0098 A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:8:0x0023, B:23:0x0074, B:27:0x0090, B:29:0x0098, B:36:0x00c1, B:33:0x00ae, B:18:0x005e, B:22:0x0071, B:30:0x009b, B:15:0x0044), top: B:49:0x0009, outer: #2, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ad A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00ab -> B:16:0x0047). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00be -> B:16:0x0047). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.cio.ConnectionPipelineKt$skipCancels$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
