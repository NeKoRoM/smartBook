package androidx.compose.foundation.text.input.internal;

import androidx.compose.animation.core.AbstractC0565k;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2", m151441f = "CursorAnimationState.kt", m151442l = {}, m151443m = "invokeSuspend")
final class CursorAnimationState$snapToVisibleAndAnimate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: l */
    int f10709l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f10710m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ CursorAnimationState f10711n;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2$1 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2$1", m151441f = "CursorAnimationState.kt", m151442l = {69, 77, 79}, m151443m = "invokeSuspend")
    static final class C08551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f10712l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Job f10713m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ CursorAnimationState f10714n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08551(Job job, CursorAnimationState cursorAnimationState, Continuation continuation) {
            super(2, continuation);
            this.f10713m = job;
            this.f10714n = cursorAnimationState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C08551(this.f10713m, this.f10714n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C08551) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0049 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x0057 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0055 -> B:21:0x003a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0049
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
                int r1 = r8.f10712l
                r2 = 0
                r3 = 500(0x1f4, double:2.47E-321)
                r5 = 3
                r6 = 2
                r7 = 1
                if (r1 == 0) goto L2a
                if (r1 == r7) goto L26
                if (r1 == r6) goto L22
                if (r1 != r5) goto L1a
                kotlin.ResultKt.m150695b(r9)     // Catch: java.lang.Throwable -> L18
                goto L3a
            L18:
                r9 = move-exception
                goto L58
            L1a:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L22:
                kotlin.ResultKt.m150695b(r9)     // Catch: java.lang.Throwable -> L18
                goto L4a
            L26:
                kotlin.ResultKt.m150695b(r9)
                goto L3a
            L2a:
                kotlin.ResultKt.m150695b(r9)
                kotlinx.coroutines.Job r9 = r8.f10713m
                if (r9 == 0) goto L3a
                r8.f10712l = r7
                java.lang.Object r9 = kotlinx.coroutines.JobKt.m158528g(r9, r8)
                if (r9 != r0) goto L3a
                return r0
            L3a:
                androidx.compose.foundation.text.input.internal.CursorAnimationState r9 = r8.f10714n     // Catch: java.lang.Throwable -> L18
                r1 = 1065353216(0x3f800000, float:1.0)
                androidx.compose.foundation.text.input.internal.CursorAnimationState.m7638b(r9, r1)     // Catch: java.lang.Throwable -> L18
                r8.f10712l = r6     // Catch: java.lang.Throwable -> L18
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.m158438b(r3, r8)     // Catch: java.lang.Throwable -> L18
                if (r9 != r0) goto L4a
                return r0
            L4a:
                androidx.compose.foundation.text.input.internal.CursorAnimationState r9 = r8.f10714n     // Catch: java.lang.Throwable -> L18
                androidx.compose.foundation.text.input.internal.CursorAnimationState.m7638b(r9, r2)     // Catch: java.lang.Throwable -> L18
                r8.f10712l = r5     // Catch: java.lang.Throwable -> L18
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.m158438b(r3, r8)     // Catch: java.lang.Throwable -> L18
                if (r9 != r0) goto L3a
                return r0
            L58:
                androidx.compose.foundation.text.input.internal.CursorAnimationState r0 = r8.f10714n
                androidx.compose.foundation.text.input.internal.CursorAnimationState.m7638b(r0, r2)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2.C08551.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CursorAnimationState$snapToVisibleAndAnimate$2(CursorAnimationState cursorAnimationState, Continuation continuation) {
        super(2, continuation);
        this.f10711n = cursorAnimationState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CursorAnimationState$snapToVisibleAndAnimate$2 cursorAnimationState$snapToVisibleAndAnimate$2 = new CursorAnimationState$snapToVisibleAndAnimate$2(this.f10711n, continuation);
        cursorAnimationState$snapToVisibleAndAnimate$2.f10710m = obj;
        return cursorAnimationState$snapToVisibleAndAnimate$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CursorAnimationState$snapToVisibleAndAnimate$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f10709l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return Boxing.m151433a(AbstractC0565k.m3758a(this.f10711n.animationJob, null, BuildersKt__Builders_commonKt.m158294d((CoroutineScope) this.f10710m, null, null, new C08551((Job) this.f10711n.animationJob.getAndSet(null), this.f10711n, null), 3, null)));
    }
}
