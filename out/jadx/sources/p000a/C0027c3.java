package p000a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.os.BundleKt;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.RepeatOnLifecycleKt;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.protobuf.DescriptorProtos;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import p000a.C0027c3;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.RedirectActivity;
import spay.sdk.domain.model.response.ListOfCardsResponseBody;
import spay.sdk.domain.model.response.PaymentToolInfo;
import spay.sdk.domain.model.response.bnpl.ButtonBnpl;
import spay.sdk.view.BnplButtonCompositeView;
import spay.sdk.view.BnplLogoCompositeView;
import spay.sdk.view.CardLogoCompositeView;
import spay.sdk.view.InterfaceC27909b;
import spay.sdk.view.MerchantLogoCompositeView;
import spay.sdk.view.SPayButton;

/* JADX INFO: renamed from: a.c3 */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"La/c3;", "La/w1;", "La/n3;", "La/g3;", "<init>", "()V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C0027c3 extends AbstractC0227w1<C0139n3, C0069g3> {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f141i = 0;

    /* JADX INFO: renamed from: h */
    public C0073g7 f142h;

    /* JADX INFO: renamed from: a.c3$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$1$10", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {}, m151443m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function3<ListOfCardsResponseBody, Integer, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ ListOfCardsResponseBody f143l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Integer f144m;

        public a(Continuation continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: g */
        public static final void m29g(C0027c3 c0027c3, ListOfCardsResponseBody listOfCardsResponseBody, Integer num, View view) {
            C0130m4 c0130m4 = new C0130m4();
            c0130m4.setArguments(BundleKt.m27422b(TuplesKt.m150704a("ListOfCards", listOfCardsResponseBody), TuplesKt.m150704a("SelectedCardIndex", num)));
            Intrinsics.m151744j(c0027c3, "<this>");
            FragmentActivity fragmentActivityRequireActivity = c0027c3.requireActivity();
            Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type spay.sdk.RedirectActivity");
            FragmentManager supportFragmentManager = ((RedirectActivity) fragmentActivityRequireActivity).getSupportFragmentManager();
            Intrinsics.m151743i(supportFragmentManager, "currentActivity().supportFragmentManager");
            C0148o2.m127a(c0130m4, supportFragmentManager, "CardSelectionBottomSheetFragment");
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            a aVar = C0027c3.this.new a((Continuation) obj3);
            aVar.f143l = (ListOfCardsResponseBody) obj;
            aVar.f144m = (Integer) obj2;
            return aVar.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            final ListOfCardsResponseBody listOfCardsResponseBody = this.f143l;
            final Integer num = this.f144m;
            C0027c3 c0027c3 = C0027c3.this;
            int i3 = C0027c3.f141i;
            CardView cardView = ((C0069g3) c0027c3.m147W()).f425d;
            final C0027c3 c0027c4 = C0027c3.this;
            cardView.setOnClickListener(new View.OnClickListener() { // from class: b.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0027c3.a.m29g(c0027c4, listOfCardsResponseBody, num, view);
                }
            });
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a.c3$b */
    /* JADX INFO: loaded from: classes8.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$lambda$21$$inlined$observeData$default$1", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f146l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f147m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f148n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f149o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0069g3 f150p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ Context f151q;

        /* JADX INFO: renamed from: a.c3$b$a */
        /* JADX INFO: loaded from: classes4.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$lambda$21$$inlined$observeData$default$1$1", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f152l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f153m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0069g3 f154n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ Context f155o;

            /* JADX INFO: renamed from: a.c3$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes13.dex */
            @SourceDebugExtension
            public static final class C28188a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0069g3 f156b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ Context f157c;

                public C28188a(C0069g3 c0069g3, Context context) {
                    this.f156b = c0069g3;
                    this.f157c = context;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    C0139n3.b bVar = (C0139n3.b) obj;
                    this.f156b.f430i.setText(C0253y7.m157b(bVar.f776a, this.f157c));
                    this.f156b.f431j.setText(C0253y7.m157b(bVar.f777b, this.f157c));
                    CardLogoCompositeView cardLogoCompositeView = this.f156b.f429h;
                    InterfaceC27909b.a.m167481a(cardLogoCompositeView, bVar.f778c, cardLogoCompositeView.f194732b, cardLogoCompositeView.f194733c, cardLogoCompositeView.f194734d);
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0069g3 c0069g3, Context context) {
                super(2, continuation);
                this.f153m = flow;
                this.f154n = c0069g3;
                this.f155o = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f153m, continuation, this.f154n, this.f155o);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f152l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f153m;
                    C28188a c28188a = new C28188a(this.f154n, this.f155o);
                    this.f152l = 1;
                    if (flow.collect(c28188a, this) == objF) {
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
        public b(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0069g3 c0069g3, Context context) {
            super(2, continuation);
            this.f147m = bottomSheetDialogFragment;
            this.f148n = state;
            this.f149o = flow;
            this.f150p = c0069g3;
            this.f151q = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new b(this.f147m, this.f148n, this.f149o, continuation, this.f150p, this.f151q);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((b) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f146l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f147m;
                Lifecycle.State state = this.f148n;
                a aVar = new a(this.f149o, null, this.f150p, this.f151q);
                this.f146l = 1;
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

    /* JADX INFO: renamed from: a.c3$c */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$lambda$21$$inlined$observeData$default$2", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f158l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f159m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f160n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f161o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0069g3 f162p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ Context f163q;

        /* JADX INFO: renamed from: a.c3$c$a */
        /* JADX INFO: loaded from: classes13.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$lambda$21$$inlined$observeData$default$2$1", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f164l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f165m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0069g3 f166n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ Context f167o;

            /* JADX INFO: renamed from: a.c3$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes10.dex */
            @SourceDebugExtension
            public static final class C28189a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0069g3 f168b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ Context f169c;

                public C28189a(C0069g3 c0069g3, Context context) {
                    this.f168b = c0069g3;
                    this.f169c = context;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    C0139n3.d dVar = (C0139n3.d) obj;
                    C0200t4 c0200t4 = this.f168b.f426e;
                    c0200t4.f1060d.setText(C0253y7.m157b(dVar.f782a, this.f169c));
                    ShapeableImageView spayScludIvUserIcon = c0200t4.f1059c;
                    Intrinsics.m151743i(spayScludIvUserIcon, "spayScludIvUserIcon");
                    int i3 = dVar.f783b;
                    Intrinsics.m151744j(spayScludIvUserIcon, "<this>");
                    spayScludIvUserIcon.setImageDrawable(ResourcesCompat.m27013f(spayScludIvUserIcon.getResources(), i3, null));
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0069g3 c0069g3, Context context) {
                super(2, continuation);
                this.f165m = flow;
                this.f166n = c0069g3;
                this.f167o = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f165m, continuation, this.f166n, this.f167o);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f164l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f165m;
                    C28189a c28189a = new C28189a(this.f166n, this.f167o);
                    this.f164l = 1;
                    if (flow.collect(c28189a, this) == objF) {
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
        public c(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0069g3 c0069g3, Context context) {
            super(2, continuation);
            this.f159m = bottomSheetDialogFragment;
            this.f160n = state;
            this.f161o = flow;
            this.f162p = c0069g3;
            this.f163q = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new c(this.f159m, this.f160n, this.f161o, continuation, this.f162p, this.f163q);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((c) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f158l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f159m;
                Lifecycle.State state = this.f160n;
                a aVar = new a(this.f161o, null, this.f162p, this.f163q);
                this.f158l = 1;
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

    /* JADX INFO: renamed from: a.c3$d */
    /* JADX INFO: loaded from: classes8.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$lambda$21$$inlined$observeData$default$3", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f170l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f171m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f172n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f173o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0069g3 f174p;

        /* JADX INFO: renamed from: a.c3$d$a */
        /* JADX INFO: loaded from: classes4.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$lambda$21$$inlined$observeData$default$3$1", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f175l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f176m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0069g3 f177n;

            /* JADX INFO: renamed from: a.c3$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes7.dex */
            @SourceDebugExtension
            public static final class C28190a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0069g3 f178b;

                public C28190a(C0069g3 c0069g3) {
                    this.f178b = c0069g3;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    AppCompatImageView spayIvMoreCards = this.f178b.f427f;
                    Intrinsics.m151743i(spayIvMoreCards, "spayIvMoreCards");
                    spayIvMoreCards.setVisibility(zBooleanValue ? 0 : 8);
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0069g3 c0069g3) {
                super(2, continuation);
                this.f176m = flow;
                this.f177n = c0069g3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f176m, continuation, this.f177n);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f175l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f176m;
                    C28190a c28190a = new C28190a(this.f177n);
                    this.f175l = 1;
                    if (flow.collect(c28190a, this) == objF) {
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
        public d(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0069g3 c0069g3) {
            super(2, continuation);
            this.f171m = bottomSheetDialogFragment;
            this.f172n = state;
            this.f173o = flow;
            this.f174p = c0069g3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new d(this.f171m, this.f172n, this.f173o, continuation, this.f174p);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((d) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f170l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f171m;
                Lifecycle.State state = this.f172n;
                a aVar = new a(this.f173o, null, this.f174p);
                this.f170l = 1;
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

    /* JADX INFO: renamed from: a.c3$e */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$lambda$21$$inlined$observeData$default$4", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f179l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f180m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f181n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f182o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0069g3 f183p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ Context f184q;

        /* JADX INFO: renamed from: a.c3$e$a */
        /* JADX INFO: loaded from: classes13.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$lambda$21$$inlined$observeData$default$4$1", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f185l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f186m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0069g3 f187n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ Context f188o;

            /* JADX INFO: renamed from: a.c3$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes11.dex */
            @SourceDebugExtension
            public static final class C28191a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0069g3 f189b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ Context f190c;

                public C28191a(C0069g3 c0069g3, Context context) {
                    this.f189b = c0069g3;
                    this.f190c = context;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    C0139n3.e eVar = (C0139n3.e) obj;
                    MerchantLogoCompositeView merchantLogoCompositeView = this.f189b.f428g;
                    InterfaceC27909b.a.m167481a(merchantLogoCompositeView, eVar.f785b, merchantLogoCompositeView.f194736b, merchantLogoCompositeView.f194737c, merchantLogoCompositeView.f194738d);
                    this.f189b.f434m.setText(C0253y7.m157b(eVar.f784a, this.f190c));
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0069g3 c0069g3, Context context) {
                super(2, continuation);
                this.f186m = flow;
                this.f187n = c0069g3;
                this.f188o = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f186m, continuation, this.f187n, this.f188o);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f185l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f186m;
                    C28191a c28191a = new C28191a(this.f187n, this.f188o);
                    this.f185l = 1;
                    if (flow.collect(c28191a, this) == objF) {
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
        public e(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0069g3 c0069g3, Context context) {
            super(2, continuation);
            this.f180m = bottomSheetDialogFragment;
            this.f181n = state;
            this.f182o = flow;
            this.f183p = c0069g3;
            this.f184q = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new e(this.f180m, this.f181n, this.f182o, continuation, this.f183p, this.f184q);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((e) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f179l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f180m;
                Lifecycle.State state = this.f181n;
                a aVar = new a(this.f182o, null, this.f183p, this.f184q);
                this.f179l = 1;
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

    /* JADX INFO: renamed from: a.c3$f */
    /* JADX INFO: loaded from: classes8.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$lambda$21$$inlined$observeData$default$5", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f191l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f192m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f193n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f194o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0069g3 f195p;

        /* JADX INFO: renamed from: a.c3$f$a */
        /* JADX INFO: loaded from: classes7.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$lambda$21$$inlined$observeData$default$5$1", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f196l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f197m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0069g3 f198n;

            /* JADX INFO: renamed from: a.c3$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes2.dex */
            @SourceDebugExtension
            public static final class C28192a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0069g3 f199b;

                public C28192a(C0069g3 c0069g3) {
                    this.f199b = c0069g3;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    CardView cardView;
                    boolean z2;
                    int iOrdinal = ((C0139n3.c) obj).ordinal();
                    if (iOrdinal != 0) {
                        z2 = true;
                        if (iOrdinal == 1) {
                            cardView = this.f199b.f425d;
                        }
                        return Unit.f175455a;
                    }
                    cardView = this.f199b.f425d;
                    z2 = false;
                    cardView.setClickable(z2);
                    cardView.setFocusable(z2);
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0069g3 c0069g3) {
                super(2, continuation);
                this.f197m = flow;
                this.f198n = c0069g3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f197m, continuation, this.f198n);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f196l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f197m;
                    C28192a c28192a = new C28192a(this.f198n);
                    this.f196l = 1;
                    if (flow.collect(c28192a, this) == objF) {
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
        public f(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0069g3 c0069g3) {
            super(2, continuation);
            this.f192m = bottomSheetDialogFragment;
            this.f193n = state;
            this.f194o = flow;
            this.f195p = c0069g3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new f(this.f192m, this.f193n, this.f194o, continuation, this.f195p);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((f) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f191l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f192m;
                Lifecycle.State state = this.f193n;
                a aVar = new a(this.f194o, null, this.f195p);
                this.f191l = 1;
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

    /* JADX INFO: renamed from: a.c3$g */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$lambda$21$$inlined$observeData$default$6", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f200l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f201m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f202n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f203o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0069g3 f204p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ Context f205q;

        /* JADX INFO: renamed from: a.c3$g$a */
        /* JADX INFO: loaded from: classes4.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$lambda$21$$inlined$observeData$default$6$1", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f206l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f207m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0069g3 f208n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ Context f209o;

            /* JADX INFO: renamed from: a.c3$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes10.dex */
            @SourceDebugExtension
            public static final class C28193a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0069g3 f210b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ Context f211c;

                public C28193a(C0069g3 c0069g3, Context context) {
                    this.f210b = c0069g3;
                    this.f211c = context;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    C0139n3.a aVar = (C0139n3.a) obj;
                    ButtonBnpl buttonBnpl = aVar.f775f;
                    if (buttonBnpl != null) {
                        this.f210b.f423b.m167477a(buttonBnpl);
                    }
                    if (Intrinsics.m151739e(aVar.f773d, Boxing.m151433a(true))) {
                        ButtonBnpl bnpl = aVar.f775f;
                        if (bnpl != null) {
                            BnplButtonCompositeView bnplButtonCompositeView = this.f210b.f423b;
                            String numOfPayments = aVar.f771b;
                            if (numOfPayments == null) {
                                numOfPayments = "";
                            }
                            Long l2 = aVar.f772c;
                            long jLongValue = l2 != null ? l2.longValue() : 0L;
                            bnplButtonCompositeView.getClass();
                            Intrinsics.m151744j(numOfPayments, "numOfPayments");
                            Intrinsics.m151744j(bnpl, "bnpl");
                            BnplLogoCompositeView bnplLogoCompositeView = bnplButtonCompositeView.f194722a;
                            InterfaceC27909b.a.m167481a(bnplLogoCompositeView, bnpl.getActiveButtonLogo(), bnplLogoCompositeView.f194727b, bnplLogoCompositeView.f194728c, bnplLogoCompositeView.f194729d);
                            String string = bnplButtonCompositeView.getResources().getString(R.string.f191518k, numOfPayments, C0004a2.m14a(jLongValue));
                            Intrinsics.m151743i(string, "resources.getString(\n   …ingAmount()\n            )");
                            bnplButtonCompositeView.setBnplNewSubTitle(string);
                        }
                        AppCompatTextView observeViewModel$lambda$21$lambda$17$lambda$15 = this.f210b.f433l;
                        Intrinsics.m151743i(observeViewModel$lambda$21$lambda$17$lambda$15, "observeViewModel$lambda$21$lambda$17$lambda$15");
                        observeViewModel$lambda$21$lambda$17$lambda$15.setVisibility(aVar.f770a == null ? 8 : 0);
                        InterfaceC0153o7 interfaceC0153o7 = aVar.f770a;
                        if (interfaceC0153o7 != null) {
                            observeViewModel$lambda$21$lambda$17$lambda$15.setText(C0253y7.m157b(interfaceC0153o7, this.f211c));
                        }
                    } else if (Intrinsics.m151739e(aVar.f773d, Boxing.m151433a(false))) {
                        ButtonBnpl bnpl2 = aVar.f775f;
                        if (bnpl2 != null) {
                            BnplButtonCompositeView bnplButtonCompositeView2 = this.f210b.f423b;
                            bnplButtonCompositeView2.getClass();
                            Intrinsics.m151744j(bnpl2, "bnpl");
                            bnplButtonCompositeView2.setBnplTitle(bnpl2.getHeader());
                            bnplButtonCompositeView2.setBnplNewSubTitle(bnpl2.getContent());
                            BnplLogoCompositeView bnplLogoCompositeView2 = bnplButtonCompositeView2.f194722a;
                            InterfaceC27909b.a.m167481a(bnplLogoCompositeView2, bnpl2.getInactiveButtonLogo(), bnplLogoCompositeView2.f194727b, bnplLogoCompositeView2.f194728c, bnplLogoCompositeView2.f194730e);
                        }
                    } else if (!aVar.f774e) {
                        this.f210b.f423b.m167476a();
                    }
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0069g3 c0069g3, Context context) {
                super(2, continuation);
                this.f207m = flow;
                this.f208n = c0069g3;
                this.f209o = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f207m, continuation, this.f208n, this.f209o);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f206l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f207m;
                    C28193a c28193a = new C28193a(this.f208n, this.f209o);
                    this.f206l = 1;
                    if (flow.collect(c28193a, this) == objF) {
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
        public g(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0069g3 c0069g3, Context context) {
            super(2, continuation);
            this.f201m = bottomSheetDialogFragment;
            this.f202n = state;
            this.f203o = flow;
            this.f204p = c0069g3;
            this.f205q = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new g(this.f201m, this.f202n, this.f203o, continuation, this.f204p, this.f205q);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((g) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f200l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f201m;
                Lifecycle.State state = this.f202n;
                a aVar = new a(this.f203o, null, this.f204p, this.f205q);
                this.f200l = 1;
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

    /* JADX INFO: renamed from: a.c3$h */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$lambda$21$$inlined$observeData$default$7", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f212l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f213m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f214n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f215o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0069g3 f216p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ Context f217q;

        /* JADX INFO: renamed from: a.c3$h$a */
        /* JADX INFO: loaded from: classes5.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$lambda$21$$inlined$observeData$default$7$1", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f218l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f219m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0069g3 f220n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ Context f221o;

            /* JADX INFO: renamed from: a.c3$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes13.dex */
            @SourceDebugExtension
            public static final class C28194a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0069g3 f222b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ Context f223c;

                public C28194a(C0069g3 c0069g3, Context context) {
                    this.f222b = c0069g3;
                    this.f223c = context;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.f222b.f435n.setText(C0253y7.m157b((InterfaceC0153o7) obj, this.f223c));
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0069g3 c0069g3, Context context) {
                super(2, continuation);
                this.f219m = flow;
                this.f220n = c0069g3;
                this.f221o = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f219m, continuation, this.f220n, this.f221o);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f218l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f219m;
                    C28194a c28194a = new C28194a(this.f220n, this.f221o);
                    this.f218l = 1;
                    if (flow.collect(c28194a, this) == objF) {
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
        public h(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0069g3 c0069g3, Context context) {
            super(2, continuation);
            this.f213m = bottomSheetDialogFragment;
            this.f214n = state;
            this.f215o = flow;
            this.f216p = c0069g3;
            this.f217q = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new h(this.f213m, this.f214n, this.f215o, continuation, this.f216p, this.f217q);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((h) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f212l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f213m;
                Lifecycle.State state = this.f214n;
                a aVar = new a(this.f215o, null, this.f216p, this.f217q);
                this.f212l = 1;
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

    /* JADX INFO: renamed from: a.c3$i */
    /* JADX INFO: loaded from: classes8.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$lambda$21$$inlined$observeData$default$8", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f224l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f225m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f226n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f227o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0069g3 f228p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ Context f229q;

        /* JADX INFO: renamed from: a.c3$i$a */
        /* JADX INFO: loaded from: classes7.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$lambda$21$$inlined$observeData$default$8$1", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f230l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f231m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0069g3 f232n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ Context f233o;

            /* JADX INFO: renamed from: a.c3$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes2.dex */
            @SourceDebugExtension
            public static final class C28195a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0069g3 f234b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ Context f235c;

                public C28195a(C0069g3 c0069g3, Context context) {
                    this.f234b = c0069g3;
                    this.f235c = context;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.f234b.f432k.setText(C0253y7.m157b((InterfaceC0153o7) obj, this.f235c));
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0069g3 c0069g3, Context context) {
                super(2, continuation);
                this.f231m = flow;
                this.f232n = c0069g3;
                this.f233o = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f231m, continuation, this.f232n, this.f233o);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f230l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f231m;
                    C28195a c28195a = new C28195a(this.f232n, this.f233o);
                    this.f230l = 1;
                    if (flow.collect(c28195a, this) == objF) {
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
        public i(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0069g3 c0069g3, Context context) {
            super(2, continuation);
            this.f225m = bottomSheetDialogFragment;
            this.f226n = state;
            this.f227o = flow;
            this.f228p = c0069g3;
            this.f229q = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new i(this.f225m, this.f226n, this.f227o, continuation, this.f228p, this.f229q);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((i) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f224l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f225m;
                Lifecycle.State state = this.f226n;
                a aVar = new a(this.f227o, null, this.f228p, this.f229q);
                this.f224l = 1;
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

    /* JADX INFO: renamed from: a.c3$j */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$lambda$21$$inlined$observeData$default$9", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f236l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f237m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f238n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f239o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0027c3 f240p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ C0069g3 f241q;

        /* JADX INFO: renamed from: a.c3$j$a */
        /* JADX INFO: loaded from: classes4.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.OrderBottomSheetDialogFragment$observeViewModel$lambda$21$$inlined$observeData$default$9$1", m151441f = "OrderBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f242l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f243m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0027c3 f244n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ C0069g3 f245o;

            /* JADX INFO: renamed from: a.c3$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes12.dex */
            @SourceDebugExtension
            public static final class C28196a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0027c3 f246b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C0069g3 f247c;

                public C28196a(C0027c3 c0027c3, C0069g3 c0069g3) {
                    this.f246b = c0027c3;
                    this.f247c = c0069g3;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    String str = (String) obj;
                    C0073g7 c0073g7 = this.f246b.f142h;
                    if (c0073g7 == null) {
                        Intrinsics.m151734B("coilImpl");
                        c0073g7 = null;
                    }
                    AppCompatImageView appCompatImageView = this.f247c.f426e.f1058b;
                    Intrinsics.m151743i(appCompatImageView, "spayIncludeUserData.spayIvLogo");
                    C0073g7.m57a(c0073g7, str, appCompatImageView);
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0027c3 c0027c3, C0069g3 c0069g3) {
                super(2, continuation);
                this.f243m = flow;
                this.f244n = c0027c3;
                this.f245o = c0069g3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f243m, continuation, this.f244n, this.f245o);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f242l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f243m;
                    C28196a c28196a = new C28196a(this.f244n, this.f245o);
                    this.f242l = 1;
                    if (flow.collect(c28196a, this) == objF) {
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
        public j(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0027c3 c0027c3, C0069g3 c0069g3) {
            super(2, continuation);
            this.f237m = bottomSheetDialogFragment;
            this.f238n = state;
            this.f239o = flow;
            this.f240p = c0027c3;
            this.f241q = c0069g3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new j(this.f237m, this.f238n, this.f239o, continuation, this.f240p, this.f241q);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((j) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f236l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f237m;
                Lifecycle.State state = this.f238n;
                a aVar = new a(this.f239o, null, this.f240p, this.f241q);
                this.f236l = 1;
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
    public static final void m25e0(C0027c3 this$0, View view) {
        List<PaymentToolInfo> paymentToolInfo;
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getClass();
        SPayButton.Companion companion = SPayButton.INSTANCE;
        Context contextRequireContext = this$0.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        if (((Boolean) companion.checkPermissions(contextRequireContext).m150681e()).booleanValue()) {
            AbstractC0058f2.m52i(this$0.m148Z(), EnumC0095j.f540p);
        } else {
            LinkedHashMap value = new LinkedHashMap();
            Context contextRequireContext2 = this$0.requireContext();
            Intrinsics.m151743i(contextRequireContext2, "requireContext()");
            Iterator it = ((Iterable) companion.checkPermissions(contextRequireContext2).m150682f()).iterator();
            while (it.hasNext()) {
                value.put(EnumC0042d7.USER_DID_NOT_ALLOWED, (String) it.next());
            }
            C0139n3 c0139n3 = (C0139n3) this$0.m148Z();
            EnumC0095j actionName = EnumC0095j.f539o;
            c0139n3.getClass();
            Intrinsics.m151744j(actionName, "actionName");
            Intrinsics.m151744j(value, "value");
            c0139n3.f382c.getClass();
            C0125m.m115a(actionName, value);
        }
        C0139n3 c0139n4 = (C0139n3) this$0.m148Z();
        Intrinsics.m151744j(this$0, "<this>");
        FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type spay.sdk.RedirectActivity");
        RedirectActivity onPayBtnClickedListener = (RedirectActivity) fragmentActivityRequireActivity;
        c0139n4.getClass();
        Intrinsics.m151744j(onPayBtnClickedListener, "onPayBtnClickedListener");
        Integer num = (Integer) c0139n4.f757j.getValue();
        if (num != null) {
            int iIntValue = num.intValue();
            ListOfCardsResponseBody listOfCardsResponseBody = (ListOfCardsResponseBody) c0139n4.f758k.getValue();
            PaymentToolInfo paymentToolInfo2 = (listOfCardsResponseBody == null || (paymentToolInfo = listOfCardsResponseBody.getPaymentToolInfo()) == null) ? null : paymentToolInfo.get(iIntValue);
            C0127m1 c0127m1 = c0139n4.f755h;
            onPayBtnClickedListener.m167459a(paymentToolInfo2, c0127m1.f676d && c0127m1.f673a && c0127m1.f674b && c0127m1.f675c);
            c0139n4.f756i.setValue(null);
        }
        AbstractC0058f2.m52i(c0139n4, c0139n4.f755h.f676d ? EnumC0095j.f549y : EnumC0095j.f532h);
        AbstractC0227w1.a aVar = c0139n4.f384f;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX INFO: renamed from: f0 */
    public static final void m26f0(C0027c3 this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        C0139n3 c0139n3 = (C0139n3) this$0.m148Z();
        AbstractC0227w1.a aVar = c0139n3.f384f;
        if (aVar != null) {
            aVar.invoke();
        }
        AbstractC0058f2.m52i(c0139n3, EnumC0095j.f533i);
        AbstractC0227w1.b bVar = c0139n3.f385g;
        if (bVar != null) {
            bVar.invoke();
        }
        Intrinsics.m151744j(this$0, "<this>");
        FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type spay.sdk.RedirectActivity");
        ((RedirectActivity) fragmentActivityRequireActivity).m167460b();
    }

    /* JADX INFO: renamed from: g0 */
    public static final void m27g0(C0027c3 this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        C0000a c0000a = new C0000a();
        Intrinsics.m151744j(this$0, "<this>");
        FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type spay.sdk.RedirectActivity");
        FragmentManager supportFragmentManager = ((RedirectActivity) fragmentActivityRequireActivity).getSupportFragmentManager();
        Intrinsics.m151743i(supportFragmentManager, "currentActivity().supportFragmentManager");
        C0148o2.m127a(c0000a, supportFragmentManager, "BNPL_BOTTOM_SHEET_FRAGMENT");
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: Y */
    public final ViewBinding mo7Y() {
        View viewM41259a;
        View viewInflate = getLayoutInflater().inflate(R.layout.f191427i, (ViewGroup) null, false);
        int i3 = R.id.f191278P0;
        if (((ConstraintLayout) ViewBindings.m41259a(viewInflate, i3)) != null) {
            i3 = R.id.f191281Q0;
            if (((ConstraintLayout) ViewBindings.m41259a(viewInflate, i3)) != null) {
                i3 = R.id.f191284R0;
                BnplButtonCompositeView bnplButtonCompositeView = (BnplButtonCompositeView) ViewBindings.m41259a(viewInflate, i3);
                if (bnplButtonCompositeView != null) {
                    i3 = R.id.f191299W0;
                    CardView cardView = (CardView) ViewBindings.m41259a(viewInflate, i3);
                    if (cardView != null) {
                        i3 = R.id.f191302X0;
                        CardView cardView2 = (CardView) ViewBindings.m41259a(viewInflate, i3);
                        if (cardView2 != null && (viewM41259a = ViewBindings.m41259a(viewInflate, (i3 = R.id.f191336g1))) != null) {
                            int i4 = R.id.f191352k1;
                            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.m41259a(viewM41259a, i4);
                            if (appCompatImageView != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) viewM41259a;
                                int i5 = R.id.f191399x1;
                                ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.m41259a(viewM41259a, i5);
                                if (shapeableImageView != null) {
                                    i5 = R.id.f191402y1;
                                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.m41259a(viewM41259a, i5);
                                    if (appCompatTextView != null) {
                                        C0200t4 c0200t4 = new C0200t4(constraintLayout, appCompatImageView, shapeableImageView, appCompatTextView);
                                        i3 = R.id.f191340h1;
                                        if (((AppCompatImageView) ViewBindings.m41259a(viewInflate, i3)) != null) {
                                            i3 = R.id.f191360m1;
                                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.m41259a(viewInflate, i3);
                                            if (appCompatImageView2 != null) {
                                                i3 = R.id.f191364n1;
                                                MerchantLogoCompositeView merchantLogoCompositeView = (MerchantLogoCompositeView) ViewBindings.m41259a(viewInflate, i3);
                                                if (merchantLogoCompositeView != null) {
                                                    i3 = R.id.f191372p1;
                                                    CardLogoCompositeView cardLogoCompositeView = (CardLogoCompositeView) ViewBindings.m41259a(viewInflate, i3);
                                                    if (cardLogoCompositeView != null) {
                                                        i3 = R.id.f191384s1;
                                                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.m41259a(viewInflate, i3);
                                                        if (appCompatTextView2 != null) {
                                                            i3 = R.id.f191387t1;
                                                            AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.m41259a(viewInflate, i3);
                                                            if (appCompatTextView3 != null) {
                                                                i3 = R.id.f191240C1;
                                                                AppCompatTextView appCompatTextView4 = (AppCompatTextView) ViewBindings.m41259a(viewInflate, i3);
                                                                if (appCompatTextView4 != null) {
                                                                    i3 = R.id.f191243D1;
                                                                    AppCompatTextView appCompatTextView5 = (AppCompatTextView) ViewBindings.m41259a(viewInflate, i3);
                                                                    if (appCompatTextView5 != null) {
                                                                        i3 = R.id.f191246E1;
                                                                        if (((AppCompatTextView) ViewBindings.m41259a(viewInflate, i3)) != null) {
                                                                            i3 = R.id.f191249F1;
                                                                            if (((AppCompatTextView) ViewBindings.m41259a(viewInflate, i3)) != null) {
                                                                                i3 = R.id.f191255H1;
                                                                                AppCompatTextView appCompatTextView6 = (AppCompatTextView) ViewBindings.m41259a(viewInflate, i3);
                                                                                if (appCompatTextView6 != null) {
                                                                                    i3 = R.id.f191273N1;
                                                                                    if (((AppCompatTextView) ViewBindings.m41259a(viewInflate, i3)) != null) {
                                                                                        i3 = R.id.f191279P1;
                                                                                        AppCompatTextView appCompatTextView7 = (AppCompatTextView) ViewBindings.m41259a(viewInflate, i3);
                                                                                        if (appCompatTextView7 != null) {
                                                                                            i3 = R.id.f191291T1;
                                                                                            CardView cardView3 = (CardView) ViewBindings.m41259a(viewInflate, i3);
                                                                                            if (cardView3 != null) {
                                                                                                C0069g3 c0069g3 = new C0069g3((NestedScrollView) viewInflate, bnplButtonCompositeView, cardView, cardView2, c0200t4, appCompatImageView2, merchantLogoCompositeView, cardLogoCompositeView, appCompatTextView2, appCompatTextView3, appCompatTextView4, appCompatTextView5, appCompatTextView6, appCompatTextView7, cardView3);
                                                                                                Intrinsics.m151743i(c0069g3, "inflate(layoutInflater)");
                                                                                                return c0069g3;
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
                                        }
                                    }
                                }
                                i4 = i5;
                            }
                            throw new NullPointerException("Missing required view with ID: ".concat(viewM41259a.getResources().getResourceName(i4)));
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
        return C0139n3.class;
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: b0 */
    public final void mo9b0() {
        InterfaceC0035d0 paymentSubComponent$SPaySDK_release = SPayButton.INSTANCE.getPaymentSubComponent$SPaySDK_release();
        if (paymentSubComponent$SPaySDK_release != null) {
            C0206u0 c0206u0 = (C0206u0) paymentSubComponent$SPaySDK_release;
            this.f1218b = (C0107k1) c0206u0.f1104z.get();
            this.f142h = c0206u0.f1080b.m21a();
        }
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: c0 */
    public final void mo10c0() {
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        C0069g3 c0069g3 = (C0069g3) m147W();
        Flow flowM159125z = FlowKt.m159125z(((C0139n3) m148Z()).f760m);
        Lifecycle.State state = Lifecycle.State.STARTED;
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new b(this, state, flowM159125z, null, c0069g3, contextRequireContext), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new c(this, state, FlowKt.m159125z(((C0139n3) m148Z()).f759l), null, c0069g3, contextRequireContext), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new d(this, state, ((C0139n3) m148Z()).f761n, null, c0069g3), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new e(this, state, FlowKt.m159125z(((C0139n3) m148Z()).f764q), null, c0069g3, contextRequireContext), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new f(this, state, FlowKt.m159125z(((C0139n3) m148Z()).f763p), null, c0069g3), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new g(this, state, FlowKt.m159125z(((C0139n3) m148Z()).f765r), null, c0069g3, contextRequireContext), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new h(this, state, FlowKt.m159125z(((C0139n3) m148Z()).f767t), null, c0069g3, contextRequireContext), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new i(this, state, FlowKt.m159125z(((C0139n3) m148Z()).f769v), null, c0069g3, contextRequireContext), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new j(this, state, FlowKt.m159125z(((C0139n3) m148Z()).f762o), null, this, c0069g3), 3, null);
        FlowKt.m159080L(FlowKt.m159111l(((C0139n3) m148Z()).f758k, ((C0139n3) m148Z()).f757j, new a(null)), LifecycleOwnerKt.m31350a(this));
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: d0 */
    public final void mo11d0() {
        m28h0();
    }

    /* JADX INFO: renamed from: h0 */
    public final void m28h0() {
        ((C0069g3) m147W()).f436o.setOnClickListener(new View.OnClickListener() { // from class: b.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0027c3.m25e0(this.f49634b, view);
            }
        });
        ((C0069g3) m147W()).f424c.setOnClickListener(new View.OnClickListener() { // from class: b.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0027c3.m26f0(this.f49635b, view);
            }
        });
        ((C0069g3) m147W()).f423b.setOnClickListener(new View.OnClickListener() { // from class: b.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0027c3.m27g0(this.f49636b, view);
            }
        });
    }
}
