package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollSource;
import com.json.InterfaceC13347c3;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2", m151441f = "ContentInViewNode.kt", m151442l = {196}, m151443m = "invokeSuspend")
final class ContentInViewNode$launchAnimation$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6357l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f6358m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ContentInViewNode f6359n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ UpdatableAnimationState f6360o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ BringIntoViewSpec f6361p;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/NestedScrollScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1", m151441f = "ContentInViewNode.kt", m151442l = {InterfaceC13347c3.c.b.INSTANCE_LOAD}, m151443m = "invokeSuspend")
    static final class C06231 extends SuspendLambda implements Function2<NestedScrollScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f6362l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f6363m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ UpdatableAnimationState f6364n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ ContentInViewNode f6365o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ BringIntoViewSpec f6366p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ Job f6367q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06231(UpdatableAnimationState updatableAnimationState, ContentInViewNode contentInViewNode, BringIntoViewSpec bringIntoViewSpec, Job job, Continuation continuation) {
            super(2, continuation);
            this.f6364n = updatableAnimationState;
            this.f6365o = contentInViewNode;
            this.f6366p = bringIntoViewSpec;
            this.f6367q = job;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06231 c06231 = new C06231(this.f6364n, this.f6365o, this.f6366p, this.f6367q, continuation);
            c06231.f6363m = obj;
            return c06231;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(NestedScrollScope nestedScrollScope, Continuation continuation) {
            return ((C06231) create(nestedScrollScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f6362l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                final NestedScrollScope nestedScrollScope = (NestedScrollScope) this.f6363m;
                this.f6364n.m4869j(this.f6365o.m4515B2(this.f6366p));
                final UpdatableAnimationState updatableAnimationState = this.f6364n;
                final ContentInViewNode contentInViewNode = this.f6365o;
                final Job job = this.f6367q;
                Function1<Float, Unit> function1 = new Function1<Float, Unit>() { // from class: androidx.compose.foundation.gestures.ContentInViewNode.launchAnimation.2.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m4543b(float f3) {
                        float f4 = contentInViewNode.reverseDirection ? 1.0f : -1.0f;
                        ScrollingLogic scrollingLogic = contentInViewNode.scrollingLogic;
                        float fM4781A = f4 * scrollingLogic.m4781A(scrollingLogic.m4789u(nestedScrollScope.mo4705b(scrollingLogic.m4789u(scrollingLogic.m4782B(f4 * f3)), NestedScrollSource.INSTANCE.m19254b())));
                        if (Math.abs(fM4781A) < Math.abs(f3)) {
                            JobKt__JobKt.m158545f(job, "Scroll animation cancelled because scroll was not consumed (" + fM4781A + " < " + f3 + ')', null, 2, null);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m4543b(((Number) obj2).floatValue());
                        return Unit.f175455a;
                    }
                };
                final ContentInViewNode contentInViewNode2 = this.f6365o;
                final UpdatableAnimationState updatableAnimationState2 = this.f6364n;
                final BringIntoViewSpec bringIntoViewSpec = this.f6366p;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.foundation.gestures.ContentInViewNode.launchAnimation.2.1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168115invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168115invoke() {
                        BringIntoViewRequestPriorityQueue bringIntoViewRequestPriorityQueue = contentInViewNode2.bringIntoViewRequests;
                        ContentInViewNode contentInViewNode3 = contentInViewNode2;
                        while (true) {
                            if (!bringIntoViewRequestPriorityQueue.requests.m16074q()) {
                                break;
                            }
                            Rect rect = (Rect) ((ContentInViewNode.Request) bringIntoViewRequestPriorityQueue.requests.m16075r()).getCurrentBounds().invoke();
                            if (!(rect == null ? true : ContentInViewNode.m4522J2(contentInViewNode3, rect, 0L, 1, null))) {
                                break;
                            } else {
                                ((ContentInViewNode.Request) bringIntoViewRequestPriorityQueue.requests.m16079v(bringIntoViewRequestPriorityQueue.requests.getSize() - 1)).getContinuation().resumeWith(Result.m150685b(Unit.f175455a));
                            }
                        }
                        if (contentInViewNode2.trackingFocusedChild) {
                            Rect rectM4520G2 = contentInViewNode2.m4520G2();
                            if (rectM4520G2 != null && ContentInViewNode.m4522J2(contentInViewNode2, rectM4520G2, 0L, 1, null)) {
                                contentInViewNode2.trackingFocusedChild = false;
                            }
                        }
                        updatableAnimationState2.m4869j(contentInViewNode2.m4515B2(bringIntoViewSpec));
                    }
                };
                this.f6362l = 1;
                if (updatableAnimationState.m4867h(function1, function0, this) == objF) {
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
    ContentInViewNode$launchAnimation$2(ContentInViewNode contentInViewNode, UpdatableAnimationState updatableAnimationState, BringIntoViewSpec bringIntoViewSpec, Continuation continuation) {
        super(2, continuation);
        this.f6359n = contentInViewNode;
        this.f6360o = updatableAnimationState;
        this.f6361p = bringIntoViewSpec;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ContentInViewNode$launchAnimation$2 contentInViewNode$launchAnimation$2 = new ContentInViewNode$launchAnimation$2(this.f6359n, this.f6360o, this.f6361p, continuation);
        contentInViewNode$launchAnimation$2.f6358m = obj;
        return contentInViewNode$launchAnimation$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ContentInViewNode$launchAnimation$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6357l;
        try {
            try {
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Job jobM158535n = JobKt.m158535n(((CoroutineScope) this.f6358m).getCoroutineContext());
                    this.f6359n.isAnimationRunning = true;
                    ScrollingLogic scrollingLogic = this.f6359n.scrollingLogic;
                    MutatePriority mutatePriority = MutatePriority.Default;
                    C06231 c06231 = new C06231(this.f6360o, this.f6359n, this.f6361p, jobM158535n, null);
                    this.f6357l = 1;
                    if (scrollingLogic.m4790v(mutatePriority, c06231, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                this.f6359n.bringIntoViewRequests.m4505d();
                this.f6359n.isAnimationRunning = false;
                this.f6359n.bringIntoViewRequests.m4503b(null);
                this.f6359n.trackingFocusedChild = false;
                return Unit.f175455a;
            } catch (CancellationException e3) {
                throw e3;
            }
        } catch (Throwable th) {
            this.f6359n.isAnimationRunning = false;
            this.f6359n.bringIntoViewRequests.m4503b(null);
            this.f6359n.trackingFocusedChild = false;
            throw th;
        }
    }
}
