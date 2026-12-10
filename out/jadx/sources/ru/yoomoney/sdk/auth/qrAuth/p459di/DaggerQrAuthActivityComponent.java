package ru.yoomoney.sdk.auth.qrAuth.p459di;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import ru.yoomoney.sdk.auth.api.p437di.ActivityFragmentFactory;
import ru.yoomoney.sdk.auth.api.signIn.SignInApi;
import ru.yoomoney.sdk.auth.qrAuth.failure.QrAuthFailureFragment;
import ru.yoomoney.sdk.auth.qrAuth.failure.p460di.QrAuthFailureModule;
import ru.yoomoney.sdk.auth.qrAuth.failure.p460di.QrAuthFailureModule_ProvideQrAuthFailureFragmentFactory;
import ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment;
import ru.yoomoney.sdk.auth.qrAuth.info.p461di.QrAuthInfoModule;
import ru.yoomoney.sdk.auth.qrAuth.info.p461di.QrAuthInfoModule_ProvideQrAuthInfoFragmentFactory;
import ru.yoomoney.sdk.auth.qrAuth.info.p461di.QrAuthInfoModule_ProvideSignInRepositoryFactory;
import ru.yoomoney.sdk.auth.qrAuth.success.QrAuthSuccessFragment;
import ru.yoomoney.sdk.auth.qrAuth.success.p462di.QrAuthSuccessModule;
import ru.yoomoney.sdk.auth.qrAuth.success.p462di.QrAuthSuccessModule_ProvideQrAuthSuccessFragmentFactory;

/* JADX INFO: loaded from: classes12.dex */
@DaggerGenerated
public final class DaggerQrAuthActivityComponent {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.di.DaggerQrAuthActivityComponent$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26753a implements QrAuthActivityComponent.Builder {

        /* JADX INFO: renamed from: a */
        public Context f189462a;

        /* JADX INFO: renamed from: b */
        public String f189463b;

        /* JADX INFO: renamed from: c */
        public SignInApi f189464c;

        @Override // ru.yoomoney.sdk.auth.qrAuth.di.QrAuthActivityComponent.Builder
        public final QrAuthActivityComponent.Builder accountToken(String str) {
            this.f189463b = (String) Preconditions.m143817b(str);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.qrAuth.di.QrAuthActivityComponent.Builder
        public final QrAuthActivityComponent build() {
            Preconditions.m143816a(this.f189462a, Context.class);
            Preconditions.m143816a(this.f189463b, String.class);
            Preconditions.m143816a(this.f189464c, SignInApi.class);
            return new C26754b(new QrAuthModule(), new QrAuthInfoModule(), new QrAuthFailureModule(), new QrAuthSuccessModule(), this.f189462a, this.f189463b, this.f189464c);
        }

        @Override // ru.yoomoney.sdk.auth.qrAuth.di.QrAuthActivityComponent.Builder
        public final QrAuthActivityComponent.Builder context(Context context) {
            this.f189462a = (Context) Preconditions.m143817b(context);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.qrAuth.di.QrAuthActivityComponent.Builder
        public final QrAuthActivityComponent.Builder signInApi(SignInApi signInApi) {
            this.f189464c = (SignInApi) Preconditions.m143817b(signInApi);
            return this;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.di.DaggerQrAuthActivityComponent$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C26754b implements QrAuthActivityComponent {

        /* JADX INFO: renamed from: a */
        public final QrAuthModule f189465a;

        /* JADX INFO: renamed from: b */
        public Factory f189466b;

        /* JADX INFO: renamed from: c */
        public QrAuthInfoModule_ProvideSignInRepositoryFactory f189467c;

        /* JADX INFO: renamed from: d */
        public QrAuthInfoModule_ProvideQrAuthInfoFragmentFactory f189468d;

        /* JADX INFO: renamed from: e */
        public QrAuthFailureModule_ProvideQrAuthFailureFragmentFactory f189469e;

        /* JADX INFO: renamed from: f */
        public QrAuthSuccessModule_ProvideQrAuthSuccessFragmentFactory f189470f;

        public C26754b(QrAuthModule qrAuthModule, QrAuthInfoModule qrAuthInfoModule, QrAuthFailureModule qrAuthFailureModule, QrAuthSuccessModule qrAuthSuccessModule, Context context, String str, SignInApi signInApi) {
            this.f189465a = qrAuthModule;
            m166096a(qrAuthModule, qrAuthInfoModule, qrAuthFailureModule, qrAuthSuccessModule, context, str, signInApi);
        }

        /* JADX INFO: renamed from: a */
        public final void m166096a(QrAuthModule qrAuthModule, QrAuthInfoModule qrAuthInfoModule, QrAuthFailureModule qrAuthFailureModule, QrAuthSuccessModule qrAuthSuccessModule, Context context, String str, SignInApi signInApi) {
            this.f189466b = InstanceFactory.m143800a(signInApi);
            this.f189467c = QrAuthInfoModule_ProvideSignInRepositoryFactory.create(qrAuthInfoModule, this.f189466b, InstanceFactory.m143800a(str));
            this.f189468d = QrAuthInfoModule_ProvideQrAuthInfoFragmentFactory.create(qrAuthInfoModule, this.f189467c, QrAuthModule_ProvideFailureMapperFactory.create(qrAuthModule, InstanceFactory.m143800a(context)));
            this.f189469e = QrAuthFailureModule_ProvideQrAuthFailureFragmentFactory.create(qrAuthFailureModule);
            this.f189470f = QrAuthSuccessModule_ProvideQrAuthSuccessFragmentFactory.create(qrAuthSuccessModule);
        }

        @Override // ru.yoomoney.sdk.auth.qrAuth.p459di.QrAuthActivityComponent
        public final ActivityFragmentFactory factory() {
            return QrAuthModule_ProvidesQrAuthActivityFragmentFactoryFactory.providesQrAuthActivityFragmentFactory(this.f189465a, MapBuilder.m143806b(3).m143808c(QrAuthInfoFragment.class, this.f189468d).m143808c(QrAuthFailureFragment.class, this.f189469e).m143808c(QrAuthSuccessFragment.class, this.f189470f).m143807a());
        }
    }

    private DaggerQrAuthActivityComponent() {
    }

    public static QrAuthActivityComponent.Builder builder() {
        return new C26753a();
    }
}
