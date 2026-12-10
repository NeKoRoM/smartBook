package p000a;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.ContentLoadingProgressBar;
import androidx.core.widget.NestedScrollView;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.view.SPayButton;

/* JADX INFO: renamed from: a.k2 */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"La/k2;", "La/w1;", "La/s2;", "La/d2;", "<init>", "()V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C0108k2 extends AbstractC0227w1<C0188s2, C0037d2> {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f583h = 0;

    /* JADX INFO: renamed from: a.k2$a */
    /* JADX INFO: loaded from: classes13.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.LoadingBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$1", m151441f = "LoadingBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f584l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f585m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f586n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f587o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0108k2 f588p;

        /* JADX INFO: renamed from: a.k2$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes10.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.LoadingBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$1$1", m151441f = "LoadingBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class C28197a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f589l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f590m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0108k2 f591n;

            /* JADX INFO: renamed from: a.k2$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes3.dex */
            @SourceDebugExtension
            public static final class C28198a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0108k2 f592b;

                public C28198a(C0108k2 c0108k2) {
                    this.f592b = c0108k2;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    C0108k2 c0108k2 = this.f592b;
                    int i3 = C0108k2.f583h;
                    C0037d2 c0037d2 = (C0037d2) c0108k2.m147W();
                    c0037d2.f258b.setLineSpacing(0.0f, 1.25f);
                    c0037d2.f258b.setText((String) obj);
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C28197a(Flow flow, Continuation continuation, C0108k2 c0108k2) {
                super(2, continuation);
                this.f590m = flow;
                this.f591n = c0108k2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C28197a(this.f590m, continuation, this.f591n);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C28197a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f589l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f590m;
                    C28198a c28198a = new C28198a(this.f591n);
                    this.f589l = 1;
                    if (flow.collect(c28198a, this) == objF) {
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
        public a(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0108k2 c0108k2) {
            super(2, continuation);
            this.f585m = bottomSheetDialogFragment;
            this.f586n = state;
            this.f587o = flow;
            this.f588p = c0108k2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new a(this.f585m, this.f586n, this.f587o, continuation, this.f588p);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f584l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f585m;
                Lifecycle.State state = this.f586n;
                C28197a c28197a = new C28197a(this.f587o, null, this.f588p);
                this.f584l = 1;
                if (RepeatOnLifecycleKt.m31416b(bottomSheetDialogFragment, state, c28197a, this) == objF) {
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

    /* JADX INFO: renamed from: a.k2$b */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.LoadingBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$2", m151441f = "LoadingBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f593l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f594m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f595n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f596o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0108k2 f597p;

        /* JADX INFO: renamed from: a.k2$b$a */
        /* JADX INFO: loaded from: classes4.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.LoadingBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$2$1", m151441f = "LoadingBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f598l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f599m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0108k2 f600n;

            /* JADX INFO: renamed from: a.k2$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes12.dex */
            @SourceDebugExtension
            public static final class C28199a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0108k2 f601b;

                public C28199a(C0108k2 c0108k2) {
                    this.f601b = c0108k2;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.f601b.setCancelable(((Boolean) obj).booleanValue());
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0108k2 c0108k2) {
                super(2, continuation);
                this.f599m = flow;
                this.f600n = c0108k2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f599m, continuation, this.f600n);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f598l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f599m;
                    C28199a c28199a = new C28199a(this.f600n);
                    this.f598l = 1;
                    if (flow.collect(c28199a, this) == objF) {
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
        public b(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0108k2 c0108k2) {
            super(2, continuation);
            this.f594m = bottomSheetDialogFragment;
            this.f595n = state;
            this.f596o = flow;
            this.f597p = c0108k2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new b(this.f594m, this.f595n, this.f596o, continuation, this.f597p);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((b) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f593l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f594m;
                Lifecycle.State state = this.f595n;
                a aVar = new a(this.f596o, null, this.f597p);
                this.f593l = 1;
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

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: V */
    public final AbstractC0058f2.a mo20V(Bundle bundle) {
        Intrinsics.m151744j(bundle, "<this>");
        return new C0188s2.a(bundle.getString("LoadingText"));
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: Y */
    public final ViewBinding mo7Y() {
        View viewInflate = getLayoutInflater().inflate(R.layout.f191424f, (ViewGroup) null, false);
        int i3 = R.id.f191368o1;
        if (((ContentLoadingProgressBar) ViewBindings.m41259a(viewInflate, i3)) != null) {
            i3 = R.id.f191270M1;
            AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.m41259a(viewInflate, i3);
            if (appCompatTextView != null) {
                C0037d2 c0037d2 = new C0037d2((NestedScrollView) viewInflate, appCompatTextView);
                Intrinsics.m151743i(c0037d2, "inflate(layoutInflater)");
                return c0037d2;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: a0 */
    public final Class mo8a0() {
        return C0188s2.class;
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: b0 */
    public final void mo9b0() {
        InterfaceC0035d0 paymentSubComponent$SPaySDK_release = SPayButton.INSTANCE.getPaymentSubComponent$SPaySDK_release();
        if (paymentSubComponent$SPaySDK_release != null) {
            this.f1218b = (C0107k1) ((C0206u0) paymentSubComponent$SPaySDK_release).f1077F.get();
        }
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: c0 */
    public final void mo10c0() {
        Flow flowM159125z = FlowKt.m159125z(((C0188s2) m148Z()).f1024i);
        Lifecycle.State state = Lifecycle.State.STARTED;
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new a(this, state, flowM159125z, null, this), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new b(this, state, ((C0188s2) m148Z()).f1026k, null, this), 3, null);
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: d0 */
    public final void mo11d0() {
        C0188s2 c0188s2 = (C0188s2) m148Z();
        String tag = getTag();
        c0188s2.getClass();
        if (Intrinsics.m151739e(tag, "LoadingText")) {
            c0188s2.f1025j.setValue(Boolean.FALSE);
        }
    }
}
