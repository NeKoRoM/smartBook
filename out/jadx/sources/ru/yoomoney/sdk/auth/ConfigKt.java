package ru.yoomoney.sdk.auth;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Origin;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m150671d2 = {"toApiOrigin", "Lru/yoomoney/sdk/auth/api/Origin;", "Lru/yoomoney/sdk/auth/Config$Origin;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ConfigKt {

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Config.Origin.values().length];
            iArr[Config.Origin.WALLET.ordinal()] = 1;
            iArr[Config.Origin.CHECKOUT.ordinal()] = 2;
            iArr[Config.Origin.CORPORATE_BANKING.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final Origin toApiOrigin(@NotNull Config.Origin origin) {
        Intrinsics.m151744j(origin, "<this>");
        int i3 = WhenMappings.$EnumSwitchMapping$0[origin.ordinal()];
        if (i3 == 1) {
            return Origin.WALLET;
        }
        if (i3 == 2) {
            return Origin.CHECKOUT;
        }
        if (i3 == 3) {
            return Origin.CORPORATE_BANKING;
        }
        throw new NoWhenBranchMatchedException();
    }
}
