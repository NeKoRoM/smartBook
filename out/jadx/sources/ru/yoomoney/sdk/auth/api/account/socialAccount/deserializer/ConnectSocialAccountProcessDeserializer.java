package ru.yoomoney.sdk.auth.api.account.socialAccount.deserializer;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.UpdateRequiredException;
import ru.yoomoney.sdk.auth.api.account.model.ConnectSocialAccountEnterOAuthCode;
import ru.yoomoney.sdk.auth.api.account.model.ConnectSocialAccountFailure;
import ru.yoomoney.sdk.auth.api.account.model.ConnectSocialAccountProcess;
import ru.yoomoney.sdk.auth.api.account.model.ConnectSocialAccountSuccess;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.Step;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/socialAccount/deserializer/ConnectSocialAccountProcessDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lru/yoomoney/sdk/auth/api/account/model/ConnectSocialAccountProcess;", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ConnectSocialAccountProcessDeserializer implements JsonDeserializer<ConnectSocialAccountProcess> {

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Step.values().length];
            iArr[Step.ENTER_OAUTH_CODE.ordinal()] = 1;
            iArr[Step.SUCCESS.ordinal()] = 2;
            iArr[Step.FAILURE.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.google.gson.JsonDeserializer
    @NotNull
    public ConnectSocialAccountProcess deserialize(@NotNull JsonElement json, @NotNull Type typeOfT, @NotNull JsonDeserializationContext context) throws UpdateRequiredException {
        Object objMo87122a;
        String str;
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(typeOfT, "typeOfT");
        Intrinsics.m151744j(context, "context");
        Step step = (Step) context.mo87122a(json.m87124e().m87131o("step"), Step.class);
        int i3 = step == null ? -1 : WhenMappings.$EnumSwitchMapping$0[step.ordinal()];
        if (i3 == 1) {
            objMo87122a = context.mo87122a(json, ConnectSocialAccountEnterOAuthCode.class);
            str = "context.deserialize(json…terOAuthCode::class.java)";
        } else if (i3 == 2) {
            objMo87122a = context.mo87122a(json, ConnectSocialAccountSuccess.class);
            str = "context.deserialize(json…countSuccess::class.java)";
        } else {
            if (i3 != 3) {
                throw new UpdateRequiredException();
            }
            objMo87122a = context.mo87122a(json, ConnectSocialAccountFailure.class);
            str = "context.deserialize(json…countFailure::class.java)";
        }
        Intrinsics.m151743i(objMo87122a, str);
        return (ConnectSocialAccountProcess) objMo87122a;
    }
}
