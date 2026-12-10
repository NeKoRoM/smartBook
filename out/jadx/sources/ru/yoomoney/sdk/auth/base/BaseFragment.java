package ru.yoomoney.sdk.auth.base;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p507navigation.NavController;
import androidx.p507navigation.NavOptions;
import androidx.p507navigation.fragment.FragmentKt;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.OnBackPressedDispatcherKt;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.AuthEntryActivity;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.Process;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.gui.widget.TopBarDefault;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0014J\r\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u001aJ'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!H\u0000¢\u0006\u0002\b\"J+\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020%2\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00180'H\u0000¢\u0006\u0002\b)J\u0012\u0010*\u001a\u00020\u00182\b\u0010+\u001a\u0004\u0018\u00010(H\u0016J\u0010\u0010,\u001a\u00020!2\u0006\u0010-\u001a\u00020.H\u0016J\u001a\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u0002012\b\u0010+\u001a\u0004\u0018\u00010(H\u0016J\b\u00102\u001a\u00020\u0018H\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0012\u0010\u0013\u001a\u00020\u0014X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u00063"}, m150671d2 = {"Lru/yoomoney/sdk/auth/base/BaseFragment;", "Landroidx/fragment/app/Fragment;", "()V", "navOptions", "Landroidx/navigation/NavOptions;", "getNavOptions", "()Landroidx/navigation/NavOptions;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "getProcessMapper", "()Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "getResourceMapper", "()Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "getRouter", "()Lru/yoomoney/sdk/auth/router/Router;", "topBar", "Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "getTopBar", "()Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "back", "", "cancelProcess", "cancelProcess$auth_release", "finishAuthWithResult", YooMoneyAuth.KEY_ACCESS_TOKEN, "", "account", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", YooMoneyAuth.KEY_USER_HAS_MIGRATED, "", "finishAuthWithResult$auth_release", "navigate", "process", "Lru/yoomoney/sdk/auth/api/Process;", "args", "Lkotlin/Function1;", "Landroid/os/Bundle;", "navigate$auth_release", "onCreate", "savedInstanceState", "onOptionsItemSelected", "item", "Landroid/view/MenuItem;", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/view/View;", "setupToolbar", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class BaseFragment extends Fragment {

    @NotNull
    private final NavOptions navOptions = new NavOptions.Builder().m38833b(C26106R.anim.slide_in_right).m38834c(C26106R.anim.slide_out_left).m38836e(C26106R.anim.slide_in_left).m38837f(C26106R.anim.slide_out_right).m38832a();

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.base.BaseFragment$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C26324a extends Lambda implements Function1<Bundle, Unit> {

        /* JADX INFO: renamed from: a */
        public static final C26324a f188783a = new C26324a();

        public C26324a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Bundle it = (Bundle) obj;
            Intrinsics.m151744j(it, "it");
            new Bundle();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.base.BaseFragment$b */
    public static final class C26325b extends Lambda implements Function1<OnBackPressedCallback, Unit> {
        public C26325b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            OnBackPressedCallback addCallback = (OnBackPressedCallback) obj;
            Intrinsics.m151744j(addCallback, "$this$addCallback");
            BaseFragment.this.back();
            return Unit.f175455a;
        }
    }

    public static /* synthetic */ void finishAuthWithResult$auth_release$default(BaseFragment baseFragment, String str, UserAccount userAccount, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finishAuthWithResult");
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        baseFragment.finishAuthWithResult$auth_release(str, userAccount, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void navigate$auth_release$default(BaseFragment baseFragment, Process process, Function1 function1, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
        }
        if ((i3 & 2) != 0) {
            function1 = C26324a.f188783a;
        }
        baseFragment.navigate$auth_release(process, function1);
    }

    private final void setupToolbar() {
        TopBarDefault topBar = getTopBar();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        AppCompatActivity appCompatActivity = fragmentActivityRequireActivity instanceof AppCompatActivity ? (AppCompatActivity) fragmentActivityRequireActivity : null;
        if (appCompatActivity != null) {
            appCompatActivity.setSupportActionBar(topBar.getToolbar());
            ActionBar supportActionBar = appCompatActivity.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.mo519r(true);
            }
            appCompatActivity.setTitle((CharSequence) null);
        }
    }

    public void back() {
        int iBack = getRouter().back();
        if (iBack == -1 && (getActivity() instanceof AuthEntryActivity)) {
            cancelProcess$auth_release();
        } else {
            FragmentKt.m39021a(this).m38632Y(iBack, false);
        }
    }

    public final void cancelProcess$auth_release() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(0);
            activity.finish();
        }
    }

    public final void finishAuthWithResult$auth_release(@NotNull String accessToken, @NotNull UserAccount account, boolean userHasMigrated) {
        Intrinsics.m151744j(accessToken, "accessToken");
        Intrinsics.m151744j(account, "account");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.AuthEntryActivity");
        ((AuthEntryActivity) fragmentActivityRequireActivity).finishWithResult$auth_release(accessToken, account, userHasMigrated);
    }

    @NotNull
    public final NavOptions getNavOptions() {
        return this.navOptions;
    }

    @NotNull
    public abstract ProcessMapper getProcessMapper();

    @NotNull
    public abstract ResourceMapper getResourceMapper();

    @NotNull
    public abstract Router getRouter();

    @NotNull
    public abstract TopBarDefault getTopBar();

    public final void navigate$auth_release(@NotNull Process process, @NotNull Function1<? super Bundle, Unit> args) {
        Intrinsics.m151744j(process, "process");
        Intrinsics.m151744j(args, "args");
        NavController navControllerM39021a = FragmentKt.m39021a(this);
        int next = getRouter().next(process);
        Bundle bundle = getProcessMapper().toBundle(process);
        args.invoke(bundle);
        Unit unit = Unit.f175455a;
        navControllerM39021a.m38629S(next, bundle, this.navOptions);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OnBackPressedDispatcher onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        Intrinsics.m151743i(onBackPressedDispatcher, "requireActivity().onBackPressedDispatcher");
        OnBackPressedDispatcherKt.m331b(onBackPressedDispatcher, this, false, new C26325b(), 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.m151744j(item, "item");
        if (item.getItemId() == 16908332) {
            back();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupToolbar();
        setHasOptionsMenu(true);
    }
}
