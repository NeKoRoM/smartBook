package ru.yoomoney.sdk.auth.auxToken;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import com.mbridge.msdk.MBridgeConstans;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.about.C26121a;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.api.auxAuthorization.model.AuxTokenScope;
import ru.yoomoney.sdk.auth.api.model.ApplicationInfo;
import ru.yoomoney.sdk.auth.api.model.Scope;
import ru.yoomoney.sdk.auth.databinding.FragmentAuxTokenIssueBinding;
import ru.yoomoney.sdk.auth.p464ui.AlertDialog;
import ru.yoomoney.sdk.auth.p464ui.ColorScheme;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.auth.utils.PicassoExtensionsKt;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.gui.dialog.YmAlertDialog;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010$\u001a\u00020%H\u0002J&\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u0010.\u001a\u00020%H\u0016J\u001a\u0010/\u001a\u00020%2\u0006\u00100\u001a\u00020'2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u0010\u00101\u001a\u00020%2\u0006\u00102\u001a\u000203H\u0003J\u0010\u00104\u001a\u00020%2\u0006\u00105\u001a\u00020\u001fH\u0002J\u0010\u00106\u001a\u00020%2\u0006\u00107\u001a\u00020\u001dH\u0002J\u0010\u00108\u001a\u00020%2\u0006\u00109\u001a\u00020:H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0012\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u0018\u0010\u0019R1\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001cj\u0002` 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u000e\u001a\u0004\b!\u0010\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueFragment;", "Landroidx/fragment/app/Fragment;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "(Landroidx/lifecycle/ViewModelProvider$Factory;Lru/yoomoney/sdk/auth/utils/ResourceMapper;)V", "_binding", "Lru/yoomoney/sdk/auth/databinding/FragmentAuxTokenIssueBinding;", YooMoneyAuth.KEY_ACCESS_TOKEN, "", "getAccessToken", "()Ljava/lang/String;", "accessToken$delegate", "Lkotlin/Lazy;", "authCenterClientId", "getAuthCenterClientId", "authCenterClientId$delegate", "binding", "getBinding", "()Lru/yoomoney/sdk/auth/databinding/FragmentAuxTokenIssueBinding;", "scopes", "", "Lru/yoomoney/sdk/auth/api/auxAuthorization/model/AuxTokenScope;", "getScopes", "()Ljava/util/List;", "scopes$delegate", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$State;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Effect;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "initUi", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "showAccessContent", "applicationInfo", "Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;", "showEffect", "effect", "showState", "state", "showUserInfo", YooMoneyAuth.KEY_USER_ACCOUNT, "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuxTokenIssueFragment extends Fragment {

    @Nullable
    private FragmentAuxTokenIssueBinding _binding;

    /* JADX INFO: renamed from: accessToken$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy accessToken;

    /* JADX INFO: renamed from: authCenterClientId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy authCenterClientId;

    @NotNull
    private final ResourceMapper resourceMapper;

    /* JADX INFO: renamed from: scopes$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy scopes;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @NotNull
    private final ViewModelProvider.Factory viewModelFactory;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueFragment$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C26302a extends Lambda implements Function0<String> {
        public C26302a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = AuxTokenIssueFragment.this.getArguments();
            if (arguments != null) {
                return AuxTokenIssueFragmentArgs.fromBundle(arguments).getToken();
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueFragment$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C26303b extends Lambda implements Function0<String> {
        public C26303b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = AuxTokenIssueFragment.this.getArguments();
            if (arguments != null) {
                return AuxTokenIssueFragmentArgs.fromBundle(arguments).getAuthCenterClientId();
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueFragment$c */
    /* JADX INFO: loaded from: classes3.dex */
    public /* synthetic */ class C26304c extends FunctionReferenceImpl implements Function1<AuxTokenIssueContract.State, Unit> {
        public C26304c(Object obj) {
            super(1, obj, AuxTokenIssueFragment.class, "showState", "showState(Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AuxTokenIssueContract.State p2 = (AuxTokenIssueContract.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((AuxTokenIssueFragment) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueFragment$d */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class C26305d extends FunctionReferenceImpl implements Function1<AuxTokenIssueContract.Effect, Unit> {
        public C26305d(Object obj) {
            super(1, obj, AuxTokenIssueFragment.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AuxTokenIssueContract.Effect p2 = (AuxTokenIssueContract.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((AuxTokenIssueFragment) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueFragment$e */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C26306e extends Lambda implements Function1<Throwable, Unit> {
        public C26306e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            FrameLayout frameLayout = AuxTokenIssueFragment.this.getBinding().root;
            Intrinsics.m151743i(frameLayout, "binding.root");
            String string = AuxTokenIssueFragment.this.getString(C26106R.string.auth_default_error);
            Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
            CoreFragmentExtensions.noticeError(frameLayout, string);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueFragment$f */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C26307f extends Lambda implements Function0<List<? extends AuxTokenScope>> {
        public C26307f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = AuxTokenIssueFragment.this.getArguments();
            if (arguments == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String[] scopes = AuxTokenIssueFragmentArgs.fromBundle(arguments).getScopes();
            Intrinsics.m151743i(scopes, "fromBundle(requireNotNull(arguments)).scopes");
            ArrayList arrayList = new ArrayList();
            for (String scope : scopes) {
                Intrinsics.m151743i(scope, "scope");
                List listO0 = StringsKt.m157995O0(scope, new String[]{StringUtils.PROCESS_POSTFIX_DELIMITER}, false, 0, 6, null);
                if (listO0.size() != 2) {
                    listO0 = null;
                }
                AuxTokenScope auxTokenScopeFrom = listO0 != null ? AuxTokenScope.INSTANCE.from((String) CollectionsKt.m151148u0(listO0), (String) CollectionsKt.m151093G0(listO0)) : null;
                if (auxTokenScopeFrom != null) {
                    arrayList.add(auxTokenScopeFrom);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!(((AuxTokenScope) obj) instanceof AuxTokenScope.Undefined)) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueFragment$g */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C26308g extends Lambda implements Function1<String, CharSequence> {

        /* JADX INFO: renamed from: a */
        public static final C26308g f188760a = new C26308g();

        public C26308g() {
            super(1);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public static String m166030a(@NotNull String it) {
            Intrinsics.m151744j(it, "it");
            return "— " + it + "\n";
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m166030a((String) obj);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueFragment$h */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C26309h extends Lambda implements Function0<Unit> {
        public C26309h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            RuntimeViewModel viewModel = AuxTokenIssueFragment.this.getViewModel();
            String accessToken = AuxTokenIssueFragment.this.getAccessToken();
            Intrinsics.m151743i(accessToken, "accessToken");
            List scopes = AuxTokenIssueFragment.this.getScopes();
            String authCenterClientId = AuxTokenIssueFragment.this.getAuthCenterClientId();
            Intrinsics.m151743i(authCenterClientId, "authCenterClientId");
            viewModel.m167267j(new AuxTokenIssueContract.Action.LoadAuxAuthorizationInfo(accessToken, scopes, authCenterClientId));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueFragment$i */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C26310i extends Lambda implements Function0<ViewModelProvider.Factory> {
        public C26310i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AuxTokenIssueFragment.this.viewModelFactory;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuxTokenIssueFragment(@NotNull ViewModelProvider.Factory viewModelFactory, @NotNull ResourceMapper resourceMapper) {
        super(C26106R.layout.fragment_aux_token_issue);
        Intrinsics.m151744j(viewModelFactory, "viewModelFactory");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        this.viewModelFactory = viewModelFactory;
        this.resourceMapper = resourceMapper;
        C26310i c26310i = new C26310i();
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(RuntimeViewModel.class), new Function0<ViewModelStore>() { // from class: ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return C26121a.m166004a(lazyA, "owner.viewModelStore");
            }
        }, new Function0<CreationExtras>() { // from class: ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function2 = function1;
                if (function2 != null && (creationExtras = (CreationExtras) function2.invoke()) != null) {
                    return creationExtras;
                }
                ViewModelStoreOwner viewModelStoreOwnerM31184e = FragmentViewModelLazyKt.m31184e(lazyA);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM31184e instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM31184e : null;
                CreationExtras defaultViewModelCreationExtras = hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? CreationExtras.Empty.f38531b : defaultViewModelCreationExtras;
            }
        }, c26310i);
        this.accessToken = LazyKt.m150666b(new C26302a());
        this.authCenterClientId = LazyKt.m150666b(new C26303b());
        this.scopes = LazyKt.m150666b(new C26307f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAccessToken() {
        return (String) this.accessToken.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAuthCenterClientId() {
        return (String) this.authCenterClientId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentAuxTokenIssueBinding getBinding() {
        FragmentAuxTokenIssueBinding fragmentAuxTokenIssueBinding = this._binding;
        Intrinsics.m151741g(fragmentAuxTokenIssueBinding);
        return fragmentAuxTokenIssueBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<AuxTokenScope> getScopes() {
        return (List) this.scopes.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RuntimeViewModel<AuxTokenIssueContract.State, AuxTokenIssueContract.Action, AuxTokenIssueContract.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    private final void initUi() {
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        ImageView imageView = getBinding().close;
        Drawable drawableM875b = AppCompatResources.m875b(contextRequireContext, C26106R.drawable.ic_close);
        imageView.setImageDrawable(drawableM875b != null ? DrawableExtensions.m166259a(drawableM875b, ColorScheme.INSTANCE.getAccentColor(contextRequireContext)) : null);
        getBinding().close.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.auxToken.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AuxTokenIssueFragment.m168774initUi$lambda1(this.f188763b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initUi$lambda-1, reason: not valid java name */
    public static final void m168774initUi$lambda1(AuxTokenIssueFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
        fragmentActivityRequireActivity.setResult(0);
        fragmentActivityRequireActivity.finish();
    }

    @SuppressLint({"SetTextI18n"})
    private final void showAccessContent(ApplicationInfo applicationInfo) {
        getBinding().title.setText(getString(C26106R.string.auth_allow_access_title));
        TextBodyView textBodyView = getBinding().subtitle;
        String string = getString(C26106R.string.auth_allow_access_subtitle, applicationInfo.getTitle());
        List<Scope> scopes = applicationInfo.getScopes();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = scopes.iterator();
        while (it.hasNext()) {
            CollectionsKt.m151060E(arrayList, ((Scope) it.next()).getTitles());
        }
        textBodyView.setText(string + CollectionsKt.m151091E0(arrayList, "", null, null, 0, null, C26308g.f188760a, 30, null));
        getBinding().primaryAction.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.auxToken.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AuxTokenIssueFragment.m168775showAccessContent$lambda4(this.f188764b, view);
            }
        });
        getBinding().secondaryAction.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.auxToken.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AuxTokenIssueFragment.m168776showAccessContent$lambda6(this.f188765b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showAccessContent$lambda-4, reason: not valid java name */
    public static final void m168775showAccessContent$lambda4(AuxTokenIssueFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        RuntimeViewModel<AuxTokenIssueContract.State, AuxTokenIssueContract.Action, AuxTokenIssueContract.Effect> viewModel = this$0.getViewModel();
        String accessToken = this$0.getAccessToken();
        Intrinsics.m151743i(accessToken, "accessToken");
        viewModel.m167267j(new AuxTokenIssueContract.Action.IssueAuxToken(accessToken, this$0.getScopes(), this$0.getAuthCenterClientId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showAccessContent$lambda-6, reason: not valid java name */
    public static final void m168776showAccessContent$lambda6(final AuxTokenIssueFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        YmAlertDialog.DialogContent dialogContent = new YmAlertDialog.DialogContent(this$0.getString(C26106R.string.auth_allow_access_dialog_title), this$0.getString(C26106R.string.auth_allow_access_dialog_message), this$0.getString(C26106R.string.auth_allow_access_dialog_negative_action), this$0.getString(C26106R.string.auth_allow_access_dialog_positive_action), true, false, 32, null);
        AlertDialog.Companion companion = AlertDialog.INSTANCE;
        FragmentManager childFragmentManager = this$0.getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager, "childFragmentManager");
        final AlertDialog alertDialogCreate = companion.create(childFragmentManager, dialogContent);
        alertDialogCreate.attachListener(new YmAlertDialog.DialogListener() { // from class: ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueFragment$showAccessContent$4$1$1
            @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
            public void onDismiss() {
                YmAlertDialog.DialogListener.DefaultImpls.m166174a(this);
            }

            @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
            public void onNegativeClick() {
                RuntimeViewModel viewModel = this$0.getViewModel();
                String accessToken = this$0.getAccessToken();
                Intrinsics.m151743i(accessToken, "accessToken");
                viewModel.m167267j(new AuxTokenIssueContract.Action.IssueAuxToken(accessToken, this$0.getScopes(), this$0.getAuthCenterClientId()));
            }

            @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
            public void onPositiveClick() {
                FragmentActivity fragmentActivityRequireActivity = alertDialogCreate.requireActivity();
                fragmentActivityRequireActivity.setResult(0);
                fragmentActivityRequireActivity.finish();
            }
        });
        FragmentManager childFragmentManager2 = this$0.getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager2, "childFragmentManager");
        alertDialogCreate.show(childFragmentManager2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(AuxTokenIssueContract.Effect effect) {
        if (effect instanceof AuxTokenIssueContract.Effect.AuxTokenIssued) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            fragmentActivityRequireActivity.setResult(-1, new Intent().putExtra(YooMoneyAuth.KEY_AUX_TOKEN, ((AuxTokenIssueContract.Effect.AuxTokenIssued) effect).getAuxToken()));
            fragmentActivityRequireActivity.finish();
        } else if (effect instanceof AuxTokenIssueContract.Effect.AuxTokenIssueFailed) {
            FrameLayout frameLayout = getBinding().root;
            Intrinsics.m151743i(frameLayout, "binding.root");
            CoreFragmentExtensions.noticeError(frameLayout, this.resourceMapper.map(((AuxTokenIssueContract.Effect.AuxTokenIssueFailed) effect).getFailure()));
            getBinding().primaryAction.showProgress(false);
            getBinding().secondaryAction.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(AuxTokenIssueContract.State state) {
        if (state instanceof AuxTokenIssueContract.State.LoadingAuxAuthorizationInfo) {
            getBinding().stateFlipper.m166353e();
            return;
        }
        if (state instanceof AuxTokenIssueContract.State.AuxAuthorizationInfoError) {
            getBinding().errorContainer.setSubtitle(this.resourceMapper.map(((AuxTokenIssueContract.State.AuxAuthorizationInfoError) state).getFailure()));
            getBinding().errorContainer.setIcon(AppCompatResources.m875b(requireContext(), C26106R.drawable.ic_close_m));
            getBinding().errorContainer.setAction(getString(C26106R.string.auth_action_try_again));
            getBinding().errorContainer.setActionListener(new C26309h());
            getBinding().stateFlipper.m166352d();
            return;
        }
        if (state instanceof AuxTokenIssueContract.State.AuxAuthorizationInfo) {
            getBinding().stateFlipper.m166350b();
            AuxTokenIssueContract.State.AuxAuthorizationInfo auxAuthorizationInfo = (AuxTokenIssueContract.State.AuxAuthorizationInfo) state;
            showAccessContent(auxAuthorizationInfo.getApplicationInfo());
            showUserInfo(auxAuthorizationInfo.getAccount());
            return;
        }
        if (state instanceof AuxTokenIssueContract.State.IssuingToken) {
            getBinding().primaryAction.showProgress(true);
            getBinding().secondaryAction.setEnabled(false);
        }
    }

    private final void showUserInfo(UserAccount userAccount) {
        Unit unit;
        String url = userAccount.getAvatar().getUrl();
        if (url != null) {
            RequestCreator requestCreatorM119636g = Picasso.m119592h().m119600j(Uri.parse(url)).m119636g(C26106R.drawable.auth_ic_avatar_placeholder);
            Intrinsics.m151743i(requestCreatorM119636g, "get().load(Uri.parse(it)…th_ic_avatar_placeholder)");
            PicassoExtensionsKt.cropToCircle(requestCreatorM119636g).m119633d(getBinding().avatar);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            getBinding().avatar.setImageResource(C26106R.drawable.auth_ic_avatar_placeholder);
        }
        getBinding().userName.setText(userAccount.getDisplayName().getTitle());
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        this._binding = FragmentAuxTokenIssueBinding.inflate(inflater, container, false);
        return getBinding().root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initUi();
        RuntimeViewModel<AuxTokenIssueContract.State, AuxTokenIssueContract.Action, AuxTokenIssueContract.Effect> viewModel = getViewModel();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(viewModel, viewLifecycleOwner, new C26304c(this), new C26305d(this), new C26306e());
        RuntimeViewModel<AuxTokenIssueContract.State, AuxTokenIssueContract.Action, AuxTokenIssueContract.Effect> viewModel2 = getViewModel();
        String accessToken = getAccessToken();
        Intrinsics.m151743i(accessToken, "accessToken");
        List<AuxTokenScope> scopes = getScopes();
        String authCenterClientId = getAuthCenterClientId();
        Intrinsics.m151743i(authCenterClientId, "authCenterClientId");
        viewModel2.m167267j(new AuxTokenIssueContract.Action.LoadAuxAuthorizationInfo(accessToken, scopes, authCenterClientId));
    }
}
