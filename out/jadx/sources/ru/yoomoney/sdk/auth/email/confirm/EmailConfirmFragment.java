package ru.yoomoney.sdk.auth.email.confirm;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleKt;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.p507navigation.fragment.FragmentKt;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.threeten.p424bp.Duration;
import org.threeten.p424bp.OffsetDateTime;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.about.C26121a;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.ProcessErrorExtensionsKt;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.base.BaseFragment;
import ru.yoomoney.sdk.auth.databinding.AuthEmailConfirmBinding;
import ru.yoomoney.sdk.auth.p464ui.AlertDialog;
import ru.yoomoney.sdk.auth.p464ui.FlatButtonView;
import ru.yoomoney.sdk.auth.p464ui.PrimaryButtonView;
import ru.yoomoney.sdk.auth.p464ui.ProgressBar;
import ru.yoomoney.sdk.auth.p464ui.TextInputView;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.auth.utils.NumberExtensionsKt;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.auth.utils.YmCountDownTimer;
import ru.yoomoney.sdk.gui.dialog.YmAlertDialog;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.TopBarDefault;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\u0018\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020NH\u0016J&\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010M\u001a\u00020Q2\b\u0010R\u001a\u0004\u0018\u00010S2\b\u0010T\u001a\u0004\u0018\u00010UH\u0016J\b\u0010V\u001a\u00020JH\u0016J\u0010\u0010W\u001a\u00020!2\u0006\u0010X\u001a\u00020YH\u0016J\b\u0010Z\u001a\u00020JH\u0002J\u0010\u0010[\u001a\u00020J2\u0006\u0010\\\u001a\u00020]H\u0002J\u001a\u0010^\u001a\u00020J2\u0006\u0010_\u001a\u00020P2\b\u0010T\u001a\u0004\u0018\u00010UH\u0016J\u0010\u0010`\u001a\u00020J2\u0006\u0010a\u001a\u00020!H\u0002J\b\u0010b\u001a\u00020JH\u0002J\u0010\u0010c\u001a\u00020J2\u0006\u0010d\u001a\u00020DH\u0002J\u0010\u0010e\u001a\u00020J2\u0006\u0010f\u001a\u00020BH\u0002J\u0010\u0010g\u001a\u00020J2\u0006\u0010f\u001a\u00020hH\u0002J\b\u0010i\u001a\u00020JH\u0002J\u0010\u0010j\u001a\u00020J2\u0006\u0010f\u001a\u00020kH\u0002J\u0010\u0010l\u001a\u00020J2\u0006\u0010m\u001a\u00020nH\u0002R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b \u0010\"R\u001b\u0010$\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001a\u001a\u0004\b%\u0010\u001eR\u001b\u0010'\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001a\u001a\u0004\b(\u0010\u0018R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001b\u0010,\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u001a\u001a\u0004\b.\u0010/R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u001b\u00105\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u001a\u001a\u0004\b7\u00108R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010<\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R1\u0010@\u001a\u0018\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020D0Aj\u0002`E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\u001a\u001a\u0004\bF\u0010GR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006o"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/confirm/EmailConfirmFragment;", "Lru/yoomoney/sdk/auth/base/BaseFragment;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "config", "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/Config;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "(Landroidx/lifecycle/ViewModelProvider$Factory;Lkotlin/Lazy;Lru/yoomoney/sdk/auth/router/Router;Lru/yoomoney/sdk/auth/router/ProcessMapper;Lru/yoomoney/sdk/auth/utils/ResourceMapper;Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;)V", "_binding", "Lru/yoomoney/sdk/auth/databinding/AuthEmailConfirmBinding;", "binding", "getBinding", "()Lru/yoomoney/sdk/auth/databinding/AuthEmailConfirmBinding;", "email", "", "getEmail", "()Ljava/lang/String;", "email$delegate", "Lkotlin/Lazy;", "expireAt", "Lorg/threeten/bp/OffsetDateTime;", "getExpireAt", "()Lorg/threeten/bp/OffsetDateTime;", "expireAt$delegate", "isCurrentUserAccountEmail", "", "()Z", "isCurrentUserAccountEmail$delegate", "nextResendFrom", "getNextResendFrom", "nextResendFrom$delegate", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "getProcessId", "processId$delegate", "getProcessMapper", "()Lru/yoomoney/sdk/auth/router/ProcessMapper;", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "processType$delegate", "getResourceMapper", "()Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "getRouter", "()Lru/yoomoney/sdk/auth/router/Router;", "secretLength", "", "getSecretLength", "()I", "secretLength$delegate", "timer", "Lru/yoomoney/sdk/auth/utils/YmCountDownTimer;", "topBar", "Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "getTopBar", "()Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$State;", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Effect;", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirmViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "onCreateOptionsMenu", "", "menu", "Landroid/view/Menu;", "inflater", "Landroid/view/MenuInflater;", "onCreateView", "Landroid/view/View;", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onOptionsItemSelected", "item", "Landroid/view/MenuItem;", "onTimerFinish", "onTimerTick", "millisUntilFinished", "", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "setupRetry", "isEnabled", "setupViews", "showEffect", "effect", "showState", "state", "showStateInvalid", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$State$Invalid;", "showStateProgress", "showStateValid", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$State$Valid;", "startTimer", IronSourceConstants.EVENTS_DURATION, "Lorg/threeten/bp/Duration;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EmailConfirmFragment extends BaseFragment {

    @Nullable
    private AuthEmailConfirmBinding _binding;

    @NotNull
    private final Lazy<Config> config;

    /* JADX INFO: renamed from: email$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy email;

    /* JADX INFO: renamed from: expireAt$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy expireAt;

    /* JADX INFO: renamed from: isCurrentUserAccountEmail$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isCurrentUserAccountEmail;

    /* JADX INFO: renamed from: nextResendFrom$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy nextResendFrom;

    /* JADX INFO: renamed from: processId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy processId;

    @NotNull
    private final ProcessMapper processMapper;

    /* JADX INFO: renamed from: processType$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy processType;

    @NotNull
    private final ResourceMapper resourceMapper;

    @NotNull
    private final Router router;

    /* JADX INFO: renamed from: secretLength$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy secretLength;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    @NotNull
    private final YmCountDownTimer timer;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @NotNull
    private final ViewModelProvider.Factory viewModelFactory;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26336a extends Lambda implements Function0<String> {
        public C26336a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = EmailConfirmFragment.this.getArguments();
            if (arguments == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String email = EmailConfirmFragmentArgs.fromBundle(arguments).getEmail();
            Intrinsics.m151743i(email, "fromBundle(requireNotNull(arguments)).email");
            return email;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C26337b extends Lambda implements Function0<OffsetDateTime> {
        public C26337b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            OffsetDateTime expireAt = EmailConfirmFragmentArgs.fromBundle(EmailConfirmFragment.this.requireArguments()).getExpireAt();
            Intrinsics.m151743i(expireAt, "fromBundle(requireArguments()).expireAt");
            return expireAt;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$c */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C26338c extends Lambda implements Function0<Boolean> {
        public C26338c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(EmailConfirmFragmentArgs.fromBundle(EmailConfirmFragment.this.requireArguments()).getIsCurrentUserAccountEmail());
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$d */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C26339d extends Lambda implements Function0<OffsetDateTime> {
        public C26339d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = EmailConfirmFragment.this.getArguments();
            if (arguments == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            OffsetDateTime nextResendFrom = EmailConfirmFragmentArgs.fromBundle(arguments).getNextResendFrom();
            Intrinsics.m151743i(nextResendFrom, "fromBundle(requireNotNul…rguments)).nextResendFrom");
            return nextResendFrom;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$e */
    /* JADX INFO: loaded from: classes12.dex */
    public /* synthetic */ class C26340e extends FunctionReferenceImpl implements Function1<EmailConfirm.State, Unit> {
        public C26340e(Object obj) {
            super(1, obj, EmailConfirmFragment.class, "showState", "showState(Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            EmailConfirm.State p2 = (EmailConfirm.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((EmailConfirmFragment) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$f */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26341f extends FunctionReferenceImpl implements Function1<EmailConfirm.Effect, Unit> {
        public C26341f(Object obj) {
            super(1, obj, EmailConfirmFragment.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            EmailConfirm.Effect p2 = (EmailConfirm.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((EmailConfirmFragment) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$g */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C26342g extends Lambda implements Function1<Throwable, Unit> {
        public C26342g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            ConstraintLayout constraintLayout = EmailConfirmFragment.this.getBinding().parent;
            Intrinsics.m151743i(constraintLayout, "binding.parent");
            String string = EmailConfirmFragment.this.getString(C26106R.string.auth_default_error);
            Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
            CoreFragmentExtensions.noticeError(constraintLayout, string);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$h */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26343h extends Lambda implements Function0<String> {
        public C26343h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = EmailConfirmFragment.this.getArguments();
            if (arguments == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String processId = EmailConfirmFragmentArgs.fromBundle(arguments).getProcessId();
            Intrinsics.m151743i(processId, "fromBundle(requireNotNull(arguments)).processId");
            return processId;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$i */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C26344i extends Lambda implements Function0<ProcessType> {
        public C26344i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = EmailConfirmFragment.this.getArguments();
            if (arguments == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            ProcessType processType = EmailConfirmFragmentArgs.fromBundle(arguments).getProcessType();
            Intrinsics.m151743i(processType, "fromBundle(requireNotNull(arguments)).processType");
            return processType;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$j */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C26345j extends Lambda implements Function0<Integer> {
        public C26345j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = EmailConfirmFragment.this.getArguments();
            if (arguments != null) {
                return Integer.valueOf(EmailConfirmFragmentArgs.fromBundle(arguments).getSecretLength());
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$k */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C26346k extends Lambda implements Function1<Bundle, Unit> {
        public C26346k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Bundle it = (Bundle) obj;
            Intrinsics.m151744j(it, "it");
            it.putString("email", EmailConfirmFragment.this.getEmail());
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$l */
    /* JADX INFO: loaded from: classes3.dex */
    public /* synthetic */ class C26347l extends FunctionReferenceImpl implements Function1<Long, Unit> {
        public C26347l(Object obj) {
            super(1, obj, EmailConfirmFragment.class, "onTimerTick", "onTimerTick(J)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((EmailConfirmFragment) this.receiver).onTimerTick(((Number) obj).longValue());
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$m */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class C26348m extends FunctionReferenceImpl implements Function0<Unit> {
        public C26348m(Object obj) {
            super(0, obj, EmailConfirmFragment.class, "onTimerFinish", "onTimerFinish()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((EmailConfirmFragment) this.receiver).onTimerFinish();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$n */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C26349n extends Lambda implements Function0<ViewModelProvider.Factory> {
        public C26349n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EmailConfirmFragment.this.viewModelFactory;
        }
    }

    public EmailConfirmFragment(@NotNull ViewModelProvider.Factory viewModelFactory, @NotNull Lazy<Config> config, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper, @NotNull ServerTimeRepository serverTimeRepository) {
        Intrinsics.m151744j(viewModelFactory, "viewModelFactory");
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        this.viewModelFactory = viewModelFactory;
        this.config = config;
        this.router = router;
        this.processMapper = processMapper;
        this.resourceMapper = resourceMapper;
        this.serverTimeRepository = serverTimeRepository;
        C26349n c26349n = new C26349n();
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(RuntimeViewModel.class), new Function0<ViewModelStore>() { // from class: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return C26121a.m166004a(lazyA, "owner.viewModelStore");
            }
        }, new Function0<CreationExtras>() { // from class: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$special$$inlined$viewModels$default$4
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
        }, c26349n);
        this.email = LazyKt.m150666b(new C26336a());
        this.secretLength = LazyKt.m150666b(new C26345j());
        this.nextResendFrom = LazyKt.m150666b(new C26339d());
        this.processId = LazyKt.m150666b(new C26343h());
        this.processType = LazyKt.m150666b(new C26344i());
        this.expireAt = LazyKt.m150666b(new C26337b());
        this.isCurrentUserAccountEmail = LazyKt.m150666b(new C26338c());
        this.timer = new YmCountDownTimer(new C26347l(this), new C26348m(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthEmailConfirmBinding getBinding() {
        AuthEmailConfirmBinding authEmailConfirmBinding = this._binding;
        Intrinsics.m151741g(authEmailConfirmBinding);
        return authEmailConfirmBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getEmail() {
        return (String) this.email.getValue();
    }

    private final OffsetDateTime getExpireAt() {
        return (OffsetDateTime) this.expireAt.getValue();
    }

    private final OffsetDateTime getNextResendFrom() {
        return (OffsetDateTime) this.nextResendFrom.getValue();
    }

    private final String getProcessId() {
        return (String) this.processId.getValue();
    }

    private final ProcessType getProcessType() {
        return (ProcessType) this.processType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSecretLength() {
        return ((Number) this.secretLength.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RuntimeViewModel<EmailConfirm.State, EmailConfirm.Action, EmailConfirm.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    private final boolean isCurrentUserAccountEmail() {
        return ((Boolean) this.isCurrentUserAccountEmail.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTimerFinish() {
        getViewModel().m167267j(EmailConfirm.Action.StopTimer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTimerTick(long millisUntilFinished) {
        long j3 = millisUntilFinished / ((long) 1000);
        long j4 = 60;
        String timeString = NumberExtensionsKt.toTimeString(j3 / j4);
        String timeString2 = NumberExtensionsKt.toTimeString(j3 % j4);
        FlatButtonView flatButtonView = getBinding().retryAction;
        if (flatButtonView == null) {
            return;
        }
        flatButtonView.setText(getString(C26106R.string.auth_email_confirm_retry_timer_text, timeString + StringUtils.PROCESS_POSTFIX_DELIMITER + timeString2));
    }

    private final void setupRetry(boolean isEnabled) {
        getBinding().retryAction.setEnabled(isEnabled);
        if (isEnabled) {
            getBinding().retryAction.setText(getString(C26106R.string.auth_email_confirm_retry_action_text));
        }
    }

    private final void setupViews() {
        getBinding().code.setLabel(getString(C26106R.string.auth_email_confirm_label, getEmail()));
        getBinding().code.getEditText().addTextChangedListener(new TextWatcher() { // from class: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$setupViews$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s2) {
                this.this$0.getViewModel().m167267j(new EmailConfirm.Action.CodeChanged(String.valueOf(s2), this.this$0.getSecretLength()));
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
        getBinding().retryAction.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.email.confirm.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmailConfirmFragment.m168778setupViews$lambda1(this.f188803b, view);
            }
        });
        PrimaryButtonView primaryButtonView = getBinding().action;
        primaryButtonView.setText(getString(C26106R.string.auth_email_confirm_action_text));
        primaryButtonView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.email.confirm.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmailConfirmFragment.m168779setupViews$lambda3$lambda2(this.f188804b, view);
            }
        });
        FlatButtonView flatButtonView = getBinding().forgotAction;
        Intrinsics.m151743i(flatButtonView, "");
        flatButtonView.setVisibility((getProcessType() == ProcessType.CHANGE_EMAIL && isCurrentUserAccountEmail()) ? 0 : 8);
        flatButtonView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.email.confirm.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmailConfirmFragment.m168780setupViews$lambda5$lambda4(this.f188805b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupViews$lambda-1, reason: not valid java name */
    public static final void m168778setupViews$lambda1(EmailConfirmFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(new EmailConfirm.Action.Retry(this$0.getProcessType(), this$0.getProcessId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupViews$lambda-3$lambda-2, reason: not valid java name */
    public static final void m168779setupViews$lambda3$lambda2(EmailConfirmFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(new EmailConfirm.Action.Submit(this$0.getProcessType(), this$0.getProcessId(), this$0.getExpireAt()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupViews$lambda-5$lambda-4, reason: not valid java name */
    public static final void m168780setupViews$lambda5$lambda4(EmailConfirmFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(new EmailConfirm.Action.Forgot(this$0.getProcessType(), this$0.getProcessId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(EmailConfirm.Effect effect) {
        if (effect instanceof EmailConfirm.Effect.ShowNextStep) {
            navigate$auth_release(((EmailConfirm.Effect.ShowNextStep) effect).getProcess(), new C26346k());
            return;
        }
        if (effect instanceof EmailConfirm.Effect.ShowFailure) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.m151743i(childFragmentManager, "childFragmentManager");
            ConstraintLayout constraintLayout = getBinding().parent;
            Intrinsics.m151743i(constraintLayout, "binding.parent");
            CoreFragmentExtensions.handleFailure(this, childFragmentManager, constraintLayout, ((EmailConfirm.Effect.ShowFailure) effect).getFailure(), getResourceMapper());
            return;
        }
        if (!(effect instanceof EmailConfirm.Effect.ShowExpireDialog)) {
            if (effect instanceof EmailConfirm.Effect.ResetProcess) {
                FragmentKt.m39021a(this).m38627Q(getRouter().reset());
                return;
            } else {
                if (effect instanceof EmailConfirm.Effect.ShowHelp) {
                    FragmentKt.m39021a(this).m38629S(C26106R.id.confirmationHelpFragment, BundleKt.m27422b(TuplesKt.m150704a("title", getString(C26106R.string.auth_email_confirmation_help_title)), TuplesKt.m150704a("description", getString(C26106R.string.auth_email_confirmation_help_description))), getNavOptions());
                    return;
                }
                return;
            }
        }
        YmAlertDialog.DialogContent dialogContent = new YmAlertDialog.DialogContent(getString(C26106R.string.auth_reset_process_dialog_title), getResourceMapper().resetProcessDialog(getProcessType()), getString(C26106R.string.auth_reset_process_dialog_action), null, false, false, 56, null);
        AlertDialog.Companion companion = AlertDialog.INSTANCE;
        FragmentManager childFragmentManager2 = getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager2, "childFragmentManager");
        AlertDialog alertDialogCreate = companion.create(childFragmentManager2, dialogContent);
        alertDialogCreate.attachListener(new YmAlertDialog.DialogListener() { // from class: ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment$showEffect$2$1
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
                this.this$0.getViewModel().m167267j(EmailConfirm.Action.RestartProcess.INSTANCE);
            }
        });
        FragmentManager childFragmentManager3 = getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager3, "childFragmentManager");
        alertDialogCreate.show(childFragmentManager3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(EmailConfirm.State state) {
        if (state instanceof EmailConfirm.State.Valid) {
            showStateValid((EmailConfirm.State.Valid) state);
        } else if (state instanceof EmailConfirm.State.Invalid) {
            showStateInvalid((EmailConfirm.State.Invalid) state);
        } else {
            if (!(state instanceof EmailConfirm.State.Progress)) {
                throw new NoWhenBranchMatchedException();
            }
            showStateProgress();
        }
    }

    private final void showStateInvalid(EmailConfirm.State.Invalid state) {
        setupRetry(state.isEnabledRetry());
        TextInputView textInputView = getBinding().code;
        ProcessError error = state.getError();
        textInputView.setError(error != null ? getResourceMapper().map(ProcessErrorExtensionsKt.toFailure(error)) : null);
        OffsetDateTime nextResendFrom = state.getNextResendFrom();
        if (nextResendFrom != null) {
            Duration durationBetween = Duration.between(this.serverTimeRepository.getCurrentDateTime(), nextResendFrom);
            Intrinsics.m151743i(durationBetween, "between(serverTimeReposi…getCurrentDateTime(), it)");
            startTimer(durationBetween);
        }
        getBinding().code.getEditText().setEnabled(true);
        getBinding().action.setEnabled(false);
        ProgressBar progressBar = getBinding().progressBar;
        Intrinsics.m151743i(progressBar, "binding.progressBar");
        ViewExtensions.m166275e(progressBar);
    }

    private final void showStateProgress() {
        getBinding().code.getEditText().setEnabled(false);
        getBinding().retryAction.setEnabled(false);
        getBinding().action.setEnabled(false);
        ProgressBar progressBar = getBinding().progressBar;
        Intrinsics.m151743i(progressBar, "binding.progressBar");
        ViewExtensions.m166279i(progressBar);
    }

    private final void showStateValid(EmailConfirm.State.Valid state) {
        setupRetry(state.isEnabledRetry());
        TextInputView textInputView = getBinding().code;
        ProcessError error = state.getError();
        textInputView.setError(error != null ? getResourceMapper().map(ProcessErrorExtensionsKt.toFailure(error)) : null);
        OffsetDateTime nextResendFrom = state.getNextResendFrom();
        if (nextResendFrom != null) {
            Duration durationBetween = Duration.between(this.serverTimeRepository.getCurrentDateTime(), nextResendFrom);
            Intrinsics.m151743i(durationBetween, "between(serverTimeReposi…getCurrentDateTime(), it)");
            startTimer(durationBetween);
        }
        getBinding().code.getEditText().setEnabled(true);
        getBinding().action.setEnabled(true);
        ProgressBar progressBar = getBinding().progressBar;
        Intrinsics.m151743i(progressBar, "binding.progressBar");
        ViewExtensions.m166275e(progressBar);
    }

    private final void startTimer(Duration duration) {
        YmCountDownTimer ymCountDownTimer = this.timer;
        long millis = duration.toMillis();
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.m151743i(lifecycle, "lifecycle");
        YmCountDownTimer.startTimer$default(ymCountDownTimer, millis, LifecycleKt.m31347a(lifecycle), 0L, null, 12, null);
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
    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater inflater) {
        Intrinsics.m151744j(menu, "menu");
        Intrinsics.m151744j(inflater, "inflater");
        inflater.inflate(C26106R.menu.email_confirm_menu, menu);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        this._binding = AuthEmailConfirmBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.timer.stopTimer();
        this._binding = null;
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment, androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.m151744j(item, "item");
        if (item.getItemId() == C26106R.id.help) {
            getViewModel().m167267j(EmailConfirm.Action.ShowHelp.INSTANCE);
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getBinding().appBar.setTitle("");
        setupViews();
        Duration durationBetween = Duration.between(this.serverTimeRepository.getCurrentDateTime(), getNextResendFrom());
        Intrinsics.m151743i(durationBetween, "between(serverTimeReposi…teTime(), nextResendFrom)");
        startTimer(durationBetween);
        RuntimeViewModel<EmailConfirm.State, EmailConfirm.Action, EmailConfirm.Effect> viewModel = getViewModel();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(viewModel, viewLifecycleOwner, new C26340e(this), new C26341f(this), new C26342g());
        getViewModel().m167267j(new EmailConfirm.Action.SendAnalyticsForScreen(getProcessType()));
    }
}
