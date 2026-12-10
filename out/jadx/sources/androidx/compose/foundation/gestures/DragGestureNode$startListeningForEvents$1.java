package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1", m151441f = "Draggable.kt", m151442l = {431, 433, 435, 442, 444, 447}, m151443m = "invokeSuspend")
final class DragGestureNode$startListeningForEvents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f6629l;

    /* JADX INFO: renamed from: m */
    Object f6630m;

    /* JADX INFO: renamed from: n */
    int f6631n;

    /* JADX INFO: renamed from: o */
    private /* synthetic */ Object f6632o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ DragGestureNode f6633p;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00010\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "processDelta", "Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/DragEvent$DragDelta;", "Lkotlin/ParameterName;", "name", "dragDelta"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1", m151441f = "Draggable.kt", m151442l = {438}, m151443m = "invokeSuspend")
    static final class C06321 extends SuspendLambda implements Function2<Function1<? super DragEvent.DragDelta, ? extends Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f6634l;

        /* JADX INFO: renamed from: m */
        int f6635m;

        /* JADX INFO: renamed from: n */
        /* synthetic */ Object f6636n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Ref.ObjectRef f6637o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ DragGestureNode f6638p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06321(Ref.ObjectRef objectRef, DragGestureNode dragGestureNode, Continuation continuation) {
            super(2, continuation);
            this.f6637o = objectRef;
            this.f6638p = dragGestureNode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06321 c06321 = new C06321(this.f6637o, this.f6638p, continuation);
            c06321.f6636n = obj;
            return c06321;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Function1 function1, Continuation continuation) {
            return ((C06321) create(function1, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0049 -> B:25:0x005b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0055 -> B:24:0x0058). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            Object obj2;
            DragEvent dragEvent;
            Ref.ObjectRef objectRef;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f6635m;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                function1 = (Function1) this.f6636n;
                obj2 = this.f6637o.f175969b;
                if (!(obj2 instanceof DragEvent.DragStopped) || (obj2 instanceof DragEvent.DragCancelled)) {
                    return Unit.f175455a;
                }
                dragEvent = null;
                DragEvent.DragDelta dragDelta = obj2 instanceof DragEvent.DragDelta ? (DragEvent.DragDelta) obj2 : null;
                if (dragDelta != null) {
                    function1.invoke(dragDelta);
                }
                objectRef = this.f6637o;
                Channel channel = this.f6638p.channel;
                if (channel != null) {
                    this.f6636n = function1;
                    this.f6634l = objectRef;
                    this.f6635m = 1;
                    obj = channel.mo158816G(this);
                    if (obj == objF) {
                        return objF;
                    }
                }
                objectRef.f175969b = dragEvent;
                obj2 = this.f6637o.f175969b;
                if (obj2 instanceof DragEvent.DragStopped) {
                }
                return Unit.f175455a;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) this.f6634l;
            function1 = (Function1) this.f6636n;
            ResultKt.m150695b(obj);
            dragEvent = (DragEvent) obj;
            objectRef.f175969b = dragEvent;
            obj2 = this.f6637o.f175969b;
            if (obj2 instanceof DragEvent.DragStopped) {
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DragGestureNode$startListeningForEvents$1(DragGestureNode dragGestureNode, Continuation continuation) {
        super(2, continuation);
        this.f6633p = dragGestureNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DragGestureNode$startListeningForEvents$1 dragGestureNode$startListeningForEvents$1 = new DragGestureNode$startListeningForEvents$1(this.f6633p, continuation);
        dragGestureNode$startListeningForEvents$1.f6632o = obj;
        return dragGestureNode$startListeningForEvents$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DragGestureNode$startListeningForEvents$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0062 A[PHI: r4
      0x0062: PHI (r4v7 kotlinx.coroutines.CoroutineScope) = 
      (r4v0 kotlinx.coroutines.CoroutineScope)
      (r4v3 kotlinx.coroutines.CoroutineScope)
      (r4v3 kotlinx.coroutines.CoroutineScope)
      (r4v3 kotlinx.coroutines.CoroutineScope)
      (r4v5 kotlinx.coroutines.CoroutineScope)
      (r4v8 kotlinx.coroutines.CoroutineScope)
     binds: [B:19:0x005a, B:46:0x00e0, B:48:0x00ef, B:42:0x00d8, B:31:0x0091, B:12:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:26:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:29:0x0089  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c4 A[Catch: CancellationException -> 0x00db, TryCatch #1 {CancellationException -> 0x00db, blocks: (B:39:0x00be, B:41:0x00c4, B:45:0x00de, B:47:0x00e2), top: B:57:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00de A[Catch: CancellationException -> 0x00db, TryCatch #1 {CancellationException -> 0x00db, blocks: (B:39:0x00be, B:41:0x00c4, B:45:0x00de, B:47:0x00e2), top: B:57:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00e2 A[Catch: CancellationException -> 0x00db, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x00db, blocks: (B:39:0x00be, B:41:0x00c4, B:45:0x00de, B:47:0x00e2), top: B:57:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:20:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00d8 -> B:20:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00e0 -> B:20:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00ef -> B:20:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00ff -> B:12:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:35:0x00a7
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
