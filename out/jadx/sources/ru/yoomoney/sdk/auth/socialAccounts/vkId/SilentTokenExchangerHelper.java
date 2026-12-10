package ru.yoomoney.sdk.auth.socialAccounts.vkId;

import com.vk.auth.main.SilentAuthSource;
import com.vk.auth.main.VkFastLoginModifiedUser;
import com.vk.auth.main.VkSilentTokenExchanger;
import com.vk.silentauth.SilentAuthInfo;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006RL\u0010\u0007\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/vkId/SilentTokenExchangerHelper;", "", "()V", "exchanger", "Lcom/vk/auth/main/VkSilentTokenExchanger;", "getExchanger$auth_release", "()Lcom/vk/auth/main/VkSilentTokenExchanger;", "onTokenReceived", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "token", CommonUrlParts.UUID, "", "getOnTokenReceived$auth_release", "()Lkotlin/jvm/functions/Function2;", "setOnTokenReceived$auth_release", "(Lkotlin/jvm/functions/Function2;)V", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SilentTokenExchangerHelper {

    @NotNull
    public static final SilentTokenExchangerHelper INSTANCE = new SilentTokenExchangerHelper();

    @NotNull
    private static final VkSilentTokenExchanger exchanger = new VkSilentTokenExchanger() { // from class: ru.yoomoney.sdk.auth.socialAccounts.vkId.SilentTokenExchangerHelper$exchanger$1
        @NotNull
        public VkSilentTokenExchanger.Result exchangeSilentToken(@NotNull SilentAuthInfo user, @Nullable VkFastLoginModifiedUser modifiedUser, @NotNull SilentAuthSource source) {
            Intrinsics.m151744j(user, "user");
            Intrinsics.m151744j(source, "source");
            Function2<String, String, Unit> onTokenReceived$auth_release = SilentTokenExchangerHelper.INSTANCE.getOnTokenReceived$auth_release();
            if (onTokenReceived$auth_release != null) {
                onTokenReceived$auth_release.invoke(user.getToken(), user.getUuid());
            }
            return new VkSilentTokenExchanger.Result.Success("", 1L);
        }
    };

    @Nullable
    private static Function2<? super String, ? super String, Unit> onTokenReceived;

    private SilentTokenExchangerHelper() {
    }

    @NotNull
    public final VkSilentTokenExchanger getExchanger$auth_release() {
        return exchanger;
    }

    @Nullable
    public final Function2<String, String, Unit> getOnTokenReceived$auth_release() {
        return onTokenReceived;
    }

    public final void setOnTokenReceived$auth_release(@Nullable Function2<? super String, ? super String, Unit> function2) {
        onTokenReceived = function2;
    }
}
