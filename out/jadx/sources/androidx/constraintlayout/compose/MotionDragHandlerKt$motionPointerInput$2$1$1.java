package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.constraintlayout.compose.MotionDragHandlerKt$motionPointerInput$2$1$1", m151441f = "MotionDragHandler.kt", m151442l = {77, 80, 85}, m151443m = "invokeSuspend")
final class MotionDragHandlerKt$motionPointerInput$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f31378l;

    /* JADX INFO: renamed from: m */
    int f31379m;

    /* JADX INFO: renamed from: n */
    int f31380n;

    /* JADX INFO: renamed from: o */
    private /* synthetic */ Object f31381o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ TransitionHandler f31382p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Channel f31383q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionDragHandlerKt$motionPointerInput$2$1$1(TransitionHandler transitionHandler, Channel channel, Continuation continuation) {
        super(2, continuation);
        this.f31382p = transitionHandler;
        this.f31383q = channel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MotionDragHandlerKt$motionPointerInput$2$1$1 motionDragHandlerKt$motionPointerInput$2$1$1 = new MotionDragHandlerKt$motionPointerInput$2$1$1(this.f31382p, this.f31383q, continuation);
        motionDragHandlerKt$motionPointerInput$2$1$1.f31381o = obj;
        return motionDragHandlerKt$motionPointerInput$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((MotionDragHandlerKt$motionPointerInput$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0045 A[PHI: r1 r7
      0x0045: PHI (r1v2 kotlinx.coroutines.CoroutineScope) = (r1v1 kotlinx.coroutines.CoroutineScope), (r1v13 kotlinx.coroutines.CoroutineScope) binds: [B:12:0x003c, B:41:0x00cf] A[DONT_GENERATE, DONT_INLINE]
      0x0045: PHI (r7v1 androidx.constraintlayout.compose.MotionDragState) = (r7v0 androidx.constraintlayout.compose.MotionDragState), (r7v9 androidx.constraintlayout.compose.MotionDragState) binds: [B:12:0x003c, B:41:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0050  */
    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0084 A[PHI: r1 r7
      0x0084: PHI (r1v3 kotlinx.coroutines.CoroutineScope) = (r1v9 kotlinx.coroutines.CoroutineScope), (r1v10 kotlinx.coroutines.CoroutineScope) binds: [B:28:0x0081, B:24:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r7v2 androidx.constraintlayout.compose.MotionDragState) = (r7v5 androidx.constraintlayout.compose.MotionDragState), (r7v6 androidx.constraintlayout.compose.MotionDragState) binds: [B:28:0x0081, B:24:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00aa -> B:35:0x00ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00ad -> B:37:0x00b6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:36:0x00ad
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.compose.MotionDragHandlerKt$motionPointerInput$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
