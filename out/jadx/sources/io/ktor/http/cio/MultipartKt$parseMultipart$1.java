package io.ktor.http.cio;

import io.ktor.utils.p391io.ByteReadChannel;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lio/ktor/http/cio/MultipartEvent;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.MultipartKt$parseMultipart$1", m151441f = "Multipart.kt", m151442l = {289, 292, 295, 302, 303, 306, 311, 315, 320, 330, 333, 342, 342, 345, 347}, m151443m = "invokeSuspend")
final class MultipartKt$parseMultipart$1 extends SuspendLambda implements Function2<ProducerScope<? super MultipartEvent>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f168204l;

    /* JADX INFO: renamed from: m */
    Object f168205m;

    /* JADX INFO: renamed from: n */
    Object f168206n;

    /* JADX INFO: renamed from: o */
    Object f168207o;

    /* JADX INFO: renamed from: p */
    long f168208p;

    /* JADX INFO: renamed from: q */
    int f168209q;

    /* JADX INFO: renamed from: r */
    private /* synthetic */ Object f168210r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ ByteReadChannel f168211s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ ByteBuffer f168212t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ Long f168213u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MultipartKt$parseMultipart$1(ByteReadChannel byteReadChannel, ByteBuffer byteBuffer, Long l2, Continuation continuation) {
        super(2, continuation);
        this.f168211s = byteReadChannel;
        this.f168212t = byteBuffer;
        this.f168213u = l2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MultipartKt$parseMultipart$1 multipartKt$parseMultipart$1 = new MultipartKt$parseMultipart$1(this.f168211s, this.f168212t, this.f168213u, continuation);
        multipartKt$parseMultipart$1.f168210r = obj;
        return multipartKt$parseMultipart$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope producerScope, Continuation continuation) {
        return ((MultipartKt$parseMultipart$1) create(producerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x033c  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x01d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0213 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0214  */
    /* JADX WARN: Code duplicated, block: B:67:0x022f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0238 A[Catch: all -> 0x0347, TRY_LEAVE, TryCatch #2 {all -> 0x0347, blocks: (B:69:0x0232, B:71:0x0238), top: B:136:0x0232 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x026c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x026d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0291 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x029a  */
    /* JADX WARN: Code duplicated, block: B:84:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:86:0x02b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x02b9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x028f -> B:80:0x0292). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 934
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt$parseMultipart$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
