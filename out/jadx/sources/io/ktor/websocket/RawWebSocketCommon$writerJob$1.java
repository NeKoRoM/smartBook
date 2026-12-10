package io.ktor.websocket;

import com.json.C13864o6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.RawWebSocketCommon$writerJob$1", m151441f = "RawWebSocketCommon.kt", m151442l = {58, C13864o6.f102389f}, m151443m = "invokeSuspend")
final class RawWebSocketCommon$writerJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f170511l;

    /* JADX INFO: renamed from: m */
    int f170512m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RawWebSocketCommon f170513n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RawWebSocketCommon$writerJob$1(RawWebSocketCommon rawWebSocketCommon, Continuation continuation) {
        super(2, continuation);
        this.f170513n = rawWebSocketCommon;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RawWebSocketCommon$writerJob$1(this.f170513n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((RawWebSocketCommon$writerJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0041 A[Catch: all -> 0x0017, ChannelWriteException -> 0x001a, Merged into TryCatch #0 {all -> 0x00b4, all -> 0x0017, ChannelWriteException -> 0x001a, blocks: (B:36:0x00aa, B:39:0x00b6, B:7:0x0013, B:27:0x005c, B:18:0x002c, B:21:0x003d, B:23:0x0041, B:31:0x0089, B:33:0x008d, B:34:0x0093, B:35:0x00a9, B:29:0x0069, B:15:0x0025), top: B:50:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:25:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0089 A[Catch: all -> 0x0017, ChannelWriteException -> 0x001a, Merged into TryCatch #0 {all -> 0x00b4, all -> 0x0017, ChannelWriteException -> 0x001a, blocks: (B:36:0x00aa, B:39:0x00b6, B:7:0x0013, B:27:0x005c, B:18:0x002c, B:21:0x003d, B:23:0x0041, B:31:0x0089, B:33:0x008d, B:34:0x0093, B:35:0x00a9, B:29:0x0069, B:15:0x0025), top: B:50:0x000b }, TRY_ENTER] */
    /* JADX WARN: Code duplicated, block: B:33:0x008d A[Catch: all -> 0x0017, ChannelWriteException -> 0x001a, Merged into TryCatch #0 {all -> 0x00b4, all -> 0x0017, ChannelWriteException -> 0x001a, blocks: (B:36:0x00aa, B:39:0x00b6, B:7:0x0013, B:27:0x005c, B:18:0x002c, B:21:0x003d, B:23:0x0041, B:31:0x0089, B:33:0x008d, B:34:0x0093, B:35:0x00a9, B:29:0x0069, B:15:0x0025), top: B:50:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0093 A[Catch: all -> 0x0017, ChannelWriteException -> 0x001a, Merged into TryCatch #0 {all -> 0x00b4, all -> 0x0017, ChannelWriteException -> 0x001a, blocks: (B:36:0x00aa, B:39:0x00b6, B:7:0x0013, B:27:0x005c, B:18:0x002c, B:21:0x003d, B:23:0x0041, B:31:0x0089, B:33:0x008d, B:34:0x0093, B:35:0x00a9, B:29:0x0069, B:15:0x0025), top: B:50:0x000b }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x005b -> B:27:0x005c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x008d -> B:18:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0041
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketCommon$writerJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
