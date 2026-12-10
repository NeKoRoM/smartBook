package ru.yoomoney.sdk.auth.socialAccounts.vkId.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.socialAccounts.vkId.VkId;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J8\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002J9\u0010\f\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007H\u0096\u0002¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/vkId/impl/VkIdBusinessLogic;", "Lru/yoomoney/sdk/auth/socialAccounts/vkId/VkId$BusinessLogic;", "()V", "handleProgressState", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/socialAccounts/vkId/VkId$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/socialAccounts/vkId/VkId$Action;", "Lru/yoomoney/sdk/auth/socialAccounts/vkId/VkId$Effect;", "state", "Lru/yoomoney/sdk/auth/socialAccounts/vkId/VkId$State$Progress;", "action", "invoke", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class VkIdBusinessLogic implements VkId.BusinessLogic {
    private final Triple<VkId.State, Command<?, VkId.Action>, VkId.Effect> handleProgressState(VkId.State.Progress state, VkId.Action action) {
        Object obj;
        Object finishWithData;
        if (!(action instanceof VkId.Action.Init)) {
            if (action instanceof VkId.Action.Open) {
                obj = VkId.Effect.Open.INSTANCE;
            } else if (action instanceof VkId.Action.DataReceived) {
                VkId.Action.DataReceived dataReceived = (VkId.Action.DataReceived) action;
                finishWithData = new VkId.Effect.FinishWithData(dataReceived.getToken(), dataReceived.getUuid());
            } else {
                if (!(action instanceof VkId.Action.Cancel)) {
                    throw new NoWhenBranchMatchedException();
                }
                obj = VkId.Effect.Finish.INSTANCE;
            }
            return TripleBuildersKt.m167277b(state, obj);
        }
        finishWithData = new VkId.Effect.Init(((VkId.Action.Init) action).getParameters());
        return TripleBuildersKt.m167277b(state, finishWithData);
    }

    @Override // ru.yoomoney.sdk.auth.socialAccounts.vkId.VkId.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<VkId.State, Command<?, VkId.Action>, VkId.Effect> invoke(@NotNull VkId.State state, @NotNull VkId.Action action) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (state instanceof VkId.State.Progress) {
            return handleProgressState((VkId.State.Progress) state, action);
        }
        throw new NoWhenBranchMatchedException();
    }
}
