package ru.yoomoney.sdk.auth.api.account.socialAccount.model;

import android.os.Parcelable;
import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.JsonAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.account.socialAccount.deserializer.OauthCodeParametersDeserializer;

/* JADX INFO: loaded from: classes.dex */
@JsonAdapter(OauthCodeParametersDeserializer.class)
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthCodeParameters;", "Landroid/os/Parcelable;", NotificationCompat.CATEGORY_SERVICE, "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;)V", "getService", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/AppleOauthCodeParameters;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/SberOauthCodeParameters;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/VkOauthCodeParameters;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class OauthCodeParameters implements Parcelable {

    @NotNull
    private final OauthServiceProvider service;

    private OauthCodeParameters(OauthServiceProvider oauthServiceProvider) {
        this.service = oauthServiceProvider;
    }

    public /* synthetic */ OauthCodeParameters(OauthServiceProvider oauthServiceProvider, DefaultConstructorMarker defaultConstructorMarker) {
        this(oauthServiceProvider);
    }

    @NotNull
    public final OauthServiceProvider getService() {
        return this.service;
    }
}
