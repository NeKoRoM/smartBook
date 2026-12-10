package ru.yoomoney.sdk.auth.socialAccounts.sberId;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MenuItem;
import android.view.WindowManager;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.p504lifecycle.ViewModelLazy;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import com.json.C13588if;
import com.json.C14170v8;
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
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.ThemeScheme;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.SberOauthCodeParameters;
import ru.yoomoney.sdk.auth.p464ui.AlertDialog;
import ru.yoomoney.sdk.auth.p464ui.EmptyStateLargeView;
import ru.yoomoney.sdk.auth.p464ui.TopBarDefault;
import ru.yoomoney.sdk.auth.socialAccounts.sberId.impl.SberIdViewModelFactoryImpl;
import ru.yoomoney.sdk.auth.utils.SberIdUtilsKt;
import ru.yoomoney.sdk.gui.dialog.YmAlertDialog;
import ru.yoomoney.sdk.gui.widget.StateFlipViewGroup;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 ?2\u00020\u0001:\u0001?B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020(H\u0002J\u0012\u0010,\u001a\u00020(2\b\u0010-\u001a\u0004\u0018\u00010.H\u0014J\u0012\u0010/\u001a\u00020(2\b\u00100\u001a\u0004\u0018\u000101H\u0014J\u0010\u00102\u001a\u00020\r2\u0006\u00103\u001a\u000204H\u0016J\b\u00105\u001a\u00020(H\u0014J\u0010\u00106\u001a\u00020(2\u0006\u00107\u001a\u00020\rH\u0002J\u0010\u00108\u001a\u00020(2\u0006\u00109\u001a\u00020\rH\u0002J\u0010\u0010:\u001a\u00020(2\u0006\u0010;\u001a\u00020\u001dH\u0002J\b\u0010<\u001a\u00020(H\u0002J\u0010\u0010=\u001a\u00020(2\u0006\u0010>\u001a\u00020\u001bH\u0002R\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0011\u0010\u0012R#\u0010\u0014\u001a\n \u0010*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0016\u0010\u0017R1\u0010\u0019\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u000b\u001a\u0004\b\u001f\u0010 R#\u0010\"\u001a\n \u0010*\u0004\u0018\u00010#0#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u000b\u001a\u0004\b$\u0010%¨\u0006@"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberIdActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", SberIdActivity.KEY_CONFIG, "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/Config;", "factory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "factory$delegate", "Lkotlin/Lazy;", "isInitialized", "", "stateFlipper", "Lru/yoomoney/sdk/gui/widget/StateFlipViewGroup;", "kotlin.jvm.PlatformType", "getStateFlipper", "()Lru/yoomoney/sdk/gui/widget/StateFlipViewGroup;", "stateFlipper$delegate", "topBar", "Lru/yoomoney/sdk/auth/ui/TopBarDefault;", "getTopBar", "()Lru/yoomoney/sdk/auth/ui/TopBarDefault;", "topBar$delegate", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$State;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Effect;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/impl/SberIdViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "waitingView", "Lru/yoomoney/sdk/auth/ui/EmptyStateLargeView;", "getWaitingView", "()Lru/yoomoney/sdk/auth/ui/EmptyStateLargeView;", "waitingView$delegate", "finishWithResult", "", "data", "Landroid/net/Uri;", "initViews", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "onOptionsItemSelected", "item", "Landroid/view/MenuItem;", C14170v8.h.f104203u0, "setContainerVisibility", C13588if.f100689k, "setDimEnabled", "isEnabled", "showEffect", "effect", "showOpenSberDialog", "showState", "state", "Companion", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SberIdActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final float DIALOG_DIM_AMOUNT = 0.6f;

    @NotNull
    private static final String EXTRA_SBER_OAUTH_CODE_PARAMETERS = "ru.yoomoney.sdk.auth.sberOauthCodeParameters";

    @NotNull
    private static final String EXTRA_SBER_OAUTH_DIALOG_TEXT = "ru.yoomoney.sdk.auth.sberOauthDialogText";

    @NotNull
    private static final String EXTRA_SBER_RETURN_URL = "ru.yoomoney.sdk.auth.sberReturnUrl";

    @NotNull
    private static final String KEY_CONFIG = "config";
    private static final long SHOW_WAITING_VIEW_DELAY = 300;
    private static final float TRANSPARENT_DIM_AMOUNT = 0.0f;
    private boolean isInitialized;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    /* JADX INFO: renamed from: factory$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy factory = LazyKt.m150666b(C26813b.f189523a);

    /* JADX INFO: renamed from: stateFlipper$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy stateFlipper = LazyKt.m150666b(new C26818g());

    /* JADX INFO: renamed from: waitingView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy waitingView = LazyKt.m150666b(new C26821j());

    /* JADX INFO: renamed from: topBar$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy topBar = LazyKt.m150666b(new C26819h());

    @NotNull
    private final Lazy<Config> config = LazyKt.m150666b(new C26812a());

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberIdActivity$Companion;", "", "()V", "DIALOG_DIM_AMOUNT", "", "EXTRA_SBER_OAUTH_CODE_PARAMETERS", "", "EXTRA_SBER_OAUTH_DIALOG_TEXT", "EXTRA_SBER_RETURN_URL", "KEY_CONFIG", "SHOW_WAITING_VIEW_DELAY", "", "TRANSPARENT_DIM_AMOUNT", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", SberIdActivity.KEY_CONFIG, "Lru/yoomoney/sdk/auth/Config;", "parameters", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/SberOauthCodeParameters;", "sberReturnUrl", "sberDialogText", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull Config config, @NotNull SberOauthCodeParameters parameters, @NotNull String sberReturnUrl, @Nullable String sberDialogText) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(config, "config");
            Intrinsics.m151744j(parameters, "parameters");
            Intrinsics.m151744j(sberReturnUrl, "sberReturnUrl");
            Intent intent = new Intent(context, (Class<?>) SberIdActivity.class);
            intent.putExtra(SberIdActivity.EXTRA_SBER_RETURN_URL, sberReturnUrl);
            intent.putExtra(SberIdActivity.EXTRA_SBER_OAUTH_CODE_PARAMETERS, parameters);
            intent.putExtra(SberIdActivity.EXTRA_SBER_OAUTH_DIALOG_TEXT, sberDialogText);
            intent.putExtra(SberIdActivity.KEY_CONFIG, config);
            return intent;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.sberId.SberIdActivity$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C26812a extends Lambda implements Function0<Config> {
        public C26812a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return (Config) SberIdActivity.this.getIntent().getParcelableExtra(SberIdActivity.KEY_CONFIG);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.sberId.SberIdActivity$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C26813b extends Lambda implements Function0<SberIdViewModelFactoryImpl> {

        /* JADX INFO: renamed from: a */
        public static final C26813b f189523a = new C26813b();

        public C26813b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new SberIdViewModelFactoryImpl();
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.sberId.SberIdActivity$c */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C26814c extends Lambda implements Function0<Unit> {
        public C26814c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SberIdActivity.this.getViewModel().m167267j(SberId.Action.Open.INSTANCE);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.sberId.SberIdActivity$d */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26815d extends FunctionReferenceImpl implements Function1<SberId.State, Unit> {
        public C26815d(Object obj) {
            super(1, obj, SberIdActivity.class, "showState", "showState(Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            SberId.State p2 = (SberId.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((SberIdActivity) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.sberId.SberIdActivity$e */
    /* JADX INFO: loaded from: classes8.dex */
    public /* synthetic */ class C26816e extends FunctionReferenceImpl implements Function1<SberId.Effect, Unit> {
        public C26816e(Object obj) {
            super(1, obj, SberIdActivity.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            SberId.Effect p2 = (SberId.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((SberIdActivity) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.sberId.SberIdActivity$f */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C26817f extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public static final C26817f f189525a = new C26817f();

        public C26817f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.sberId.SberIdActivity$g */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C26818g extends Lambda implements Function0<StateFlipViewGroup> {
        public C26818g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return (StateFlipViewGroup) SberIdActivity.this.findViewById(C26106R.id.stateFlipper);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.sberId.SberIdActivity$h */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C26819h extends Lambda implements Function0<TopBarDefault> {
        public C26819h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return (TopBarDefault) SberIdActivity.this.findViewById(C26106R.id.top_bar);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.sberId.SberIdActivity$i */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26820i extends Lambda implements Function0<ViewModelProvider.Factory> {
        public C26820i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SberIdActivity.this.getFactory();
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.sberId.SberIdActivity$j */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C26821j extends Lambda implements Function0<EmptyStateLargeView> {
        public C26821j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return (EmptyStateLargeView) SberIdActivity.this.findViewById(C26106R.id.waiting);
        }
    }

    public SberIdActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.m151767b(RuntimeViewModel.class), new Function0<ViewModelStore>() { // from class: ru.yoomoney.sdk.auth.socialAccounts.sberId.SberIdActivity$special$$inlined$viewModels$default$2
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
        }, new C26820i(), new Function0<CreationExtras>() { // from class: ru.yoomoney.sdk.auth.socialAccounts.sberId.SberIdActivity$special$$inlined$viewModels$default$3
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

    private final void finishWithResult(Uri data) {
        Intent intent = new Intent();
        intent.setData(data);
        Unit unit = Unit.f175455a;
        setResult(-1, intent);
        finish();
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
    public final RuntimeViewModel<SberId.State, SberId.Action, SberId.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    private final EmptyStateLargeView getWaitingView() {
        return (EmptyStateLargeView) this.waitingView.getValue();
    }

    private final void initViews() {
        TopBarDefault topBar = getTopBar();
        setSupportActionBar(topBar != null ? topBar.getToolbar() : null);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.mo519r(true);
            supportActionBar.mo525x("");
        }
        EmptyStateLargeView waitingView = getWaitingView();
        if (waitingView == null) {
            return;
        }
        waitingView.setActionListener(new C26814c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onResume$lambda-0, reason: not valid java name */
    public static final void m168825onResume$lambda0(SberIdActivity this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        Intent intent = this$0.getIntent();
        if ((intent != null ? intent.getData() : null) == null) {
            this$0.getViewModel().m167267j(SberId.Action.WaitForDeeplink.INSTANCE);
        }
    }

    private final void setContainerVisibility(boolean isVisible) {
        if (isVisible) {
            StateFlipViewGroup stateFlipper = getStateFlipper();
            if (stateFlipper != null) {
                stateFlipper.m166350b();
                return;
            }
            return;
        }
        StateFlipViewGroup stateFlipper2 = getStateFlipper();
        if (stateFlipper2 != null) {
            stateFlipper2.m166351c();
        }
    }

    private final void setDimEnabled(boolean isEnabled) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(getWindow().getAttributes());
        layoutParams.dimAmount = isEnabled ? DIALOG_DIM_AMOUNT : 0.0f;
        getWindow().setAttributes(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(SberId.Effect effect) {
        if (effect instanceof SberId.Effect.Finish) {
            finish();
            return;
        }
        if (effect instanceof SberId.Effect.FinishWithData) {
            finishWithResult(((SberId.Effect.FinishWithData) effect).getData());
            return;
        }
        if (effect instanceof SberId.Effect.Open) {
            String stringExtra = getIntent().getStringExtra(EXTRA_SBER_RETURN_URL);
            SberOauthCodeParameters sberOauthCodeParameters = (SberOauthCodeParameters) getIntent().getParcelableExtra(EXTRA_SBER_OAUTH_CODE_PARAMETERS);
            if (stringExtra == null || sberOauthCodeParameters == null) {
                getViewModel().m167267j(SberId.Action.Cancel.INSTANCE);
            } else {
                SberIdUtilsKt.openSbol(this, sberOauthCodeParameters, stringExtra);
            }
        }
    }

    private final void showOpenSberDialog() {
        setDimEnabled(true);
        setContainerVisibility(false);
        YmAlertDialog.DialogContent dialogContent = new YmAlertDialog.DialogContent(getIntent().getStringExtra(EXTRA_SBER_OAUTH_DIALOG_TEXT), null, getString(C26106R.string.auth_loading_sber_dialog_ok), getString(C26106R.string.auth_loading_sber_dialog_cancel), false, false, 50, null);
        AlertDialog.Companion companion = AlertDialog.INSTANCE;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.m151743i(supportFragmentManager, "supportFragmentManager");
        AlertDialog alertDialogCreate = companion.create(supportFragmentManager, dialogContent);
        alertDialogCreate.attachListener(new YmAlertDialog.DialogListener() { // from class: ru.yoomoney.sdk.auth.socialAccounts.sberId.SberIdActivity$showOpenSberDialog$1$1
            @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
            public void onDismiss() {
                this.this$0.getViewModel().m167267j(SberId.Action.Cancel.INSTANCE);
            }

            @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
            public void onNegativeClick() {
                YmAlertDialog.DialogListener.DefaultImpls.m166175b(this);
            }

            @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
            public void onPositiveClick() {
                this.this$0.getViewModel().m167267j(SberId.Action.Open.INSTANCE);
            }
        });
        FragmentManager supportFragmentManager2 = getSupportFragmentManager();
        Intrinsics.m151743i(supportFragmentManager2, "supportFragmentManager");
        alertDialogCreate.show(supportFragmentManager2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(SberId.State state) {
        if (state instanceof SberId.State.OpenSberDialog) {
            showOpenSberDialog();
            return;
        }
        if (state instanceof SberId.State.Empty) {
            setDimEnabled(false);
            setContainerVisibility(false);
        } else if (state instanceof SberId.State.Waiting) {
            setDimEnabled(false);
            setContainerVisibility(true);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        ThemeScheme themeScheme;
        Integer themeRes;
        Config config = (Config) this.config.getValue();
        setTheme((config == null || (themeScheme = config.getThemeScheme()) == null || (themeRes = themeScheme.getThemeRes()) == null) ? C26106R.style.Theme_Yoo : themeRes.intValue());
        super.onCreate(savedInstanceState);
        setContentView(C26106R.layout.activity_sber_id);
        CodeKt.m167214j(getViewModel(), this, new C26815d(this), new C26816e(this), C26817f.f189525a);
        initViews();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        Uri data = intent != null ? intent.getData() : null;
        if (data != null) {
            getViewModel().m167267j(new SberId.Action.DeeplinkReceived(data));
        } else {
            getViewModel().m167267j(SberId.Action.WaitForDeeplink.INSTANCE);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.m151744j(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        getViewModel().m167267j(SberId.Action.Cancel.INSTANCE);
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        RuntimeViewModel<SberId.State, SberId.Action, SberId.Effect> viewModel;
        Object obj;
        super.onResume();
        if (this.isInitialized) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: ru.yoomoney.sdk.auth.socialAccounts.sberId.a
                @Override // java.lang.Runnable
                public final void run() {
                    SberIdActivity.m168825onResume$lambda0(this.f189530b);
                }
            }, SHOW_WAITING_VIEW_DELAY);
            return;
        }
        String stringExtra = getIntent().getStringExtra(EXTRA_SBER_OAUTH_DIALOG_TEXT);
        if (stringExtra == null || stringExtra.length() == 0) {
            viewModel = getViewModel();
            obj = SberId.Action.Open.INSTANCE;
        } else {
            viewModel = getViewModel();
            obj = SberId.Action.ShowDialog.INSTANCE;
        }
        viewModel.m167267j(obj);
        this.isInitialized = true;
    }
}
