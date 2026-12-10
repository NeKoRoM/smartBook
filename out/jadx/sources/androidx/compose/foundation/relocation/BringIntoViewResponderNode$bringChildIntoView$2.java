package androidx.compose.foundation.relocation;

import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2", m151441f = "BringIntoViewResponder.kt", m151442l = {}, m151443m = "invokeSuspend")
final class BringIntoViewResponderNode$bringChildIntoView$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {

    /* JADX INFO: renamed from: l */
    int f9412l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f9413m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BringIntoViewResponderNode f9414n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ LayoutCoordinates f9415o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function0 f9416p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function0 f9417q;

    /* JADX INFO: renamed from: androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$1 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$1", m151441f = "BringIntoViewResponder.kt", m151442l = {196}, m151443m = "invokeSuspend")
    static final class C07851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f9418l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ BringIntoViewResponderNode f9419m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ LayoutCoordinates f9420n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Function0 f9421o;

        /* JADX INFO: renamed from: androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes10.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Rect> {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ BringIntoViewResponderNode f9422b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ LayoutCoordinates f9423c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ Function0 f9424d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(BringIntoViewResponderNode bringIntoViewResponderNode, LayoutCoordinates layoutCoordinates, Function0 function0) {
                super(0, Intrinsics.Kotlin.class, "localRect", "bringChildIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
                this.f9422b = bringIntoViewResponderNode;
                this.f9423c = layoutCoordinates;
                this.f9424d = function0;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public final Rect invoke() {
                return BringIntoViewResponderNode.m6818s2(this.f9422b, this.f9423c, this.f9424d);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07851(BringIntoViewResponderNode bringIntoViewResponderNode, LayoutCoordinates layoutCoordinates, Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.f9419m = bringIntoViewResponderNode;
            this.f9420n = layoutCoordinates;
            this.f9421o = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C07851(this.f9419m, this.f9420n, this.f9421o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C07851) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f9418l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BringIntoViewResponder responder = this.f9419m.getResponder();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f9419m, this.f9420n, this.f9421o);
                this.f9418l = 1;
                if (responder.mo4535E1(anonymousClass1, this) == objF) {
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

    /* JADX INFO: renamed from: androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$2 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$2", m151441f = "BringIntoViewResponder.kt", m151442l = {207}, m151443m = "invokeSuspend")
    static final class C07862 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f9425l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ BringIntoViewResponderNode f9426m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Function0 f9427n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07862(BringIntoViewResponderNode bringIntoViewResponderNode, Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.f9426m = bringIntoViewResponderNode;
            this.f9427n = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C07862(this.f9426m, this.f9427n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C07862) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BringIntoViewParent bringIntoViewParentM6807c;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f9425l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                if (this.f9426m.getIsAttached() && (bringIntoViewParentM6807c = BringIntoViewRequesterKt.m6807c(this.f9426m)) != null) {
                    LayoutCoordinates layoutCoordinatesM19994k = DelegatableNodeKt.m19994k(this.f9426m);
                    Function0 function0 = this.f9427n;
                    this.f9425l = 1;
                    if (bringIntoViewParentM6807c.mo6800U0(layoutCoordinatesM19994k, function0, this) == objF) {
                        return objF;
                    }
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
    BringIntoViewResponderNode$bringChildIntoView$2(BringIntoViewResponderNode bringIntoViewResponderNode, LayoutCoordinates layoutCoordinates, Function0 function0, Function0 function1, Continuation continuation) {
        super(2, continuation);
        this.f9414n = bringIntoViewResponderNode;
        this.f9415o = layoutCoordinates;
        this.f9416p = function0;
        this.f9417q = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BringIntoViewResponderNode$bringChildIntoView$2 bringIntoViewResponderNode$bringChildIntoView$2 = new BringIntoViewResponderNode$bringChildIntoView$2(this.f9414n, this.f9415o, this.f9416p, this.f9417q, continuation);
        bringIntoViewResponderNode$bringChildIntoView$2.f9413m = obj;
        return bringIntoViewResponderNode$bringChildIntoView$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BringIntoViewResponderNode$bringChildIntoView$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f9412l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.f9413m;
        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C07851(this.f9414n, this.f9415o, this.f9416p, null), 3, null);
        return BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C07862(this.f9414n, this.f9417q, null), 3, null);
    }
}
