package ru.yoomoney.sdk.auth.passport.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailSuccessResponse;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordSuccessResponse;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneSuccessResponse;
import ru.yoomoney.sdk.auth.api.account.socialAccount.method.ConnectSocialAccountResponse;
import ru.yoomoney.sdk.auth.api.account.socialAccount.method.EnterOauthCodeResponse;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;
import ru.yoomoney.sdk.auth.api.model.Failure;
import ru.yoomoney.sdk.auth.passport.PassportProfile;
import ru.yoomoney.sdk.auth.passport.commands.AccountCommand;
import ru.yoomoney.sdk.auth.passport.commands.ChangeEmailCommand;
import ru.yoomoney.sdk.auth.passport.commands.ChangePasswordCommand;
import ru.yoomoney.sdk.auth.passport.commands.ChangePhoneCommand;
import ru.yoomoney.sdk.auth.passport.commands.EnterOauthCodeSberIdCommand;
import ru.yoomoney.sdk.auth.passport.commands.EnterOauthCodeVkIdCommand;
import ru.yoomoney.sdk.auth.passport.commands.StartBindingSocialAccountCommand;
import ru.yoomoney.sdk.auth.passport.commands.UnbindSocialAccountCommand;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J0\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\r\u001a\u00020\u000eH\u0002J9\u0010\u000f\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0096\u0002J8\u0010\u0011\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\u0010\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000bH\u0002J8\u0010\u0013\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\u0010\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000bH\u0002J8\u0010\u0015\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\u0010\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000bH\u0002J8\u0010\u0017\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\u0010\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u000bH\u0002J8\u0010\u0019\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\u0010\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u000bH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/impl/PassportProfileBusinessLogic;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$BusinessLogic;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "analyticsLogger", "Lru/yoomoney/sdk/auth/passport/impl/PassportProfileAnalyticsLogger;", "(Lru/yoomoney/sdk/auth/ResultData;Lru/yoomoney/sdk/auth/passport/impl/PassportProfileAnalyticsLogger;)V", "actionAccountSuccessTransform", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;", "action", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$AccountSuccess;", "invoke", "state", "processStateBindingProcessAction", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State$BindingProcess;", "processStateContentAction", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State$Content;", "processStateErrorAction", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State$Error;", "processStateInitAction", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State$Init;", "processStateLoadingAction", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State$Loading;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PassportProfileBusinessLogic implements PassportProfile.BusinessLogic {

    @Nullable
    private final PassportProfileAnalyticsLogger analyticsLogger;

    @NotNull
    private final ResultData resultData;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProcessType.values().length];
            iArr[ProcessType.CHANGE_PHONE.ordinal()] = 1;
            iArr[ProcessType.CHANGE_EMAIL.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.impl.PassportProfileBusinessLogic$a */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class C26575a extends FunctionReferenceImpl implements Function1<Pair<? extends Result<? extends EnterOauthCodeResponse>, ? extends OauthServiceProvider>, PassportProfile.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26575a f189172a = new C26575a();

        public C26575a() {
            super(1, PassportProfileBusinessLogicKt.class, "enterOAuthCodeSocialAccountTransform", "enterOAuthCodeSocialAccountTransform(Lkotlin/Pair;)Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Pair p2 = (Pair) obj;
            Intrinsics.m151744j(p2, "p0");
            return PassportProfileBusinessLogicKt.enterOAuthCodeSocialAccountTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.impl.PassportProfileBusinessLogic$b */
    /* JADX INFO: loaded from: classes12.dex */
    public /* synthetic */ class C26576b extends FunctionReferenceImpl implements Function1<Pair<? extends Result<? extends EnterOauthCodeResponse>, ? extends OauthServiceProvider>, PassportProfile.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26576b f189173a = new C26576b();

        public C26576b() {
            super(1, PassportProfileBusinessLogicKt.class, "enterOAuthCodeSocialAccountTransform", "enterOAuthCodeSocialAccountTransform(Lkotlin/Pair;)Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Pair p2 = (Pair) obj;
            Intrinsics.m151744j(p2, "p0");
            return PassportProfileBusinessLogicKt.enterOAuthCodeSocialAccountTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.impl.PassportProfileBusinessLogic$c */
    public /* synthetic */ class C26577c extends FunctionReferenceImpl implements Function1<Result<? extends EmailSuccessResponse>, PassportProfile.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26577c f189174a = new C26577c();

        public C26577c() {
            super(1, PassportProfileBusinessLogicKt.class, "setEmailTransform", "setEmailTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PassportProfileBusinessLogicKt.setEmailTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.impl.PassportProfileBusinessLogic$d */
    /* JADX INFO: loaded from: classes5.dex */
    public /* synthetic */ class C26578d extends FunctionReferenceImpl implements Function1<Result<? extends EmailSuccessResponse>, PassportProfile.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26578d f189175a = new C26578d();

        public C26578d() {
            super(1, PassportProfileBusinessLogicKt.class, "setEmailTransform", "setEmailTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PassportProfileBusinessLogicKt.setEmailTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.impl.PassportProfileBusinessLogic$e */
    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class C26579e extends FunctionReferenceImpl implements Function1<Result<? extends PhoneSuccessResponse>, PassportProfile.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26579e f189176a = new C26579e();

        public C26579e() {
            super(1, PassportProfileBusinessLogicKt.class, "setPhoneTransform", "setPhoneTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PassportProfileBusinessLogicKt.setPhoneTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.impl.PassportProfileBusinessLogic$f */
    /* JADX INFO: loaded from: classes10.dex */
    public /* synthetic */ class C26580f extends FunctionReferenceImpl implements Function1<Result<? extends PhoneSuccessResponse>, PassportProfile.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26580f f189177a = new C26580f();

        public C26580f() {
            super(1, PassportProfileBusinessLogicKt.class, "setPhoneTransform", "setPhoneTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PassportProfileBusinessLogicKt.setPhoneTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.impl.PassportProfileBusinessLogic$g */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class C26581g extends FunctionReferenceImpl implements Function1<Result<? extends PasswordSuccessResponse>, PassportProfile.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26581g f189178a = new C26581g();

        public C26581g() {
            super(1, PassportProfileBusinessLogicKt.class, "setPasswordTransform", "setPasswordTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PassportProfileBusinessLogicKt.setPasswordTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.impl.PassportProfileBusinessLogic$h */
    /* JADX INFO: loaded from: classes8.dex */
    public /* synthetic */ class C26582h extends FunctionReferenceImpl implements Function1<Pair<? extends Result<? extends ConnectSocialAccountResponse>, ? extends OauthServiceProvider>, PassportProfile.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26582h f189179a = new C26582h();

        public C26582h() {
            super(1, PassportProfileBusinessLogicKt.class, "startBindingSocialAccountTransform", "startBindingSocialAccountTransform(Lkotlin/Pair;)Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Pair p2 = (Pair) obj;
            Intrinsics.m151744j(p2, "p0");
            return PassportProfileBusinessLogicKt.startBindingSocialAccountTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.impl.PassportProfileBusinessLogic$i */
    /* JADX INFO: loaded from: classes.dex */
    public /* synthetic */ class C26583i extends FunctionReferenceImpl implements Function1<Pair<? extends Result<? extends UserAccount>, ? extends OauthServiceProvider>, PassportProfile.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26583i f189180a = new C26583i();

        public C26583i() {
            super(1, PassportProfileBusinessLogicKt.class, "unbindSocialAccountTransform", "unbindSocialAccountTransform(Lkotlin/Pair;)Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Pair p2 = (Pair) obj;
            Intrinsics.m151744j(p2, "p0");
            return PassportProfileBusinessLogicKt.unbindSocialAccountTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.impl.PassportProfileBusinessLogic$j */
    /* JADX INFO: loaded from: classes3.dex */
    public /* synthetic */ class C26584j extends FunctionReferenceImpl implements Function1<Result<? extends UserAccount>, PassportProfile.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26584j f189181a = new C26584j();

        public C26584j() {
            super(1, PassportProfileBusinessLogicKt.class, "accountTransform", "accountTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PassportProfileBusinessLogicKt.accountTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.impl.PassportProfileBusinessLogic$k */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class C26585k extends FunctionReferenceImpl implements Function1<Result<? extends UserAccount>, PassportProfile.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26585k f189182a = new C26585k();

        public C26585k() {
            super(1, PassportProfileBusinessLogicKt.class, "accountTransform", "accountTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PassportProfileBusinessLogicKt.accountTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.impl.PassportProfileBusinessLogic$l */
    /* JADX INFO: loaded from: classes12.dex */
    public /* synthetic */ class C26586l extends FunctionReferenceImpl implements Function1<Result<? extends UserAccount>, PassportProfile.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26586l f189183a = new C26586l();

        public C26586l() {
            super(1, PassportProfileBusinessLogicKt.class, "emailAccountTransform", "emailAccountTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PassportProfileBusinessLogicKt.emailAccountTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.impl.PassportProfileBusinessLogic$m */
    public /* synthetic */ class C26587m extends FunctionReferenceImpl implements Function1<Result<? extends EmailSuccessResponse>, PassportProfile.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26587m f189184a = new C26587m();

        public C26587m() {
            super(1, PassportProfileBusinessLogicKt.class, "setEmailTransform", "setEmailTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PassportProfileBusinessLogicKt.setEmailTransform(p2);
        }
    }

    public PassportProfileBusinessLogic(@NotNull ResultData resultData, @Nullable PassportProfileAnalyticsLogger passportProfileAnalyticsLogger) {
        Intrinsics.m151744j(resultData, "resultData");
        this.resultData = resultData;
        this.analyticsLogger = passportProfileAnalyticsLogger;
    }

    private final Triple<PassportProfile.State, Command<?, PassportProfile.Action>, PassportProfile.Effect> actionAccountSuccessTransform(PassportProfile.Action.AccountSuccess action) {
        PassportProfile.State.Content content;
        Object showChangePhoneSuccessDialog;
        ProcessType processType = action.getProcessType();
        int i3 = processType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[processType.ordinal()];
        if (i3 == 1) {
            content = new PassportProfile.State.Content(action.getAccount());
            showChangePhoneSuccessDialog = new PassportProfile.Effect.ShowChangePhoneSuccessDialog(action.getAccount().getPhone().getTitle());
        } else {
            if (i3 != 2) {
                return TripleBuildersKt.m167276a(new PassportProfile.State.Content(action.getAccount()));
            }
            content = new PassportProfile.State.Content(action.getAccount());
            showChangePhoneSuccessDialog = new PassportProfile.Effect.ShowChangeEmailSuccessDialog(action.getAccount().getEmail().getTitle(), this.resultData.getUserHasEmail(), this.resultData.getMarketingNewsLetterByEmailAccepted());
        }
        return TripleBuildersKt.m167277b(content, showChangePhoneSuccessDialog);
    }

    private final Triple<PassportProfile.State, Command<?, PassportProfile.Action>, PassportProfile.Effect> processStateBindingProcessAction(PassportProfile.State.BindingProcess state, PassportProfile.Action action) {
        PassportProfile.State.Content content;
        Object showBindErrorDialog;
        Command enterOauthCodeVkIdCommand;
        if (action instanceof PassportProfile.Action.CancelBinding) {
            return TripleBuildersKt.m167276a(new PassportProfile.State.Content(state.getAccount()));
        }
        if (action instanceof PassportProfile.Action.HandleBindSberIdResponse) {
            PassportProfile.Action.HandleBindSberIdResponse handleBindSberIdResponse = (PassportProfile.Action.HandleBindSberIdResponse) action;
            enterOauthCodeVkIdCommand = new EnterOauthCodeSberIdCommand(handleBindSberIdResponse.getUri(), state.getProcess().getId(), handleBindSberIdResponse.getReturnUrl(), C26575a.f189172a);
        } else {
            if (action instanceof PassportProfile.Action.BindSocialAccountSuccess) {
                PassportProfile.Action.BindSocialAccountSuccess bindSocialAccountSuccess = (PassportProfile.Action.BindSocialAccountSuccess) action;
                return TripleBuildersKt.m167277b(new PassportProfile.State.Content(bindSocialAccountSuccess.getAccount()), new PassportProfile.Effect.ShowBindSuccessDialog(bindSocialAccountSuccess.getBindedServiceProvider()));
            }
            if (!(action instanceof PassportProfile.Action.HandleBindVkIdResponse)) {
                if (action instanceof PassportProfile.Action.BindingSocialAccountFailed) {
                    content = new PassportProfile.State.Content(state.getAccount());
                    showBindErrorDialog = new PassportProfile.Effect.ShowFailure(((PassportProfile.Action.BindingSocialAccountFailed) action).getFailure());
                } else {
                    if (!(action instanceof PassportProfile.Action.BindSocialAccountError)) {
                        return action instanceof PassportProfile.Action.FinishWithCancel ? TripleBuildersKt.m167277b(state, new PassportProfile.Effect.FinishWithCancel(null, 1, null)) : TripleBuildersKt.m167276a(state);
                    }
                    content = new PassportProfile.State.Content(state.getAccount());
                    showBindErrorDialog = new PassportProfile.Effect.ShowBindErrorDialog(((PassportProfile.Action.BindSocialAccountError) action).getFailure());
                }
                return TripleBuildersKt.m167277b(content, showBindErrorDialog);
            }
            PassportProfile.Action.HandleBindVkIdResponse handleBindVkIdResponse = (PassportProfile.Action.HandleBindVkIdResponse) action;
            enterOauthCodeVkIdCommand = new EnterOauthCodeVkIdCommand(state.getProcess().getId(), handleBindVkIdResponse.getToken(), PassportProfileBusinessLogicKt.getState(state.getProcess().getOauthCodeParameters()), handleBindVkIdResponse.getRedirectUrl(), handleBindVkIdResponse.getUuid(), C26576b.f189173a);
        }
        return TripleBuildersKt.m167278c(state, enterOauthCodeVkIdCommand);
    }

    private final Triple<PassportProfile.State, Command<?, PassportProfile.Action>, PassportProfile.Effect> processStateContentAction(PassportProfile.State.Content state, PassportProfile.Action action) {
        Object finishWithCancel;
        PassportProfile.State.Loading loading;
        Command unbindSocialAccountCommand;
        PassportProfile.State.Loading loading2;
        Command changePasswordCommand;
        if (Intrinsics.m151739e(action, PassportProfile.Action.ChangeEmail.INSTANCE)) {
            String title = state.getAccount().getEmail().getTitle();
            if (title != null && !StringsKt.m158041n0(title)) {
                finishWithCancel = PassportProfile.Effect.ShowChangeEmailConfirmDialog.INSTANCE;
                return TripleBuildersKt.m167277b(state, finishWithCancel);
            }
            loading2 = new PassportProfile.State.Loading(state.getAccount());
            changePasswordCommand = new ChangeEmailCommand(C26577c.f189174a);
            return TripleBuildersKt.m167278c(loading2, changePasswordCommand);
        }
        if (Intrinsics.m151739e(action, PassportProfile.Action.ConfirmChangeEmail.INSTANCE)) {
            loading2 = new PassportProfile.State.Loading(state.getAccount());
            changePasswordCommand = new ChangeEmailCommand(C26578d.f189175a);
        } else if (action instanceof PassportProfile.Action.ChangePhone) {
            String title2 = state.getAccount().getPhone().getTitle();
            if (title2 != null && !StringsKt.m158041n0(title2)) {
                finishWithCancel = PassportProfile.Effect.ShowChangePhoneConfirmDialog.INSTANCE;
                return TripleBuildersKt.m167277b(state, finishWithCancel);
            }
            loading2 = new PassportProfile.State.Loading(state.getAccount());
            changePasswordCommand = new ChangePhoneCommand(C26579e.f189176a);
        } else {
            if (!(action instanceof PassportProfile.Action.ConfirmChangePhone)) {
                if (Intrinsics.m151739e(action, PassportProfile.Action.ChangePassword.INSTANCE)) {
                    finishWithCancel = PassportProfile.Effect.ShowChangePasswordConfirmDialog.INSTANCE;
                } else if (Intrinsics.m151739e(action, PassportProfile.Action.ConfirmChangePassword.INSTANCE)) {
                    loading2 = new PassportProfile.State.Loading(state.getAccount());
                    changePasswordCommand = new ChangePasswordCommand(C26581g.f189178a);
                } else {
                    if (!(action instanceof PassportProfile.Action.ChangeName)) {
                        if (action instanceof PassportProfile.Action.StartBindingSocialAccount) {
                            loading = new PassportProfile.State.Loading(state.getAccount());
                            unbindSocialAccountCommand = new StartBindingSocialAccountCommand(((PassportProfile.Action.StartBindingSocialAccount) action).getServiceProvider(), C26582h.f189179a);
                        } else {
                            if (action instanceof PassportProfile.Action.StartUnbindSocialAccount) {
                                return TripleBuildersKt.m167277b(state, new PassportProfile.Effect.ShowUnbindSocialAccountDialog(((PassportProfile.Action.StartUnbindSocialAccount) action).getServiceProvider()));
                            }
                            if (action instanceof PassportProfile.Action.UnbindSocialAccount) {
                                loading = new PassportProfile.State.Loading(state.getAccount());
                                unbindSocialAccountCommand = new UnbindSocialAccountCommand(((PassportProfile.Action.UnbindSocialAccount) action).getServiceProvider(), C26583i.f189180a);
                            } else {
                                if (!(action instanceof PassportProfile.Action.FinishWithCancel)) {
                                    return TripleBuildersKt.m167276a(state);
                                }
                                finishWithCancel = new PassportProfile.Effect.FinishWithCancel(null, 1, null);
                            }
                        }
                        return TripleBuildersKt.m167278c(loading, unbindSocialAccountCommand);
                    }
                    finishWithCancel = new PassportProfile.Effect.ChangeName(state.getAccount().getDisplayName().getTitle());
                }
                return TripleBuildersKt.m167277b(state, finishWithCancel);
            }
            loading2 = new PassportProfile.State.Loading(state.getAccount());
            changePasswordCommand = new ChangePhoneCommand(C26580f.f189177a);
        }
        return TripleBuildersKt.m167278c(loading2, changePasswordCommand);
    }

    private final Triple<PassportProfile.State, Command<?, PassportProfile.Action>, PassportProfile.Effect> processStateErrorAction(PassportProfile.State.Error state, PassportProfile.Action action) {
        if (action instanceof PassportProfile.Action.Init) {
            return TripleBuildersKt.m167278c(PassportProfile.State.Init.INSTANCE, new AccountCommand(((PassportProfile.Action.Init) action).getAccountToken(), C26584j.f189181a));
        }
        return action instanceof PassportProfile.Action.FinishWithCancel ? TripleBuildersKt.m167277b(state, new PassportProfile.Effect.FinishWithCancel(state.getFailure())) : TripleBuildersKt.m167276a(state);
    }

    private final Triple<PassportProfile.State, Command<?, PassportProfile.Action>, PassportProfile.Effect> processStateInitAction(PassportProfile.State.Init state, PassportProfile.Action action) {
        Object error;
        AccountCommand accountCommand;
        if (action instanceof PassportProfile.Action.Init) {
            accountCommand = new AccountCommand(((PassportProfile.Action.Init) action).getAccountToken(), C26585k.f189182a);
        } else {
            if (!(action instanceof PassportProfile.Action.InitEmailProcess)) {
                if (action instanceof PassportProfile.Action.AccountSuccess) {
                    return actionAccountSuccessTransform((PassportProfile.Action.AccountSuccess) action);
                }
                if (action instanceof PassportProfile.Action.AccountWithMessage) {
                    PassportProfile.Action.AccountWithMessage accountWithMessage = (PassportProfile.Action.AccountWithMessage) action;
                    return TripleBuildersKt.m167277b(new PassportProfile.State.Content(accountWithMessage.getAccount()), new PassportProfile.Effect.ShowSuccessMessage(accountWithMessage.getSuccessMessage()));
                }
                if (action instanceof PassportProfile.Action.StartEmailProcess) {
                    return TripleBuildersKt.m167278c(new PassportProfile.State.Loading(((PassportProfile.Action.StartEmailProcess) action).getAccount()), new ChangeEmailCommand(C26587m.f189184a));
                }
                if (action instanceof PassportProfile.Action.AccountFailed) {
                    error = new PassportProfile.State.Error(((PassportProfile.Action.AccountFailed) action).getFailure());
                } else {
                    error = state;
                    if (action instanceof PassportProfile.Action.FinishWithCancel) {
                        return TripleBuildersKt.m167277b(state, new PassportProfile.Effect.FinishWithCancel(null, 1, null));
                    }
                }
                return TripleBuildersKt.m167276a(error);
            }
            accountCommand = new AccountCommand(((PassportProfile.Action.InitEmailProcess) action).getAccountToken(), C26586l.f189183a);
        }
        return TripleBuildersKt.m167278c(state, accountCommand);
    }

    private final Triple<PassportProfile.State, Command<?, PassportProfile.Action>, PassportProfile.Effect> processStateLoadingAction(PassportProfile.State.Loading state, PassportProfile.Action action) {
        Object content;
        Object showFailure;
        Object content2;
        if (action instanceof PassportProfile.Action.SetEmailSuccess) {
            content = new PassportProfile.State.Content(state.getAccount());
            showFailure = new PassportProfile.Effect.ShowNextStep(((PassportProfile.Action.SetEmailSuccess) action).getProcess());
        } else if (action instanceof PassportProfile.Action.ChangeEmailFailed) {
            content = new PassportProfile.State.Content(state.getAccount());
            showFailure = new PassportProfile.Effect.ShowFailure(((PassportProfile.Action.ChangeEmailFailed) action).getFailure());
        } else if (action instanceof PassportProfile.Action.SetPhoneSuccess) {
            content = new PassportProfile.State.Content(state.getAccount());
            showFailure = new PassportProfile.Effect.ShowNextStep(((PassportProfile.Action.SetPhoneSuccess) action).getProcess());
        } else if (action instanceof PassportProfile.Action.ChangePhoneFailed) {
            content = new PassportProfile.State.Content(state.getAccount());
            showFailure = new PassportProfile.Effect.ShowFailure(((PassportProfile.Action.ChangePhoneFailed) action).getFailure());
        } else if (action instanceof PassportProfile.Action.SetPasswordSuccess) {
            content = new PassportProfile.State.Content(state.getAccount());
            showFailure = new PassportProfile.Effect.ShowNextStep(((PassportProfile.Action.SetPasswordSuccess) action).getProcess());
        } else if (action instanceof PassportProfile.Action.ChangePasswordFailed) {
            content = new PassportProfile.State.Content(state.getAccount());
            showFailure = new PassportProfile.Effect.ShowFailure(((PassportProfile.Action.ChangePasswordFailed) action).getFailure());
        } else if (action instanceof PassportProfile.Action.StartBindingSocialAccountSuccess) {
            PassportProfile.Action.StartBindingSocialAccountSuccess startBindingSocialAccountSuccess = (PassportProfile.Action.StartBindingSocialAccountSuccess) action;
            content = new PassportProfile.State.BindingProcess(state.getAccount(), startBindingSocialAccountSuccess.getProcess());
            showFailure = new PassportProfile.Effect.OpenSocialAccountService(startBindingSocialAccountSuccess.getProcess());
        } else if (action instanceof PassportProfile.Action.BindingSocialAccountFailed) {
            Failure failure = ((PassportProfile.Action.BindingSocialAccountFailed) action).getFailure();
            content = new PassportProfile.State.Content(state.getAccount());
            showFailure = new PassportProfile.Effect.ShowFailure(failure);
        } else {
            if (!(action instanceof PassportProfile.Action.BindSocialAccountError)) {
                if (action instanceof PassportProfile.Action.UnbindSocialAccountSuccess) {
                    content2 = new PassportProfile.State.Content(((PassportProfile.Action.UnbindSocialAccountSuccess) action).getAccount());
                } else if (action instanceof PassportProfile.Action.UnbindSocialAccountFailed) {
                    content = new PassportProfile.State.Content(state.getAccount());
                    showFailure = new PassportProfile.Effect.ShowFailure(((PassportProfile.Action.UnbindSocialAccountFailed) action).getFailure());
                } else {
                    content2 = state;
                    if (action instanceof PassportProfile.Action.FinishWithCancel) {
                        return TripleBuildersKt.m167277b(state, new PassportProfile.Effect.FinishWithCancel(null, 1, null));
                    }
                }
                return TripleBuildersKt.m167276a(content2);
            }
            content = new PassportProfile.State.Content(state.getAccount());
            showFailure = new PassportProfile.Effect.ShowBindErrorDialog(((PassportProfile.Action.BindSocialAccountError) action).getFailure());
        }
        return TripleBuildersKt.m167277b(content, showFailure);
    }

    @Override // ru.yoomoney.sdk.auth.passport.PassportProfile.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<PassportProfile.State, Command<?, PassportProfile.Action>, PassportProfile.Effect> invoke(@NotNull PassportProfile.State state, @NotNull PassportProfile.Action action) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        PassportProfileAnalyticsLogger passportProfileAnalyticsLogger = this.analyticsLogger;
        if (passportProfileAnalyticsLogger != null) {
            passportProfileAnalyticsLogger.invoke(state, action);
        }
        if (state instanceof PassportProfile.State.Init) {
            return processStateInitAction((PassportProfile.State.Init) state, action);
        }
        if (state instanceof PassportProfile.State.Content) {
            return processStateContentAction((PassportProfile.State.Content) state, action);
        }
        if (state instanceof PassportProfile.State.Loading) {
            return processStateLoadingAction((PassportProfile.State.Loading) state, action);
        }
        if (state instanceof PassportProfile.State.BindingProcess) {
            return processStateBindingProcessAction((PassportProfile.State.BindingProcess) state, action);
        }
        if (state instanceof PassportProfile.State.Error) {
            return processStateErrorAction((PassportProfile.State.Error) state, action);
        }
        throw new NoWhenBranchMatchedException();
    }
}
