package ru.yoomoney.sdk.auth.api.p437di.account;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import kotlin.Lazy;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.RemoteConfig;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.api.ClientAppParams;
import ru.yoomoney.sdk.auth.api.account.AccountApi;
import ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeApi;
import ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeApi;
import ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeApi;
import ru.yoomoney.sdk.auth.api.account.select.SelectAccountFragment;
import ru.yoomoney.sdk.auth.api.account.select.p436di.SelectAccountModule;
import ru.yoomoney.sdk.auth.api.account.select.p436di.SelectAccountModule_ProvideSelectAccountFragmentFactory;
import ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountApi;
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentApi;
import ru.yoomoney.sdk.auth.api.login.LoginApi;
import ru.yoomoney.sdk.auth.api.login.LoginEnterFragment;
import ru.yoomoney.sdk.auth.api.login.p438di.LoginEnterModule;
import ru.yoomoney.sdk.auth.api.login.p438di.LoginEnterModule_ProvideLoginEnterFragmentFactory;
import ru.yoomoney.sdk.auth.api.migration.MigrationApi;
import ru.yoomoney.sdk.auth.api.p437di.AccountApiModule;
import ru.yoomoney.sdk.auth.api.p437di.AccountApiModule_AccountRepositoryFactory;
import ru.yoomoney.sdk.auth.api.p437di.AccountApiModule_EnrollmentRepositoryFactory;
import ru.yoomoney.sdk.auth.api.p437di.AccountApiModule_LoginRepositoryFactory;
import ru.yoomoney.sdk.auth.api.p437di.AccountApiModule_PasswordRecoveryRepositoryFactory;
import ru.yoomoney.sdk.auth.api.p437di.ActivityFragmentFactory;
import ru.yoomoney.sdk.auth.api.p437di.ProfileApiModule;
import ru.yoomoney.sdk.auth.api.p437di.ProfileApiModule_ChangeEmailRepositoryFactory;
import ru.yoomoney.sdk.auth.api.p437di.ProfileApiModule_ChangePasswordRepositoryFactory;
import ru.yoomoney.sdk.auth.api.p437di.ProfileApiModule_ChangePhoneRepositoryFactory;
import ru.yoomoney.sdk.auth.api.p437di.ProfileApiModule_SocialAccountRepositoryImplFactory;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryApi;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.confirmationHelp.ConfirmationHelpFragment;
import ru.yoomoney.sdk.auth.confirmationHelp.p442di.ConfirmationHelpModule;
import ru.yoomoney.sdk.auth.confirmationHelp.p442di.ConfirmationHelpModule_ProvideConfirmationHelpFragmentFactory;
import ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment;
import ru.yoomoney.sdk.auth.email.confirm.p443di.AccountEmailConfirmModule;
import ru.yoomoney.sdk.auth.email.confirm.p443di.AccountEmailConfirmModule_ProvideEmailConfirmFragmentFactory;
import ru.yoomoney.sdk.auth.email.enter.EmailEnterFragment;
import ru.yoomoney.sdk.auth.email.enter.p444di.AccountEmailEnterModule;
import ru.yoomoney.sdk.auth.email.enter.p444di.AccountEmailEnterModule_ProvideEnterEmailFragmentFactory;
import ru.yoomoney.sdk.auth.events.BusinessLogicEventSubscriber;
import ru.yoomoney.sdk.auth.finishing.failure.AuthFinishingFailureFragment;
import ru.yoomoney.sdk.auth.finishing.failure.p446di.AuthFinishingFailureModule;
import ru.yoomoney.sdk.auth.finishing.failure.p446di.C26438x2d44cde6;
import ru.yoomoney.sdk.auth.nickname.NicknameFragment;
import ru.yoomoney.sdk.auth.nickname.p449di.NicknameModule;
import ru.yoomoney.sdk.auth.nickname.p449di.NicknameModule_ProvideNicknameFragmentFactory;
import ru.yoomoney.sdk.auth.oauth.failure.OauthFailureFragment;
import ru.yoomoney.sdk.auth.oauth.failure.p450di.OauthFailureModule;
import ru.yoomoney.sdk.auth.oauth.failure.p450di.OauthFailureModule_ProvideOauthFailureFragmentFactory;
import ru.yoomoney.sdk.auth.passport.PassportProfileFragment;
import ru.yoomoney.sdk.auth.passport.p452di.PassportProfileModule;
import ru.yoomoney.sdk.auth.passport.p452di.PassportProfileModule_ProvideProfileFragmentFactory;
import ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment;
import ru.yoomoney.sdk.auth.password.create.p453di.AccountPasswordCreateModule;
import ru.yoomoney.sdk.auth.password.create.p453di.AccountPasswordCreateModule_ProvidePasswordCreateFragmentFactory;
import ru.yoomoney.sdk.auth.password.enter.PasswordEnterFragment;
import ru.yoomoney.sdk.auth.password.enter.p454di.AccountPasswordEnterModule;
import ru.yoomoney.sdk.auth.password.enter.p454di.AccountPasswordEnterModule_ProvidePasswordEnterFragmentFactory;
import ru.yoomoney.sdk.auth.password.finish.PasswordFinishFragment;
import ru.yoomoney.sdk.auth.password.finish.p455di.PasswordFinishModule;
import ru.yoomoney.sdk.auth.password.finish.p455di.PasswordFinishModule_ProvidePasswordFinishFragmentFactory;
import ru.yoomoney.sdk.auth.phone.confirm.PhoneConfirmFragment;
import ru.yoomoney.sdk.auth.phone.confirm.p456di.AccountPhoneConfirmModule;
import ru.yoomoney.sdk.auth.phone.confirm.p456di.AccountPhoneConfirmModule_ProvidePhoneConfirmFragmentFactory;
import ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment;
import ru.yoomoney.sdk.auth.phone.enter.p457di.AccountPhoneEnterModule;
import ru.yoomoney.sdk.auth.phone.enter.p457di.AccountPhoneEnterModule_ProvidePhoneEnterFragmentFactory;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.support.TechnicalSupportFragment;
import ru.yoomoney.sdk.auth.support.p463di.TechnicalSupportModule;
import ru.yoomoney.sdk.auth.support.p463di.TechnicalSupportModule_ProvideTechnicalSupportFragmentFactory;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes7.dex */
@DaggerGenerated
public final class DaggerAccountEntryActivityComponent {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.di.account.DaggerAccountEntryActivityComponent$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C26207a implements AccountEntryActivityComponent {

        /* JADX INFO: renamed from: A */
        public AccountPasswordEnterModule_ProvidePasswordEnterFragmentFactory f188393A;

        /* JADX INFO: renamed from: B */
        public PasswordFinishModule_ProvidePasswordFinishFragmentFactory f188394B;

        /* JADX INFO: renamed from: C */
        public TechnicalSupportModule_ProvideTechnicalSupportFragmentFactory f188395C;

        /* JADX INFO: renamed from: D */
        public NicknameModule_ProvideNicknameFragmentFactory f188396D;

        /* JADX INFO: renamed from: E */
        public AccountApiModule_LoginRepositoryFactory f188397E;

        /* JADX INFO: renamed from: F */
        public SelectAccountModule_ProvideSelectAccountFragmentFactory f188398F;

        /* JADX INFO: renamed from: G */
        public LoginEnterModule_ProvideLoginEnterFragmentFactory f188399G;

        /* JADX INFO: renamed from: H */
        public ConfirmationHelpModule_ProvideConfirmationHelpFragmentFactory f188400H;

        /* JADX INFO: renamed from: I */
        public C26438x2d44cde6 f188401I;

        /* JADX INFO: renamed from: J */
        public OauthFailureModule_ProvideOauthFailureFragmentFactory f188402J;

        /* JADX INFO: renamed from: a */
        public final AccountEntryModule f188403a;

        /* JADX INFO: renamed from: b */
        public Factory f188404b;

        /* JADX INFO: renamed from: c */
        public Factory f188405c;

        /* JADX INFO: renamed from: d */
        public ProfileApiModule_ChangePasswordRepositoryFactory f188406d;

        /* JADX INFO: renamed from: e */
        public Factory f188407e;

        /* JADX INFO: renamed from: f */
        public Factory f188408f;

        /* JADX INFO: renamed from: g */
        public Factory f188409g;

        /* JADX INFO: renamed from: h */
        public Factory f188410h;

        /* JADX INFO: renamed from: i */
        public AccountApiModule_PasswordRecoveryRepositoryFactory f188411i;

        /* JADX INFO: renamed from: j */
        public Provider<Router> f188412j;

        /* JADX INFO: renamed from: k */
        public Provider<ProcessMapper> f188413k;

        /* JADX INFO: renamed from: l */
        public AccountEntryModule_ProvideFailureMapperFactory f188414l;

        /* JADX INFO: renamed from: m */
        public Factory f188415m;

        /* JADX INFO: renamed from: n */
        public Factory f188416n;

        /* JADX INFO: renamed from: o */
        public AccountPasswordCreateModule_ProvidePasswordCreateFragmentFactory f188417o;

        /* JADX INFO: renamed from: p */
        public Factory f188418p;

        /* JADX INFO: renamed from: q */
        public Factory f188419q;

        /* JADX INFO: renamed from: r */
        public AccountApiModule_AccountRepositoryFactory f188420r;

        /* JADX INFO: renamed from: s */
        public ProfileApiModule_ChangeEmailRepositoryFactory f188421s;

        /* JADX INFO: renamed from: t */
        public ProfileApiModule_ChangePhoneRepositoryFactory f188422t;

        /* JADX INFO: renamed from: u */
        public Factory f188423u;

        /* JADX INFO: renamed from: v */
        public PassportProfileModule_ProvideProfileFragmentFactory f188424v;

        /* JADX INFO: renamed from: w */
        public AccountEmailConfirmModule_ProvideEmailConfirmFragmentFactory f188425w;

        /* JADX INFO: renamed from: x */
        public AccountEmailEnterModule_ProvideEnterEmailFragmentFactory f188426x;

        /* JADX INFO: renamed from: y */
        public AccountPhoneEnterModule_ProvidePhoneEnterFragmentFactory f188427y;

        /* JADX INFO: renamed from: z */
        public AccountPhoneConfirmModule_ProvidePhoneConfirmFragmentFactory f188428z;

        public C26207a(AccountPasswordCreateModule accountPasswordCreateModule, AccountEntryModule accountEntryModule, AccountApiModule accountApiModule, ProfileApiModule profileApiModule, PassportProfileModule passportProfileModule, AccountEmailConfirmModule accountEmailConfirmModule, AccountEmailEnterModule accountEmailEnterModule, AccountPhoneEnterModule accountPhoneEnterModule, AccountPhoneConfirmModule accountPhoneConfirmModule, AccountPasswordEnterModule accountPasswordEnterModule, PasswordFinishModule passwordFinishModule, TechnicalSupportModule technicalSupportModule, NicknameModule nicknameModule, SelectAccountModule selectAccountModule, LoginEnterModule loginEnterModule, ConfirmationHelpModule confirmationHelpModule, AuthFinishingFailureModule authFinishingFailureModule, OauthFailureModule oauthFailureModule, Context context, Lazy lazy, Lazy lazy2, ResultData resultData, YooProfiler yooProfiler, AccountApi accountApi, EmailChangeApi emailChangeApi, PhoneChangeApi phoneChangeApi, PasswordChangeApi passwordChangeApi, SocialAccountApi socialAccountApi, String str, PasswordRecoveryApi passwordRecoveryApi, ClientAppParams clientAppParams, Boolean bool, EnrollmentApi enrollmentApi, LoginApi loginApi, ServerTimeRepository serverTimeRepository, BusinessLogicEventSubscriber businessLogicEventSubscriber, AnalyticsLogger analyticsLogger) {
            this.f188403a = accountEntryModule;
            m166017a(accountPasswordCreateModule, accountEntryModule, accountApiModule, profileApiModule, passportProfileModule, accountEmailConfirmModule, accountEmailEnterModule, accountPhoneEnterModule, accountPhoneConfirmModule, accountPasswordEnterModule, passwordFinishModule, technicalSupportModule, nicknameModule, selectAccountModule, loginEnterModule, confirmationHelpModule, authFinishingFailureModule, oauthFailureModule, context, lazy, lazy2, resultData, yooProfiler, accountApi, emailChangeApi, phoneChangeApi, passwordChangeApi, socialAccountApi, str, passwordRecoveryApi, clientAppParams, bool, enrollmentApi, loginApi, serverTimeRepository, businessLogicEventSubscriber, analyticsLogger);
        }

        /* JADX INFO: renamed from: a */
        public final void m166017a(AccountPasswordCreateModule accountPasswordCreateModule, AccountEntryModule accountEntryModule, AccountApiModule accountApiModule, ProfileApiModule profileApiModule, PassportProfileModule passportProfileModule, AccountEmailConfirmModule accountEmailConfirmModule, AccountEmailEnterModule accountEmailEnterModule, AccountPhoneEnterModule accountPhoneEnterModule, AccountPhoneConfirmModule accountPhoneConfirmModule, AccountPasswordEnterModule accountPasswordEnterModule, PasswordFinishModule passwordFinishModule, TechnicalSupportModule technicalSupportModule, NicknameModule nicknameModule, SelectAccountModule selectAccountModule, LoginEnterModule loginEnterModule, ConfirmationHelpModule confirmationHelpModule, AuthFinishingFailureModule authFinishingFailureModule, OauthFailureModule oauthFailureModule, Context context, Lazy lazy, Lazy lazy2, ResultData resultData, YooProfiler yooProfiler, AccountApi accountApi, EmailChangeApi emailChangeApi, PhoneChangeApi phoneChangeApi, PasswordChangeApi passwordChangeApi, SocialAccountApi socialAccountApi, String str, PasswordRecoveryApi passwordRecoveryApi, ClientAppParams clientAppParams, Boolean bool, EnrollmentApi enrollmentApi, LoginApi loginApi, ServerTimeRepository serverTimeRepository, BusinessLogicEventSubscriber businessLogicEventSubscriber, AnalyticsLogger analyticsLogger) {
            this.f188404b = InstanceFactory.m143800a(passwordChangeApi);
            Factory factoryM143800a = InstanceFactory.m143800a(str);
            this.f188405c = factoryM143800a;
            this.f188406d = ProfileApiModule_ChangePasswordRepositoryFactory.create(profileApiModule, this.f188404b, factoryM143800a);
            this.f188407e = InstanceFactory.m143800a(passwordRecoveryApi);
            this.f188408f = InstanceFactory.m143800a(clientAppParams);
            this.f188409g = InstanceFactory.m143800a(serverTimeRepository);
            Factory factoryM143800a2 = InstanceFactory.m143800a(bool);
            this.f188410h = factoryM143800a2;
            this.f188411i = AccountApiModule_PasswordRecoveryRepositoryFactory.create(accountApiModule, this.f188407e, this.f188408f, this.f188409g, factoryM143800a2);
            this.f188412j = DoubleCheck.m143798d(AccountEntryModule_ProvideRouterFactory.create(accountEntryModule));
            this.f188413k = DoubleCheck.m143798d(AccountEntryModule_ProvideProcessMapperFactory.create(accountEntryModule));
            this.f188414l = AccountEntryModule_ProvideFailureMapperFactory.create(accountEntryModule, InstanceFactory.m143800a(context));
            this.f188415m = InstanceFactory.m143800a(lazy2);
            Factory factoryM143801b = InstanceFactory.m143801b(analyticsLogger);
            this.f188416n = factoryM143801b;
            this.f188417o = AccountPasswordCreateModule_ProvidePasswordCreateFragmentFactory.create(accountPasswordCreateModule, this.f188406d, this.f188411i, this.f188412j, this.f188413k, this.f188414l, this.f188415m, this.f188409g, factoryM143801b);
            this.f188418p = InstanceFactory.m143800a(resultData);
            this.f188419q = InstanceFactory.m143800a(lazy);
            this.f188420r = AccountApiModule_AccountRepositoryFactory.create(accountApiModule, InstanceFactory.m143800a(accountApi));
            this.f188421s = ProfileApiModule_ChangeEmailRepositoryFactory.create(profileApiModule, InstanceFactory.m143800a(emailChangeApi), this.f188405c);
            this.f188422t = ProfileApiModule_ChangePhoneRepositoryFactory.create(profileApiModule, InstanceFactory.m143800a(phoneChangeApi), this.f188405c);
            this.f188423u = InstanceFactory.m143800a(yooProfiler);
            this.f188424v = PassportProfileModule_ProvideProfileFragmentFactory.create(passportProfileModule, this.f188418p, this.f188419q, this.f188420r, this.f188421s, this.f188422t, this.f188406d, this.f188423u, this.f188412j, this.f188413k, this.f188414l, this.f188416n, this.f188409g, ProfileApiModule_SocialAccountRepositoryImplFactory.create(profileApiModule, InstanceFactory.m143800a(socialAccountApi), this.f188405c), this.f188408f, this.f188415m);
            this.f188425w = AccountEmailConfirmModule_ProvideEmailConfirmFragmentFactory.create(accountEmailConfirmModule, this.f188421s, this.f188406d, this.f188411i, this.f188419q, this.f188412j, this.f188413k, this.f188414l, this.f188409g);
            this.f188426x = AccountEmailEnterModule_ProvideEnterEmailFragmentFactory.create(accountEmailEnterModule, this.f188421s, this.f188412j, this.f188413k, this.f188414l, this.f188418p, this.f188415m, this.f188409g, this.f188419q);
            this.f188427y = AccountPhoneEnterModule_ProvidePhoneEnterFragmentFactory.create(accountPhoneEnterModule, this.f188422t, this.f188411i, this.f188412j, this.f188419q, this.f188413k, this.f188414l, this.f188418p, this.f188409g, this.f188416n);
            this.f188428z = AccountPhoneConfirmModule_ProvidePhoneConfirmFragmentFactory.create(accountPhoneConfirmModule, this.f188421s, this.f188422t, this.f188406d, this.f188411i, this.f188419q, this.f188412j, this.f188413k, this.f188414l, this.f188418p, this.f188409g);
            this.f188393A = AccountPasswordEnterModule_ProvidePasswordEnterFragmentFactory.create(accountPasswordEnterModule, this.f188421s, this.f188406d, this.f188411i, this.f188412j, this.f188419q, this.f188413k, this.f188414l, this.f188409g, this.f188423u);
            this.f188394B = PasswordFinishModule_ProvidePasswordFinishFragmentFactory.create(passwordFinishModule, this.f188419q, this.f188412j, this.f188413k, this.f188414l, InstanceFactory.m143800a(businessLogicEventSubscriber), this.f188416n);
            this.f188395C = TechnicalSupportModule_ProvideTechnicalSupportFragmentFactory.create(technicalSupportModule, this.f188419q, this.f188412j, this.f188413k, this.f188414l);
            this.f188396D = NicknameModule_ProvideNicknameFragmentFactory.create(nicknameModule, this.f188418p, this.f188419q, this.f188420r, this.f188412j, this.f188413k, this.f188414l, this.f188416n);
            this.f188397E = AccountApiModule_LoginRepositoryFactory.create(accountApiModule, InstanceFactory.m143800a(loginApi), this.f188408f, this.f188409g, this.f188410h);
            this.f188398F = SelectAccountModule_ProvideSelectAccountFragmentFactory.create(selectAccountModule, this.f188397E, AccountApiModule_EnrollmentRepositoryFactory.create(accountApiModule, InstanceFactory.m143800a(enrollmentApi), this.f188408f, this.f188409g, this.f188410h), this.f188411i, this.f188409g, this.f188412j, this.f188413k, this.f188414l, this.f188416n, this.f188418p);
            this.f188399G = LoginEnterModule_ProvideLoginEnterFragmentFactory.create(loginEnterModule, this.f188419q, this.f188397E, this.f188412j, this.f188413k, this.f188414l, this.f188418p, this.f188409g, this.f188416n);
            this.f188400H = ConfirmationHelpModule_ProvideConfirmationHelpFragmentFactory.create(confirmationHelpModule, this.f188419q, this.f188412j, this.f188413k, this.f188414l);
            this.f188401I = C26438x2d44cde6.create(authFinishingFailureModule, this.f188419q, this.f188412j, this.f188413k, this.f188414l);
            this.f188402J = OauthFailureModule_ProvideOauthFailureFragmentFactory.create(oauthFailureModule, this.f188412j, this.f188413k, this.f188414l);
        }

        @Override // ru.yoomoney.sdk.auth.api.p437di.account.AccountEntryActivityComponent
        public final ActivityFragmentFactory factory() {
            return C26206x30ec51c9.providesAuthEntryActivityFragmentFactory(this.f188403a, MapBuilder.m143806b(15).m143808c(PasswordCreateFragment.class, this.f188417o).m143808c(PassportProfileFragment.class, this.f188424v).m143808c(EmailConfirmFragment.class, this.f188425w).m143808c(EmailEnterFragment.class, this.f188426x).m143808c(PhoneEnterFragment.class, this.f188427y).m143808c(PhoneConfirmFragment.class, this.f188428z).m143808c(PasswordEnterFragment.class, this.f188393A).m143808c(PasswordFinishFragment.class, this.f188394B).m143808c(TechnicalSupportFragment.class, this.f188395C).m143808c(NicknameFragment.class, this.f188396D).m143808c(SelectAccountFragment.class, this.f188398F).m143808c(LoginEnterFragment.class, this.f188399G).m143808c(ConfirmationHelpFragment.class, this.f188400H).m143808c(AuthFinishingFailureFragment.class, this.f188401I).m143808c(OauthFailureFragment.class, this.f188402J).m143807a());
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.di.account.DaggerAccountEntryActivityComponent$b */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26208b implements AccountEntryActivityComponent.Builder {

        /* JADX INFO: renamed from: a */
        public Context f188429a;

        /* JADX INFO: renamed from: b */
        public Lazy<Config> f188430b;

        /* JADX INFO: renamed from: c */
        public Lazy<RemoteConfig> f188431c;

        /* JADX INFO: renamed from: d */
        public ResultData f188432d;

        /* JADX INFO: renamed from: e */
        public YooProfiler f188433e;

        /* JADX INFO: renamed from: f */
        public AccountApi f188434f;

        /* JADX INFO: renamed from: g */
        public EmailChangeApi f188435g;

        /* JADX INFO: renamed from: h */
        public PhoneChangeApi f188436h;

        /* JADX INFO: renamed from: i */
        public PasswordChangeApi f188437i;

        /* JADX INFO: renamed from: j */
        public SocialAccountApi f188438j;

        /* JADX INFO: renamed from: k */
        public String f188439k;

        /* JADX INFO: renamed from: l */
        public PasswordRecoveryApi f188440l;

        /* JADX INFO: renamed from: m */
        public ClientAppParams f188441m;

        /* JADX INFO: renamed from: n */
        public Boolean f188442n;

        /* JADX INFO: renamed from: o */
        public EnrollmentApi f188443o;

        /* JADX INFO: renamed from: p */
        public MigrationApi f188444p;

        /* JADX INFO: renamed from: q */
        public LoginApi f188445q;

        /* JADX INFO: renamed from: r */
        public ServerTimeRepository f188446r;

        /* JADX INFO: renamed from: s */
        public BusinessLogicEventSubscriber f188447s;

        /* JADX INFO: renamed from: t */
        public AnalyticsLogger f188448t;

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder accountApi(AccountApi accountApi) {
            this.f188434f = (AccountApi) Preconditions.m143817b(accountApi);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder accountToken(String str) {
            this.f188439k = (String) Preconditions.m143817b(str);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder analyticsLogger(AnalyticsLogger analyticsLogger) {
            this.f188448t = analyticsLogger;
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent build() {
            Preconditions.m143816a(this.f188429a, Context.class);
            Preconditions.m143816a(this.f188430b, Lazy.class);
            Preconditions.m143816a(this.f188431c, Lazy.class);
            Preconditions.m143816a(this.f188432d, ResultData.class);
            Preconditions.m143816a(this.f188433e, YooProfiler.class);
            Preconditions.m143816a(this.f188434f, AccountApi.class);
            Preconditions.m143816a(this.f188435g, EmailChangeApi.class);
            Preconditions.m143816a(this.f188436h, PhoneChangeApi.class);
            Preconditions.m143816a(this.f188437i, PasswordChangeApi.class);
            Preconditions.m143816a(this.f188438j, SocialAccountApi.class);
            Preconditions.m143816a(this.f188439k, String.class);
            Preconditions.m143816a(this.f188440l, PasswordRecoveryApi.class);
            Preconditions.m143816a(this.f188441m, ClientAppParams.class);
            Preconditions.m143816a(this.f188442n, Boolean.class);
            Preconditions.m143816a(this.f188443o, EnrollmentApi.class);
            Preconditions.m143816a(this.f188444p, MigrationApi.class);
            Preconditions.m143816a(this.f188445q, LoginApi.class);
            Preconditions.m143816a(this.f188446r, ServerTimeRepository.class);
            Preconditions.m143816a(this.f188447s, BusinessLogicEventSubscriber.class);
            return new C26207a(new AccountPasswordCreateModule(), new AccountEntryModule(), new AccountApiModule(), new ProfileApiModule(), new PassportProfileModule(), new AccountEmailConfirmModule(), new AccountEmailEnterModule(), new AccountPhoneEnterModule(), new AccountPhoneConfirmModule(), new AccountPasswordEnterModule(), new PasswordFinishModule(), new TechnicalSupportModule(), new NicknameModule(), new SelectAccountModule(), new LoginEnterModule(), new ConfirmationHelpModule(), new AuthFinishingFailureModule(), new OauthFailureModule(), this.f188429a, this.f188430b, this.f188431c, this.f188432d, this.f188433e, this.f188434f, this.f188435g, this.f188436h, this.f188437i, this.f188438j, this.f188439k, this.f188440l, this.f188441m, this.f188442n, this.f188443o, this.f188445q, this.f188446r, this.f188447s, this.f188448t);
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder businessLogicEventSubscriber(BusinessLogicEventSubscriber businessLogicEventSubscriber) {
            this.f188447s = (BusinessLogicEventSubscriber) Preconditions.m143817b(businessLogicEventSubscriber);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder clientIdContainer(ClientAppParams clientAppParams) {
            this.f188441m = (ClientAppParams) Preconditions.m143817b(clientAppParams);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder config(Lazy lazy) {
            this.f188430b = (Lazy) Preconditions.m143817b(lazy);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder context(Context context) {
            this.f188429a = (Context) Preconditions.m143817b(context);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder emailChangeApi(EmailChangeApi emailChangeApi) {
            this.f188435g = (EmailChangeApi) Preconditions.m143817b(emailChangeApi);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder enrollmentApi(EnrollmentApi enrollmentApi) {
            this.f188443o = (EnrollmentApi) Preconditions.m143817b(enrollmentApi);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder isDebugMode(boolean z2) {
            this.f188442n = (Boolean) Preconditions.m143817b(Boolean.valueOf(z2));
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder loginApi(LoginApi loginApi) {
            this.f188445q = (LoginApi) Preconditions.m143817b(loginApi);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder migrationApi(MigrationApi migrationApi) {
            this.f188444p = (MigrationApi) Preconditions.m143817b(migrationApi);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder passwordChangeApi(PasswordChangeApi passwordChangeApi) {
            this.f188437i = (PasswordChangeApi) Preconditions.m143817b(passwordChangeApi);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder passwordRecoveryApi(PasswordRecoveryApi passwordRecoveryApi) {
            this.f188440l = (PasswordRecoveryApi) Preconditions.m143817b(passwordRecoveryApi);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder phoneChangeApi(PhoneChangeApi phoneChangeApi) {
            this.f188436h = (PhoneChangeApi) Preconditions.m143817b(phoneChangeApi);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder profiler(YooProfiler yooProfiler) {
            this.f188433e = (YooProfiler) Preconditions.m143817b(yooProfiler);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder remoteConfig(Lazy lazy) {
            this.f188431c = (Lazy) Preconditions.m143817b(lazy);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder resultData(ResultData resultData) {
            this.f188432d = (ResultData) Preconditions.m143817b(resultData);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder serverTimeRepository(ServerTimeRepository serverTimeRepository) {
            this.f188446r = (ServerTimeRepository) Preconditions.m143817b(serverTimeRepository);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.account.AccountEntryActivityComponent.Builder
        public final AccountEntryActivityComponent.Builder socialAccountApi(SocialAccountApi socialAccountApi) {
            this.f188438j = (SocialAccountApi) Preconditions.m143817b(socialAccountApi);
            return this;
        }
    }

    private DaggerAccountEntryActivityComponent() {
    }

    public static AccountEntryActivityComponent.Builder builder() {
        return new C26208b();
    }
}
