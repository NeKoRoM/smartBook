package ru.yoomoney.sdk.auth.auxToken.p441di;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.InstanceFactory;
import dagger.internal.Preconditions;
import java.util.Collections;
import ru.yoomoney.sdk.auth.api.account.AccountApi;
import ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationApi;
import ru.yoomoney.sdk.auth.api.p437di.AccountApiModule;
import ru.yoomoney.sdk.auth.api.p437di.AccountApiModule_AccountRepositoryFactory;
import ru.yoomoney.sdk.auth.api.p437di.ActivityFragmentFactory;
import ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueFragment;

/* JADX INFO: loaded from: classes11.dex */
@DaggerGenerated
public final class DaggerAuxTokenIssueActivityComponent {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.auxToken.di.DaggerAuxTokenIssueActivityComponent$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26319a implements AuxTokenIssueActivityComponent {

        /* JADX INFO: renamed from: a */
        public final AuxTokenIssueModule f188773a;

        /* JADX INFO: renamed from: b */
        public AuxTokenIssueModule_ProvideAuxAuthorizationRepositoryFactory f188774b;

        /* JADX INFO: renamed from: c */
        public AccountApiModule_AccountRepositoryFactory f188775c;

        /* JADX INFO: renamed from: d */
        public AuxTokenIssueModule_ProvidePasswordCreateFragmentFactory f188776d;

        public C26319a(AuxTokenIssueModule auxTokenIssueModule, AccountApiModule accountApiModule, Context context, AuxAuthorizationApi auxAuthorizationApi, AccountApi accountApi) {
            this.f188773a = auxTokenIssueModule;
            m166032a(auxTokenIssueModule, accountApiModule, context, auxAuthorizationApi, accountApi);
        }

        /* JADX INFO: renamed from: a */
        public final void m166032a(AuxTokenIssueModule auxTokenIssueModule, AccountApiModule accountApiModule, Context context, AuxAuthorizationApi auxAuthorizationApi, AccountApi accountApi) {
            this.f188774b = AuxTokenIssueModule_ProvideAuxAuthorizationRepositoryFactory.create(auxTokenIssueModule, InstanceFactory.m143800a(auxAuthorizationApi));
            this.f188775c = AccountApiModule_AccountRepositoryFactory.create(accountApiModule, InstanceFactory.m143800a(accountApi));
            this.f188776d = AuxTokenIssueModule_ProvidePasswordCreateFragmentFactory.create(auxTokenIssueModule, this.f188774b, this.f188775c, AuxTokenIssueModule_ProvideFailureMapperFactory.create(auxTokenIssueModule, InstanceFactory.m143800a(context)));
        }

        @Override // ru.yoomoney.sdk.auth.auxToken.p441di.AuxTokenIssueActivityComponent
        public final ActivityFragmentFactory factory() {
            return C26318x6f3d89e2.providesAuxTokenIssueActivityFragmentFactory(this.f188773a, Collections.singletonMap(AuxTokenIssueFragment.class, this.f188776d));
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.auxToken.di.DaggerAuxTokenIssueActivityComponent$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C26320b implements AuxTokenIssueActivityComponent.Builder {

        /* JADX INFO: renamed from: a */
        public Context f188777a;

        /* JADX INFO: renamed from: b */
        public AuxAuthorizationApi f188778b;

        /* JADX INFO: renamed from: c */
        public AccountApi f188779c;

        @Override // ru.yoomoney.sdk.auth.auxToken.di.AuxTokenIssueActivityComponent.Builder
        public final AuxTokenIssueActivityComponent.Builder accountApi(AccountApi accountApi) {
            this.f188779c = (AccountApi) Preconditions.m143817b(accountApi);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.auxToken.di.AuxTokenIssueActivityComponent.Builder
        public final AuxTokenIssueActivityComponent.Builder auxAuthorizationApi(AuxAuthorizationApi auxAuthorizationApi) {
            this.f188778b = (AuxAuthorizationApi) Preconditions.m143817b(auxAuthorizationApi);
            return this;
        }

        @Override // ru.yoomoney.sdk.auth.auxToken.di.AuxTokenIssueActivityComponent.Builder
        public final AuxTokenIssueActivityComponent build() {
            Preconditions.m143816a(this.f188777a, Context.class);
            Preconditions.m143816a(this.f188778b, AuxAuthorizationApi.class);
            Preconditions.m143816a(this.f188779c, AccountApi.class);
            return new C26319a(new AuxTokenIssueModule(), new AccountApiModule(), this.f188777a, this.f188778b, this.f188779c);
        }

        @Override // ru.yoomoney.sdk.auth.auxToken.di.AuxTokenIssueActivityComponent.Builder
        public final AuxTokenIssueActivityComponent.Builder context(Context context) {
            this.f188777a = (Context) Preconditions.m143817b(context);
            return this;
        }
    }

    private DaggerAuxTokenIssueActivityComponent() {
    }

    public static AuxTokenIssueActivityComponent.Builder builder() {
        return new C26320b();
    }
}
