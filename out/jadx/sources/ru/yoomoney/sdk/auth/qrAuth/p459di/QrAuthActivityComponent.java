package ru.yoomoney.sdk.auth.qrAuth.p459di;

import android.content.Context;
import dagger.BindsInstance;
import dagger.Component;
import javax.inject.Singleton;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.p437di.ActivityFragmentFactory;
import ru.yoomoney.sdk.auth.api.signIn.SignInApi;

/* JADX INFO: loaded from: classes7.dex */
@Component
@Singleton
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\ba\u0018\u00002\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/qrAuth/di/QrAuthActivityComponent;", "", "factory", "Lru/yoomoney/sdk/auth/api/di/ActivityFragmentFactory;", "Builder", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface QrAuthActivityComponent {

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003H'J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tH'¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/auth/qrAuth/di/QrAuthActivityComponent$Builder;", "", "accountToken", "", "build", "Lru/yoomoney/sdk/auth/qrAuth/di/QrAuthActivityComponent;", "context", "Landroid/content/Context;", "signInApi", "Lru/yoomoney/sdk/auth/api/signIn/SignInApi;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    @Component.Builder
    public interface Builder {
        @BindsInstance
        @NotNull
        Builder accountToken(@NotNull String accountToken);

        @NotNull
        QrAuthActivityComponent build();

        @BindsInstance
        @NotNull
        Builder context(@NotNull Context context);

        @BindsInstance
        @NotNull
        Builder signInApi(@NotNull SignInApi signInApi);
    }

    @NotNull
    ActivityFragmentFactory factory();
}
