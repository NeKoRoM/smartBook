package ru.yoomoney.sdk.auth.passport;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.IdRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.os.BundleKt;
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
import androidx.p507navigation.fragment.FragmentKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.result.ActivityResult;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.contract.ActivityResultContracts;
import com.mbridge.msdk.MBridgeConstans;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import com.squareup.picasso.Target;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.RemoteConfig;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.about.C26121a;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.account.model.ConnectSocialAccountEnterOAuthCode;
import ru.yoomoney.sdk.auth.api.account.model.SocialAccount;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthCodeParameters;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.SberOauthCodeParameters;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.VkOauthCodeParameters;
import ru.yoomoney.sdk.auth.api.model.ErrorContactTechnicalSupport;
import ru.yoomoney.sdk.auth.api.model.Failure;
import ru.yoomoney.sdk.auth.api.model.FeatureFailure;
import ru.yoomoney.sdk.auth.base.BaseFragment;
import ru.yoomoney.sdk.auth.databinding.AuthPassportProfileBinding;
import ru.yoomoney.sdk.auth.p464ui.AlertDialog;
import ru.yoomoney.sdk.auth.p464ui.ColorScheme;
import ru.yoomoney.sdk.auth.p464ui.EmptyStateLargeView;
import ru.yoomoney.sdk.auth.p464ui.FormSelectView;
import ru.yoomoney.sdk.auth.passport.adapter.SocialAccountListAdapter;
import ru.yoomoney.sdk.auth.passport.adapter.item.SocialAccountListItem;
import ru.yoomoney.sdk.auth.passport.adapter.item.SocialAccountResourceManager;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.socialAccounts.sberId.SberIdActivity;
import ru.yoomoney.sdk.auth.socialAccounts.vkId.VkIdActivity;
import ru.yoomoney.sdk.auth.support.EmailTechnicalSupportDialog;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.auth.utils.PaddingItemDecoration;
import ru.yoomoney.sdk.auth.utils.PicassoExtensionsKt;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.auth.utils.SberIdUtilsKt;
import ru.yoomoney.sdk.gui.dialog.YmAlertDialog;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.gui.widget.TopBarDefault;
import ru.yoomoney.sdk.gui.widget.headline.HeadlineSecondaryLargeView;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0081\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u001a\b\u0000\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\b\u0010O\u001a\u00020PH\u0014J\u0012\u0010Q\u001a\u00020P2\b\u0010R\u001a\u0004\u0018\u00010SH\u0002J&\u0010T\u001a\u0004\u0018\u00010U2\u0006\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010Y2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0016J\b\u0010\\\u001a\u00020PH\u0016J\b\u0010]\u001a\u00020PH\u0016J\u001a\u0010^\u001a\u00020P2\u0006\u0010_\u001a\u00020U2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0016J\u0012\u0010`\u001a\u00020P2\b\u0010a\u001a\u0004\u0018\u00010bH\u0002J\u0010\u0010c\u001a\u00020P2\u0006\u0010d\u001a\u00020eH\u0002J\u0012\u0010f\u001a\u00020P2\b\u0010a\u001a\u0004\u0018\u00010gH\u0002J\b\u0010h\u001a\u00020PH\u0002J\u0010\u0010i\u001a\u00020P2\u0006\u0010j\u001a\u00020kH\u0002J\u0010\u0010l\u001a\u00020P2\u0006\u0010m\u001a\u00020nH\u0002J\u0010\u0010o\u001a\u00020P2\u0006\u0010p\u001a\u00020JH\u0002J\b\u0010q\u001a\u00020PH\u0002J\u0010\u0010r\u001a\u00020P2\u0006\u0010j\u001a\u00020HH\u0002J\u0010\u0010s\u001a\u00020P2\u0006\u0010m\u001a\u00020nH\u0002J\u0010\u0010t\u001a\u00020P2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010u\u001a\u00020P2\u000e\u0010v\u001a\n\u0012\u0004\u0012\u00020x\u0018\u00010wH\u0002J\u0016\u0010y\u001a\u00020P*\u00020z2\b\b\u0001\u0010{\u001a\u00020|H\u0002R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001f\u001a\u0004\u0018\u00010 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0018\u001a\u0004\b!\u0010\"R\u001d\u0010$\u001a\u0004\u0018\u00010 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0018\u001a\u0004\b%\u0010\"R\u001b\u0010'\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0018\u001a\u0004\b'\u0010)R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001d\u0010-\u001a\u0004\u0018\u00010.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u0018\u001a\u0004\b/\u00100R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u00104\u001a\u0010\u0012\f\u0012\n 7*\u0004\u0018\u0001060605X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u00108\u001a\u0010\u0012\f\u0012\n 7*\u0004\u0018\u0001060605X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u000e\u0010;\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010=\u001a\u0004\u0018\u00010>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010\u0018\u001a\u0004\b?\u0010@R\u0014\u0010B\u001a\u00020C8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER1\u0010F\u001a\u0018\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020J0Gj\u0002`K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010\u0018\u001a\u0004\bL\u0010MR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006}"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfileFragment;", "Lru/yoomoney/sdk/auth/base/BaseFragment;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "config", "Lru/yoomoney/sdk/auth/Config;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "remoteConfig", "Lru/yoomoney/sdk/auth/RemoteConfig;", "(Landroidx/lifecycle/ViewModelProvider$Factory;Lru/yoomoney/sdk/auth/Config;Lru/yoomoney/sdk/auth/router/Router;Lru/yoomoney/sdk/auth/router/ProcessMapper;Lru/yoomoney/sdk/auth/utils/ResourceMapper;Lru/yoomoney/sdk/auth/ResultData;Lru/yoomoney/sdk/auth/RemoteConfig;)V", "_binding", "Lru/yoomoney/sdk/auth/databinding/AuthPassportProfileBinding;", "account", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "getAccount", "()Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "account$delegate", "Lkotlin/Lazy;", "avatarLoaderTarget", "ru/yoomoney/sdk/auth/passport/PassportProfileFragment$avatarLoaderTarget$1", "Lru/yoomoney/sdk/auth/passport/PassportProfileFragment$avatarLoaderTarget$1;", "binding", "getBinding", "()Lru/yoomoney/sdk/auth/databinding/AuthPassportProfileBinding;", "holder", "Landroid/graphics/drawable/Drawable;", "getHolder", "()Landroid/graphics/drawable/Drawable;", "holder$delegate", "holderBackground", "getHolderBackground", "holderBackground$delegate", "isEmailProcess", "", "()Z", "isEmailProcess$delegate", "getProcessMapper", "()Lru/yoomoney/sdk/auth/router/ProcessMapper;", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "processType$delegate", "getResourceMapper", "()Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "resultSberIdActivityLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "resultVkIdActivityLauncher", "getRouter", "()Lru/yoomoney/sdk/auth/router/Router;", "socialAccountListAdapter", "Lru/yoomoney/sdk/auth/passport/adapter/SocialAccountListAdapter;", "successMessage", "", "getSuccessMessage", "()Ljava/lang/String;", "successMessage$delegate", "topBar", "Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "getTopBar", "()Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;", "Lru/yoomoney/sdk/auth/passport/PassportProfileViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "back", "", "finishWithCancel", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onStop", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "openSbol", "oauthCodeParameters", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/SberOauthCodeParameters;", "openSocialAccountService", "process", "Lru/yoomoney/sdk/auth/api/account/model/ConnectSocialAccountEnterOAuthCode;", "openVk", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/VkOauthCodeParameters;", "retry", "setupErrorView", "state", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State$Error;", "showBindSuccessDialog", "serviceProvider", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "showEffect", "effect", "showErrorMessage", "showState", "showUnbindSocialAccountDialog", "updateContentView", "updateSocialAccounts", "socialAccounts", "", "Lru/yoomoney/sdk/auth/api/account/model/SocialAccount;", "replaceValueIdForTest", "Lru/yoomoney/sdk/auth/ui/FormSelectView;", "id", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PassportProfileFragment extends BaseFragment {

    @Nullable
    private AuthPassportProfileBinding _binding;

    /* JADX INFO: renamed from: account$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy account;

    @NotNull
    private final PassportProfileFragment$avatarLoaderTarget$1 avatarLoaderTarget;

    @NotNull
    private final Config config;

    /* JADX INFO: renamed from: holder$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy holder;

    /* JADX INFO: renamed from: holderBackground$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy holderBackground;

    /* JADX INFO: renamed from: isEmailProcess$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isEmailProcess;

    @NotNull
    private final ProcessMapper processMapper;

    /* JADX INFO: renamed from: processType$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy processType;

    @NotNull
    private final RemoteConfig remoteConfig;

    @NotNull
    private final ResourceMapper resourceMapper;

    @NotNull
    private final ResultData resultData;

    @NotNull
    private final ActivityResultLauncher<Intent> resultSberIdActivityLauncher;

    @NotNull
    private final ActivityResultLauncher<Intent> resultVkIdActivityLauncher;

    @NotNull
    private final Router router;

    @NotNull
    private final SocialAccountListAdapter socialAccountListAdapter;

    /* JADX INFO: renamed from: successMessage$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy successMessage;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @NotNull
    private final ViewModelProvider.Factory viewModelFactory;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OauthServiceProvider.values().length];
            iArr[OauthServiceProvider.SBER.ordinal()] = 1;
            iArr[OauthServiceProvider.VK.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C26543a extends Lambda implements Function0<UserAccount> {
        public C26543a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = PassportProfileFragment.this.getArguments();
            if (arguments != null) {
                return PassportProfileFragmentArgs.fromBundle(arguments).getAccount();
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$b */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C26544b extends Lambda implements Function0<Drawable> {
        public C26544b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Drawable drawableM875b = AppCompatResources.m875b(PassportProfileFragment.this.requireContext(), C26106R.drawable.auth_ic_contact_l);
            if (drawableM875b == null) {
                return null;
            }
            ColorScheme colorScheme = ColorScheme.INSTANCE;
            Context contextRequireContext = PassportProfileFragment.this.requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext()");
            return DrawableExtensions.m166259a(drawableM875b, colorScheme.getFadeTintColor(contextRequireContext));
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$c */
    public static final class C26545c extends Lambda implements Function0<Drawable> {
        public C26545c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Drawable drawableM875b = AppCompatResources.m875b(PassportProfileFragment.this.requireContext(), C26106R.drawable.ic_round_mask);
            if (drawableM875b == null) {
                return null;
            }
            ColorScheme colorScheme = ColorScheme.INSTANCE;
            Context contextRequireContext = PassportProfileFragment.this.requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext()");
            return DrawableExtensions.m166259a(drawableM875b, colorScheme.getGhostFadeColor(contextRequireContext));
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$d */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26546d extends Lambda implements Function0<Boolean> {
        public C26546d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(PassportProfileFragment.this.config.getProcessType() == Config.ProcessType.EMAIL);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$e */
    /* JADX INFO: loaded from: classes.dex */
    public /* synthetic */ class C26547e extends FunctionReferenceImpl implements Function1<PassportProfile.State, Unit> {
        public C26547e(Object obj) {
            super(1, obj, PassportProfileFragment.class, "showState", "showState(Lru/yoomoney/sdk/auth/passport/PassportProfile$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            PassportProfile.State p2 = (PassportProfile.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((PassportProfileFragment) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$f */
    /* JADX INFO: loaded from: classes3.dex */
    public /* synthetic */ class C26548f extends FunctionReferenceImpl implements Function1<PassportProfile.Effect, Unit> {
        public C26548f(Object obj) {
            super(1, obj, PassportProfileFragment.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            PassportProfile.Effect p2 = (PassportProfile.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((PassportProfileFragment) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$g */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C26549g extends Lambda implements Function1<Throwable, Unit> {
        public C26549g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            PassportProfileFragment.this.showErrorMessage();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$h */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C26550h extends Lambda implements Function0<ProcessType> {
        public C26550h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int processTypeCode = PassportProfileFragmentArgs.fromBundle(PassportProfileFragment.this.requireArguments()).getProcessTypeCode();
            if (processTypeCode > 0) {
                return ProcessType.values()[processTypeCode];
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$i */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C26551i extends Lambda implements Function0<Unit> {
        public C26551i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            PassportProfileFragment.this.retry();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$j */
    public static final class C26552j extends Lambda implements Function2<OauthServiceProvider, Boolean, Unit> {
        public C26552j() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            RuntimeViewModel viewModel;
            Object startBindingSocialAccount;
            OauthServiceProvider service = (OauthServiceProvider) obj;
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            Intrinsics.m151744j(service, "service");
            if (zBooleanValue) {
                viewModel = PassportProfileFragment.this.getViewModel();
                startBindingSocialAccount = new PassportProfile.Action.StartUnbindSocialAccount(service);
            } else {
                viewModel = PassportProfileFragment.this.getViewModel();
                startBindingSocialAccount = new PassportProfile.Action.StartBindingSocialAccount(service);
            }
            viewModel.m167267j(startBindingSocialAccount);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$k */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C26553k extends Lambda implements Function0<String> {
        public C26553k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PassportProfileFragmentArgs.fromBundle(PassportProfileFragment.this.requireArguments()).getSuccessMessage();
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$l */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26554l extends Lambda implements Function0<ViewModelProvider.Factory> {
        public C26554l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PassportProfileFragment.this.viewModelFactory;
        }
    }

    /* JADX WARN: Type inference failed for: r2v15, types: [ru.yoomoney.sdk.auth.passport.PassportProfileFragment$avatarLoaderTarget$1] */
    public PassportProfileFragment(@NotNull ViewModelProvider.Factory viewModelFactory, @NotNull Config config, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper, @NotNull ResultData resultData, @NotNull RemoteConfig remoteConfig) {
        Intrinsics.m151744j(viewModelFactory, "viewModelFactory");
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        Intrinsics.m151744j(resultData, "resultData");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        this.viewModelFactory = viewModelFactory;
        this.config = config;
        this.router = router;
        this.processMapper = processMapper;
        this.resourceMapper = resourceMapper;
        this.resultData = resultData;
        this.remoteConfig = remoteConfig;
        C26554l c26554l = new C26554l();
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(RuntimeViewModel.class), new Function0<ViewModelStore>() { // from class: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return C26121a.m166004a(lazyA, "owner.viewModelStore");
            }
        }, new Function0<CreationExtras>() { // from class: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$special$$inlined$viewModels$default$4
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
        }, c26554l);
        this.holderBackground = LazyKt.m150666b(new C26545c());
        this.holder = LazyKt.m150666b(new C26544b());
        this.account = LazyKt.m150666b(new C26543a());
        this.processType = LazyKt.m150666b(new C26550h());
        this.isEmailProcess = LazyKt.m150666b(new C26546d());
        this.successMessage = LazyKt.m150666b(new C26553k());
        this.avatarLoaderTarget = new Target() { // from class: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$avatarLoaderTarget$1
            @Override // com.squareup.picasso.Target
            public void onBitmapFailed(@NotNull Exception e3, @Nullable Drawable errorDrawable) {
                Intrinsics.m151744j(e3, "e");
                ImageView imageView = this.this$0.getBinding().avatar;
                PassportProfileFragment passportProfileFragment = this.this$0;
                imageView.setBackground(passportProfileFragment.getHolderBackground());
                imageView.setImageDrawable(passportProfileFragment.getHolder());
            }

            @Override // com.squareup.picasso.Target
            public void onBitmapLoaded(@NotNull Bitmap bitmap, @NotNull Picasso.LoadedFrom from) {
                Intrinsics.m151744j(bitmap, "bitmap");
                Intrinsics.m151744j(from, "from");
                ImageView imageView = this.this$0.getBinding().avatar;
                imageView.setBackground(this.this$0.getHolderBackground());
                imageView.setImageDrawable(new BitmapDrawable(imageView.getResources(), bitmap));
            }

            @Override // com.squareup.picasso.Target
            public void onPrepareLoad(@Nullable Drawable placeHolderDrawable) {
                ImageView imageView = this.this$0.getBinding().avatar;
                PassportProfileFragment passportProfileFragment = this.this$0;
                imageView.setBackground(passportProfileFragment.getHolderBackground());
                imageView.setImageDrawable(passportProfileFragment.getHolder());
            }
        };
        this.socialAccountListAdapter = new SocialAccountListAdapter(new C26552j());
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: ru.yoomoney.sdk.auth.passport.c
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                PassportProfileFragment.m168802resultSberIdActivityLauncher$lambda0(this.f189122b, (ActivityResult) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult, "registerForActivityResul…)\n            }\n        }");
        this.resultSberIdActivityLauncher = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: ru.yoomoney.sdk.auth.passport.d
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                PassportProfileFragment.m168803resultVkIdActivityLauncher$lambda1(this.f189167b, (ActivityResult) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult2, "registerForActivityResul…)\n            }\n        }");
        this.resultVkIdActivityLauncher = activityResultLauncherRegisterForActivityResult2;
    }

    private final void finishWithCancel(Failure failure) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(0, failure != null ? new Intent().putExtra(YooMoneyAuth.KEY_FAILURE, failure) : null);
            activity.finish();
        }
    }

    private final UserAccount getAccount() {
        return (UserAccount) this.account.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthPassportProfileBinding getBinding() {
        AuthPassportProfileBinding authPassportProfileBinding = this._binding;
        Intrinsics.m151741g(authPassportProfileBinding);
        return authPassportProfileBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Drawable getHolder() {
        return (Drawable) this.holder.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Drawable getHolderBackground() {
        return (Drawable) this.holderBackground.getValue();
    }

    private final ProcessType getProcessType() {
        return (ProcessType) this.processType.getValue();
    }

    private final String getSuccessMessage() {
        return (String) this.successMessage.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RuntimeViewModel<PassportProfile.State, PassportProfile.Action, PassportProfile.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    private final boolean isEmailProcess() {
        return ((Boolean) this.isEmailProcess.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewCreated$lambda-3$lambda-2, reason: not valid java name */
    public static final void m168798onViewCreated$lambda3$lambda2(PassportProfileFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(PassportProfile.Action.ChangeEmail.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewCreated$lambda-5$lambda-4, reason: not valid java name */
    public static final void m168799onViewCreated$lambda5$lambda4(PassportProfileFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(PassportProfile.Action.ChangePhone.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewCreated$lambda-7$lambda-6, reason: not valid java name */
    public static final void m168800onViewCreated$lambda7$lambda6(PassportProfileFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(PassportProfile.Action.ChangeName.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewCreated$lambda-9$lambda-8, reason: not valid java name */
    public static final void m168801onViewCreated$lambda9$lambda8(PassportProfileFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(PassportProfile.Action.ChangePassword.INSTANCE);
    }

    private final void openSbol(SberOauthCodeParameters oauthCodeParameters) {
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        String sberIdReturnUrl = SberIdUtilsKt.getSberIdReturnUrl(contextRequireContext);
        if (oauthCodeParameters == null || sberIdReturnUrl == null) {
            showErrorMessage();
            return;
        }
        SberIdActivity.Companion companion = SberIdActivity.INSTANCE;
        Context contextRequireContext2 = requireContext();
        Intrinsics.m151743i(contextRequireContext2, "requireContext()");
        this.resultSberIdActivityLauncher.m420a(companion.createIntent(contextRequireContext2, this.config, oauthCodeParameters, sberIdReturnUrl, this.remoteConfig.getOpenSberIdDialogText()));
    }

    private final void openSocialAccountService(ConnectSocialAccountEnterOAuthCode process) {
        int i3 = WhenMappings.$EnumSwitchMapping$0[process.getOauthService().ordinal()];
        if (i3 == 1) {
            OauthCodeParameters oauthCodeParameters = process.getOauthCodeParameters();
            openSbol(oauthCodeParameters instanceof SberOauthCodeParameters ? (SberOauthCodeParameters) oauthCodeParameters : null);
        } else {
            if (i3 != 2) {
                return;
            }
            OauthCodeParameters oauthCodeParameters2 = process.getOauthCodeParameters();
            openVk(oauthCodeParameters2 instanceof VkOauthCodeParameters ? (VkOauthCodeParameters) oauthCodeParameters2 : null);
        }
    }

    private final void openVk(VkOauthCodeParameters oauthCodeParameters) {
        if (oauthCodeParameters == null) {
            showErrorMessage();
            return;
        }
        VkIdActivity.Companion companion = VkIdActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        this.resultVkIdActivityLauncher.m420a(companion.createIntent(contextRequireContext, this.config));
    }

    private final void replaceValueIdForTest(FormSelectView formSelectView, @IdRes int i3) {
        formSelectView.findViewById(C26106R.id.value).setId(i3);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.m26177p(formSelectView);
        constraintSet.m26180s(C26106R.id.arrow, 3, i3, 3);
        constraintSet.m26180s(C26106R.id.arrow, 4, i3, 4);
        constraintSet.m26171i(formSelectView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: resultSberIdActivityLauncher$lambda-0, reason: not valid java name */
    public static final void m168802resultSberIdActivityLauncher$lambda0(PassportProfileFragment this$0, ActivityResult activityResult) {
        Intrinsics.m151744j(this$0, "this$0");
        Intent intentM409c = activityResult.m409c();
        Uri data = intentM409c != null ? intentM409c.getData() : null;
        if (activityResult.m410d() != -1 || data == null) {
            this$0.getViewModel().m167267j(PassportProfile.Action.CancelBinding.INSTANCE);
            return;
        }
        RuntimeViewModel<PassportProfile.State, PassportProfile.Action, PassportProfile.Effect> viewModel = this$0.getViewModel();
        Context contextRequireContext = this$0.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        viewModel.m167267j(new PassportProfile.Action.HandleBindSberIdResponse(data, SberIdUtilsKt.getSberIdReturnUrl(contextRequireContext)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: resultVkIdActivityLauncher$lambda-1, reason: not valid java name */
    public static final void m168803resultVkIdActivityLauncher$lambda1(PassportProfileFragment this$0, ActivityResult activityResult) {
        Intrinsics.m151744j(this$0, "this$0");
        if (activityResult.m410d() != -1) {
            this$0.getViewModel().m167267j(PassportProfile.Action.CancelBinding.INSTANCE);
            return;
        }
        Intent intentM409c = activityResult.m409c();
        String stringExtra = intentM409c != null ? intentM409c.getStringExtra(VkIdActivity.EXTRA_VK_ID_SILENT_TOKEN) : null;
        Intent intentM409c2 = activityResult.m409c();
        String stringExtra2 = intentM409c2 != null ? intentM409c2.getStringExtra(VkIdActivity.EXTRA_VK_ID_UUID) : null;
        String string = this$0.getString(C26106R.string.vk_external_oauth_redirect_url);
        Intrinsics.m151743i(string, "getString(R.string.vk_external_oauth_redirect_url)");
        this$0.getViewModel().m167267j(new PassportProfile.Action.HandleBindVkIdResponse(stringExtra, stringExtra2, string));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retry() {
        RuntimeViewModel<PassportProfile.State, PassportProfile.Action, PassportProfile.Effect> viewModel;
        Object init;
        if (isEmailProcess()) {
            viewModel = getViewModel();
            String accessToken = this.config.getAccessToken();
            Intrinsics.m151741g(accessToken);
            init = new PassportProfile.Action.InitEmailProcess(accessToken);
        } else {
            viewModel = getViewModel();
            String accessToken2 = this.config.getAccessToken();
            Intrinsics.m151741g(accessToken2);
            init = new PassportProfile.Action.Init(accessToken2);
        }
        viewModel.m167267j(init);
    }

    private final void setupErrorView(PassportProfile.State.Error state) {
        EmptyStateLargeView emptyStateLargeView = getBinding().errorContainer;
        emptyStateLargeView.setIcon(AppCompatResources.m875b(requireContext(), C26106R.drawable.ic_close_m));
        emptyStateLargeView.setAction(getString(C26106R.string.auth_action_try_again));
        emptyStateLargeView.setSubtitle(getResourceMapper().map(state.getFailure()));
        emptyStateLargeView.setActionListener(new C26551i());
    }

    private final void showBindSuccessDialog(OauthServiceProvider serviceProvider) {
        String string = getString(C26106R.string.auth_social_account_binding_success_dialog_title, getResourceMapper().mapServiceProviderToStringName(serviceProvider));
        Intrinsics.m151743i(string, "getString(\n            R…erviceProvider)\n        )");
        SocialAccountBindingDialog.Companion companion = SocialAccountBindingDialog.INSTANCE;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager, "childFragmentManager");
        String sberIdBoundSuccessText = this.remoteConfig.getSberIdBoundSuccessText();
        if (sberIdBoundSuccessText != null) {
            string = sberIdBoundSuccessText;
        }
        String string2 = getString(C26106R.string.auth_social_account_binding_success_dialog_action);
        Intrinsics.m151743i(string2, "getString(R.string.auth_…ng_success_dialog_action)");
        companion.show(childFragmentManager, string, string2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(PassportProfile.Effect effect) {
        AlertDialog alertDialogCreate;
        YmAlertDialog.DialogListener dialogListener;
        if (effect instanceof PassportProfile.Effect.ShowNextStep) {
            BaseFragment.navigate$auth_release$default(this, ((PassportProfile.Effect.ShowNextStep) effect).getProcess(), null, 2, null);
            return;
        }
        if (effect instanceof PassportProfile.Effect.ShowFailure) {
            PassportProfile.Effect.ShowFailure showFailure = (PassportProfile.Effect.ShowFailure) effect;
            if (!(showFailure.getFailure() instanceof FeatureFailure) || !(((FeatureFailure) showFailure.getFailure()).getError() instanceof ErrorContactTechnicalSupport)) {
                LinearLayout linearLayout = getBinding().parent;
                Intrinsics.m151743i(linearLayout, "binding.parent");
                CoreFragmentExtensions.noticeError(linearLayout, getResourceMapper().map(showFailure.getFailure()));
                return;
            } else {
                EmailTechnicalSupportDialog.Companion companion = EmailTechnicalSupportDialog.INSTANCE;
                FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.m151743i(childFragmentManager, "childFragmentManager");
                companion.show(childFragmentManager, getResourceMapper().map(showFailure.getFailure()), this.config.getSupportEmail());
                return;
            }
        }
        if (effect instanceof PassportProfile.Effect.ShowChangeEmailConfirmDialog) {
            YmAlertDialog.DialogContent dialogContent = new YmAlertDialog.DialogContent(getString(C26106R.string.auth_change_email_confirmation_dialog_title), getString(C26106R.string.auth_change_email_confirmation_dialog_text), getString(C26106R.string.auth_change_email_confirmation_dialog_accept), getString(C26106R.string.auth_change_email_confirmation_dialog_decline), false, false, 48, null);
            AlertDialog.Companion companion2 = AlertDialog.INSTANCE;
            FragmentManager childFragmentManager2 = getChildFragmentManager();
            Intrinsics.m151743i(childFragmentManager2, "childFragmentManager");
            alertDialogCreate = companion2.create(childFragmentManager2, dialogContent);
            dialogListener = new YmAlertDialog.DialogListener() { // from class: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$showEffect$1$1
                @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
                public void onDismiss() {
                    YmAlertDialog.DialogListener.DefaultImpls.m166174a(this);
                }

                @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
                public void onNegativeClick() {
                    YmAlertDialog.DialogListener.DefaultImpls.m166175b(this);
                }

                @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
                public void onPositiveClick() {
                    this.this$0.getViewModel().m167267j(PassportProfile.Action.ConfirmChangeEmail.INSTANCE);
                }
            };
        } else if (effect instanceof PassportProfile.Effect.ShowChangePasswordConfirmDialog) {
            YmAlertDialog.DialogContent dialogContent2 = new YmAlertDialog.DialogContent(getString(C26106R.string.auth_change_password_confirmation_dialog_title), getString(C26106R.string.auth_change_password_confirmation_dialog_text), getString(C26106R.string.auth_change_password_confirmation_dialog_accept), getString(C26106R.string.auth_change_password_confirmation_dialog_decline), false, false, 48, null);
            AlertDialog.Companion companion3 = AlertDialog.INSTANCE;
            FragmentManager childFragmentManager3 = getChildFragmentManager();
            Intrinsics.m151743i(childFragmentManager3, "childFragmentManager");
            alertDialogCreate = companion3.create(childFragmentManager3, dialogContent2);
            dialogListener = new YmAlertDialog.DialogListener() { // from class: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$showEffect$2$1
                @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
                public void onDismiss() {
                    YmAlertDialog.DialogListener.DefaultImpls.m166174a(this);
                }

                @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
                public void onNegativeClick() {
                    YmAlertDialog.DialogListener.DefaultImpls.m166175b(this);
                }

                @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
                public void onPositiveClick() {
                    this.this$0.getViewModel().m167267j(PassportProfile.Action.ConfirmChangePassword.INSTANCE);
                }
            };
        } else {
            if (!(effect instanceof PassportProfile.Effect.ShowChangePhoneConfirmDialog)) {
                if (effect instanceof PassportProfile.Effect.ShowChangePhoneSuccessDialog) {
                    ChangePhoneSuccessDialog.Companion companion4 = ChangePhoneSuccessDialog.INSTANCE;
                    FragmentManager childFragmentManager4 = getChildFragmentManager();
                    Intrinsics.m151743i(childFragmentManager4, "childFragmentManager");
                    companion4.show(childFragmentManager4, ((PassportProfile.Effect.ShowChangePhoneSuccessDialog) effect).getPhone());
                    return;
                }
                if (effect instanceof PassportProfile.Effect.ChangeName) {
                    FragmentKt.m39021a(this).m38629S(C26106R.id.nicknameFragment, BundleKt.m27422b(TuplesKt.m150704a("nickname", ((PassportProfile.Effect.ChangeName) effect).getName())), getNavOptions());
                    return;
                }
                if (effect instanceof PassportProfile.Effect.ShowSuccessMessage) {
                    LinearLayout linearLayout2 = getBinding().parent;
                    Intrinsics.m151743i(linearLayout2, "binding.parent");
                    CoreFragmentExtensions.noticeSuccess(linearLayout2, ((PassportProfile.Effect.ShowSuccessMessage) effect).getMessage());
                    return;
                }
                if (effect instanceof PassportProfile.Effect.ShowChangeEmailSuccessDialog) {
                    ChangeEmailSuccessDialog.Companion companion5 = ChangeEmailSuccessDialog.INSTANCE;
                    FragmentManager childFragmentManager5 = getChildFragmentManager();
                    Intrinsics.m151743i(childFragmentManager5, "childFragmentManager");
                    PassportProfile.Effect.ShowChangeEmailSuccessDialog showChangeEmailSuccessDialog = (PassportProfile.Effect.ShowChangeEmailSuccessDialog) effect;
                    companion5.show(childFragmentManager5, showChangeEmailSuccessDialog.getEmail(), showChangeEmailSuccessDialog.getUserHadEmail(), showChangeEmailSuccessDialog.getMarketingAccepted());
                    return;
                }
                if (effect instanceof PassportProfile.Effect.OpenSocialAccountService) {
                    openSocialAccountService(((PassportProfile.Effect.OpenSocialAccountService) effect).getProcess());
                    return;
                }
                if (effect instanceof PassportProfile.Effect.ShowBindSuccessDialog) {
                    showBindSuccessDialog(((PassportProfile.Effect.ShowBindSuccessDialog) effect).getProvider());
                    return;
                }
                if (!(effect instanceof PassportProfile.Effect.ShowBindErrorDialog)) {
                    if (effect instanceof PassportProfile.Effect.ShowUnbindSocialAccountDialog) {
                        showUnbindSocialAccountDialog(((PassportProfile.Effect.ShowUnbindSocialAccountDialog) effect).getServiceProvider());
                        return;
                    } else {
                        if (effect instanceof PassportProfile.Effect.FinishWithCancel) {
                            finishWithCancel(((PassportProfile.Effect.FinishWithCancel) effect).getFailure());
                            return;
                        }
                        return;
                    }
                }
                SocialAccountBindingDialog.Companion companion6 = SocialAccountBindingDialog.INSTANCE;
                FragmentManager childFragmentManager6 = getChildFragmentManager();
                Intrinsics.m151743i(childFragmentManager6, "childFragmentManager");
                String map = getResourceMapper().map(((PassportProfile.Effect.ShowBindErrorDialog) effect).getFailure());
                String string = getString(C26106R.string.auth_social_account_binding_error_dialog_action);
                Intrinsics.m151743i(string, "getString(R.string.auth_…ding_error_dialog_action)");
                companion6.show(childFragmentManager6, map, string);
                return;
            }
            YmAlertDialog.DialogContent dialogContent3 = new YmAlertDialog.DialogContent(getString(C26106R.string.auth_change_phone_confirmation_dialog_title), getString(C26106R.string.auth_change_phone_confirmation_dialog_text), getString(C26106R.string.auth_change_phone_confirmation_dialog_accept), getString(C26106R.string.auth_change_phone_confirmation_dialog_decline), false, false, 48, null);
            AlertDialog.Companion companion7 = AlertDialog.INSTANCE;
            FragmentManager childFragmentManager7 = getChildFragmentManager();
            Intrinsics.m151743i(childFragmentManager7, "childFragmentManager");
            alertDialogCreate = companion7.create(childFragmentManager7, dialogContent3);
            dialogListener = new YmAlertDialog.DialogListener() { // from class: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$showEffect$3$1
                @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
                public void onDismiss() {
                    YmAlertDialog.DialogListener.DefaultImpls.m166174a(this);
                }

                @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
                public void onNegativeClick() {
                    YmAlertDialog.DialogListener.DefaultImpls.m166175b(this);
                }

                @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
                public void onPositiveClick() {
                    this.this$0.getViewModel().m167267j(PassportProfile.Action.ConfirmChangePhone.INSTANCE);
                }
            };
        }
        alertDialogCreate.attachListener(dialogListener);
        FragmentManager childFragmentManager8 = getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager8, "childFragmentManager");
        alertDialogCreate.show(childFragmentManager8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorMessage() {
        LinearLayout linearLayout = getBinding().parent;
        Intrinsics.m151743i(linearLayout, "binding.parent");
        String string = getString(C26106R.string.auth_default_error);
        Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
        CoreFragmentExtensions.noticeError(linearLayout, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(PassportProfile.State state) {
        if (!(state instanceof PassportProfile.State.Init)) {
            if (!(state instanceof PassportProfile.State.Loading ? true : state instanceof PassportProfile.State.BindingProcess)) {
                if (state instanceof PassportProfile.State.Content) {
                    PassportProfile.State.Content content = (PassportProfile.State.Content) state;
                    this.resultData.setUserHasEmail(content.getAccount().getEmail().getTitle() != null);
                    updateContentView(content.getAccount());
                    getBinding().stateFlipper.m166350b();
                    return;
                }
                if (state instanceof PassportProfile.State.Error) {
                    setupErrorView((PassportProfile.State.Error) state);
                    getBinding().stateFlipper.m166352d();
                    return;
                }
                return;
            }
        }
        getBinding().stateFlipper.m166353e();
    }

    private final void showUnbindSocialAccountDialog(final OauthServiceProvider serviceProvider) {
        String string;
        if (serviceProvider != OauthServiceProvider.SBER || this.remoteConfig.getSberIdUnboundDialogText() == null) {
            string = getString(C26106R.string.auth_unbind_social_account_dialog_title, getResourceMapper().mapServiceProviderToStringName(serviceProvider));
            Intrinsics.m151743i(string, "{\n                getStr…          )\n            }");
        } else {
            string = this.remoteConfig.getSberIdUnboundDialogText();
        }
        YmAlertDialog.DialogContent dialogContent = new YmAlertDialog.DialogContent(string, getString(C26106R.string.auth_unbind_social_account_dialog_message), getString(C26106R.string.auth_unbind_social_account_dialog_action_positive), getString(C26106R.string.auth_unbind_social_account_dialog_action_negative), true, false, 32, null);
        AlertDialog.Companion companion = AlertDialog.INSTANCE;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager, "childFragmentManager");
        AlertDialog alertDialogCreate = companion.create(childFragmentManager, dialogContent);
        alertDialogCreate.attachListener(new YmAlertDialog.DialogListener() { // from class: ru.yoomoney.sdk.auth.passport.PassportProfileFragment$showUnbindSocialAccountDialog$1$1
            @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
            public void onDismiss() {
                YmAlertDialog.DialogListener.DefaultImpls.m166174a(this);
            }

            @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
            public void onNegativeClick() {
                YmAlertDialog.DialogListener.DefaultImpls.m166175b(this);
            }

            @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
            public void onPositiveClick() {
                this.this$0.getViewModel().m167267j(new PassportProfile.Action.UnbindSocialAccount(serviceProvider));
            }
        });
        FragmentManager childFragmentManager2 = getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager2, "childFragmentManager");
        alertDialogCreate.show(childFragmentManager2);
    }

    private final void updateContentView(UserAccount account) {
        String title;
        String title2;
        String title3;
        String title4;
        String title5 = account.getEmail().getTitle();
        if (title5 != null) {
            getBinding().email.setValue(title5);
        }
        String title6 = account.getDisplayName().getTitle();
        if (title6 != null) {
            getBinding().name.setValue(title6);
        }
        String title7 = account.getPhone().getTitle();
        if (title7 != null) {
            getBinding().phone.setValue(title7);
        }
        getBinding().email.setEnabled(account.getEmail().getModifiable());
        getBinding().name.setEnabled(account.getDisplayName().getModifiable());
        getBinding().phone.setEnabled(account.getPhone().getModifiable());
        FormSelectView formSelectView = getBinding().phone;
        Intrinsics.m151743i(formSelectView, "binding.phone");
        formSelectView.setVisibility((account.getPhone().getModifiable() || !((title4 = account.getPhone().getTitle()) == null || StringsKt.m158041n0(title4))) ? 0 : 8);
        FormSelectView formSelectView2 = getBinding().email;
        Intrinsics.m151743i(formSelectView2, "binding.email");
        formSelectView2.setVisibility((account.getEmail().getModifiable() || !((title3 = account.getEmail().getTitle()) == null || StringsKt.m158041n0(title3))) ? 0 : 8);
        FormSelectView formSelectView3 = getBinding().name;
        Intrinsics.m151743i(formSelectView3, "binding.name");
        formSelectView3.setVisibility((account.getDisplayName().getModifiable() || !((title2 = account.getDisplayName().getTitle()) == null || StringsKt.m158041n0(title2))) ? 0 : 8);
        FormSelectView formSelectView4 = getBinding().phone;
        Intrinsics.m151743i(formSelectView4, "binding.phone");
        formSelectView4.setVisibility((account.getPhone().getModifiable() || !((title = account.getPhone().getTitle()) == null || StringsKt.m158041n0(title))) ? 0 : 8);
        HeadlineSecondaryLargeView headlineSecondaryLargeView = getBinding().security;
        Intrinsics.m151743i(headlineSecondaryLargeView, "binding.security");
        headlineSecondaryLargeView.setVisibility(account.getPassword().getModifiable() ? 0 : 8);
        FormSelectView formSelectView5 = getBinding().password;
        Intrinsics.m151743i(formSelectView5, "binding.password");
        formSelectView5.setVisibility(account.getPassword().getModifiable() ? 0 : 8);
        updateSocialAccounts(account.getSocialAccounts());
        Picasso picassoM119592h = Picasso.m119592h();
        String url = account.getAvatar().getUrl();
        if (url == null) {
            url = "";
        }
        RequestCreator requestCreatorM119600j = picassoM119592h.m119600j(Uri.parse(url));
        Intrinsics.m151743i(requestCreatorM119600j, "get().load(Uri.parse(account.avatar.url ?: \"\"))");
        PicassoExtensionsKt.cropToCircle(requestCreatorM119600j).m119635f(this.avatarLoaderTarget);
    }

    private final void updateSocialAccounts(List<SocialAccount> socialAccounts) {
        List<SocialAccountListItem> listCreateList = SocialAccountResourceManager.INSTANCE.createList(socialAccounts);
        RecyclerView recyclerView = getBinding().socialAccountRecyclerView;
        Context context = recyclerView.getContext();
        Intrinsics.m151743i(context, "context");
        recyclerView.addItemDecoration(new PaddingItemDecoration(context, recyclerView.getResources().getDimensionPixelSize(R.dimen.f189834m), 0, 4, null));
        SocialAccountListAdapter socialAccountListAdapter = this.socialAccountListAdapter;
        socialAccountListAdapter.submitList(listCreateList);
        recyclerView.setAdapter(socialAccountListAdapter);
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment
    public void back() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (!this.resultData.getUserAccountWasUpdated()) {
                getViewModel().m167267j(PassportProfile.Action.FinishWithCancel.INSTANCE);
            } else {
                activity.setResult(-1, new Intent().putExtra(YooMoneyAuth.KEY_USER_ACCOUNT, getAccount()));
                activity.finish();
            }
        }
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment
    @NotNull
    public ProcessMapper getProcessMapper() {
        return this.processMapper;
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment
    @NotNull
    public ResourceMapper getResourceMapper() {
        return this.resourceMapper;
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment
    @NotNull
    public Router getRouter() {
        return this.router;
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment
    @NotNull
    public TopBarDefault getTopBar() {
        ru.yoomoney.sdk.auth.p464ui.TopBarDefault topBarDefault = getBinding().appBar;
        Intrinsics.m151743i(topBarDefault, "binding.appBar");
        return topBarDefault;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        this._binding = AuthPassportProfileBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Picasso.m119592h().m119595c(this.avatarLoaderTarget);
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        RuntimeViewModel<PassportProfile.State, PassportProfile.Action, PassportProfile.Effect> viewModel;
        Object init;
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FormSelectView formSelectView = getBinding().email;
        formSelectView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.passport.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PassportProfileFragment.m168798onViewCreated$lambda3$lambda2(this.f189168b, view2);
            }
        });
        Intrinsics.m151743i(formSelectView, "");
        replaceValueIdForTest(formSelectView, C26106R.id.value_email);
        FormSelectView formSelectView2 = getBinding().phone;
        formSelectView2.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.passport.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PassportProfileFragment.m168799onViewCreated$lambda5$lambda4(this.f189169b, view2);
            }
        });
        Intrinsics.m151743i(formSelectView2, "");
        replaceValueIdForTest(formSelectView2, C26106R.id.value_phone);
        FormSelectView formSelectView3 = getBinding().name;
        formSelectView3.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.passport.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PassportProfileFragment.m168800onViewCreated$lambda7$lambda6(this.f189170b, view2);
            }
        });
        Intrinsics.m151743i(formSelectView3, "");
        replaceValueIdForTest(formSelectView3, C26106R.id.value_nickname);
        FormSelectView formSelectView4 = getBinding().password;
        formSelectView4.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.passport.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PassportProfileFragment.m168801onViewCreated$lambda9$lambda8(this.f189171b, view2);
            }
        });
        Intrinsics.m151743i(formSelectView4, "");
        replaceValueIdForTest(formSelectView4, C26106R.id.value_password);
        RuntimeViewModel<PassportProfile.State, PassportProfile.Action, PassportProfile.Effect> viewModel2 = getViewModel();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(viewModel2, viewLifecycleOwner, new C26547e(this), new C26548f(this), new C26549g());
        if (getAccount() != null) {
            if (getSuccessMessage() != null) {
                viewModel = getViewModel();
                UserAccount account = getAccount();
                if (account == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                String successMessage = getSuccessMessage();
                if (successMessage == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                init = new PassportProfile.Action.AccountWithMessage(account, successMessage);
            } else {
                this.resultData.setUserAccountWasUpdated(true);
                viewModel = getViewModel();
                UserAccount account2 = getAccount();
                if (account2 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                init = new PassportProfile.Action.AccountSuccess(account2, getProcessType());
            }
        } else {
            if (isEmailProcess()) {
                RuntimeViewModel<PassportProfile.State, PassportProfile.Action, PassportProfile.Effect> viewModel3 = getViewModel();
                String accessToken = this.config.getAccessToken();
                Intrinsics.m151741g(accessToken);
                viewModel3.m167267j(new PassportProfile.Action.InitEmailProcess(accessToken));
                return;
            }
            viewModel = getViewModel();
            String accessToken2 = this.config.getAccessToken();
            if (accessToken2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            init = new PassportProfile.Action.Init(accessToken2);
        }
        viewModel.m167267j(init);
    }
}
