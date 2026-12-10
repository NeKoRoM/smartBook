package ru.yoomoney.sdk.auth.api.model;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¨\u0006\u0007"}, m150671d2 = {"toFailure", "Lru/yoomoney/sdk/auth/api/model/FeatureFailure;", "Lru/yoomoney/sdk/auth/api/model/ProcessError;", "toSocialAccountFailure", "Lru/yoomoney/sdk/auth/api/model/SocialAccountFailure;", NotificationCompat.CATEGORY_SERVICE, "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ProcessErrorExtensionsKt {
    @NotNull
    public static final FeatureFailure toFailure(@NotNull ProcessError processError) {
        Intrinsics.m151744j(processError, "<this>");
        return new FeatureFailure(processError);
    }

    @NotNull
    public static final SocialAccountFailure toSocialAccountFailure(@NotNull ProcessError processError, @NotNull OauthServiceProvider service) {
        Intrinsics.m151744j(processError, "<this>");
        Intrinsics.m151744j(service, "service");
        return new SocialAccountFailure(processError, service);
    }
}
