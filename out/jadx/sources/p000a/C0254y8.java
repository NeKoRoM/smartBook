package p000a;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.RepeatOnLifecycleKt;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import p000a.C0254y8;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.RedirectActivity;
import spay.sdk.view.SPayButton;

/* JADX INFO: renamed from: a.y8 */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"La/y8;", "La/w2;", "La/g;", "La/n2;", "<init>", "()V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C0254y8 extends AbstractC0228w2<C0065g, C0138n2> {

    /* JADX INFO: renamed from: a.y8$a */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.NoCardBottomSheetDialogFragment$observeViewModel$$inlined$observeEvent$default$1", m151441f = "NoCardBottomSheetDialogFragment.kt", m151442l = {IronSourceConstants.SET_USER_ID}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f1315l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f1316m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f1317n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f1318o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0254y8 f1319p;

        /* JADX INFO: renamed from: a.y8$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes9.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.NoCardBottomSheetDialogFragment$observeViewModel$$inlined$observeEvent$default$1$1", m151441f = "NoCardBottomSheetDialogFragment.kt", m151442l = {IronSourceConstants.SET_WATERFALL_CONFIGURATION}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class C28220a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f1320l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f1321m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0254y8 f1322n;

            /* JADX INFO: renamed from: a.y8$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes.dex */
            @SourceDebugExtension
            public static final class C28221a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0254y8 f1323b;

                public C28221a(C0254y8 c0254y8) {
                    this.f1323b = c0254y8;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    C0002a0 c0002a0 = (C0002a0) obj;
                    C0154o8 block = new C0154o8(this.f1323b);
                    c0002a0.getClass();
                    Intrinsics.m151744j(block, "block");
                    if (!c0002a0.f49b) {
                        c0002a0.f49b = true;
                        block.invoke(c0002a0.f48a);
                    }
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C28220a(Flow flow, Continuation continuation, C0254y8 c0254y8) {
                super(2, continuation);
                this.f1321m = flow;
                this.f1322n = c0254y8;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C28220a(this.f1321m, continuation, this.f1322n);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C28220a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f1320l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f1321m;
                    C28221a c28221a = new C28221a(this.f1322n);
                    this.f1320l = 1;
                    if (flow.collect(c28221a, this) == objF) {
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
        public a(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0254y8 c0254y8) {
            super(2, continuation);
            this.f1316m = bottomSheetDialogFragment;
            this.f1317n = state;
            this.f1318o = flow;
            this.f1319p = c0254y8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new a(this.f1316m, this.f1317n, this.f1318o, continuation, this.f1319p);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f1315l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f1316m;
                Lifecycle.State state = this.f1317n;
                C28220a c28220a = new C28220a(this.f1318o, null, this.f1319p);
                this.f1315l = 1;
                if (RepeatOnLifecycleKt.m31416b(bottomSheetDialogFragment, state, c28220a, this) == objF) {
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

    /* JADX INFO: renamed from: e0 */
    public static final void m158e0(C0254y8 this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        ((C0065g) this$0.m148Z()).mo55j();
        Intrinsics.m151744j(this$0, "<this>");
        FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type spay.sdk.RedirectActivity");
        ((RedirectActivity) fragmentActivityRequireActivity).m167460b();
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: Y */
    public final ViewBinding mo7Y() {
        View viewInflate = getLayoutInflater().inflate(R.layout.f191425g, (ViewGroup) null, false);
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        int i3 = R.id.f191258I1;
        if (((AppCompatTextView) ViewBindings.m41259a(viewInflate, i3)) != null) {
            i3 = R.id.f191329e2;
            CardView cardView = (CardView) ViewBindings.m41259a(viewInflate, i3);
            if (cardView != null) {
                i3 = R.id.f191333f2;
                if (((AppCompatTextView) ViewBindings.m41259a(viewInflate, i3)) != null) {
                    C0138n2 c0138n2 = new C0138n2(frameLayout, cardView);
                    Intrinsics.m151743i(c0138n2, "inflate(layoutInflater)");
                    return c0138n2;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: a0 */
    public final Class mo8a0() {
        return C0065g.class;
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: b0 */
    public final void mo9b0() {
        InterfaceC0035d0 paymentSubComponent$SPaySDK_release = SPayButton.INSTANCE.getPaymentSubComponent$SPaySDK_release();
        if (paymentSubComponent$SPaySDK_release != null) {
            this.f1218b = (C0107k1) ((C0206u0) paymentSubComponent$SPaySDK_release).f1076E.get();
        }
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: c0 */
    public final void mo10c0() {
        StateFlow stateFlow = ((C0065g) m148Z()).f411i;
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new a(this, Lifecycle.State.STARTED, stateFlow, null, this), 3, null);
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: d0 */
    public final void mo11d0() {
        ((C0138n2) m147W()).f754b.setOnClickListener(new View.OnClickListener() { // from class: b.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0254y8.m158e0(this.f49651b, view);
            }
        });
    }
}
