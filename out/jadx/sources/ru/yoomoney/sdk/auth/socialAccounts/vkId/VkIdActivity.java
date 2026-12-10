package ru.yoomoney.sdk.auth.socialAccounts.vkId;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MenuItem;
import androidx.annotation.MainThread;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.p504lifecycle.ViewModelLazy;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import com.vk.auth.api.models.AuthResult;
import com.vk.auth.main.SignUpData;
import com.vk.auth.main.VkClientAuthCallback;
import com.vk.auth.main.VkClientAuthLib;
import com.vk.auth.migration.VkMigrationResult;
import com.vk.auth.oauth.VkOAuthConnectionResult;
import com.vk.auth.oauth.VkOAuthService;
import com.vk.auth.oauth.model.AdditionalOauthAuthResult;
import com.vk.auth.ui.fastloginbutton.VkFastLoginButton;
import com.vk.auth.validation.VkPhoneValidationCompleteResult;
import com.vk.auth.validation.VkPhoneValidationErrorReason;
import com.vk.superapp.SuperappKit;
import com.vk.superapp.SuperappKitConfig;
import com.vk.superapp.bridges.LogoutReason;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.ThemeScheme;
import ru.yoomoney.sdk.auth.p464ui.TopBarDefault;
import ru.yoomoney.sdk.auth.socialAccounts.vkId.domain.VkIdSdkParameters;
import ru.yoomoney.sdk.auth.socialAccounts.vkId.impl.VkIdViewModelFactoryImpl;
import ru.yoomoney.sdk.gui.widget.StateFlipViewGroup;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0004\b\u0000\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0002J\b\u0010*\u001a\u00020&H\u0002J\u0010\u0010+\u001a\u00020&2\u0006\u0010,\u001a\u00020-H\u0002J\u0012\u0010.\u001a\u00020&2\b\u0010/\u001a\u0004\u0018\u000100H\u0014J\b\u00101\u001a\u00020&H\u0014J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u00020&H\u0002J\u0010\u00107\u001a\u00020&2\u0006\u00108\u001a\u00020 H\u0002J\u0010\u00109\u001a\u00020&2\u0006\u0010:\u001a\u00020\u001eH\u0002R\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u0017\u001a\n \u0013*\u0004\u0018\u00010\u00180\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u0019\u0010\u001aR1\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001dj\u0002`!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u000b\u001a\u0004\b\"\u0010#¨\u0006<"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/vkId/VkIdActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "authCallback", "ru/yoomoney/sdk/auth/socialAccounts/vkId/VkIdActivity$authCallback$1", "Lru/yoomoney/sdk/auth/socialAccounts/vkId/VkIdActivity$authCallback$1;", VkIdActivity.KEY_CONFIG, "Lru/yoomoney/sdk/auth/Config;", "getConfig", "()Lru/yoomoney/sdk/auth/Config;", "config$delegate", "Lkotlin/Lazy;", "factory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "factory$delegate", "stateFlipper", "Lru/yoomoney/sdk/gui/widget/StateFlipViewGroup;", "kotlin.jvm.PlatformType", "getStateFlipper", "()Lru/yoomoney/sdk/gui/widget/StateFlipViewGroup;", "stateFlipper$delegate", "topBar", "Lru/yoomoney/sdk/auth/ui/TopBarDefault;", "getTopBar", "()Lru/yoomoney/sdk/auth/ui/TopBarDefault;", "topBar$delegate", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/socialAccounts/vkId/VkId$State;", "Lru/yoomoney/sdk/auth/socialAccounts/vkId/VkId$Action;", "Lru/yoomoney/sdk/auth/socialAccounts/vkId/VkId$Effect;", "Lru/yoomoney/sdk/auth/socialAccounts/vkId/impl/VkIdViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "finishWithResult", "", "token", "", CommonUrlParts.UUID, "initViews", "initVkSdk", "parameters", "Lru/yoomoney/sdk/auth/socialAccounts/vkId/domain/VkIdSdkParameters;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "openVk", "showEffect", "effect", "showState", "state", "Companion", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class VkIdActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EXTRA_VK_ID_SILENT_TOKEN = "ru.yoomoney.sdk.auth.VkIdSilentToken";

    @NotNull
    public static final String EXTRA_VK_ID_UUID = "ru.yoomoney.sdk.auth.VkIdUuid";

    @NotNull
    private static final String KEY_CONFIG = "config";
    private static final long VK_LOGIN_BUTTON_INIT_DELAY = 750;

    @NotNull
    private static final String VK_SERVICE_PRIVACY_POLICY_LINK = "https://id.vk.com/privacy";

    @NotNull
    private static final String VK_SERVICE_USER_AGREEMENT_LINK = "https://id.vk.com/terms";

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    /* JADX INFO: renamed from: config$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy config = LazyKt.m150666b(new C26824a());

    /* JADX INFO: renamed from: factory$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy factory = LazyKt.m150666b(new C26825b());

    /* JADX INFO: renamed from: stateFlipper$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy stateFlipper = LazyKt.m150666b(new C26830g());

    /* JADX INFO: renamed from: topBar$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy topBar = LazyKt.m150666b(new C26831h());

    @NotNull
    private final VkIdActivity$authCallback$1 authCallback = new VkClientAuthCallback() { // from class: ru.yoomoney.sdk.auth.socialAccounts.vkId.VkIdActivity$authCallback$1
        @MainThread
        public void onAccessApproved(@NotNull String str) {
            VkClientAuthCallback.DefaultImpls.onAccessApproved(this, str);
        }

        @MainThread
        public void onAccessFlowCancel() {
            VkClientAuthCallback.DefaultImpls.onAccessFlowCancel(this);
        }

        public void onAdditionalOAuthAuth(@NotNull AdditionalOauthAuthResult additionalOauthAuthResult) {
            VkClientAuthCallback.DefaultImpls.onAdditionalOAuthAuth(this, additionalOauthAuthResult);
        }

        public void onAdditionalSignUpError() {
            VkClientAuthCallback.DefaultImpls.onAdditionalSignUpError(this);
        }

        @MainThread
        public void onAnotherWayToLogin() {
            VkClientAuthCallback.DefaultImpls.onAnotherWayToLogin(this);
        }

        public void onAuth(@NotNull AuthResult authResult) {
            VkClientAuthCallback.DefaultImpls.onAuth(this, authResult);
        }

        @MainThread
        public void onCancel() {
            VkClientAuthCallback.DefaultImpls.onCancel(this);
        }

        @MainThread
        public void onCancelEnterPassword() {
            VkClientAuthCallback.DefaultImpls.onCancelEnterPassword(this);
        }

        public void onEmailSignUpError() {
            VkClientAuthCallback.DefaultImpls.onEmailSignUpError(this);
        }

        @MainThread
        public void onExternalServiceAuth(@NotNull VkOAuthService vkOAuthService) {
            VkClientAuthCallback.DefaultImpls.onExternalServiceAuth(this, vkOAuthService);
        }

        @MainThread
        public void onLogout(@NotNull LogoutReason logoutReason) {
            VkClientAuthCallback.DefaultImpls.onLogout(this, logoutReason);
        }

        @MainThread
        public void onMigrationResult(@NotNull VkMigrationResult vkMigrationResult) {
            VkClientAuthCallback.DefaultImpls.onMigrationResult(this, vkMigrationResult);
        }

        public void onOAuthConnectResult(@NotNull VkOAuthConnectionResult result) {
            Intrinsics.m151744j(result, "result");
            VkClientAuthCallback.DefaultImpls.onOAuthConnectResult(this, result);
            if (result instanceof VkOAuthConnectionResult.Error) {
                this.this$0.getViewModel().m167267j(VkId.Action.Cancel.INSTANCE);
            }
        }

        public void onPhoneValidationCompleted(@NotNull VkPhoneValidationCompleteResult vkPhoneValidationCompleteResult) {
            VkClientAuthCallback.DefaultImpls.onPhoneValidationCompleted(this, vkPhoneValidationCompleteResult);
        }

        public void onPhoneValidationError(@NotNull VkPhoneValidationErrorReason vkPhoneValidationErrorReason) {
            VkClientAuthCallback.DefaultImpls.onPhoneValidationError(this, vkPhoneValidationErrorReason);
        }

        public void onRestoreBannedUserError() {
            VkClientAuthCallback.DefaultImpls.onRestoreBannedUserError(this);
        }

        public void onRestoreDeactivatedUserError() {
            VkClientAuthCallback.DefaultImpls.onRestoreDeactivatedUserError(this);
        }

        public void onSignUp(long j3, @NotNull SignUpData signUpData) {
            VkClientAuthCallback.DefaultImpls.onSignUp(this, j3, signUpData);
        }

        @MainThread
        public void onTertiaryButtonClick() {
            VkClientAuthCallback.DefaultImpls.onTertiaryButtonClick(this);
        }

        public void onValidatePhoneError() {
            VkClientAuthCallback.DefaultImpls.onValidatePhoneError(this);
        }
    };

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/vkId/VkIdActivity$Companion;", "", "()V", "EXTRA_VK_ID_SILENT_TOKEN", "", "EXTRA_VK_ID_UUID", "KEY_CONFIG", "VK_LOGIN_BUTTON_INIT_DELAY", "", "VK_SERVICE_PRIVACY_POLICY_LINK", "VK_SERVICE_USER_AGREEMENT_LINK", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", VkIdActivity.KEY_CONFIG, "Lru/yoomoney/sdk/auth/Config;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull Config config) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(config, "config");
            Intent intent = new Intent(context, (Class<?>) VkIdActivity.class);
            intent.putExtra(VkIdActivity.KEY_CONFIG, config);
            return intent;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.vkId.VkIdActivity$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26824a extends Lambda implements Function0<Config> {
        public C26824a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Parcelable parcelableExtra = VkIdActivity.this.getIntent().getParcelableExtra(VkIdActivity.KEY_CONFIG);
            if (parcelableExtra != null) {
                return (Config) parcelableExtra;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.vkId.VkIdActivity$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C26825b extends Lambda implements Function0<VkIdViewModelFactoryImpl> {
        public C26825b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Application application = VkIdActivity.this.getApplication();
            Intrinsics.m151743i(application, "application");
            return new VkIdViewModelFactoryImpl(application, VkIdActivity.this.getConfig().getOauthParams());
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.vkId.VkIdActivity$c */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C26826c extends Lambda implements Function2<String, String, Unit> {
        public C26826c() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            String token = (String) obj;
            String uuid = (String) obj2;
            Intrinsics.m151744j(token, "token");
            Intrinsics.m151744j(uuid, "uuid");
            VkIdActivity.this.getViewModel().m167267j(new VkId.Action.DataReceived(token, uuid));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.vkId.VkIdActivity$d */
    public /* synthetic */ class C26827d extends FunctionReferenceImpl implements Function1<VkId.State, Unit> {
        public C26827d(Object obj) {
            super(1, obj, VkIdActivity.class, "showState", "showState(Lru/yoomoney/sdk/auth/socialAccounts/vkId/VkId$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            VkId.State p2 = (VkId.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((VkIdActivity) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.vkId.VkIdActivity$e */
    /* JADX INFO: loaded from: classes12.dex */
    public /* synthetic */ class C26828e extends FunctionReferenceImpl implements Function1<VkId.Effect, Unit> {
        public C26828e(Object obj) {
            super(1, obj, VkIdActivity.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/socialAccounts/vkId/VkId$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            VkId.Effect p2 = (VkId.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((VkIdActivity) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.vkId.VkIdActivity$f */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C26829f extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public static final C26829f f189534a = new C26829f();

        public C26829f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.vkId.VkIdActivity$g */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26830g extends Lambda implements Function0<StateFlipViewGroup> {
        public C26830g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return (StateFlipViewGroup) VkIdActivity.this.findViewById(C26106R.id.stateFlipper);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.vkId.VkIdActivity$h */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26831h extends Lambda implements Function0<TopBarDefault> {
        public C26831h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return (TopBarDefault) VkIdActivity.this.findViewById(C26106R.id.top_bar);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.vkId.VkIdActivity$i */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C26832i extends Lambda implements Function0<ViewModelProvider.Factory> {
        public C26832i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VkIdActivity.this.getFactory();
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [ru.yoomoney.sdk.auth.socialAccounts.vkId.VkIdActivity$authCallback$1] */
    public VkIdActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.m151767b(RuntimeViewModel.class), new Function0<ViewModelStore>() { // from class: ru.yoomoney.sdk.auth.socialAccounts.vkId.VkIdActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.getViewModelStore();
                Intrinsics.m151743i(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, new C26832i(), new Function0<CreationExtras>() { // from class: ru.yoomoney.sdk.auth.socialAccounts.vkId.VkIdActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                if (function1 != null && (creationExtras = (CreationExtras) function1.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.getDefaultViewModelCreationExtras();
                Intrinsics.m151743i(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        });
    }

    private final void finishWithResult(String token, String uuid) {
        Intent intent = new Intent();
        intent.putExtra(EXTRA_VK_ID_SILENT_TOKEN, token);
        intent.putExtra(EXTRA_VK_ID_UUID, uuid);
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Config getConfig() {
        return (Config) this.config.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewModelProvider.Factory getFactory() {
        return (ViewModelProvider.Factory) this.factory.getValue();
    }

    private final StateFlipViewGroup getStateFlipper() {
        return (StateFlipViewGroup) this.stateFlipper.getValue();
    }

    private final TopBarDefault getTopBar() {
        return (TopBarDefault) this.topBar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RuntimeViewModel<VkId.State, VkId.Action, VkId.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    private final void initViews() {
        TopBarDefault topBar = getTopBar();
        setSupportActionBar(topBar != null ? topBar.getToolbar() : null);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.mo519r(true);
            supportActionBar.mo525x("");
        }
    }

    private final void initVkSdk(VkIdSdkParameters parameters) {
        Application application = getApplication();
        Intrinsics.m151743i(application, "application");
        SuperappKitConfig.Builder legalInfoLinks$default = SuperappKitConfig.Builder.setLegalInfoLinks$default(SuperappKitConfig.Builder.setAuthUiManagerData$default(new SuperappKitConfig.Builder(application).setAuthModelData(parameters.getAuthModelData()), parameters.getUiInfo(), false, 2, (Object) null).setApplicationInfo(parameters.getAppInfo()), VK_SERVICE_USER_AGREEMENT_LINK, VK_SERVICE_PRIVACY_POLICY_LINK, (String) null, 4, (Object) null);
        SilentTokenExchangerHelper silentTokenExchangerHelper = SilentTokenExchangerHelper.INSTANCE;
        SuperappKitConfig superappKitConfigBuild = legalInfoLinks$default.setSilentTokenExchanger(silentTokenExchangerHelper.getExchanger$auth_release()).build();
        silentTokenExchangerHelper.setOnTokenReceived$auth_release(new C26826c());
        if (!SuperappKit.isInitialized()) {
            SuperappKit.init(superappKitConfigBuild);
        }
        VkClientAuthLib.INSTANCE.addAuthCallback(this.authCallback);
        getViewModel().m167267j(VkId.Action.Open.INSTANCE);
    }

    private final void openVk() {
        final VkFastLoginButton vkFastLoginButton = new VkFastLoginButton(this, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: ru.yoomoney.sdk.auth.socialAccounts.vkId.a
            @Override // java.lang.Runnable
            public final void run() {
                vkFastLoginButton.callOnClick();
            }
        }, VK_LOGIN_BUTTON_INIT_DELAY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(VkId.Effect effect) {
        if (effect instanceof VkId.Effect.Init) {
            initVkSdk(((VkId.Effect.Init) effect).getParameters());
            return;
        }
        if (effect instanceof VkId.Effect.Finish) {
            finish();
            return;
        }
        if (effect instanceof VkId.Effect.FinishWithData) {
            VkId.Effect.FinishWithData finishWithData = (VkId.Effect.FinishWithData) effect;
            finishWithResult(finishWithData.getToken(), finishWithData.getUuid());
        } else if (effect instanceof VkId.Effect.Open) {
            openVk();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(VkId.State state) {
        StateFlipViewGroup stateFlipper;
        if (!(state instanceof VkId.State.Progress) || (stateFlipper = getStateFlipper()) == null) {
            return;
        }
        stateFlipper.m166353e();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Integer themeRes;
        super.onCreate(savedInstanceState);
        ThemeScheme themeScheme = getConfig().getThemeScheme();
        setTheme((themeScheme == null || (themeRes = themeScheme.getThemeRes()) == null) ? C26106R.style.Theme_Yoo : themeRes.intValue());
        setContentView(C26106R.layout.activity_vk_id);
        CodeKt.m167214j(getViewModel(), this, new C26827d(this), new C26828e(this), C26829f.f189534a);
        initViews();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        VkClientAuthLib.INSTANCE.removeAuthCallback(this.authCallback);
        SilentTokenExchangerHelper.INSTANCE.setOnTokenReceived$auth_release(null);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.m151744j(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        getViewModel().m167267j(VkId.Action.Cancel.INSTANCE);
        return true;
    }
}
