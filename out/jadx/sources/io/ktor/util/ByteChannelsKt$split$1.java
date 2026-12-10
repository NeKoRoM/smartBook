package io.ktor.util;

import com.google.api.Service;
import io.ktor.utils.p391io.ByteChannel;
import io.ktor.utils.p391io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.util.ByteChannelsKt$split$1", m151441f = "ByteChannels.kt", m151442l = {24, Service.MONITORING_FIELD_NUMBER}, m151443m = "invokeSuspend")
final class ByteChannelsKt$split$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f169108l;

    /* JADX INFO: renamed from: m */
    int f169109m;

    /* JADX INFO: renamed from: n */
    int f169110n;

    /* JADX INFO: renamed from: o */
    private /* synthetic */ Object f169111o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ByteReadChannel f169112p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ByteChannel f169113q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ ByteChannel f169114r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelsKt$split$1(ByteReadChannel byteReadChannel, ByteChannel byteChannel, ByteChannel byteChannel2, Continuation continuation) {
        super(2, continuation);
        this.f169112p = byteReadChannel;
        this.f169113q = byteChannel;
        this.f169114r = byteChannel2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ByteChannelsKt$split$1 byteChannelsKt$split$1 = new ByteChannelsKt$split$1(this.f169112p, this.f169113q, this.f169114r, continuation);
        byteChannelsKt$split$1.f169111o = obj;
        return byteChannelsKt$split$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ByteChannelsKt$split$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049 A[Catch: all -> 0x0037, TryCatch #3 {all -> 0x0037, blocks: (B:30:0x00a1, B:19:0x0041, B:21:0x0049, B:24:0x005a, B:41:0x00b4, B:42:0x00b5, B:45:0x00c8, B:14:0x0031, B:39:0x00b2, B:38:0x00af, B:34:0x00a9), top: B:59:0x0031, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x009a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009a -> B:29:0x009f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.ByteChannelsKt$split$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
