package p000a;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.os.BundleKt;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentManager;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.RepeatOnLifecycleKt;
import androidx.p504lifecycle.ViewModelKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.protobuf.DescriptorProtos;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import p000a.C0000a;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.domain.model.response.PaymentPlanBnplResponseBody;
import spay.sdk.domain.model.response.bnpl.ButtonBnpl;
import spay.sdk.domain.model.response.bnpl.GraphBnpl;
import spay.sdk.view.SPayButton;

/* JADX INFO: renamed from: a.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"La/a;", "La/w1;", "La/x;", "La/p0;", "<init>", "()V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C0000a extends AbstractC0227w1<C0235x, C0156p0> {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f1h = 0;

    /* JADX INFO: renamed from: a.a$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.BnplBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$1", m151441f = "BnplBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f2l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f3m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f4n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f5o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0000a f6p;

        /* JADX INFO: renamed from: a.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes4.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.BnplBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$1$1", m151441f = "BnplBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class C28182a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f7l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f8m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0000a f9n;

            /* JADX INFO: renamed from: a.a$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes3.dex */
            @SourceDebugExtension
            public static final class C28183a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0000a f10b;

                public C28183a(C0000a c0000a) {
                    this.f10b = c0000a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    PaymentPlanBnplResponseBody paymentPlanBnplResponseBody = (PaymentPlanBnplResponseBody) obj;
                    C0000a c0000a = this.f10b;
                    int i3 = C0000a.f1h;
                    AppCompatTextView appCompatTextView = ((C0156p0) c0000a.m147W()).f856d;
                    ButtonBnpl buttonBnpl = paymentPlanBnplResponseBody.getButtonBnpl();
                    String header = buttonBnpl != null ? buttonBnpl.getHeader() : null;
                    if (header == null) {
                        header = "";
                    }
                    appCompatTextView.setText(header);
                    AppCompatTextView appCompatTextView2 = ((C0156p0) this.f10b.m147W()).f857e;
                    GraphBnpl graphBnpl = paymentPlanBnplResponseBody.getGraphBnpl();
                    String content = graphBnpl != null ? graphBnpl.getContent() : null;
                    appCompatTextView2.setText(content != null ? content : "");
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C28182a(Flow flow, Continuation continuation, C0000a c0000a) {
                super(2, continuation);
                this.f8m = flow;
                this.f9n = c0000a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C28182a(this.f8m, continuation, this.f9n);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C28182a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f7l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f8m;
                    C28183a c28183a = new C28183a(this.f9n);
                    this.f7l = 1;
                    if (flow.collect(c28183a, this) == objF) {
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
        public a(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0000a c0000a) {
            super(2, continuation);
            this.f3m = bottomSheetDialogFragment;
            this.f4n = state;
            this.f5o = flow;
            this.f6p = c0000a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new a(this.f3m, this.f4n, this.f5o, continuation, this.f6p);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f2l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f3m;
                Lifecycle.State state = this.f4n;
                C28182a c28182a = new C28182a(this.f5o, null, this.f6p);
                this.f2l = 1;
                if (RepeatOnLifecycleKt.m31416b(bottomSheetDialogFragment, state, c28182a, this) == objF) {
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

    /* JADX INFO: renamed from: a.a$b */
    /* JADX INFO: loaded from: classes8.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.BnplBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$2", m151441f = "BnplBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f11l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f12m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f13n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f14o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0000a f15p;

        /* JADX INFO: renamed from: a.a$b$a */
        /* JADX INFO: loaded from: classes7.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.BnplBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$2$1", m151441f = "BnplBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f16l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f17m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0000a f18n;

            /* JADX INFO: renamed from: a.a$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes6.dex */
            @SourceDebugExtension
            public static final class C28184a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0000a f19b;

                public C28184a(C0000a c0000a) {
                    this.f19b = c0000a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    C0235x.b bVar = (C0235x.b) obj;
                    C0000a c0000a = this.f19b;
                    int i3 = C0000a.f1h;
                    AppCompatTextView appCompatTextView = ((C0156p0) c0000a.m147W()).f858f;
                    Intrinsics.m151743i(appCompatTextView, "binding.spayActvTotal");
                    long j3 = bVar.f1249a;
                    int i4 = R.string.f191526o;
                    String str = bVar.f1250b;
                    Intrinsics.m151744j(appCompatTextView, "<this>");
                    Context context = appCompatTextView.getContext();
                    String strM14a = C0004a2.m14a(j3);
                    if (str == null) {
                        str = "";
                    }
                    appCompatTextView.setText(context.getString(i4, strM14a, str));
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0000a c0000a) {
                super(2, continuation);
                this.f17m = flow;
                this.f18n = c0000a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f17m, continuation, this.f18n);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f16l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f17m;
                    C28184a c28184a = new C28184a(this.f18n);
                    this.f16l = 1;
                    if (flow.collect(c28184a, this) == objF) {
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
        public b(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0000a c0000a) {
            super(2, continuation);
            this.f12m = bottomSheetDialogFragment;
            this.f13n = state;
            this.f14o = flow;
            this.f15p = c0000a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new b(this.f12m, this.f13n, this.f14o, continuation, this.f15p);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((b) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f11l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f12m;
                Lifecycle.State state = this.f13n;
                a aVar = new a(this.f14o, null, this.f15p);
                this.f11l = 1;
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

    /* JADX INFO: renamed from: a.a$c */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.BnplBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$3", m151441f = "BnplBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f20l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f21m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f22n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f23o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0000a f24p;

        /* JADX INFO: renamed from: a.a$c$a */
        /* JADX INFO: loaded from: classes10.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.BnplBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$3$1", m151441f = "BnplBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f25l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f26m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0000a f27n;

            /* JADX INFO: renamed from: a.a$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes9.dex */
            @SourceDebugExtension
            public static final class C28185a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0000a f28b;

                public C28185a(C0000a c0000a) {
                    this.f28b = c0000a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    C0000a c0000a = this.f28b;
                    int i3 = C0000a.f1h;
                    c0000a.getClass();
                    C0068g2 c0068g2 = new C0068g2((List) obj);
                    RecyclerView recyclerView = ((C0156p0) c0000a.m147W()).f862j;
                    recyclerView.setAdapter(c0068g2);
                    recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0000a c0000a) {
                super(2, continuation);
                this.f26m = flow;
                this.f27n = c0000a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f26m, continuation, this.f27n);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f25l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f26m;
                    C28185a c28185a = new C28185a(this.f27n);
                    this.f25l = 1;
                    if (flow.collect(c28185a, this) == objF) {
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
        public c(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0000a c0000a) {
            super(2, continuation);
            this.f21m = bottomSheetDialogFragment;
            this.f22n = state;
            this.f23o = flow;
            this.f24p = c0000a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new c(this.f21m, this.f22n, this.f23o, continuation, this.f24p);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((c) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f20l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f21m;
                Lifecycle.State state = this.f22n;
                a aVar = new a(this.f23o, null, this.f24p);
                this.f20l = 1;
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

    /* JADX INFO: renamed from: a.a$d */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.BnplBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$4", m151441f = "BnplBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f29l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f30m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f31n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f32o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0000a f33p;

        /* JADX INFO: renamed from: a.a$d$a */
        /* JADX INFO: loaded from: classes13.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.BnplBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$4$1", m151441f = "BnplBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f34l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f35m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0000a f36n;

            /* JADX INFO: renamed from: a.a$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes12.dex */
            @SourceDebugExtension
            public static final class C28186a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0000a f37b;

                public C28186a(C0000a c0000a) {
                    this.f37b = c0000a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    C0223v7 c0223v7 = (C0223v7) obj;
                    C0000a c0000a = this.f37b;
                    int i3 = C0000a.f1h;
                    c0000a.getClass();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c0223v7.f1211a);
                    int i4 = 0;
                    for (T t2 : c0223v7.f1212b) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt.m151052x();
                        }
                        spannableStringBuilder.setSpan(new C0105k(c0000a, i4, (String) t2), ((C0223v7.a) c0223v7.f1213c.get(i4)).f1214a, ((C0223v7.a) c0223v7.f1213c.get(i4)).f1215b, 34);
                        i4 = i5;
                    }
                    AppCompatTextView appCompatTextView = ((C0156p0) c0000a.m147W()).f854b;
                    appCompatTextView.setMovementMethod(LinkMovementMethod.getInstance());
                    appCompatTextView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0000a c0000a) {
                super(2, continuation);
                this.f35m = flow;
                this.f36n = c0000a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f35m, continuation, this.f36n);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f34l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f35m;
                    C28186a c28186a = new C28186a(this.f36n);
                    this.f34l = 1;
                    if (flow.collect(c28186a, this) == objF) {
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
        public d(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0000a c0000a) {
            super(2, continuation);
            this.f30m = bottomSheetDialogFragment;
            this.f31n = state;
            this.f32o = flow;
            this.f33p = c0000a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new d(this.f30m, this.f31n, this.f32o, continuation, this.f33p);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((d) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f29l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f30m;
                Lifecycle.State state = this.f31n;
                a aVar = new a(this.f32o, null, this.f33p);
                this.f29l = 1;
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

    /* JADX INFO: renamed from: a.a$e */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.BnplBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$5", m151441f = "BnplBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f38l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f39m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f40n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f41o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0000a f42p;

        /* JADX INFO: renamed from: a.a$e$a */
        /* JADX INFO: loaded from: classes4.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.BnplBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$5$1", m151441f = "BnplBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f43l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f44m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0000a f45n;

            /* JADX INFO: renamed from: a.a$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes.dex */
            @SourceDebugExtension
            public static final class C28187a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0000a f46b;

                public C28187a(C0000a c0000a) {
                    this.f46b = c0000a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    C0002a0 c0002a0 = (C0002a0) obj;
                    f block = this.f46b.new f();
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
            public a(Flow flow, Continuation continuation, C0000a c0000a) {
                super(2, continuation);
                this.f44m = flow;
                this.f45n = c0000a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f44m, continuation, this.f45n);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f43l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f44m;
                    C28187a c28187a = new C28187a(this.f45n);
                    this.f43l = 1;
                    if (flow.collect(c28187a, this) == objF) {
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
        public e(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0000a c0000a) {
            super(2, continuation);
            this.f39m = bottomSheetDialogFragment;
            this.f40n = state;
            this.f41o = flow;
            this.f42p = c0000a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new e(this.f39m, this.f40n, this.f41o, continuation, this.f42p);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((e) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f38l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f39m;
                Lifecycle.State state = this.f40n;
                a aVar = new a(this.f41o, null, this.f42p);
                this.f38l = 1;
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

    /* JADX INFO: renamed from: a.a$f */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class f extends Lambda implements Function1<C0235x.c, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            C0235x.c navigationEvent = (C0235x.c) obj;
            Intrinsics.m151744j(navigationEvent, "navigationEvent");
            if (navigationEvent instanceof C0235x.c.a) {
                C0000a c0000a = C0000a.this;
                String str = ((C0235x.c.a) navigationEvent).f1251a;
                int i3 = C0000a.f1h;
                c0000a.getClass();
                C0215v c0215v = new C0215v();
                c0215v.setArguments(BundleKt.m27422b(TuplesKt.m150704a("URI", str)));
                FragmentManager parentFragmentManager = c0000a.getParentFragmentManager();
                Intrinsics.m151743i(parentFragmentManager, "parentFragmentManager");
                C0148o2.m127a(c0215v, parentFragmentManager, "BNPL_AGREEMENT_BOTTOM_SHEET_FRAGMENT");
            } else if (Intrinsics.m151739e(navigationEvent, C0235x.c.b.f1252a)) {
                C0000a c0000a2 = C0000a.this;
                int i4 = C0000a.f1h;
                c0000a2.getClass();
                C0027c3 c0027c3 = new C0027c3();
                FragmentManager parentFragmentManager2 = c0000a2.getParentFragmentManager();
                Intrinsics.m151743i(parentFragmentManager2, "parentFragmentManager");
                C0148o2.m127a(c0027c3, parentFragmentManager2, "OrderBottomSheetFragment");
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: e0 */
    public static final void m4e0(C0000a this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        C0235x c0235x = (C0235x) this$0.m148Z();
        c0235x.getClass();
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(c0235x), Dispatchers.m158454b(), null, new C0076h0(c0235x, null), 2, null);
    }

    /* JADX INFO: renamed from: f0 */
    public static final void m5f0(C0000a this$0, CompoundButton compoundButton, boolean z2) {
        AppCompatTextView appCompatTextView;
        int i3;
        Intrinsics.m151744j(this$0, "this$0");
        ((C0156p0) this$0.m147W()).f860h.setEnabled(z2);
        if (z2) {
            CardView cardView = ((C0156p0) this$0.m147W()).f860h;
            int i4 = R.color.f191139k;
            Intrinsics.m151744j(this$0, "<this>");
            cardView.setCardBackgroundColor(ResourcesCompat.m27011d(this$0.getResources(), i4, null));
            appCompatTextView = ((C0156p0) this$0.m147W()).f855c;
            i3 = R.color.f191140l;
        } else {
            CardView cardView2 = ((C0156p0) this$0.m147W()).f860h;
            int i5 = R.color.f191138j;
            Intrinsics.m151744j(this$0, "<this>");
            cardView2.setCardBackgroundColor(ResourcesCompat.m27011d(this$0.getResources(), i5, null));
            appCompatTextView = ((C0156p0) this$0.m147W()).f855c;
            i3 = R.color.f191136h;
        }
        Intrinsics.m151744j(this$0, "<this>");
        appCompatTextView.setTextColor(ResourcesCompat.m27011d(this$0.getResources(), i3, null));
    }

    /* JADX INFO: renamed from: g0 */
    public static final void m6g0(C0000a this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        C0235x c0235x = (C0235x) this$0.m148Z();
        c0235x.getClass();
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(c0235x), Dispatchers.m158454b(), null, new C0196t0(c0235x, null), 2, null);
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: Y */
    public final ViewBinding mo7Y() {
        View viewInflate = getLayoutInflater().inflate(R.layout.f191420b, (ViewGroup) null, false);
        int i3 = R.id.f191245E0;
        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.m41259a(viewInflate, i3);
        if (appCompatTextView != null) {
            i3 = R.id.f191251G0;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.m41259a(viewInflate, i3);
            if (appCompatTextView2 != null) {
                i3 = R.id.f191260J0;
                if (((AppCompatTextView) ViewBindings.m41259a(viewInflate, i3)) != null) {
                    i3 = R.id.f191263K0;
                    AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.m41259a(viewInflate, i3);
                    if (appCompatTextView3 != null) {
                        i3 = R.id.f191266L0;
                        AppCompatTextView appCompatTextView4 = (AppCompatTextView) ViewBindings.m41259a(viewInflate, i3);
                        if (appCompatTextView4 != null) {
                            i3 = R.id.f191269M0;
                            AppCompatTextView appCompatTextView5 = (AppCompatTextView) ViewBindings.m41259a(viewInflate, i3);
                            if (appCompatTextView5 != null) {
                                i3 = R.id.f191275O0;
                                CheckBox checkBox = (CheckBox) ViewBindings.m41259a(viewInflate, i3);
                                if (checkBox != null) {
                                    i3 = R.id.f191287S0;
                                    if (((CardView) ViewBindings.m41259a(viewInflate, i3)) != null) {
                                        i3 = R.id.f191290T0;
                                        CardView cardView = (CardView) ViewBindings.m41259a(viewInflate, i3);
                                        if (cardView != null) {
                                            i3 = R.id.f191293U0;
                                            if (((CardView) ViewBindings.m41259a(viewInflate, i3)) != null) {
                                                i3 = R.id.f191305Y0;
                                                CardView cardView2 = (CardView) ViewBindings.m41259a(viewInflate, i3);
                                                if (cardView2 != null) {
                                                    i3 = R.id.f191328e1;
                                                    if (((FrameLayout) ViewBindings.m41259a(viewInflate, i3)) != null) {
                                                        i3 = R.id.f191390u1;
                                                        RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(viewInflate, i3);
                                                        if (recyclerView != null) {
                                                            C0156p0 c0156p0 = new C0156p0((NestedScrollView) viewInflate, appCompatTextView, appCompatTextView2, appCompatTextView3, appCompatTextView4, appCompatTextView5, checkBox, cardView, cardView2, recyclerView);
                                                            Intrinsics.m151743i(c0156p0, "inflate(layoutInflater)");
                                                            return c0156p0;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: a0 */
    public final Class mo8a0() {
        return C0235x.class;
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: b0 */
    public final void mo9b0() {
        InterfaceC0035d0 paymentSubComponent$SPaySDK_release = SPayButton.INSTANCE.getPaymentSubComponent$SPaySDK_release();
        if (paymentSubComponent$SPaySDK_release != null) {
            this.f1218b = (C0107k1) ((C0206u0) paymentSubComponent$SPaySDK_release).f1103y.get();
        }
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: c0 */
    public final void mo10c0() {
        Flow flowM159125z = FlowKt.m159125z(((C0235x) m148Z()).f1238j);
        Lifecycle.State state = Lifecycle.State.STARTED;
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new a(this, state, flowM159125z, null, this), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new b(this, state, FlowKt.m159125z(((C0235x) m148Z()).f1241m), null, this), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new c(this, state, FlowKt.m159125z(((C0235x) m148Z()).f1239k), null, this), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new d(this, state, FlowKt.m159125z(((C0235x) m148Z()).f1240l), null, this), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new e(this, state, FlowKt.m159125z(((C0235x) m148Z()).f1243o), null, this), 3, null);
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: d0 */
    public final void mo11d0() {
        m12h0();
        m13i0();
    }

    /* JADX INFO: renamed from: h0 */
    public final void m12h0() {
        ((C0156p0) m147W()).f859g.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: b.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                C0000a.m5f0(this.f49631a, compoundButton, z2);
            }
        });
    }

    /* JADX INFO: renamed from: i0 */
    public final void m13i0() {
        ((C0156p0) m147W()).f860h.setOnClickListener(new View.OnClickListener() { // from class: b.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0000a.m4e0(this.f49632b, view);
            }
        });
        ((C0156p0) m147W()).f861i.setOnClickListener(new View.OnClickListener() { // from class: b.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0000a.m6g0(this.f49633b, view);
            }
        });
    }
}
