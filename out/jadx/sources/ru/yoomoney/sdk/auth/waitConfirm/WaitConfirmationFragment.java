package ru.yoomoney.sdk.auth.waitConfirm;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleKt;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModel;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.json.C13467f5;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.threeten.p424bp.Duration;
import org.threeten.p424bp.OffsetDateTime;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.databinding.AuthWaitConfirmationBinding;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.auth.utils.YmCountDownTimer;
import ru.yoomoney.sdk.auth.waitConfirm.impl.WaitConfirmationBusinessLogic;
import ru.yoomoney.sdk.auth.waitConfirm.impl.WaitConfirmationCommandProcessor;
import ru.yoomoney.sdk.gui.utils.extensions.GuiContextExtensions;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widgetV2.dialog.BottomSheetDialogExtentionsKt;
import ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 02\u00020\u0001:\u00010B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001a\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010$\u001a\u00020\u001aH\u0016J\u001a\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001f2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u0010\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u0014H\u0002J\u0010\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u0012H\u0002J\u0010\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020/H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR1\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0011j\u0002`\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0016\u0010\u0017¨\u00061"}, m150671d2 = {"Lru/yoomoney/sdk/auth/waitConfirm/WaitConfirmationFragment;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBaseBottomSheetDialogFragment;", "()V", "_binding", "Lru/yoomoney/sdk/auth/databinding/AuthWaitConfirmationBinding;", "binding", "getBinding", "()Lru/yoomoney/sdk/auth/databinding/AuthWaitConfirmationBinding;", "counter", "Lru/yoomoney/sdk/auth/utils/YmCountDownTimer;", "initialEstimation", "Lorg/threeten/bp/OffsetDateTime;", "getInitialEstimation", "()Lorg/threeten/bp/OffsetDateTime;", "initialEstimation$delegate", "Lkotlin/Lazy;", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/waitConfirm/WaitConfirmation$State;", "Lru/yoomoney/sdk/auth/waitConfirm/WaitConfirmation$Action;", "Lru/yoomoney/sdk/auth/waitConfirm/WaitConfirmation$Effect;", "Lru/yoomoney/sdk/auth/waitConfirm/WaitConfirmationViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "onCounterFinish", "", "onCounterTick", "millisUntilDone", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "savedInstanceState", "Landroid/os/Bundle;", "showEffect", "effect", "showState", "state", "startTimer", IronSourceConstants.EVENTS_DURATION, "Lorg/threeten/bp/Duration;", "Companion", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class WaitConfirmationFragment extends YmBaseBottomSheetDialogFragment {

    @NotNull
    private static final String KEY_DATE_TIME = "dateTime";

    @Nullable
    private AuthWaitConfirmationBinding _binding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = WaitConfirmationFragment.class.getName();

    /* JADX INFO: renamed from: initialEstimation$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy initialEstimation = LazyKt.m150666b(new C26872c());

    @NotNull
    private final YmCountDownTimer counter = new YmCountDownTimer(new C26870a(this), new C26871b(this));

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.m150666b(new C26877h());

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0006*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/auth/waitConfirm/WaitConfirmationFragment$Companion;", "", "()V", "KEY_DATE_TIME", "", "TAG", "kotlin.jvm.PlatformType", C13467f5.f100134u, "", "manager", "Landroidx/fragment/app/FragmentManager;", WaitConfirmationFragment.KEY_DATE_TIME, "Lorg/threeten/bp/OffsetDateTime;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void show(@NotNull FragmentManager manager, @NotNull OffsetDateTime dateTime) {
            Intrinsics.m151744j(manager, "manager");
            Intrinsics.m151744j(dateTime, "dateTime");
            Fragment fragmentM31016m0 = manager.m31016m0(WaitConfirmationFragment.TAG);
            WaitConfirmationFragment waitConfirmationFragment = fragmentM31016m0 instanceof WaitConfirmationFragment ? (WaitConfirmationFragment) fragmentM31016m0 : null;
            if (waitConfirmationFragment == null) {
                waitConfirmationFragment = new WaitConfirmationFragment();
            }
            Bundle bundle = new Bundle();
            bundle.putSerializable(WaitConfirmationFragment.KEY_DATE_TIME, dateTime);
            waitConfirmationFragment.setArguments(bundle);
            waitConfirmationFragment.show(manager, WaitConfirmationFragment.TAG);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.waitConfirm.WaitConfirmationFragment$a */
    /* JADX INFO: loaded from: classes13.dex */
    public /* synthetic */ class C26870a extends FunctionReferenceImpl implements Function1<Long, Unit> {
        public C26870a(Object obj) {
            super(1, obj, WaitConfirmationFragment.class, "onCounterTick", "onCounterTick(J)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((WaitConfirmationFragment) this.receiver).onCounterTick(((Number) obj).longValue());
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.waitConfirm.WaitConfirmationFragment$b */
    /* JADX INFO: loaded from: classes8.dex */
    public /* synthetic */ class C26871b extends FunctionReferenceImpl implements Function0<Unit> {
        public C26871b(Object obj) {
            super(0, obj, WaitConfirmationFragment.class, "onCounterFinish", "onCounterFinish()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((WaitConfirmationFragment) this.receiver).onCounterFinish();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.waitConfirm.WaitConfirmationFragment$c */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C26872c extends Lambda implements Function0<OffsetDateTime> {
        public C26872c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = WaitConfirmationFragment.this.getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable(WaitConfirmationFragment.KEY_DATE_TIME) : null;
            Intrinsics.m151742h(serializable, "null cannot be cast to non-null type org.threeten.bp.OffsetDateTime");
            return (OffsetDateTime) serializable;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.waitConfirm.WaitConfirmationFragment$d */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C26873d extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f189607a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ WaitConfirmationFragment f189608b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26873d(WaitConfirmationFragment waitConfirmationFragment, View view) {
            super(1);
            this.f189607a = view;
            this.f189608b = waitConfirmationFragment;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            int i3 = this.f189607a.getResources().getDisplayMetrics().heightPixels;
            Context context = this.f189607a.getContext();
            Intrinsics.m151743i(context, "view.context");
            final int iH = RangesKt.m151907h(this.f189607a.getMeasuredHeight(), i3 - GuiContextExtensions.m166264d(context));
            BottomSheetDialogExtentionsKt.m166555a(this.f189608b).m75238V0(iH);
            final float measuredHeight = ((iH - this.f189608b.getBinding().confirmation.getMeasuredHeight()) - this.f189608b.getResources().getDimension(C26106R.dimen.ym_spaceM)) - this.f189608b.getResources().getDimension(C26106R.dimen.ym_spaceM);
            this.f189608b.getBinding().confirmation.setTranslationY(measuredHeight);
            final View view = this.f189607a;
            final WaitConfirmationFragment waitConfirmationFragment = this.f189608b;
            BottomSheetDialogExtentionsKt.m166555a(this.f189608b).m75249e0(new BottomSheetBehavior.BottomSheetCallback() { // from class: ru.yoomoney.sdk.auth.waitConfirm.WaitConfirmationFragment$onViewCreated$2$callback$1
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public void onSlide(@NotNull View bottomSheet, float slideOffset) {
                    Intrinsics.m151744j(bottomSheet, "bottomSheet");
                    int height = view.getHeight() - iH;
                    if (slideOffset >= 0.0f) {
                        waitConfirmationFragment.getBinding().confirmation.setTranslationY((slideOffset * height) + measuredHeight);
                    }
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public void onStateChanged(@NotNull View bottomSheet, int newState) {
                    Intrinsics.m151744j(bottomSheet, "bottomSheet");
                }
            });
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.waitConfirm.WaitConfirmationFragment$e */
    /* JADX INFO: loaded from: classes12.dex */
    public /* synthetic */ class C26874e extends FunctionReferenceImpl implements Function1<WaitConfirmation.State, Unit> {
        public C26874e(Object obj) {
            super(1, obj, WaitConfirmationFragment.class, "showState", "showState(Lru/yoomoney/sdk/auth/waitConfirm/WaitConfirmation$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            WaitConfirmation.State p2 = (WaitConfirmation.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((WaitConfirmationFragment) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.waitConfirm.WaitConfirmationFragment$f */
    public /* synthetic */ class C26875f extends FunctionReferenceImpl implements Function1<WaitConfirmation.Effect, Unit> {
        public C26875f(Object obj) {
            super(1, obj, WaitConfirmationFragment.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/waitConfirm/WaitConfirmation$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            WaitConfirmation.Effect p2 = (WaitConfirmation.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((WaitConfirmationFragment) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.waitConfirm.WaitConfirmationFragment$g */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C26876g extends Lambda implements Function1<Throwable, Unit> {
        public C26876g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            FrameLayout frameLayout = WaitConfirmationFragment.this.getBinding().root;
            Intrinsics.m151743i(frameLayout, "binding.root");
            String string = WaitConfirmationFragment.this.getString(C26106R.string.auth_default_error);
            Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
            CoreFragmentExtensions.noticeError(frameLayout, string);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.waitConfirm.WaitConfirmationFragment$h */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26877h extends Lambda implements Function0<RuntimeViewModel<WaitConfirmation.State, WaitConfirmation.Action, WaitConfirmation.Effect>> {
        public C26877h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Duration duration = Duration.between(OffsetDateTime.now(), WaitConfirmationFragment.this.getInitialEstimation());
            WaitConfirmationFragment waitConfirmationFragment = WaitConfirmationFragment.this;
            Intrinsics.m151743i(duration, "duration");
            ViewModel viewModel = CodeKt.m167211g(waitConfirmationFragment, "waitConfirmation", TripleBuildersKt.m167276a(new WaitConfirmation.State.Content(duration)), new WaitConfirmationBusinessLogic(), new C26878a(new WaitConfirmationCommandProcessor())).get((Class<ViewModel>) RuntimeViewModel.class);
            Intrinsics.m151742h(viewModel, "null cannot be cast to non-null type ru.yoomoney.sdk.march.RuntimeViewModel<ru.yoomoney.sdk.auth.waitConfirm.WaitConfirmation.State, ru.yoomoney.sdk.auth.waitConfirm.WaitConfirmation.Action, ru.yoomoney.sdk.auth.waitConfirm.WaitConfirmation.Effect>{ ru.yoomoney.sdk.auth.waitConfirm.WaitConfirmationFragmentKt.WaitConfirmationViewModel }");
            return (RuntimeViewModel) viewModel;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthWaitConfirmationBinding getBinding() {
        AuthWaitConfirmationBinding authWaitConfirmationBinding = this._binding;
        Intrinsics.m151741g(authWaitConfirmationBinding);
        return authWaitConfirmationBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OffsetDateTime getInitialEstimation() {
        return (OffsetDateTime) this.initialEstimation.getValue();
    }

    private final RuntimeViewModel<WaitConfirmation.State, WaitConfirmation.Action, WaitConfirmation.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCounterFinish() {
        getViewModel().m167267j(WaitConfirmation.Action.StopTimer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCounterTick(long millisUntilDone) {
        long j3 = millisUntilDone / ((long) 1000);
        long j4 = 60;
        long j5 = j3 / j4;
        long j6 = j3 % j4;
        String string = j5 != 0 ? getString(C26106R.string.auth_wait_confirmation_timer_minutes_seconds, Long.valueOf(j5), Long.valueOf(j6)) : getString(C26106R.string.auth_wait_confirmation_timer_seconds, Long.valueOf(j6));
        Intrinsics.m151743i(string, "if (minutes != 0L) {\n   …s\n            )\n        }");
        TextBodyView textBodyView = getBinding().timer;
        if (textBodyView == null) {
            return;
        }
        textBodyView.setText(getString(C26106R.string.auth_wait_confirmation_timer, string));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewCreated$lambda-0, reason: not valid java name */
    public static final void m168832onViewCreated$lambda0(WaitConfirmationFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(WaitConfirmation.Effect effect) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(WaitConfirmation.State state) {
        if (state instanceof WaitConfirmation.State.Content) {
            startTimer(((WaitConfirmation.State.Content) state).getDuration());
        } else if (state instanceof WaitConfirmation.State.Close) {
            dismiss();
        }
    }

    private final void startTimer(Duration duration) {
        YmCountDownTimer ymCountDownTimer = this.counter;
        long millis = duration.toMillis();
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.m151743i(lifecycle, "lifecycle");
        YmCountDownTimer.startTimer$default(ymCountDownTimer, millis, LifecycleKt.m31347a(lifecycle), 0L, null, 12, null);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container) {
        Intrinsics.m151744j(inflater, "inflater");
        this._binding = AuthWaitConfirmationBinding.inflate(inflater, container, false);
        FrameLayout frameLayout = getBinding().root;
        Intrinsics.m151743i(frameLayout, "binding.root");
        return frameLayout;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getBinding().confirmation.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.waitConfirm.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WaitConfirmationFragment.m168832onViewCreated$lambda0(this.f189611b, view2);
            }
        });
        YmBaseBottomSheetDialogFragment.attachListener$default(this, new C26873d(this, view), null, 2, null);
        RuntimeViewModel<WaitConfirmation.State, WaitConfirmation.Action, WaitConfirmation.Effect> viewModel = getViewModel();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(viewModel, viewLifecycleOwner, new C26874e(this), new C26875f(this), new C26876g());
    }
}
