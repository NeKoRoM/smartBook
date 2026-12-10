package ru.yoomoney.sdk.auth.auxToken.p441di;

import android.content.Context;
import dagger.BindsInstance;
import dagger.Component;
import javax.inject.Singleton;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.account.AccountApi;
import ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationApi;
import ru.yoomoney.sdk.auth.api.p437di.ActivityFragmentFactory;

/* JADX INFO: loaded from: classes11.dex */
@Component
@Singleton
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\ba\u0018\u00002\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/di/AuxTokenIssueActivityComponent;", "", "factory", "Lru/yoomoney/sdk/auth/api/di/ActivityFragmentFactory;", "Builder", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface AuxTokenIssueActivityComponent {

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H'J\u0010\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0006H'J\b\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nH'¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/di/AuxTokenIssueActivityComponent$Builder;", "", "accountApi", "api", "Lru/yoomoney/sdk/auth/api/account/AccountApi;", "auxAuthorizationApi", "Lru/yoomoney/sdk/auth/api/auxAuthorization/AuxAuthorizationApi;", "build", "Lru/yoomoney/sdk/auth/auxToken/di/AuxTokenIssueActivityComponent;", "context", "Landroid/content/Context;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    @Component.Builder
    public interface Builder {
        @BindsInstance
        @NotNull
        Builder accountApi(@NotNull AccountApi api);

        @BindsInstance
        @NotNull
        Builder auxAuthorizationApi(@NotNull AuxAuthorizationApi api);

        @NotNull
        AuxTokenIssueActivityComponent build();

        @BindsInstance
        @NotNull
        Builder context(@NotNull Context context);
    }

    @NotNull
    ActivityFragmentFactory factory();
}
