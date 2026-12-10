package p000a;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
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
import kotlinx.coroutines.flow.StateFlow;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.RedirectActivity;
import spay.sdk.domain.model.FakeBankAuthData;
import spay.sdk.view.SPayButton;

/* JADX INFO: renamed from: a.y1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"La/y1;", "La/w1;", "La/i2;", "La/t1;", "<init>", "()V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C0247y1 extends AbstractC0227w1<C0088i2, C0197t1> {

    /* JADX INFO: renamed from: a.y1$a */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.FakeBankAuthBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$1", m151441f = "FakeBankAuthBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f1293l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f1294m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f1295n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f1296o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0247y1 f1297p;

        /* JADX INFO: renamed from: a.y1$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes8.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.FakeBankAuthBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$1$1", m151441f = "FakeBankAuthBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class C28218a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f1298l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f1299m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0247y1 f1300n;

            /* JADX INFO: renamed from: a.y1$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes14.dex */
            @SourceDebugExtension
            public static final class C28219a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0247y1 f1301b;

                public C28219a(C0247y1 c0247y1) {
                    this.f1301b = c0247y1;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    FakeBankAuthData fakeBankAuthData = (FakeBankAuthData) obj;
                    if (fakeBankAuthData != null) {
                        this.f1301b.requireActivity().startActivity(new Intent(this.f1301b.getContext(), (Class<?>) RedirectActivity.class).putExtra("FAKE_BANK_AUTH_INTENT_KEY", fakeBankAuthData));
                    }
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C28218a(Flow flow, Continuation continuation, C0247y1 c0247y1) {
                super(2, continuation);
                this.f1299m = flow;
                this.f1300n = c0247y1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C28218a(this.f1299m, continuation, this.f1300n);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C28218a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f1298l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f1299m;
                    C28219a c28219a = new C28219a(this.f1300n);
                    this.f1298l = 1;
                    if (flow.collect(c28219a, this) == objF) {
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
        public a(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0247y1 c0247y1) {
            super(2, continuation);
            this.f1294m = bottomSheetDialogFragment;
            this.f1295n = state;
            this.f1296o = flow;
            this.f1297p = c0247y1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new a(this.f1294m, this.f1295n, this.f1296o, continuation, this.f1297p);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f1293l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f1294m;
                Lifecycle.State state = this.f1295n;
                C28218a c28218a = new C28218a(this.f1296o, null, this.f1297p);
                this.f1293l = 1;
                if (RepeatOnLifecycleKt.m31416b(bottomSheetDialogFragment, state, c28218a, this) == objF) {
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
    /* JADX INFO: renamed from: Y */
    public final ViewBinding mo7Y() {
        View viewInflate = getLayoutInflater().inflate(R.layout.f191423e, (ViewGroup) null, false);
        int i3 = R.id.f191264K1;
        if (((AppCompatTextView) ViewBindings.m41259a(viewInflate, i3)) != null) {
            i3 = R.id.f191267L1;
            if (((AppCompatTextView) ViewBindings.m41259a(viewInflate, i3)) != null) {
                C0197t1 c0197t1 = new C0197t1((FrameLayout) viewInflate);
                Intrinsics.m151743i(c0197t1, "inflate(layoutInflater)");
                return c0197t1;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: a0 */
    public final Class mo8a0() {
        return C0088i2.class;
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: b0 */
    public final void mo9b0() {
        InterfaceC0035d0 paymentSubComponent$SPaySDK_release = SPayButton.INSTANCE.getPaymentSubComponent$SPaySDK_release();
        if (paymentSubComponent$SPaySDK_release != null) {
            this.f1218b = (C0107k1) ((C0206u0) paymentSubComponent$SPaySDK_release).f1078G.get();
        }
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: c0 */
    public final void mo10c0() {
        StateFlow stateFlow = ((C0088i2) m148Z()).f481j;
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new a(this, Lifecycle.State.STARTED, stateFlow, null, this), 3, null);
    }
}
