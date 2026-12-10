package io.ktor.websocket;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.DefaultWebSocketSessionImpl$runIncomingProcessor$1", m151441f = "DefaultWebSocketSession.kt", m151442l = {342, 171, 219, 177, 178, 180, 204, 219, 219, 219, 219}, m151443m = "invokeSuspend")
final class DefaultWebSocketSessionImpl$runIncomingProcessor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f170401l;

    /* JADX INFO: renamed from: m */
    Object f170402m;

    /* JADX INFO: renamed from: n */
    Object f170403n;

    /* JADX INFO: renamed from: o */
    Object f170404o;

    /* JADX INFO: renamed from: p */
    Object f170405p;

    /* JADX INFO: renamed from: q */
    Object f170406q;

    /* JADX INFO: renamed from: r */
    Object f170407r;

    /* JADX INFO: renamed from: s */
    int f170408s;

    /* JADX INFO: renamed from: t */
    private /* synthetic */ Object f170409t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ DefaultWebSocketSessionImpl f170410u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ SendChannel f170411v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultWebSocketSessionImpl$runIncomingProcessor$1(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, SendChannel sendChannel, Continuation continuation) {
        super(2, continuation);
        this.f170410u = defaultWebSocketSessionImpl;
        this.f170411v = sendChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DefaultWebSocketSessionImpl$runIncomingProcessor$1 defaultWebSocketSessionImpl$runIncomingProcessor$1 = new DefaultWebSocketSessionImpl$runIncomingProcessor$1(this.f170410u, this.f170411v, continuation);
        defaultWebSocketSessionImpl$runIncomingProcessor$1.f170409t = obj;
        return defaultWebSocketSessionImpl$runIncomingProcessor$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DefaultWebSocketSessionImpl$runIncomingProcessor$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x012c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x012d  */
    /* JADX WARN: Code duplicated, block: B:38:0x013f A[Catch: all -> 0x0046, TryCatch #2 {all -> 0x0046, blocks: (B:9:0x0041, B:32:0x0114, B:36:0x0137, B:38:0x013f, B:40:0x0169, B:42:0x0173, B:44:0x0181, B:45:0x0185, B:48:0x01a0, B:62:0x01ea, B:64:0x01ee, B:66:0x01fa, B:69:0x0212, B:71:0x0220, B:73:0x0224, B:76:0x023c, B:20:0x00ad, B:24:0x00ca, B:27:0x00eb, B:31:0x0110), top: B:141:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01ea A[Catch: all -> 0x0046, TRY_ENTER, TryCatch #2 {all -> 0x0046, blocks: (B:9:0x0041, B:32:0x0114, B:36:0x0137, B:38:0x013f, B:40:0x0169, B:42:0x0173, B:44:0x0181, B:45:0x0185, B:48:0x01a0, B:62:0x01ea, B:64:0x01ee, B:66:0x01fa, B:69:0x0212, B:71:0x0220, B:73:0x0224, B:76:0x023c, B:20:0x00ad, B:24:0x00ca, B:27:0x00eb, B:31:0x0110), top: B:141:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0220 A[Catch: all -> 0x0046, TryCatch #2 {all -> 0x0046, blocks: (B:9:0x0041, B:32:0x0114, B:36:0x0137, B:38:0x013f, B:40:0x0169, B:42:0x0173, B:44:0x0181, B:45:0x0185, B:48:0x01a0, B:62:0x01ea, B:64:0x01ee, B:66:0x01fa, B:69:0x0212, B:71:0x0220, B:73:0x0224, B:76:0x023c, B:20:0x00ad, B:24:0x00ca, B:27:0x00eb, B:31:0x0110), top: B:141:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0224 A[Catch: all -> 0x0046, TryCatch #2 {all -> 0x0046, blocks: (B:9:0x0041, B:32:0x0114, B:36:0x0137, B:38:0x013f, B:40:0x0169, B:42:0x0173, B:44:0x0181, B:45:0x0185, B:48:0x01a0, B:62:0x01ea, B:64:0x01ee, B:66:0x01fa, B:69:0x0212, B:71:0x0220, B:73:0x0224, B:76:0x023c, B:20:0x00ad, B:24:0x00ca, B:27:0x00eb, B:31:0x0110), top: B:141:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:75:0x023b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x023c A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #2 {all -> 0x0046, blocks: (B:9:0x0041, B:32:0x0114, B:36:0x0137, B:38:0x013f, B:40:0x0169, B:42:0x0173, B:44:0x0181, B:45:0x0185, B:48:0x01a0, B:62:0x01ea, B:64:0x01ee, B:66:0x01fa, B:69:0x0212, B:71:0x0220, B:73:0x0224, B:76:0x023c, B:20:0x00ad, B:24:0x00ca, B:27:0x00eb, B:31:0x0110), top: B:141:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0259 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x025a  */
    /* JADX WARN: Code duplicated, block: B:82:0x026b A[Catch: all -> 0x006f, TryCatch #5 {all -> 0x006f, blocks: (B:80:0x0265, B:82:0x026b, B:84:0x026f, B:85:0x0276, B:86:0x0298, B:88:0x029e, B:92:0x02d3, B:14:0x006a), top: B:145:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:84:0x026f A[Catch: all -> 0x006f, TryCatch #5 {all -> 0x006f, blocks: (B:80:0x0265, B:82:0x026b, B:84:0x026f, B:85:0x0276, B:86:0x0298, B:88:0x029e, B:92:0x02d3, B:14:0x006a), top: B:145:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0276 A[Catch: all -> 0x006f, TryCatch #5 {all -> 0x006f, blocks: (B:80:0x0265, B:82:0x026b, B:84:0x026f, B:85:0x0276, B:86:0x0298, B:88:0x029e, B:92:0x02d3, B:14:0x006a), top: B:145:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0298 A[Catch: all -> 0x006f, TryCatch #5 {all -> 0x006f, blocks: (B:80:0x0265, B:82:0x026b, B:84:0x026f, B:85:0x0276, B:86:0x0298, B:88:0x029e, B:92:0x02d3, B:14:0x006a), top: B:145:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:88:0x029e A[Catch: all -> 0x006f, TryCatch #5 {all -> 0x006f, blocks: (B:80:0x0265, B:82:0x026b, B:84:0x026f, B:85:0x0276, B:86:0x0298, B:88:0x029e, B:92:0x02d3, B:14:0x006a), top: B:145:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:90:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:91:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:94:0x02f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:95:0x02f7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01f8 -> B:70:0x0214). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0239 -> B:70:0x0214). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x02f7 -> B:70:0x0214). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instruction units count: 1084
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.DefaultWebSocketSessionImpl$runIncomingProcessor$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
