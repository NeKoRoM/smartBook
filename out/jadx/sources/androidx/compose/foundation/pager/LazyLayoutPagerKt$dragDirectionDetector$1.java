package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1", m151441f = "LazyLayoutPager.kt", m151442l = {284}, m151443m = "invokeSuspend")
final class LazyLayoutPagerKt$dragDirectionDetector$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f9129l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f9130m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ PagerState f9131n;

    /* JADX INFO: renamed from: androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1", m151441f = "LazyLayoutPager.kt", m151442l = {285}, m151443m = "invokeSuspend")
    static final class C07761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f9132l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ PointerInputScope f9133m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ PagerState f9134n;

        /* JADX INFO: renamed from: androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1$1", m151441f = "LazyLayoutPager.kt", m151442l = {287, 291}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            Object f9135l;

            /* JADX INFO: renamed from: m */
            Object f9136m;

            /* JADX INFO: renamed from: n */
            int f9137n;

            /* JADX INFO: renamed from: o */
            private /* synthetic */ Object f9138o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ PagerState f9139p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PagerState pagerState, Continuation continuation) {
                super(2, continuation);
                this.f9139p = pagerState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f9139p, continuation);
                anonymousClass1.f9138o = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
                return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0075  */
            /* JADX WARN: Code duplicated, block: B:23:0x0082 A[LOOP:0: B:19:0x0073->B:23:0x0082, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:27:0x0085 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:28:0x0055 A[EDGE_INSN: B:28:0x0055->B:14:0x0055 BREAK  A[LOOP:0: B:19:0x0073->B:23:0x0082], SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0065 -> B:18:0x0068). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
                    int r1 = r10.f9137n
                    r2 = 2
                    r3 = 0
                    r4 = 1
                    if (r1 == 0) goto L2f
                    if (r1 == r4) goto L27
                    if (r1 != r2) goto L1f
                    java.lang.Object r1 = r10.f9136m
                    androidx.compose.ui.input.pointer.PointerInputChange r1 = (androidx.compose.p005ui.input.pointer.PointerInputChange) r1
                    java.lang.Object r4 = r10.f9135l
                    androidx.compose.ui.input.pointer.PointerInputChange r4 = (androidx.compose.p005ui.input.pointer.PointerInputChange) r4
                    java.lang.Object r5 = r10.f9138o
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r5 = (androidx.compose.p005ui.input.pointer.AwaitPointerEventScope) r5
                    kotlin.ResultKt.m150695b(r11)
                    goto L68
                L1f:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r0)
                    throw r11
                L27:
                    java.lang.Object r1 = r10.f9138o
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.p005ui.input.pointer.AwaitPointerEventScope) r1
                    kotlin.ResultKt.m150695b(r11)
                    goto L44
                L2f:
                    kotlin.ResultKt.m150695b(r11)
                    java.lang.Object r11 = r10.f9138o
                    r1 = r11
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.p005ui.input.pointer.AwaitPointerEventScope) r1
                    androidx.compose.ui.input.pointer.PointerEventPass r11 = androidx.compose.p005ui.input.pointer.PointerEventPass.Initial
                    r10.f9138o = r1
                    r10.f9137n = r4
                    java.lang.Object r11 = androidx.compose.foundation.gestures.TapGestureDetectorKt.m4800d(r1, r3, r11, r10)
                    if (r11 != r0) goto L44
                    return r0
                L44:
                    androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.p005ui.input.pointer.PointerInputChange) r11
                    androidx.compose.foundation.pager.PagerState r4 = r10.f9139p
                    androidx.compose.ui.geometry.Offset$Companion r5 = androidx.compose.p005ui.geometry.Offset.INSTANCE
                    long r5 = r5.m17474c()
                    r4.m6765h0(r5)
                    r4 = 0
                    r5 = r1
                    r1 = r4
                    r4 = r11
                L55:
                    if (r1 != 0) goto L91
                    androidx.compose.ui.input.pointer.PointerEventPass r11 = androidx.compose.p005ui.input.pointer.PointerEventPass.Initial
                    r10.f9138o = r5
                    r10.f9135l = r4
                    r10.f9136m = r1
                    r10.f9137n = r2
                    java.lang.Object r11 = r5.mo19267k1(r11, r10)
                    if (r11 != r0) goto L68
                    return r0
                L68:
                    androidx.compose.ui.input.pointer.PointerEvent r11 = (androidx.compose.p005ui.input.pointer.PointerEvent) r11
                    java.util.List r6 = r11.getChanges()
                    int r7 = r6.size()
                    r8 = 0
                L73:
                    if (r8 >= r7) goto L85
                    java.lang.Object r9 = r6.get(r8)
                    androidx.compose.ui.input.pointer.PointerInputChange r9 = (androidx.compose.p005ui.input.pointer.PointerInputChange) r9
                    boolean r9 = androidx.compose.p005ui.input.pointer.PointerEventKt.m19324c(r9)
                    if (r9 != 0) goto L82
                    goto L55
                L82:
                    int r8 = r8 + 1
                    goto L73
                L85:
                    java.util.List r11 = r11.getChanges()
                    java.lang.Object r11 = r11.get(r3)
                    r1 = r11
                    androidx.compose.ui.input.pointer.PointerInputChange r1 = (androidx.compose.p005ui.input.pointer.PointerInputChange) r1
                    goto L55
                L91:
                    androidx.compose.foundation.pager.PagerState r11 = r10.f9139p
                    long r0 = r1.getPosition()
                    long r2 = r4.getPosition()
                    long r0 = androidx.compose.p005ui.geometry.Offset.m17466q(r0, r2)
                    r11.m6765h0(r0)
                    kotlin.Unit r11 = kotlin.Unit.f175455a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1.C07761.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07761(PointerInputScope pointerInputScope, PagerState pagerState, Continuation continuation) {
            super(2, continuation);
            this.f9133m = pointerInputScope;
            this.f9134n = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C07761(this.f9133m, this.f9134n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C07761) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f9132l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PointerInputScope pointerInputScope = this.f9133m;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f9134n, null);
                this.f9132l = 1;
                if (ForEachGestureKt.m4700d(pointerInputScope, anonymousClass1, this) == objF) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LazyLayoutPagerKt$dragDirectionDetector$1(PagerState pagerState, Continuation continuation) {
        super(2, continuation);
        this.f9131n = pagerState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LazyLayoutPagerKt$dragDirectionDetector$1 lazyLayoutPagerKt$dragDirectionDetector$1 = new LazyLayoutPagerKt$dragDirectionDetector$1(this.f9131n, continuation);
        lazyLayoutPagerKt$dragDirectionDetector$1.f9130m = obj;
        return lazyLayoutPagerKt$dragDirectionDetector$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        return ((LazyLayoutPagerKt$dragDirectionDetector$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f9129l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C07761 c07761 = new C07761((PointerInputScope) this.f9130m, this.f9131n, null);
            this.f9129l = 1;
            if (CoroutineScopeKt.m158413g(c07761, this) == objF) {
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
