package androidx.compose.foundation.text;

import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerEventPass;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2", m151441f = "PointerMoveDetector.kt", m151442l = {41}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class PointerMoveDetectorKt$detectMoves$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f10316l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ PointerInputScope f10317m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ PointerEventPass f10318n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function1 f10319o;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2$1 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2$1", m151441f = "PointerMoveDetector.kt", m151442l = {44}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C08211 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f10320l;

        /* JADX INFO: renamed from: m */
        int f10321m;

        /* JADX INFO: renamed from: n */
        private /* synthetic */ Object f10322n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ CoroutineContext f10323o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ PointerEventPass f10324p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ Function1 f10325q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08211(CoroutineContext coroutineContext, PointerEventPass pointerEventPass, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.f10323o = coroutineContext;
            this.f10324p = pointerEventPass;
            this.f10325q = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C08211 c08211 = new C08211(this.f10323o, this.f10324p, this.f10325q, continuation);
            c08211.f10322n = obj;
            return c08211;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
            return ((C08211) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0034  */
        /* JADX WARN: Code duplicated, block: B:13:0x0042 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x0055  */
        /* JADX WARN: Code duplicated, block: B:17:0x0057  */
        /* JADX WARN: Code duplicated, block: B:19:0x0061  */
        /* JADX WARN: Code duplicated, block: B:20:0x0063  */
        /* JADX WARN: Code duplicated, block: B:22:0x006d  */
        /* JADX WARN: Code duplicated, block: B:25:0x008c  */
        /* JADX WARN: Code duplicated, block: B:27:0x008f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0040 -> B:14:0x0043). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:25:0x008c
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
                int r1 = r7.f10321m
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r7.f10320l
                kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                java.lang.Object r3 = r7.f10322n
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r3 = (androidx.compose.p005ui.input.pointer.AwaitPointerEventScope) r3
                kotlin.ResultKt.m150695b(r8)
                goto L43
            L17:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1f:
                kotlin.ResultKt.m150695b(r8)
                java.lang.Object r8 = r7.f10322n
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r8 = (androidx.compose.p005ui.input.pointer.AwaitPointerEventScope) r8
                kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                r1.<init>()
                r3 = r8
            L2c:
                kotlin.coroutines.CoroutineContext r8 = r7.f10323o
                boolean r8 = kotlinx.coroutines.JobKt.m158538q(r8)
                if (r8 == 0) goto La3
                androidx.compose.ui.input.pointer.PointerEventPass r8 = r7.f10324p
                r7.f10322n = r3
                r7.f10320l = r1
                r7.f10321m = r2
                java.lang.Object r8 = r3.mo19267k1(r8, r7)
                if (r8 != r0) goto L43
                return r0
            L43:
                androidx.compose.ui.input.pointer.PointerEvent r8 = (androidx.compose.p005ui.input.pointer.PointerEvent) r8
                int r4 = r8.getType()
                androidx.compose.ui.input.pointer.PointerEventType$Companion r5 = androidx.compose.p005ui.input.pointer.PointerEventType.INSTANCE
                int r6 = r5.m19349c()
                boolean r6 = androidx.compose.p005ui.input.pointer.PointerEventType.m19343j(r4, r6)
                if (r6 == 0) goto L57
                r6 = 1
                goto L5f
            L57:
                int r6 = r5.m19347a()
                boolean r6 = androidx.compose.p005ui.input.pointer.PointerEventType.m19343j(r4, r6)
            L5f:
                if (r6 == 0) goto L63
                r4 = 1
                goto L6b
            L63:
                int r5 = r5.m19348b()
                boolean r4 = androidx.compose.p005ui.input.pointer.PointerEventType.m19343j(r4, r5)
            L6b:
                if (r4 == 0) goto L2c
                java.util.List r8 = r8.getChanges()
                java.lang.Object r8 = kotlin.collections.CollectionsKt.m151148u0(r8)
                androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.p005ui.input.pointer.PointerInputChange) r8
                long r4 = r8.getPosition()
                androidx.compose.ui.geometry.Offset r8 = androidx.compose.p005ui.geometry.Offset.m17453d(r4)
                long r4 = r8.getPackedValue()
                java.lang.Object r6 = r1.f175969b
                boolean r4 = androidx.compose.p005ui.geometry.Offset.m17458i(r4, r6)
                if (r4 != 0) goto L8c
                goto L8d
            L8c:
                r8 = 0
            L8d:
                if (r8 == 0) goto L2c
                kotlin.jvm.functions.Function1 r4 = r7.f10325q
                long r5 = r8.getPackedValue()
                androidx.compose.ui.geometry.Offset r8 = androidx.compose.p005ui.geometry.Offset.m17453d(r5)
                r1.f175969b = r8
                androidx.compose.ui.geometry.Offset r8 = androidx.compose.p005ui.geometry.Offset.m17453d(r5)
                r4.invoke(r8)
                goto L2c
            La3:
                kotlin.Unit r8 = kotlin.Unit.f175455a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2.C08211.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PointerMoveDetectorKt$detectMoves$2(PointerInputScope pointerInputScope, PointerEventPass pointerEventPass, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f10317m = pointerInputScope;
        this.f10318n = pointerEventPass;
        this.f10319o = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PointerMoveDetectorKt$detectMoves$2(this.f10317m, this.f10318n, this.f10319o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PointerMoveDetectorKt$detectMoves$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f10316l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineContext context = getContext();
            PointerInputScope pointerInputScope = this.f10317m;
            C08211 c08211 = new C08211(context, this.f10318n, this.f10319o, null);
            this.f10316l = 1;
            if (pointerInputScope.mo4387P0(c08211, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
