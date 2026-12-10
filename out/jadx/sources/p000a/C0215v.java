package p000a;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.RepeatOnLifecycleKt;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.protobuf.DescriptorProtos;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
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
import p000a.C0215v;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.view.SPayButton;
import timber.log.Timber;

/* JADX INFO: renamed from: a.v */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"La/v;", "La/w1;", "La/s0;", "La/f0;", "<init>", "()V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C0215v extends AbstractC0227w1<C0186s0, C0056f0> {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f1124h = 0;

    /* JADX INFO: renamed from: a.v$a */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.AgreementBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$1", m151441f = "AgreementBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f1125l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f1126m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f1127n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f1128o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0215v f1129p;

        /* JADX INFO: renamed from: a.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes11.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.AgreementBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$1$1", m151441f = "AgreementBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class C28212a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f1130l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f1131m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0215v f1132n;

            /* JADX INFO: renamed from: a.v$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes13.dex */
            @SourceDebugExtension
            public static final class C28213a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0215v f1133b;

                public C28213a(C0215v c0215v) {
                    this.f1133b = c0215v;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    C0215v c0215v = this.f1133b;
                    int i3 = C0215v.f1124h;
                    ((C0056f0) c0215v.m147W()).f380e.loadUrl((String) obj);
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C28212a(Flow flow, Continuation continuation, C0215v c0215v) {
                super(2, continuation);
                this.f1131m = flow;
                this.f1132n = c0215v;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C28212a(this.f1131m, continuation, this.f1132n);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C28212a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f1130l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f1131m;
                    C28213a c28213a = new C28213a(this.f1132n);
                    this.f1130l = 1;
                    if (flow.collect(c28213a, this) == objF) {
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
        public a(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0215v c0215v) {
            super(2, continuation);
            this.f1126m = bottomSheetDialogFragment;
            this.f1127n = state;
            this.f1128o = flow;
            this.f1129p = c0215v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new a(this.f1126m, this.f1127n, this.f1128o, continuation, this.f1129p);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f1125l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f1126m;
                Lifecycle.State state = this.f1127n;
                C28212a c28212a = new C28212a(this.f1128o, null, this.f1129p);
                this.f1125l = 1;
                if (RepeatOnLifecycleKt.m31416b(bottomSheetDialogFragment, state, c28212a, this) == objF) {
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

    /* JADX INFO: renamed from: a.v$b */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.AgreementBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$2", m151441f = "AgreementBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f1134l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f1135m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f1136n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f1137o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0215v f1138p;

        /* JADX INFO: renamed from: a.v$b$a */
        /* JADX INFO: loaded from: classes10.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.AgreementBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$2$1", m151441f = "AgreementBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f1139l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f1140m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0215v f1141n;

            /* JADX INFO: renamed from: a.v$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes6.dex */
            @SourceDebugExtension
            public static final class C28214a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0215v f1142b;

                public C28214a(C0215v c0215v) {
                    this.f1142b = c0215v;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    C0002a0 c0002a0 = (C0002a0) obj;
                    e block = this.f1142b.new e();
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
            public a(Flow flow, Continuation continuation, C0215v c0215v) {
                super(2, continuation);
                this.f1140m = flow;
                this.f1141n = c0215v;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f1140m, continuation, this.f1141n);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f1139l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f1140m;
                    C28214a c28214a = new C28214a(this.f1141n);
                    this.f1139l = 1;
                    if (flow.collect(c28214a, this) == objF) {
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
        public b(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0215v c0215v) {
            super(2, continuation);
            this.f1135m = bottomSheetDialogFragment;
            this.f1136n = state;
            this.f1137o = flow;
            this.f1138p = c0215v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new b(this.f1135m, this.f1136n, this.f1137o, continuation, this.f1138p);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((b) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f1134l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f1135m;
                Lifecycle.State state = this.f1136n;
                a aVar = new a(this.f1137o, null, this.f1138p);
                this.f1134l = 1;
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

    /* JADX INFO: renamed from: a.v$c */
    /* JADX INFO: loaded from: classes13.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.AgreementBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$3", m151441f = "AgreementBottomSheetDialogFragment.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f1143l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f1144m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f1145n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f1146o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0215v f1147p;

        /* JADX INFO: renamed from: a.v$c$a */
        /* JADX INFO: loaded from: classes9.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.AgreementBottomSheetDialogFragment$observeViewModel$$inlined$observeData$default$3$1", m151441f = "AgreementBottomSheetDialogFragment.kt", m151442l = {40}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f1148l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f1149m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0215v f1150n;

            /* JADX INFO: renamed from: a.v$c$a$a, reason: collision with other inner class name */
            @SourceDebugExtension
            public static final class C28215a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0215v f1151b;

                public C28215a(C0215v c0215v) {
                    this.f1151b = c0215v;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    C0215v c0215v = this.f1151b;
                    int i3 = C0215v.f1124h;
                    ((C0056f0) c0215v.m147W()).f378c.setText((String) obj);
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Flow flow, Continuation continuation, C0215v c0215v) {
                super(2, continuation);
                this.f1149m = flow;
                this.f1150n = c0215v;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f1149m, continuation, this.f1150n);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f1148l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f1149m;
                    C28215a c28215a = new C28215a(this.f1150n);
                    this.f1148l = 1;
                    if (flow.collect(c28215a, this) == objF) {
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
        public c(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0215v c0215v) {
            super(2, continuation);
            this.f1144m = bottomSheetDialogFragment;
            this.f1145n = state;
            this.f1146o = flow;
            this.f1147p = c0215v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new c(this.f1144m, this.f1145n, this.f1146o, continuation, this.f1147p);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((c) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f1143l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f1144m;
                Lifecycle.State state = this.f1145n;
                a aVar = new a(this.f1146o, null, this.f1147p);
                this.f1143l = 1;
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

    /* JADX INFO: renamed from: a.v$d */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.AgreementBottomSheetDialogFragment$observeViewModel$$inlined$observeEvent$default$1", m151441f = "AgreementBottomSheetDialogFragment.kt", m151442l = {IronSourceConstants.SET_USER_ID}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f1152l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BottomSheetDialogFragment f1153m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Lifecycle.State f1154n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Flow f1155o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C0215v f1156p;

        /* JADX INFO: renamed from: a.v$d$a */
        /* JADX INFO: loaded from: classes11.dex */
        @DebugMetadata(m151440c = "spay.sdk.presentation.fragments.AgreementBottomSheetDialogFragment$observeViewModel$$inlined$observeEvent$default$1$1", m151441f = "AgreementBottomSheetDialogFragment.kt", m151442l = {IronSourceConstants.SET_WATERFALL_CONFIGURATION}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            public int f1157l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Flow f1158m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ C0215v f1159n;

            /* JADX INFO: renamed from: a.v$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes6.dex */
            @SourceDebugExtension
            public static final class C28216a<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0215v f1160b;

                public C28216a(C0215v c0215v) {
                    this.f1160b = c0215v;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    C0002a0 c0002a0 = (C0002a0) obj;
                    C0176r0 block = new C0176r0(this.f1160b);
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
            public a(Flow flow, Continuation continuation, C0215v c0215v) {
                super(2, continuation);
                this.f1158m = flow;
                this.f1159n = c0215v;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.f1158m, continuation, this.f1159n);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f1157l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f1158m;
                    C28216a c28216a = new C28216a(this.f1159n);
                    this.f1157l = 1;
                    if (flow.collect(c28216a, this) == objF) {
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
        public d(BottomSheetDialogFragment bottomSheetDialogFragment, Lifecycle.State state, Flow flow, Continuation continuation, C0215v c0215v) {
            super(2, continuation);
            this.f1153m = bottomSheetDialogFragment;
            this.f1154n = state;
            this.f1155o = flow;
            this.f1156p = c0215v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new d(this.f1153m, this.f1154n, this.f1155o, continuation, this.f1156p);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((d) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f1152l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BottomSheetDialogFragment bottomSheetDialogFragment = this.f1153m;
                Lifecycle.State state = this.f1154n;
                a aVar = new a(this.f1155o, null, this.f1156p);
                this.f1152l = 1;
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

    /* JADX INFO: renamed from: a.v$e */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class e extends Lambda implements Function1<InterfaceC0153o7, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            InterfaceC0153o7 message = (InterfaceC0153o7) obj;
            Intrinsics.m151744j(message, "message");
            C0215v c0215v = C0215v.this;
            int i3 = C0215v.f1124h;
            c0215v.getClass();
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                Context contextRequireContext = c0215v.requireContext();
                Intrinsics.m151743i(contextRequireContext, "requireContext()");
                intent.putExtra("android.intent.extra.TEXT", C0253y7.m157b(message, contextRequireContext));
                c0215v.startActivity(Intent.createChooser(intent, c0215v.getString(R.string.f191520l)));
            } catch (Exception e3) {
                Timber.INSTANCE.mo168039b(e3);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: e0 */
    public static final void m141e0(C0215v this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        C0186s0 c0186s0 = (C0186s0) this$0.m148Z();
        String str = (String) c0186s0.f1001i.getValue();
        if (str != null) {
            int i3 = R.string.f191522m;
            Object[] args = {str};
            Intrinsics.m151744j(args, "args");
            c0186s0.f1002j.setValue(new C0002a0(new InterfaceC0153o7.a(i3, ArraysKt.m151013y1(args))));
        }
    }

    /* JADX INFO: renamed from: f0 */
    public static final void m142f0(C0215v this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        ((C0186s0) this$0.m148Z()).f1005m.setValue(new C0002a0(Boolean.TRUE));
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: V */
    public final AbstractC0058f2.a mo20V(Bundle bundle) {
        Intrinsics.m151744j(bundle, "<this>");
        return new C0186s0.a(bundle.getString("URI"));
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: Y */
    public final ViewBinding mo7Y() {
        View viewInflate = getLayoutInflater().inflate(R.layout.f191419a, (ViewGroup) null, false);
        int i3 = R.id.f191371p0;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.m41259a(viewInflate, i3);
        if (appCompatImageView != null) {
            RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
            i3 = R.id.f191375q0;
            if (((AppCompatTextView) ViewBindings.m41259a(viewInflate, i3)) != null) {
                i3 = R.id.f191379r0;
                TextView textView = (TextView) ViewBindings.m41259a(viewInflate, i3);
                if (textView != null) {
                    i3 = R.id.f191386t0;
                    CardView cardView = (CardView) ViewBindings.m41259a(viewInflate, i3);
                    if (cardView != null) {
                        i3 = R.id.f191383s0;
                        WebView webView = (WebView) ViewBindings.m41259a(viewInflate, i3);
                        if (webView != null) {
                            i3 = R.id.f191396w1;
                            if (((FrameLayout) ViewBindings.m41259a(viewInflate, i3)) != null) {
                                return new C0056f0(relativeLayout, appCompatImageView, textView, cardView, webView);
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
        return C0186s0.class;
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: b0 */
    public final void mo9b0() {
        InterfaceC0035d0 paymentSubComponent$SPaySDK_release = SPayButton.INSTANCE.getPaymentSubComponent$SPaySDK_release();
        if (paymentSubComponent$SPaySDK_release != null) {
            this.f1218b = (C0107k1) ((C0206u0) paymentSubComponent$SPaySDK_release).f1102x.get();
        }
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: c0 */
    public final void mo10c0() {
        Flow flowM159125z = FlowKt.m159125z(((C0186s0) m148Z()).f1001i);
        Lifecycle.State state = Lifecycle.State.STARTED;
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new a(this, state, flowM159125z, null, this), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new b(this, state, FlowKt.m159125z(((C0186s0) m148Z()).f1003k), null, this), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new d(this, state, FlowKt.m159125z(((C0186s0) m148Z()).f1006n), null, this), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new c(this, state, FlowKt.m159125z(((C0186s0) m148Z()).f1004l), null, this), 3, null);
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: d0 */
    public final void mo11d0() {
        m143g0();
        WebView webView = ((C0056f0) m147W()).f380e;
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(false);
        settings.setAllowFileAccess(false);
        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new C0205u(this));
    }

    /* JADX INFO: renamed from: g0 */
    public final void m143g0() {
        C0056f0 c0056f0 = (C0056f0) m147W();
        c0056f0.f377b.setOnClickListener(new View.OnClickListener() { // from class: b.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0215v.m141e0(this.f49646b, view);
            }
        });
        c0056f0.f379d.setOnClickListener(new View.OnClickListener() { // from class: b.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0215v.m142f0(this.f49647b, view);
            }
        });
    }
}
