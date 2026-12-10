package ru.yoomoney.sdk.auth.socialAccounts.vkId.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.socialAccounts.vkId.VkId;
import ru.yoomoney.sdk.auth.socialAccounts.vkId.domain.VkIdSdkParameters;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¨\u0006\u0005"}, m150671d2 = {"transformInitVkSdk", "Lru/yoomoney/sdk/auth/socialAccounts/vkId/VkId$Action;", "result", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/socialAccounts/vkId/domain/VkIdSdkParameters;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class VkIdBusinessLogicKt {
    @NotNull
    public static final VkId.Action transformInitVkSdk(@NotNull Result<VkIdSdkParameters> result) {
        Intrinsics.m151744j(result, "result");
        if (result instanceof Result.Success) {
            return new VkId.Action.Init((VkIdSdkParameters) ((Result.Success) result).getValue());
        }
        if (result instanceof Result.Fail) {
            return VkId.Action.Cancel.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
