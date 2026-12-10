package p000a;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.RepeatOnLifecycleKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.protobuf.DescriptorProtos;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.RedirectActivity;
import spay.sdk.domain.model.response.ListOfCardsResponseBody;
import spay.sdk.view.SPayButton;

/* JADX INFO: renamed from: a.m4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"La/m4;", "La/w1;", "La/v4;", "La/a1;", "<init>", "()V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C0130m4 extends AbstractC0227w1<C0220v4, C0003a1> {

    /* JADX INFO: renamed from: h */
    public C0073g7 f680h;

    /* JADX INFO: renamed from: a.m4$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a extends Lambda implements Function1<C0217v1, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            C0217v1 selectedCard = (C0217v1) obj;
            Intrinsics.m151744j(selectedCard, "selectedCardPosition");
            C0220v4 c0220v4 = (C0220v4) C0130m4.this.m148Z();
            c0220v4.getClass();
            Intrinsics.m151744j(selectedCard, "selectedCard");
            c0220v4.f383d.mo72a(((List) c0220v4.f1186k.getValue()).indexOf(selectedCard));
            C0027c3 c0027c3 = new C0027c3();
            C0130m4 c0130m4 = C0130m4.this;
            Intrinsics.m151744j(c0130m4, "<this>");
            FragmentActivity fragmentActivityRequireActivity = c0130m4.requireActivity();
            Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type spay.sdk.RedirectActivity");
            FragmentManager supportFragmentManager = ((RedirectActivity) fragmentActivityRequireActivity).getSupportFragmentManager();
            Intrinsics.m151743i(supportFragmentManager, "currentActivity().supportFragmentManager");
            C0148o2.m127a(c0027c3, supportFragmentManager, "OrderBottomSheetFragment");
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a.m4$b */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.CardSelectionBottomSheetDialogFragment$observeViewModel$lambda$5$$inlined$observeData$default$1", m151441f = "CardSelectionBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f682l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f683m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f684n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f685o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0130m4 f686p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ C0003a1 f687q;

        /* JADX INFO: renamed from: a.m4$b$a */
        /* JADX INFO: loaded from: classes11.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.CardSelectionBottomSheetDialogFragment$observeViewModel$lambda$5$$inlined$observeData$default$1$1", m151441f = "CardSelectionBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f688l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f689m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0130m4 f690n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ C0003a1 f691o;

            /* JADX INFO: renamed from: a.m4$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes10.dex */
            @SourceDebugExtension
            public static final class C28202a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0130m4 f692b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C0003a1 f693c;

                public C28202a(C0130m4 c0130m4, C0003a1 c0003a1) {
                    this.f692b = c0130m4;
                    this.f693c = c0003a1;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    String str = (String) obj;
                    C0073g7 c0073g7 = this.f692b.f680h;
                    if (c0073g7 == null) {
                        Intrinsics.m151734B("coilImpl");
                        c0073g7 = null;
                    }
                    AppCompatImageView appCompatImageView = this.f693c.f51b.f1058b;
                    Intrinsics.m151743i(appCompatImageView, "spayIncludeUserData.spayIvLogo");
                    C0073g7.m57a(c0073g7, str, appCompatImageView);
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0130m4 c0130m4, C0003a1 c0003a1) {
                super(2, continuation);
                this.f689m = flow;
                this.f690n = c0130m4;
                this.f691o = c0003a1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f689m, continuation, this.f690n, this.f691o);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f688l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f689m;
                    C28202a c28202a = new C28202a(this.f690n, this.f691o);
                    this.f688l = 1;
                    if (flow.collect(c28202a, this) == objF) {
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
        public b(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0130m4 c0130m4, C0003a1 c0003a1) {
            super(2, continuation);
            this.f683m = bottomSheetDialogFragment;
            this.f684n = state;
            this.f685o = flow;
            this.f686p = c0130m4;
            this.f687q = c0003a1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new b(this.f683m, this.f684n, this.f685o, continuation, this.f686p, this.f687q);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((b) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f682l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f683m;
                Lifecycle.State state = this.f684n;
                a aVar = new a(this.f685o, null, this.f686p, this.f687q);
                this.f682l = 1;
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

    /* JADX INFO: renamed from: a.m4$c */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.CardSelectionBottomSheetDialogFragment$observeViewModel$lambda$5$$inlined$observeData$default$2", m151441f = "CardSelectionBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f694l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f695m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f696n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f697o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0003a1 f698p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ Context f699q;

        /* JADX INFO: renamed from: a.m4$c$a */
        /* JADX INFO: loaded from: classes9.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.CardSelectionBottomSheetDialogFragment$observeViewModel$lambda$5$$inlined$observeData$default$2$1", m151441f = "CardSelectionBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f700l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f701m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0003a1 f702n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ Context f703o;

            /* JADX INFO: renamed from: a.m4$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes10.dex */
            @SourceDebugExtension
            public static final class C28203a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0003a1 f704b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ Context f705c;

                public C28203a(C0003a1 c0003a1, Context context) {
                    this.f704b = c0003a1;
                    this.f705c = context;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    C0220v4.b bVar = (C0220v4.b) obj;
                    C0200t4 c0200t4 = this.f704b.f51b;
                    c0200t4.f1060d.setText(C0253y7.m157b(bVar.f1191a, this.f705c));
                    ShapeableImageView spayScludIvUserIcon = c0200t4.f1059c;
                    Intrinsics.m151743i(spayScludIvUserIcon, "spayScludIvUserIcon");
                    int i3 = bVar.f1192b;
                    Intrinsics.m151744j(spayScludIvUserIcon, "<this>");
                    spayScludIvUserIcon.setImageDrawable(ResourcesCompat.m27013f(spayScludIvUserIcon.getResources(), i3, null));
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0003a1 c0003a1, Context context) {
                super(2, continuation);
                this.f701m = flow;
                this.f702n = c0003a1;
                this.f703o = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f701m, continuation, this.f702n, this.f703o);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f700l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f701m;
                    C28203a c28203a = new C28203a(this.f702n, this.f703o);
                    this.f700l = 1;
                    if (flow.collect(c28203a, this) == objF) {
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
        public c(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0003a1 c0003a1, Context context) {
            super(2, continuation);
            this.f695m = bottomSheetDialogFragment;
            this.f696n = state;
            this.f697o = flow;
            this.f698p = c0003a1;
            this.f699q = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new c(this.f695m, this.f696n, this.f697o, continuation, this.f698p, this.f699q);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((c) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f694l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f695m;
                Lifecycle.State state = this.f696n;
                a aVar = new a(this.f697o, null, this.f698p, this.f699q);
                this.f694l = 1;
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

    /* JADX INFO: renamed from: a.m4$d */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.CardSelectionBottomSheetDialogFragment$observeViewModel$lambda$5$$inlined$observeData$default$3", m151441f = "CardSelectionBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f706l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f707m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f708n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f709o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0003a1 f710p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ C0130m4 f711q;

        /* JADX INFO: renamed from: r */
        public final /* synthetic */ Context f712r;

        /* JADX INFO: renamed from: a.m4$d$a */
        /* JADX INFO: loaded from: classes13.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.CardSelectionBottomSheetDialogFragment$observeViewModel$lambda$5$$inlined$observeData$default$3$1", m151441f = "CardSelectionBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f713l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f714m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0003a1 f715n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ C0130m4 f716o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ Context f717p;

            /* JADX INFO: renamed from: a.m4$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes2.dex */
            @SourceDebugExtension
            public static final class C28204a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0003a1 f718b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C0130m4 f719c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ Context f720d;

                public C28204a(C0003a1 c0003a1, C0130m4 c0130m4, Context context) {
                    this.f718b = c0003a1;
                    this.f719c = c0130m4;
                    this.f720d = context;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    List items = (List) obj;
                    C0028c4 c0028c4 = new C0028c4(this.f719c.new a());
                    Intrinsics.m151744j(items, "items");
                    ArrayList arrayList = new ArrayList();
                    c0028c4.f1313k = arrayList;
                    arrayList.addAll(items);
                    c0028c4.notifyDataSetChanged();
                    RecyclerView recyclerView = this.f718b.f52c;
                    recyclerView.setAdapter(c0028c4);
                    recyclerView.setLayoutManager(new LinearLayoutManager(this.f720d));
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0003a1 c0003a1, C0130m4 c0130m4, Context context) {
                super(2, continuation);
                this.f714m = flow;
                this.f715n = c0003a1;
                this.f716o = c0130m4;
                this.f717p = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f714m, continuation, this.f715n, this.f716o, this.f717p);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f713l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f714m;
                    C28204a c28204a = new C28204a(this.f715n, this.f716o, this.f717p);
                    this.f713l = 1;
                    if (flow.collect(c28204a, this) == objF) {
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
        public d(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0003a1 c0003a1, C0130m4 c0130m4, Context context) {
            super(2, continuation);
            this.f707m = bottomSheetDialogFragment;
            this.f708n = state;
            this.f709o = flow;
            this.f710p = c0003a1;
            this.f711q = c0130m4;
            this.f712r = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new d(this.f707m, this.f708n, this.f709o, continuation, this.f710p, this.f711q, this.f712r);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((d) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f706l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f707m;
                Lifecycle.State state = this.f708n;
                a aVar = new a(this.f709o, null, this.f710p, this.f711q, this.f712r);
                this.f706l = 1;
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
        return new C0220v4.a((ListOfCardsResponseBody) bundle.getParcelable("ListOfCards"), Integer.valueOf(bundle.getInt("SelectedCardIndex")));
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: Y */
    public final ViewBinding mo7Y() {
        View viewInflate = getLayoutInflater().inflate(R.layout.f191421c, (ViewGroup) null, false);
        int i3 = R.id.f191336g1;
        View viewM41259a = ViewBindings.m41259a(viewInflate, i3);
        if (viewM41259a != null) {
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
                        i3 = R.id.f191393v1;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(viewInflate, i3);
                        if (recyclerView != null) {
                            i3 = R.id.f191252G1;
                            if (((AppCompatTextView) ViewBindings.m41259a(viewInflate, i3)) != null) {
                                C0003a1 c0003a1 = new C0003a1((FrameLayout) viewInflate, c0200t4, recyclerView);
                                Intrinsics.m151743i(c0003a1, "inflate(layoutInflater)");
                                return c0003a1;
                            }
                        }
                    }
                }
                i4 = i5;
            }
            throw new NullPointerException("Missing required view with ID: ".concat(viewM41259a.getResources().getResourceName(i4)));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: a0 */
    public final Class mo8a0() {
        return C0220v4.class;
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: b0 */
    public final void mo9b0() {
        InterfaceC0035d0 paymentSubComponent$SPaySDK_release = SPayButton.INSTANCE.getPaymentSubComponent$SPaySDK_release();
        if (paymentSubComponent$SPaySDK_release != null) {
            C0206u0 c0206u0 = (C0206u0) paymentSubComponent$SPaySDK_release;
            this.f1218b = (C0107k1) c0206u0.f1074C.get();
            this.f680h = c0206u0.f1080b.m21a();
        }
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: c0 */
    public final void mo10c0() {
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        C0003a1 c0003a1 = (C0003a1) m147W();
        Flow flowM159125z = FlowKt.m159125z(FlowKt.m159099c(((C0220v4) m148Z()).f1188m));
        Lifecycle.State state = Lifecycle.State.STARTED;
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new b(this, state, flowM159125z, null, this, c0003a1), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new c(this, state, FlowKt.m159125z(((C0220v4) m148Z()).f1187l), null, c0003a1, contextRequireContext), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new d(this, state, ((C0220v4) m148Z()).f1186k, null, c0003a1, this, contextRequireContext), 3, null);
    }
}
