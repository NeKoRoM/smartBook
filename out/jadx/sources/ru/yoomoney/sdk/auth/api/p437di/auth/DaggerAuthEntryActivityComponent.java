package ru.yoomoney.sdk.auth.api.p437di.auth;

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
import ru.yoomoney.sdk.auth.about.AboutFragment;
import ru.yoomoney.sdk.auth.about.p435di.AboutModule;
import ru.yoomoney.sdk.auth.about.p435di.AboutModule_ProvideAboutFragmentFactory;
import ru.yoomoney.sdk.auth.about.p435di.IdentificationModule;
import ru.yoomoney.sdk.auth.about.p435di.IdentificationModule_ProvideIdentificationInfoFragmentFactory;
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.api.ClientAppParams;
import ru.yoomoney.sdk.auth.api.account.AccountApi;
import ru.yoomoney.sdk.auth.api.account.select.SelectAccountFragment;
import ru.yoomoney.sdk.auth.api.account.select.p436di.SelectAccountModule;
import ru.yoomoney.sdk.auth.api.account.select.p436di.SelectAccountModule_ProvideSelectAccountFragmentFactory;
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentApi;
import ru.yoomoney.sdk.auth.api.login.LoginApi;
import ru.yoomoney.sdk.auth.api.login.LoginEnterFragment;
import ru.yoomoney.sdk.auth.api.login.p438di.LoginEnterModule;
import ru.yoomoney.sdk.auth.api.login.p438di.LoginEnterModule_ProvideLoginEnterFragmentFactory;
import ru.yoomoney.sdk.auth.api.migration.MigrationApi;
import ru.yoomoney.sdk.auth.api.migration.hardMigration.HardMigrationFragment;
import ru.yoomoney.sdk.auth.api.migration.hardMigration.p439di.HardMigrationModule;
import ru.yoomoney.sdk.auth.api.migration.hardMigration.p439di.HardMigrationModule_ProvideHardMigrationFragmentFactory;
import ru.yoomoney.sdk.auth.api.migration.softMigration.SoftMigrationFragment;
import ru.yoomoney.sdk.auth.api.migration.softMigration.p440di.SoftMigrationModule;
import ru.yoomoney.sdk.auth.api.migration.softMigration.p440di.SoftMigrationModule_ProvideSoftMigrationFragmentFactory;
import ru.yoomoney.sdk.auth.api.p437di.AccountApiModule;
import ru.yoomoney.sdk.auth.api.p437di.AccountApiModule_AccountRepositoryFactory;
import ru.yoomoney.sdk.auth.api.p437di.AccountApiModule_EnrollmentRepositoryFactory;
import ru.yoomoney.sdk.auth.api.p437di.AccountApiModule_LoginRepositoryFactory;
import ru.yoomoney.sdk.auth.api.p437di.AccountApiModule_MigrationRepositoryFactory;
import ru.yoomoney.sdk.auth.api.p437di.AccountApiModule_PasswordRecoveryRepositoryFactory;
import ru.yoomoney.sdk.auth.api.p437di.ActivityFragmentFactory;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryApi;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.confirmationHelp.ConfirmationHelpFragment;
import ru.yoomoney.sdk.auth.confirmationHelp.p442di.ConfirmationHelpModule;
import ru.yoomoney.sdk.auth.confirmationHelp.p442di.ConfirmationHelpModule_ProvideConfirmationHelpFragmentFactory;
import ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment;
import ru.yoomoney.sdk.auth.email.confirm.p443di.AuthEmailConfirmModule;
import ru.yoomoney.sdk.auth.email.confirm.p443di.AuthEmailConfirmModule_ProvideEmailConfirmFragmentFactory;
import ru.yoomoney.sdk.auth.email.enter.EmailEnterFragment;
import ru.yoomoney.sdk.auth.email.enter.p444di.AuthEmailEnterModule;
import ru.yoomoney.sdk.auth.email.enter.p444di.AuthEmailEnterModule_ProvideEnterEmailFragmentFactory;
import ru.yoomoney.sdk.auth.email.select.EmailSelectFragment;
import ru.yoomoney.sdk.auth.email.select.p445di.EmailSelectModule;
import ru.yoomoney.sdk.auth.email.select.p445di.EmailSelectModule_ProvideEnterEmailFragmentFactory;
import ru.yoomoney.sdk.auth.finishing.failure.AuthFinishingFailureFragment;
import ru.yoomoney.sdk.auth.finishing.failure.p446di.AuthFinishingFailureModule;
import ru.yoomoney.sdk.auth.finishing.failure.p446di.C26438x2d44cde6;
import ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment;
import ru.yoomoney.sdk.auth.finishing.success.p447di.AuthFinishingSuccessModule;
import ru.yoomoney.sdk.auth.finishing.success.p447di.AuthFinishingSuccessModule_ProvidesAuthLoadingFragmentFactory;
import ru.yoomoney.sdk.auth.identification.info.IdentificationInfoFragment;
import ru.yoomoney.sdk.auth.loading.AuthLoadingFragment;
import ru.yoomoney.sdk.auth.loading.p448di.AuthLoadingModule;
import ru.yoomoney.sdk.auth.loading.p448di.AuthLoadingModule_ProvidesAuthLoadingFragmentFactory;
import ru.yoomoney.sdk.auth.oauth.failure.OauthFailureFragment;
import ru.yoomoney.sdk.auth.oauth.failure.p450di.OauthFailureModule;
import ru.yoomoney.sdk.auth.oauth.failure.p450di.OauthFailureModule_ProvideOauthFailureFragmentFactory;
import ru.yoomoney.sdk.auth.oauth.notFound.OauthNotFoundFragment;
import ru.yoomoney.sdk.auth.oauth.notFound.p451di.OauthNotFoundModule;
import ru.yoomoney.sdk.auth.oauth.notFound.p451di.OauthNotFoundModule_ProvideOauthNotFoundFragmentFactory;
import ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment;
import ru.yoomoney.sdk.auth.password.create.p453di.AuthPasswordCreateModule;
import ru.yoomoney.sdk.auth.password.create.p453di.AuthPasswordCreateModule_ProvidePasswordCreateFragmentFactory;
import ru.yoomoney.sdk.auth.password.enter.PasswordEnterFragment;
import ru.yoomoney.sdk.auth.password.enter.p454di.AuthPasswordEnterModule;
import ru.yoomoney.sdk.auth.password.enter.p454di.AuthPasswordEnterModule_ProvidePasswordEnterFragmentFactory;
import ru.yoomoney.sdk.auth.phone.confirm.PhoneConfirmFragment;
import ru.yoomoney.sdk.auth.phone.confirm.p456di.AuthPhoneConfirmModule;
import ru.yoomoney.sdk.auth.phone.confirm.p456di.AuthPhoneConfirmModule_ProvidePhoneConfirmFragmentFactory;
import ru.yoomoney.sdk.auth.phone.enter.PhoneEnterFragment;
import ru.yoomoney.sdk.auth.phone.enter.p457di.AuthPhoneEnterModule;
import ru.yoomoney.sdk.auth.phone.enter.p457di.AuthPhoneEnterModule_ProvidePhoneEnterFragmentFactory;
import ru.yoomoney.sdk.auth.phone.select.PhoneSelectFragment;
import ru.yoomoney.sdk.auth.phone.select.p458di.PhoneSelectModule;
import ru.yoomoney.sdk.auth.phone.select.p458di.PhoneSelectModule_ProvidePhoneSelectFragmentFactory;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.support.TechnicalSupportFragment;
import ru.yoomoney.sdk.auth.support.p463di.TechnicalSupportModule;
import ru.yoomoney.sdk.auth.support.p463di.TechnicalSupportModule_ProvideTechnicalSupportFragmentFactory;
import ru.yoomoney.sdk.auth.yandexAcquire.enrollment.YandexAcquireEnrollmentFragment;
import ru.yoomoney.sdk.auth.yandexAcquire.enrollment.p465di.C26895x5ae3bc28;
import ru.yoomoney.sdk.auth.yandexAcquire.enrollment.p465di.YandexAcquireEnrollmentModule;
import ru.yoomoney.sdk.auth.yandexAcquire.login.YandexAcquireLoginFragment;
import ru.yoomoney.sdk.auth.yandexAcquire.login.p466di.C26904xf6323a4;
import ru.yoomoney.sdk.auth.yandexAcquire.login.p466di.YandexAcquireLoginModule;
import ru.yoomoney.sdk.auth.yandexAcquire.webView.YandexAcquireWebViewFragment;
import ru.yoomoney.sdk.auth.yandexAcquire.webView.p467di.C26924x7a4fdc44;
import ru.yoomoney.sdk.auth.yandexAcquire.webView.p467di.YandexAcquireWebViewModule;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes14.dex */
@DaggerGenerated
public final class DaggerAuthEntryActivityComponent {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.di.auth.DaggerAuthEntryActivityComponent$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C26210a implements AuthEntryActivityComponent {

        /* JADX INFO: renamed from: A */
        public PhoneSelectModule_ProvidePhoneSelectFragmentFactory f188450A;

        /* JADX INFO: renamed from: B */
        public EmailSelectModule_ProvideEnterEmailFragmentFactory f188451B;

        /* JADX INFO: renamed from: C */
        public C26895x5ae3bc28 f188452C;

        /* JADX INFO: renamed from: D */
        public C26904xf6323a4 f188453D;

        /* JADX INFO: renamed from: E */
        public HardMigrationModule_ProvideHardMigrationFragmentFactory f188454E;

        /* JADX INFO: renamed from: F */
        public C26924x7a4fdc44 f188455F;

        /* JADX INFO: renamed from: G */
        public AuthFinishingSuccessModule_ProvidesAuthLoadingFragmentFactory f188456G;

        /* JADX INFO: renamed from: H */
        public C26438x2d44cde6 f188457H;

        /* JADX INFO: renamed from: I */
        public SoftMigrationModule_ProvideSoftMigrationFragmentFactory f188458I;

        /* JADX INFO: renamed from: J */
        public TechnicalSupportModule_ProvideTechnicalSupportFragmentFactory f188459J;

        /* JADX INFO: renamed from: K */
        public ConfirmationHelpModule_ProvideConfirmationHelpFragmentFactory f188460K;

        /* JADX INFO: renamed from: L */
        public AboutModule_ProvideAboutFragmentFactory f188461L;

        /* JADX INFO: renamed from: M */
        public IdentificationModule_ProvideIdentificationInfoFragmentFactory f188462M;

        /* JADX INFO: renamed from: N */
        public OauthNotFoundModule_ProvideOauthNotFoundFragmentFactory f188463N;

        /* JADX INFO: renamed from: O */
        public OauthFailureModule_ProvideOauthFailureFragmentFactory f188464O;

        /* JADX INFO: renamed from: a */
        public final AuthEntryModule f188465a;

        /* JADX INFO: renamed from: b */
        public Factory f188466b;

        /* JADX INFO: renamed from: c */
        public Factory f188467c;

        /* JADX INFO: renamed from: d */
        public Factory f188468d;

        /* JADX INFO: renamed from: e */
        public Factory f188469e;

        /* JADX INFO: renamed from: f */
        public Factory f188470f;

        /* JADX INFO: renamed from: g */
        public Factory f188471g;

        /* JADX INFO: renamed from: h */
        public AccountApiModule_EnrollmentRepositoryFactory f188472h;

        /* JADX INFO: renamed from: i */
        public AccountApiModule_LoginRepositoryFactory f188473i;

        /* JADX INFO: renamed from: j */
        public AccountApiModule_MigrationRepositoryFactory f188474j;

        /* JADX INFO: renamed from: k */
        public Provider<Router> f188475k;

        /* JADX INFO: renamed from: l */
        public Provider<ProcessMapper> f188476l;

        /* JADX INFO: renamed from: m */
        public Factory f188477m;

        /* JADX INFO: renamed from: n */
        public AuthEntryModule_ProvideFailureMapperFactory f188478n;

        /* JADX INFO: renamed from: o */
        public Factory f188479o;

        /* JADX INFO: renamed from: p */
        public AuthLoadingModule_ProvidesAuthLoadingFragmentFactory f188480p;

        /* JADX INFO: renamed from: q */
        public Factory f188481q;

        /* JADX INFO: renamed from: r */
        public AuthEmailEnterModule_ProvideEnterEmailFragmentFactory f188482r;

        /* JADX INFO: renamed from: s */
        public AccountApiModule_PasswordRecoveryRepositoryFactory f188483s;

        /* JADX INFO: renamed from: t */
        public AuthEmailConfirmModule_ProvideEmailConfirmFragmentFactory f188484t;

        /* JADX INFO: renamed from: u */
        public AuthPhoneConfirmModule_ProvidePhoneConfirmFragmentFactory f188485u;

        /* JADX INFO: renamed from: v */
        public AuthPasswordCreateModule_ProvidePasswordCreateFragmentFactory f188486v;

        /* JADX INFO: renamed from: w */
        public LoginEnterModule_ProvideLoginEnterFragmentFactory f188487w;

        /* JADX INFO: renamed from: x */
        public SelectAccountModule_ProvideSelectAccountFragmentFactory f188488x;

        /* JADX INFO: renamed from: y */
        public AuthPhoneEnterModule_ProvidePhoneEnterFragmentFactory f188489y;

        /* JADX INFO: renamed from: z */
        public AuthPasswordEnterModule_ProvidePasswordEnterFragmentFactory f188490z;

        public C26210a(AuthEntryModule authEntryModule, AuthLoadingModule authLoadingModule, AccountApiModule accountApiModule, AuthEmailEnterModule authEmailEnterModule, AuthEmailConfirmModule authEmailConfirmModule, AuthPhoneConfirmModule authPhoneConfirmModule, AuthPasswordCreateModule authPasswordCreateModule, LoginEnterModule loginEnterModule, SelectAccountModule selectAccountModule, AuthPhoneEnterModule authPhoneEnterModule, AuthPasswordEnterModule authPasswordEnterModule, PhoneSelectModule phoneSelectModule, EmailSelectModule emailSelectModule, YandexAcquireEnrollmentModule yandexAcquireEnrollmentModule, YandexAcquireLoginModule yandexAcquireLoginModule, HardMigrationModule hardMigrationModule, YandexAcquireWebViewModule yandexAcquireWebViewModule, AuthFinishingSuccessModule authFinishingSuccessModule, AuthFinishingFailureModule authFinishingFailureModule, SoftMigrationModule softMigrationModule, TechnicalSupportModule technicalSupportModule, ConfirmationHelpModule confirmationHelpModule, AboutModule aboutModule, IdentificationModule identificationModule, OauthNotFoundModule oauthNotFoundModule, OauthFailureModule oauthFailureModule, Context context, Lazy<Config> lazy, Lazy<RemoteConfig> lazy2, ResultData resultData, EnrollmentApi enrollmentApi, LoginApi loginApi, MigrationApi migrationApi, AccountApi accountApi, PasswordRecoveryApi passwordRecoveryApi, YooProfiler yooProfiler, ServerTimeRepository serverTimeRepository, AnalyticsLogger analyticsLogger, ClientAppParams clientAppParams, Boolean bool) {
            this.f188465a = authEntryModule;
            m166018a(authEntryModule, authLoadingModule, accountApiModule, authEmailEnterModule, authEmailConfirmModule, authPhoneConfirmModule, authPasswordCreateModule, loginEnterModule, selectAccountModule, authPhoneEnterModule, authPasswordEnterModule, phoneSelectModule, emailSelectModule, yandexAcquireEnrollmentModule, yandexAcquireLoginModule, hardMigrationModule, yandexAcquireWebViewModule, authFinishingSuccessModule, authFinishingFailureModule, softMigrationModule, technicalSupportModule, confirmationHelpModule, aboutModule, identificationModule, oauthNotFoundModule, oauthFailureModule, context, lazy, lazy2, resultData, enrollmentApi, loginApi, migrationApi, accountApi, passwordRecoveryApi, yooProfiler, serverTimeRepository, analyticsLogger, clientAppParams, bool);
        }

        /* JADX INFO: renamed from: a */
        public final void m166018a(AuthEntryModule authEntryModule, AuthLoadingModule authLoadingModule, AccountApiModule accountApiModule, AuthEmailEnterModule authEmailEnterModule, AuthEmailConfirmModule authEmailConfirmModule, AuthPhoneConfirmModule authPhoneConfirmModule, AuthPasswordCreateModule authPasswordCreateModule, LoginEnterModule loginEnterModule, SelectAccountModule selectAccountModule, AuthPhoneEnterModule authPhoneEnterModule, AuthPasswordEnterModule authPasswordEnterModule, PhoneSelectModule phoneSelectModule, EmailSelectModule emailSelectModule, YandexAcquireEnrollmentModule yandexAcquireEnrollmentModule, YandexAcquireLoginModule yandexAcquireLoginModule, HardMigrationModule hardMigrationModule, YandexAcquireWebViewModule yandexAcquireWebViewModule, AuthFinishingSuccessModule authFinishingSuccessModule, AuthFinishingFailureModule authFinishingFailureModule, SoftMigrationModule softMigrationModule, TechnicalSupportModule technicalSupportModule, ConfirmationHelpModule confirmationHelpModule, AboutModule aboutModule, IdentificationModule identificationModule, OauthNotFoundModule oauthNotFoundModule, OauthFailureModule oauthFailureModule, Context context, Lazy<Config> lazy, Lazy<RemoteConfig> lazy2, ResultData resultData, EnrollmentApi enrollmentApi, LoginApi loginApi, MigrationApi migrationApi, AccountApi accountApi, PasswordRecoveryApi passwordRecoveryApi, YooProfiler yooProfiler, ServerTimeRepository serverTimeRepository, AnalyticsLogger analyticsLogger, ClientAppParams clientAppParams, Boolean bool) {
            this.f188466b = InstanceFactory.m143800a(resultData);
            this.f188467c = InstanceFactory.m143800a(lazy);
            this.f188468d = InstanceFactory.m143800a(enrollmentApi);
            this.f188469e = InstanceFactory.m143800a(clientAppParams);
            this.f188470f = InstanceFactory.m143800a(serverTimeRepository);
            Factory factoryM143800a = InstanceFactory.m143800a(bool);
            this.f188471g = factoryM143800a;
            this.f188472h = AccountApiModule_EnrollmentRepositoryFactory.create(accountApiModule, this.f188468d, this.f188469e, this.f188470f, factoryM143800a);
            this.f188473i = AccountApiModule_LoginRepositoryFactory.create(accountApiModule, InstanceFactory.m143800a(loginApi), this.f188469e, this.f188470f, this.f188471g);
            this.f188474j = AccountApiModule_MigrationRepositoryFactory.create(accountApiModule, InstanceFactory.m143800a(migrationApi), this.f188469e, this.f188470f, this.f188471g);
            this.f188475k = DoubleCheck.m143798d(AuthEntryModule_ProvideRouterFactory.create(authEntryModule));
            this.f188476l = DoubleCheck.m143798d(AuthEntryModule_ProvideProcessMapperFactory.create(authEntryModule));
            this.f188477m = InstanceFactory.m143800a(yooProfiler);
            this.f188478n = AuthEntryModule_ProvideFailureMapperFactory.create(authEntryModule, InstanceFactory.m143800a(context));
            Factory factoryM143800a2 = InstanceFactory.m143800a(lazy2);
            this.f188479o = factoryM143800a2;
            this.f188480p = AuthLoadingModule_ProvidesAuthLoadingFragmentFactory.create(authLoadingModule, this.f188466b, this.f188467c, this.f188472h, this.f188473i, this.f188474j, this.f188475k, this.f188476l, this.f188477m, this.f188478n, this.f188470f, factoryM143800a2);
            Factory factoryM143801b = InstanceFactory.m143801b(analyticsLogger);
            this.f188481q = factoryM143801b;
            this.f188482r = AuthEmailEnterModule_ProvideEnterEmailFragmentFactory.create(authEmailEnterModule, this.f188472h, this.f188474j, this.f188475k, this.f188476l, this.f188478n, this.f188466b, this.f188479o, this.f188470f, factoryM143801b, this.f188467c);
            AccountApiModule_PasswordRecoveryRepositoryFactory accountApiModule_PasswordRecoveryRepositoryFactoryCreate = AccountApiModule_PasswordRecoveryRepositoryFactory.create(accountApiModule, InstanceFactory.m143800a(passwordRecoveryApi), this.f188469e, this.f188470f, this.f188471g);
            this.f188483s = accountApiModule_PasswordRecoveryRepositoryFactoryCreate;
            this.f188484t = AuthEmailConfirmModule_ProvideEmailConfirmFragmentFactory.create(authEmailConfirmModule, this.f188473i, this.f188472h, this.f188474j, accountApiModule_PasswordRecoveryRepositoryFactoryCreate, this.f188467c, this.f188475k, this.f188476l, this.f188478n, this.f188470f, this.f188481q);
            this.f188485u = AuthPhoneConfirmModule_ProvidePhoneConfirmFragmentFactory.create(authPhoneConfirmModule, this.f188473i, this.f188472h, this.f188474j, this.f188483s, this.f188467c, this.f188475k, this.f188476l, this.f188478n, this.f188466b, this.f188470f, this.f188481q);
            this.f188486v = AuthPasswordCreateModule_ProvidePasswordCreateFragmentFactory.create(authPasswordCreateModule, this.f188472h, this.f188474j, this.f188483s, this.f188475k, this.f188476l, this.f188478n, this.f188479o, this.f188470f, this.f188481q);
            this.f188487w = LoginEnterModule_ProvideLoginEnterFragmentFactory.create(loginEnterModule, this.f188467c, this.f188473i, this.f188475k, this.f188476l, this.f188478n, this.f188466b, this.f188470f, this.f188481q);
            this.f188488x = SelectAccountModule_ProvideSelectAccountFragmentFactory.create(selectAccountModule, this.f188473i, this.f188472h, this.f188483s, this.f188470f, this.f188475k, this.f188476l, this.f188478n, this.f188481q, this.f188466b);
            this.f188489y = AuthPhoneEnterModule_ProvidePhoneEnterFragmentFactory.create(authPhoneEnterModule, this.f188472h, this.f188474j, this.f188483s, this.f188475k, this.f188467c, this.f188476l, this.f188478n, this.f188466b, this.f188470f, this.f188481q);
            this.f188490z = AuthPasswordEnterModule_ProvidePasswordEnterFragmentFactory.create(authPasswordEnterModule, this.f188475k, this.f188476l, this.f188467c, this.f188473i, this.f188483s, this.f188478n, this.f188470f, this.f188481q, this.f188477m);
            this.f188450A = PhoneSelectModule_ProvidePhoneSelectFragmentFactory.create(phoneSelectModule, this.f188474j, this.f188475k, this.f188476l, this.f188478n, this.f188470f, this.f188481q);
            this.f188451B = EmailSelectModule_ProvideEnterEmailFragmentFactory.create(emailSelectModule, this.f188474j, this.f188475k, this.f188476l, this.f188478n, this.f188466b, this.f188470f, this.f188481q);
            this.f188452C = C26895x5ae3bc28.create(yandexAcquireEnrollmentModule, this.f188467c, this.f188472h, this.f188477m, this.f188475k, this.f188476l, this.f188478n);
            this.f188453D = C26904xf6323a4.create(yandexAcquireLoginModule, this.f188467c, this.f188473i, this.f188477m, this.f188475k, this.f188476l, this.f188478n);
            this.f188454E = HardMigrationModule_ProvideHardMigrationFragmentFactory.create(hardMigrationModule, this.f188474j, this.f188475k, this.f188476l, this.f188478n, this.f188479o, this.f188477m, this.f188466b, this.f188470f, this.f188481q);
            this.f188455F = C26924x7a4fdc44.create(yandexAcquireWebViewModule, this.f188474j, this.f188475k, this.f188476l, this.f188467c, this.f188478n, this.f188470f, this.f188481q);
            this.f188456G = AuthFinishingSuccessModule_ProvidesAuthLoadingFragmentFactory.create(authFinishingSuccessModule, this.f188473i, this.f188472h, this.f188474j, AccountApiModule_AccountRepositoryFactory.create(accountApiModule, InstanceFactory.m143800a(accountApi)), this.f188475k, this.f188467c, this.f188466b, this.f188476l, this.f188478n, this.f188481q);
            this.f188457H = C26438x2d44cde6.create(authFinishingFailureModule, this.f188467c, this.f188475k, this.f188476l, this.f188478n);
            this.f188458I = SoftMigrationModule_ProvideSoftMigrationFragmentFactory.create(softMigrationModule, this.f188467c, this.f188474j, this.f188475k, this.f188476l, this.f188478n, this.f188479o, this.f188477m, this.f188466b, this.f188481q);
            this.f188459J = TechnicalSupportModule_ProvideTechnicalSupportFragmentFactory.create(technicalSupportModule, this.f188467c, this.f188475k, this.f188476l, this.f188478n);
            this.f188460K = ConfirmationHelpModule_ProvideConfirmationHelpFragmentFactory.create(confirmationHelpModule, this.f188467c, this.f188475k, this.f188476l, this.f188478n);
            this.f188461L = AboutModule_ProvideAboutFragmentFactory.create(aboutModule, this.f188475k, this.f188476l, this.f188478n);
            this.f188462M = IdentificationModule_ProvideIdentificationInfoFragmentFactory.create(identificationModule, this.f188475k, this.f188476l, this.f188478n);
            this.f188463N = OauthNotFoundModule_ProvideOauthNotFoundFragmentFactory.create(oauthNotFoundModule, this.f188467c, this.f188472h, this.f188473i, this.f188475k, this.f188476l, this.f188478n, this.f188470f, this.f188477m, this.f188466b, this.f188479o);
            this.f188464O = OauthFailureModule_ProvideOauthFailureFragmentFactory.create(oauthFailureModule, this.f188475k, this.f188476l, this.f188478n);
        }

        @Override // ru.yoomoney.sdk.auth.api.p437di.auth.AuthEntryActivityComponent
        public final ActivityFragmentFactory factory() {
            return AuthEntryModule_ProvidesAuthEntryActivityFragmentFactoryFactory.providesAuthEntryActivityFragmentFactory(this.f188465a, MapBuilder.m143806b(24).m143808c(AuthLoadingFragment.class, this.f188480p).m143808c(EmailEnterFragment.class, this.f188482r).m143808c(EmailConfirmFragment.class, this.f188484t).m143808c(PhoneConfirmFragment.class, this.f188485u).m143808c(PasswordCreateFragment.class, this.f188486v).m143808c(LoginEnterFragment.class, this.f188487w).m143808c(SelectAccountFragment.class, this.f188488x).m143808c(PhoneEnterFragment.class, this.f188489y).m143808c(PasswordEnterFragment.class, this.f188490z).m143808c(PhoneSelectFragment.class, this.f188450A).m143808c(EmailSelectFragment.class, this.f188451B).m143808c(YandexAcquireEnrollmentFragment.class, this.f188452C).m143808c(YandexAcquireLoginFragment.class, this.f188453D).m143808c(HardMigrationFragment.class, this.f188454E).m143808c(YandexAcquireWebViewFragment.class, this.f188455F).m143808c(AuthFinishingSuccessFragment.class, this.f188456G).m143808c(AuthFinishingFailureFragment.class, this.f188457H).m143808c(SoftMigrationFragment.class, this.f188458I).m143808c(TechnicalSupportFragment.class, this.f188459J).m143808c(ConfirmationHelpFragment.class, this.f188460K).m143808c(AboutFragment.class, this.f188461L).m143808c(IdentificationInfoFragment.class, this.f188462M).m143808c(OauthNotFoundFragment.class, this.f188463N).m143808c(OauthFailureFragment.class, this.f188464O).m143807a());
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.di.auth.DaggerAuthEntryActivityComponent$b */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26211b implements AuthEntryActivityComponent.Builder {

        /* JADX INFO: renamed from: a */
        public Context f188491a;

        /* JADX INFO: renamed from: b */
        public Lazy<Config> f188492b;

        /* JADX INFO: renamed from: c */
        public Lazy<RemoteConfig> f188493c;

        /* JADX INFO: renamed from: d */
        public ResultData f188494d;

        /* JADX INFO: renamed from: e */
        public EnrollmentApi f188495e;

        /* JADX INFO: renamed from: f */
        public LoginApi f188496f;

        /* JADX INFO: renamed from: g */
        public MigrationApi f188497g;

        /* JADX INFO: renamed from: h */
        public AccountApi f188498h;

        /* JADX INFO: renamed from: i */
        public PasswordRecoveryApi f188499i;

        /* JADX INFO: renamed from: j */
        public YooProfiler f188500j;

        /* JADX INFO: renamed from: k */
        public ServerTimeRepository f188501k;

        /* JADX INFO: renamed from: l */
        public AnalyticsLogger f188502l;

        /* JADX INFO: renamed from: m */
        public ClientAppParams f188503m;

        /* JADX INFO: renamed from: n */
        public Boolean f188504n;

        @Override // ru.yoomoney.sdk.auth.api.di.auth.AuthEntryActivityComponent.Builder
        public final AuthEntryActivityComponent.Builder accountApi(AccountApi accountApi) {
            this.f188498h = (AccountApi) Preconditions.m143817b(accountApi);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.auth.AuthEntryActivityComponent.Builder
        public final AuthEntryActivityComponent.Builder analyticsLogger(AnalyticsLogger analyticsLogger) {
            this.f188502l = analyticsLogger;
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.auth.AuthEntryActivityComponent.Builder
        public final AuthEntryActivityComponent build() {
            Preconditions.m143816a(this.f188491a, Context.class);
            Preconditions.m143816a(this.f188492b, Lazy.class);
            Preconditions.m143816a(this.f188493c, Lazy.class);
            Preconditions.m143816a(this.f188494d, ResultData.class);
            Preconditions.m143816a(this.f188495e, EnrollmentApi.class);
            Preconditions.m143816a(this.f188496f, LoginApi.class);
            Preconditions.m143816a(this.f188497g, MigrationApi.class);
            Preconditions.m143816a(this.f188498h, AccountApi.class);
            Preconditions.m143816a(this.f188499i, PasswordRecoveryApi.class);
            Preconditions.m143816a(this.f188500j, YooProfiler.class);
            Preconditions.m143816a(this.f188501k, ServerTimeRepository.class);
            Preconditions.m143816a(this.f188503m, ClientAppParams.class);
            Preconditions.m143816a(this.f188504n, Boolean.class);
            return new C26210a(new AuthEntryModule(), new AuthLoadingModule(), new AccountApiModule(), new AuthEmailEnterModule(), new AuthEmailConfirmModule(), new AuthPhoneConfirmModule(), new AuthPasswordCreateModule(), new LoginEnterModule(), new SelectAccountModule(), new AuthPhoneEnterModule(), new AuthPasswordEnterModule(), new PhoneSelectModule(), new EmailSelectModule(), new YandexAcquireEnrollmentModule(), new YandexAcquireLoginModule(), new HardMigrationModule(), new YandexAcquireWebViewModule(), new AuthFinishingSuccessModule(), new AuthFinishingFailureModule(), new SoftMigrationModule(), new TechnicalSupportModule(), new ConfirmationHelpModule(), new AboutModule(), new IdentificationModule(), new OauthNotFoundModule(), new OauthFailureModule(), this.f188491a, this.f188492b, this.f188493c, this.f188494d, this.f188495e, this.f188496f, this.f188497g, this.f188498h, this.f188499i, this.f188500j, this.f188501k, this.f188502l, this.f188503m, this.f188504n);
        }

        @Override // ru.yoomoney.sdk.auth.api.di.auth.AuthEntryActivityComponent.Builder
        public final AuthEntryActivityComponent.Builder clientIdContainer(ClientAppParams clientAppParams) {
            this.f188503m = (ClientAppParams) Preconditions.m143817b(clientAppParams);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.auth.AuthEntryActivityComponent.Builder
        public final AuthEntryActivityComponent.Builder config(Lazy lazy) {
            this.f188492b = (Lazy) Preconditions.m143817b(lazy);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.auth.AuthEntryActivityComponent.Builder
        public final AuthEntryActivityComponent.Builder context(Context context) {
            this.f188491a = (Context) Preconditions.m143817b(context);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.auth.AuthEntryActivityComponent.Builder
        public final AuthEntryActivityComponent.Builder enrollmentApi(EnrollmentApi enrollmentApi) {
            this.f188495e = (EnrollmentApi) Preconditions.m143817b(enrollmentApi);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.auth.AuthEntryActivityComponent.Builder
        public final AuthEntryActivityComponent.Builder isDebugMode(boolean z2) {
            this.f188504n = (Boolean) Preconditions.m143817b(Boolean.valueOf(z2));
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.auth.AuthEntryActivityComponent.Builder
        public final AuthEntryActivityComponent.Builder loginApi(LoginApi loginApi) {
            this.f188496f = (LoginApi) Preconditions.m143817b(loginApi);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.auth.AuthEntryActivityComponent.Builder
        public final AuthEntryActivityComponent.Builder migrationApi(MigrationApi migrationApi) {
            this.f188497g = (MigrationApi) Preconditions.m143817b(migrationApi);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.auth.AuthEntryActivityComponent.Builder
        public final AuthEntryActivityComponent.Builder passwordRecoveryApi(PasswordRecoveryApi passwordRecoveryApi) {
            this.f188499i = (PasswordRecoveryApi) Preconditions.m143817b(passwordRecoveryApi);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.auth.AuthEntryActivityComponent.Builder
        public final AuthEntryActivityComponent.Builder profiler(YooProfiler yooProfiler) {
            this.f188500j = (YooProfiler) Preconditions.m143817b(yooProfiler);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.auth.AuthEntryActivityComponent.Builder
        public final AuthEntryActivityComponent.Builder remoteConfig(Lazy lazy) {
            this.f188493c = (Lazy) Preconditions.m143817b(lazy);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.auth.AuthEntryActivityComponent.Builder
        public final AuthEntryActivityComponent.Builder resultData(ResultData resultData) {
            this.f188494d = (ResultData) Preconditions.m143817b(resultData);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.api.di.auth.AuthEntryActivityComponent.Builder
        public final AuthEntryActivityComponent.Builder serverTimeRepository(ServerTimeRepository serverTimeRepository) {
            this.f188501k = (ServerTimeRepository) Preconditions.m143817b(serverTimeRepository);
            return this;
        }
    }

    private DaggerAuthEntryActivityComponent() {
    }

    public static AuthEntryActivityComponent.Builder builder() {
        return new C26211b();
    }
}
