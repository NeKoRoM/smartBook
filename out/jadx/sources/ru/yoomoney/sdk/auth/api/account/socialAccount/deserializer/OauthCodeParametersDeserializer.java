package ru.yoomoney.sdk.auth.api.account.socialAccount.deserializer;

import androidx.core.app.NotificationCompat;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.UpdateRequiredException;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.AppleOauthCodeParameters;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthCodeParameters;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.SberOauthCodeParameters;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.VkOauthCodeParameters;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/socialAccount/deserializer/OauthCodeParametersDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthCodeParameters;", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class OauthCodeParametersDeserializer implements JsonDeserializer<OauthCodeParameters> {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OauthServiceProvider.values().length];
            iArr[OauthServiceProvider.APPLE.ordinal()] = 1;
            iArr[OauthServiceProvider.SBER.ordinal()] = 2;
            iArr[OauthServiceProvider.VK.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.google.gson.JsonDeserializer
    @NotNull
    public OauthCodeParameters deserialize(@NotNull JsonElement json, @NotNull Type typeOfT, @NotNull JsonDeserializationContext context) throws UpdateRequiredException {
        Type type;
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(typeOfT, "typeOfT");
        Intrinsics.m151744j(context, "context");
        OauthServiceProvider oauthServiceProvider = (OauthServiceProvider) context.mo87122a(json.m87124e().m87131o(NotificationCompat.CATEGORY_SERVICE), OauthServiceProvider.class);
        int i3 = oauthServiceProvider == null ? -1 : WhenMappings.$EnumSwitchMapping$0[oauthServiceProvider.ordinal()];
        if (i3 == 1) {
            return AppleOauthCodeParameters.INSTANCE;
        }
        if (i3 == 2) {
            type = SberOauthCodeParameters.class;
        } else {
            if (i3 != 3) {
                throw new UpdateRequiredException();
            }
            type = VkOauthCodeParameters.class;
        }
        Object objMo87122a = context.mo87122a(json, type);
        Intrinsics.m151743i(objMo87122a, "context.deserialize(json…deParameters::class.java)");
        return (OauthCodeParameters) objMo87122a;
    }
}
