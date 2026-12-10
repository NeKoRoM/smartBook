package p000a;

import android.content.Context;
import android.media.MediaPlayer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.RepeatOnLifecycleKt;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import p000a.C0109k3;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.RedirectActivity;
import spay.sdk.view.SPayButton;

/* JADX INFO: renamed from: a.k3 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"La/k3;", "La/r3;", "La/u3;", "Landroidx/viewbinding/ViewBinding;", "<init>", "()V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C0109k3 extends AbstractC0179r3<C0209u3, ViewBinding> {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f602h = 0;

    /* JADX INFO: renamed from: a.k3$a */
    /* JADX INFO: loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f603a;

        static {
            int[] iArr = new int[C0209u3.a.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f603a = iArr;
        }
    }

    /* JADX INFO: renamed from: a.k3$b */
    /* JADX INFO: loaded from: classes13.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.FinalBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$1", m151441f = "FinalBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f604l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f605m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f606n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f607o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0109k3 f608p;

        /* JADX INFO: renamed from: a.k3$b$a */
        /* JADX INFO: loaded from: classes10.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.FinalBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$1$1", m151441f = "FinalBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f609l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f610m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0109k3 f611n;

            /* JADX INFO: renamed from: a.k3$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes2.dex */
            @SourceDebugExtension
            public static final class C28200a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0109k3 f612b;

                public C28200a(C0109k3 c0109k3) {
                    this.f612b = c0109k3;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Object obj2;
                    Context context;
                    int i3;
                    C0002a0 c0002a0 = (C0002a0) obj;
                    if (c0002a0.f49b) {
                        obj2 = null;
                    } else {
                        c0002a0.f49b = true;
                        obj2 = c0002a0.f48a;
                    }
                    C0209u3.a aVar = (C0209u3.a) obj2;
                    int i4 = aVar == null ? -1 : a.f603a[aVar.ordinal()];
                    if (i4 == 1) {
                        context = this.f612b.requireContext();
                        Intrinsics.m151743i(context, "requireContext()");
                        Intrinsics.m151744j(context, "context");
                        i3 = R.raw.f191449d;
                    } else {
                        if (i4 != 2) {
                            if (i4 == 3) {
                                context = this.f612b.requireContext();
                                Intrinsics.m151743i(context, "requireContext()");
                                Intrinsics.m151744j(context, "context");
                                i3 = R.raw.f191455j;
                            }
                            return Unit.f175455a;
                        }
                        context = this.f612b.requireContext();
                        Intrinsics.m151743i(context, "requireContext()");
                        Intrinsics.m151744j(context, "context");
                        i3 = R.raw.f191459n;
                    }
                    MediaPlayer.create(context, i3).start();
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0109k3 c0109k3) {
                super(2, continuation);
                this.f610m = flow;
                this.f611n = c0109k3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f610m, continuation, this.f611n);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f609l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f610m;
                    C28200a c28200a = new C28200a(this.f611n);
                    this.f609l = 1;
                    if (flow.collect(c28200a, this) == objF) {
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
        public b(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0109k3 c0109k3) {
            super(2, continuation);
            this.f605m = bottomSheetDialogFragment;
            this.f606n = state;
            this.f607o = flow;
            this.f608p = c0109k3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new b(this.f605m, this.f606n, this.f607o, continuation, this.f608p);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((b) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f604l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f605m;
                Lifecycle.State state = this.f606n;
                a aVar = new a(this.f607o, null, this.f608p);
                this.f604l = 1;
                if (RepeatOnLifecycleKt.m31416b(bottomSheetDialogFragment, state, aVar, this) == objF) {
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

    /* JADX INFO: renamed from: a.k3$c */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.FinalBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$2", m151441f = "FinalBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f613l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f614m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f615n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f616o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0109k3 f617p;

        /* JADX INFO: renamed from: a.k3$c$a */
        /* JADX INFO: loaded from: classes9.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.FinalBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$2$1", m151441f = "FinalBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f618l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f619m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0109k3 f620n;

            /* JADX INFO: renamed from: a.k3$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes3.dex */
            @SourceDebugExtension
            public static final class C28201a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0109k3 f621b;

                public C28201a(C0109k3 c0109k3) {
                    this.f621b = c0109k3;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    C0109k3 c0109k3 = this.f621b;
                    int i3 = C0109k3.f602h;
                    ViewBinding viewBindingM147W = c0109k3.m147W();
                    Intrinsics.m151742h(viewBindingM147W, "null cannot be cast to non-null type spay.sdk.databinding.SpayBottomSheetProcessingPaymentBinding");
                    ((C0169q3) viewBindingM147W).f925c.setText((String) obj);
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0109k3 c0109k3) {
                super(2, continuation);
                this.f619m = flow;
                this.f620n = c0109k3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f619m, continuation, this.f620n);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f618l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f619m;
                    C28201a c28201a = new C28201a(this.f620n);
                    this.f618l = 1;
                    if (flow.collect(c28201a, this) == objF) {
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
        public c(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0109k3 c0109k3) {
            super(2, continuation);
            this.f614m = bottomSheetDialogFragment;
            this.f615n = state;
            this.f616o = flow;
            this.f617p = c0109k3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new c(this.f614m, this.f615n, this.f616o, continuation, this.f617p);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((c) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f613l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f614m;
                Lifecycle.State state = this.f615n;
                a aVar = new a(this.f616o, null, this.f617p);
                this.f613l = 1;
                if (RepeatOnLifecycleKt.m31416b(bottomSheetDialogFragment, state, aVar, this) == objF) {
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
    public static final void m109e0(C0109k3 this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(this$0, "<this>");
        FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type spay.sdk.RedirectActivity");
        ((RedirectActivity) fragmentActivityRequireActivity).m167460b();
        C0209u3 c0209u3 = (C0209u3) this$0.m148Z();
        CountDownTimerC0086i0 countDownTimerC0086i0 = c0209u3.f1028i;
        if (countDownTimerC0086i0 == null) {
            Intrinsics.m151734B("timer");
            countDownTimerC0086i0 = null;
        }
        countDownTimerC0086i0.cancel();
        AbstractC0227w1.a aVar = c0209u3.f384f;
        if (aVar != null) {
            aVar.invoke();
        }
        ((C0209u3) this$0.m148Z()).mo55j();
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: Y */
    public final ViewBinding mo7Y() throws Exception {
        ViewBinding c0169q3;
        String tag = getTag();
        if (tag != null) {
            int iHashCode = tag.hashCode();
            if (iHashCode != -1049380097) {
                if (iHashCode != 97549359) {
                    if (iHashCode == 1437182984 && tag.equals("FAILURE_BOTTOM_SHEET_DIALOG_FRAGMENT")) {
                        C0209u3 c0209u3 = (C0209u3) m148Z();
                        C0209u3.a screenState = C0209u3.a.FAILURE;
                        c0209u3.getClass();
                        Intrinsics.m151744j(screenState, "screenState");
                        if (!((C0002a0) FlowKt.m159099c(c0209u3.f1106n).getValue()).f49b) {
                            c0209u3.f1106n.setValue(new C0002a0(screenState));
                        }
                        View viewInflate = getLayoutInflater().inflate(R.layout.f191422d, (ViewGroup) null, false);
                        int i3 = R.id.f191261J1;
                        if (((AppCompatTextView) ViewBindings.m41259a(viewInflate, i3)) == null) {
                            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
                        }
                        C0097j1 c0097j1 = new C0097j1((FrameLayout) viewInflate);
                        Intrinsics.m151743i(c0097j1, "{\n            viewModel.…layoutInflater)\n        }");
                        return c0097j1;
                    }
                } else if (tag.equals("SUCCESS_BOTTOM_SHEET_DIALOG_FRAGMENT")) {
                    C0209u3 c0209u4 = (C0209u3) m148Z();
                    C0209u3.a screenState2 = C0209u3.a.SUCCESS;
                    c0209u4.getClass();
                    Intrinsics.m151744j(screenState2, "screenState");
                    if (!((C0002a0) FlowKt.m159099c(c0209u4.f1106n).getValue()).f49b) {
                        c0209u4.f1106n.setValue(new C0002a0(screenState2));
                    }
                    View viewInflate2 = getLayoutInflater().inflate(R.layout.f191430l, (ViewGroup) null, false);
                    FrameLayout frameLayout = (FrameLayout) viewInflate2;
                    int i4 = R.id.f191285R1;
                    if (((AppCompatTextView) ViewBindings.m41259a(viewInflate2, i4)) != null) {
                        i4 = R.id.f191300W1;
                        if (((AppCompatImageView) ViewBindings.m41259a(viewInflate2, i4)) != null) {
                            c0169q3 = new C0110k4(frameLayout);
                            Intrinsics.m151743i(c0169q3, "{\n            viewModel.…layoutInflater)\n        }");
                            return c0169q3;
                        }
                    }
                    throw new NullPointerException("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i4)));
                }
            } else if (tag.equals("PROCESSING_BOTTOM_SHEET_DIALOG_FRAGMENT")) {
                C0209u3 c0209u5 = (C0209u3) m148Z();
                C0209u3.a screenState3 = C0209u3.a.PROCESSING;
                c0209u5.getClass();
                Intrinsics.m151744j(screenState3, "screenState");
                if (!((C0002a0) FlowKt.m159099c(c0209u5.f1106n).getValue()).f49b) {
                    c0209u5.f1106n.setValue(new C0002a0(screenState3));
                }
                View viewInflate3 = getLayoutInflater().inflate(R.layout.f191428j, (ViewGroup) null, false);
                int i5 = R.id.f191324d1;
                CardView cardView = (CardView) ViewBindings.m41259a(viewInflate3, i5);
                if (cardView != null) {
                    FrameLayout frameLayout2 = (FrameLayout) viewInflate3;
                    int i6 = R.id.f191282Q1;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.m41259a(viewInflate3, i6);
                    if (appCompatTextView != null) {
                        i6 = R.id.f191361m2;
                        if (((AppCompatTextView) ViewBindings.m41259a(viewInflate3, i6)) != null) {
                            c0169q3 = new C0169q3(frameLayout2, appCompatTextView, cardView);
                            Intrinsics.m151743i(c0169q3, "{\n            viewModel.…layoutInflater)\n        }");
                            return c0169q3;
                        }
                    }
                    i5 = i6;
                }
                throw new NullPointerException("Missing required view with ID: ".concat(viewInflate3.getResources().getResourceName(i5)));
            }
        }
        throw new Exception("There is no such terminal screen in " + Reflection.m151767b(C0109k3.class).mo151714I());
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: a0 */
    public final Class mo8a0() {
        return C0209u3.class;
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: b0 */
    public final void mo9b0() {
        InterfaceC0035d0 paymentSubComponent$SPaySDK_release = SPayButton.INSTANCE.getPaymentSubComponent$SPaySDK_release();
        if (paymentSubComponent$SPaySDK_release != null) {
            this.f1218b = (C0107k1) ((C0206u0) paymentSubComponent$SPaySDK_release).f1072A.get();
        }
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: c0 */
    public final void mo10c0() {
        StateFlow stateFlowM159099c = FlowKt.m159099c(((C0209u3) m148Z()).f1106n);
        Lifecycle.State state = Lifecycle.State.STARTED;
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new b(this, state, stateFlowM159099c, null, this), 3, null);
        if (m147W() instanceof C0169q3) {
            BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new c(this, state, FlowKt.m159099c(((C0209u3) m148Z()).f1107o), null, this), 3, null);
        }
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: d0 */
    public final void mo11d0() {
        m110f0();
    }

    /* JADX INFO: renamed from: f0 */
    public final void m110f0() {
        if (m147W() instanceof C0169q3) {
            ViewBinding viewBindingM147W = m147W();
            Intrinsics.m151742h(viewBindingM147W, "null cannot be cast to non-null type spay.sdk.databinding.SpayBottomSheetProcessingPaymentBinding");
            ((C0169q3) viewBindingM147W).f924b.setOnClickListener(new View.OnClickListener() { // from class: b.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0109k3.m109e0(this.f49643b, view);
                }
            });
        }
    }
}
