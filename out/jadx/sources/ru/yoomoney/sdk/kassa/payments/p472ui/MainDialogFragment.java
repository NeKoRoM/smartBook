package ru.yoomoney.sdk.kassa.payments.p472ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.extensions.C27270k;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27332m0;
import ru.yoomoney.sdk.kassa.payments.navigation.InterfaceC27425c;
import ru.yoomoney.sdk.kassa.payments.p469di.C27181a;
import ru.yoomoney.sdk.kassa.payments.p469di.component.C27186c;
import ru.yoomoney.sdk.kassa.payments.p472ui.model.StartScreenData;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.BackPressedAppCompatDialog;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.BackPressedBottomSheetDialog;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.WithBackPressedListener;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 92\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b7\u00108J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J&\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016J\b\u0010\u0014\u001a\u00020\u0004H\u0016J\b\u0010\u0015\u001a\u00020\u0004H\u0016J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u0006:"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/ui/MainDialogFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/content/Context;", "context", "", "onAttach", "onDetach", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", C14170v8.h.f104203u0, C14170v8.h.f104201t0, "onDestroyView", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "Lru/yoomoney/sdk/kassa/payments/metrics/m0;", "sessionReporter", "Lru/yoomoney/sdk/kassa/payments/metrics/m0;", "getSessionReporter", "()Lru/yoomoney/sdk/kassa/payments/metrics/m0;", "setSessionReporter", "(Lru/yoomoney/sdk/kassa/payments/metrics/m0;)V", "Lru/yoomoney/sdk/kassa/payments/navigation/c;", "router", "Lru/yoomoney/sdk/kassa/payments/navigation/c;", "getRouter", "()Lru/yoomoney/sdk/kassa/payments/navigation/c;", "setRouter", "(Lru/yoomoney/sdk/kassa/payments/navigation/c;)V", "Lru/yoomoney/sdk/kassa/payments/payment/c;", "loadedPaymentOptionListRepository", "Lru/yoomoney/sdk/kassa/payments/payment/c;", "getLoadedPaymentOptionListRepository", "()Lru/yoomoney/sdk/kassa/payments/payment/c;", "setLoadedPaymentOptionListRepository", "(Lru/yoomoney/sdk/kassa/payments/payment/c;)V", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lru/yoomoney/sdk/kassa/payments/ui/model/StartScreenData;", "startScreenData$delegate", "Lkotlin/Lazy;", "getStartScreenData", "()Lru/yoomoney/sdk/kassa/payments/ui/model/StartScreenData;", "startScreenData", "<init>", "()V", "Companion", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class MainDialogFragment extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String START_SCREEN_DATA_INFO = "ru.yoomoney.sdk.kassa.payments.ui.START_SCREEN_DATA_INFO";

    @Inject
    public InterfaceC27429c loadedPaymentOptionListRepository;

    @Nullable
    private ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;

    @Inject
    public InterfaceC27425c router;

    @Inject
    public InterfaceC27332m0 sessionReporter;

    /* JADX INFO: renamed from: startScreenData$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy startScreenData = LazyKt.m150666b(new Function0<StartScreenData>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.MainDialogFragment$startScreenData$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final StartScreenData invoke() {
            Bundle arguments = this.this$0.getArguments();
            StartScreenData startScreenData = arguments != null ? (StartScreenData) arguments.getParcelable("ru.yoomoney.sdk.kassa.payments.ui.START_SCREEN_DATA_INFO") : null;
            if (startScreenData != null) {
                return startScreenData;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    });

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/ui/MainDialogFragment$Companion;", "", "()V", "START_SCREEN_DATA_INFO", "", "createFragment", "Lru/yoomoney/sdk/kassa/payments/ui/MainDialogFragment;", "startScreenData", "Lru/yoomoney/sdk/kassa/payments/ui/model/StartScreenData;", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MainDialogFragment createFragment(@NotNull StartScreenData startScreenData) {
            Intrinsics.m151744j(startScreenData, "startScreenData");
            MainDialogFragment mainDialogFragment = new MainDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(MainDialogFragment.START_SCREEN_DATA_INFO, startScreenData);
            mainDialogFragment.setArguments(bundle);
            return mainDialogFragment;
        }
    }

    public MainDialogFragment() {
        setStyle(2, R.style.f191554e);
    }

    private final StartScreenData getStartScreenData() {
        return (StartScreenData) this.startScreenData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(MainDialogFragment this$0, DialogInterface dialogInterface) {
        View viewFindViewById;
        Intrinsics.m151744j(this$0, "this$0");
        Dialog dialog = this$0.getDialog();
        if (dialog == null || (viewFindViewById = dialog.findViewById(R.id.f191259J)) == null) {
            return;
        }
        viewFindViewById.setBackground(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$7(MainDialogFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(view, "$view");
        Dialog dialog = this$0.getDialog();
        BottomSheetDialog bottomSheetDialog = dialog instanceof BottomSheetDialog ? (BottomSheetDialog) dialog : null;
        if (bottomSheetDialog != null) {
            View viewFindViewById = bottomSheetDialog.findViewById(R.id.f191259J);
            Intrinsics.m151741g(viewFindViewById);
            BottomSheetBehavior bottomSheetBehaviorM75218s0 = BottomSheetBehavior.m75218s0((FrameLayout) viewFindViewById);
            bottomSheetBehaviorM75218s0.m75251f(3);
            bottomSheetBehaviorM75218s0.m75242Z0(true);
            bottomSheetBehaviorM75218s0.m75235S0(true);
            bottomSheetBehaviorM75218s0.m75238V0(0);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this$0.onGlobalLayoutListener);
        }
    }

    @NotNull
    public final InterfaceC27429c getLoadedPaymentOptionListRepository() {
        InterfaceC27429c interfaceC27429c = this.loadedPaymentOptionListRepository;
        if (interfaceC27429c != null) {
            return interfaceC27429c;
        }
        Intrinsics.m151734B("loadedPaymentOptionListRepository");
        return null;
    }

    @NotNull
    public final InterfaceC27425c getRouter() {
        InterfaceC27425c interfaceC27425c = this.router;
        if (interfaceC27425c != null) {
            return interfaceC27425c;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    @NotNull
    public final InterfaceC27332m0 getSessionReporter() {
        InterfaceC27332m0 interfaceC27332m0 = this.sessionReporter;
        if (interfaceC27332m0 != null) {
            return interfaceC27332m0;
        }
        Intrinsics.m151734B("sessionReporter");
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        super.onAttach(context);
        Intrinsics.m151744j(this, "fragment");
        C27186c c27186c = C27181a.f192357a;
        if (c27186c == null) {
            Intrinsics.m151734B("component");
            c27186c = null;
        }
        MainDialogFragment_MembersInjector.injectSessionReporter(this, (InterfaceC27332m0) c27186c.f192422f.get());
        MainDialogFragment_MembersInjector.injectRouter(this, (InterfaceC27425c) c27186c.f192424h.get());
        MainDialogFragment_MembersInjector.injectLoadedPaymentOptionListRepository(this, (InterfaceC27429c) c27186c.f192426j.get());
        getRouter().mo167042a(this);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Dialog backPressedBottomSheetDialog;
        Window window;
        int i3;
        Context it = requireContext();
        if (ContextExtensionsKt.isTablet(this)) {
            Intrinsics.m151743i(it, "it");
            backPressedBottomSheetDialog = new BackPressedAppCompatDialog(it, getTheme());
            window = backPressedBottomSheetDialog.getWindow();
            if (window != null) {
                i3 = 32;
                window.setSoftInputMode(i3);
            }
        } else {
            Intrinsics.m151743i(it, "it");
            backPressedBottomSheetDialog = new BackPressedBottomSheetDialog(it, getTheme());
            window = backPressedBottomSheetDialog.getWindow();
            if (window != null) {
                i3 = 19;
                window.setSoftInputMode(i3);
            }
        }
        return backPressedBottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        return inflater.inflate(R.layout.f191444z, container, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        KeyEvent.Callback dialog = getDialog();
        WithBackPressedListener withBackPressedListener = dialog instanceof WithBackPressedListener ? (WithBackPressedListener) dialog : null;
        if (withBackPressedListener != null) {
            withBackPressedListener.setOnBackPressed(null);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        getRouter().mo167041a();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NotNull DialogInterface dialog) {
        FragmentActivity activity;
        Intrinsics.m151744j(dialog, "dialog");
        View view = getView();
        if (view != null) {
            C27270k.m167008a(view);
        }
        super.onDismiss(dialog);
        if (isStateSaved() || (activity = getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        getSessionReporter().pauseSession();
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getSessionReporter().resumeSession();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull final View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (ContextExtensionsKt.isTablet(this)) {
            View viewFindViewById = view.findViewById(R.id.f191341h2);
            Intrinsics.m151743i(viewFindViewById, "view.findViewById<AppCom…eView>(R.id.topArrowLine)");
            ViewExtensions.m166275e(viewFindViewById);
        }
        getRouter().mo167044c(getStartScreenData(), savedInstanceState);
        KeyEvent.Callback dialog = getDialog();
        WithBackPressedListener withBackPressedListener = dialog instanceof WithBackPressedListener ? (WithBackPressedListener) dialog : null;
        if (withBackPressedListener != null) {
            withBackPressedListener.setOnBackPressed(new Function0<Boolean>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.MainDialogFragment.onViewCreated.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Boolean invoke() {
                    MainDialogFragment.this.requireActivity().onBackPressed();
                    return Boolean.TRUE;
                }
            });
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ru.yoomoney.sdk.kassa.payments.ui.f
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    MainDialogFragment.onViewCreated$lambda$4(this.f193910a, dialogInterface);
                }
            });
        }
        this.onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: ru.yoomoney.sdk.kassa.payments.ui.g
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                MainDialogFragment.onViewCreated$lambda$7(this.f193911b, view);
            }
        };
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this.onGlobalLayoutListener);
        }
    }

    public final void setLoadedPaymentOptionListRepository(@NotNull InterfaceC27429c interfaceC27429c) {
        Intrinsics.m151744j(interfaceC27429c, "<set-?>");
        this.loadedPaymentOptionListRepository = interfaceC27429c;
    }

    public final void setRouter(@NotNull InterfaceC27425c interfaceC27425c) {
        Intrinsics.m151744j(interfaceC27425c, "<set-?>");
        this.router = interfaceC27425c;
    }

    public final void setSessionReporter(@NotNull InterfaceC27332m0 interfaceC27332m0) {
        Intrinsics.m151744j(interfaceC27332m0, "<set-?>");
        this.sessionReporter = interfaceC27332m0;
    }
}
