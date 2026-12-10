package ru.yoomoney.sdk.auth.socialAccounts.vkId.domain;

import com.vk.auth.main.VkClientAuthLibConfig;
import com.vk.auth.main.VkClientUiInfo;
import com.vk.superapp.core.SuperappConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/vkId/domain/VkIdSdkParameters;", "", "authModelData", "Lcom/vk/auth/main/VkClientAuthLibConfig$AuthModelData;", "uiInfo", "Lcom/vk/auth/main/VkClientUiInfo;", "appInfo", "Lcom/vk/superapp/core/SuperappConfig$AppInfo;", "(Lcom/vk/auth/main/VkClientAuthLibConfig$AuthModelData;Lcom/vk/auth/main/VkClientUiInfo;Lcom/vk/superapp/core/SuperappConfig$AppInfo;)V", "getAppInfo", "()Lcom/vk/superapp/core/SuperappConfig$AppInfo;", "getAuthModelData", "()Lcom/vk/auth/main/VkClientAuthLibConfig$AuthModelData;", "getUiInfo", "()Lcom/vk/auth/main/VkClientUiInfo;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class VkIdSdkParameters {

    @NotNull
    private final SuperappConfig.AppInfo appInfo;

    @NotNull
    private final VkClientAuthLibConfig.AuthModelData authModelData;

    @NotNull
    private final VkClientUiInfo uiInfo;

    public VkIdSdkParameters(@NotNull VkClientAuthLibConfig.AuthModelData authModelData, @NotNull VkClientUiInfo uiInfo, @NotNull SuperappConfig.AppInfo appInfo) {
        Intrinsics.m151744j(authModelData, "authModelData");
        Intrinsics.m151744j(uiInfo, "uiInfo");
        Intrinsics.m151744j(appInfo, "appInfo");
        this.authModelData = authModelData;
        this.uiInfo = uiInfo;
        this.appInfo = appInfo;
    }

    public static /* synthetic */ VkIdSdkParameters copy$default(VkIdSdkParameters vkIdSdkParameters, VkClientAuthLibConfig.AuthModelData authModelData, VkClientUiInfo vkClientUiInfo, SuperappConfig.AppInfo appInfo, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            authModelData = vkIdSdkParameters.authModelData;
        }
        if ((i3 & 2) != 0) {
            vkClientUiInfo = vkIdSdkParameters.uiInfo;
        }
        if ((i3 & 4) != 0) {
            appInfo = vkIdSdkParameters.appInfo;
        }
        return vkIdSdkParameters.copy(authModelData, vkClientUiInfo, appInfo);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VkClientAuthLibConfig.AuthModelData getAuthModelData() {
        return this.authModelData;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VkClientUiInfo getUiInfo() {
        return this.uiInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SuperappConfig.AppInfo getAppInfo() {
        return this.appInfo;
    }

    @NotNull
    public final VkIdSdkParameters copy(@NotNull VkClientAuthLibConfig.AuthModelData authModelData, @NotNull VkClientUiInfo uiInfo, @NotNull SuperappConfig.AppInfo appInfo) {
        Intrinsics.m151744j(authModelData, "authModelData");
        Intrinsics.m151744j(uiInfo, "uiInfo");
        Intrinsics.m151744j(appInfo, "appInfo");
        return new VkIdSdkParameters(authModelData, uiInfo, appInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VkIdSdkParameters)) {
            return false;
        }
        VkIdSdkParameters vkIdSdkParameters = (VkIdSdkParameters) other;
        return Intrinsics.m151739e(this.authModelData, vkIdSdkParameters.authModelData) && Intrinsics.m151739e(this.uiInfo, vkIdSdkParameters.uiInfo) && Intrinsics.m151739e(this.appInfo, vkIdSdkParameters.appInfo);
    }

    @NotNull
    public final SuperappConfig.AppInfo getAppInfo() {
        return this.appInfo;
    }

    @NotNull
    public final VkClientAuthLibConfig.AuthModelData getAuthModelData() {
        return this.authModelData;
    }

    @NotNull
    public final VkClientUiInfo getUiInfo() {
        return this.uiInfo;
    }

    public int hashCode() {
        return this.appInfo.hashCode() + ((this.uiInfo.hashCode() + (this.authModelData.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "VkIdSdkParameters(authModelData=" + this.authModelData + ", uiInfo=" + this.uiInfo + ", appInfo=" + this.appInfo + ")";
    }
}
