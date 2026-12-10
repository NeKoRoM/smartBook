package com.json;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.vg, reason: from toString */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b%\u0010&J'\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u0005\u001a\u00020\u0007HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\u001d\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\t\u0010\u000b\u001a\u00020\u0007HÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R$\u0010\u001b\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u0005\u0010\u001aR\"\u0010\u001f\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u0016\u0010\u001d\"\u0004\b\u0005\u0010\u001eR$\u0010\"\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b \u0010\u0013\"\u0004\b\b\u0010!R$\u0010$\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0011\u001a\u0004\b#\u0010\u0013\"\u0004\b\u0005\u0010!¨\u0006'"}, m150671d2 = {"Lcom/ironsource/vg;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/ironsource/dl;", "mapper", "a", "(Lcom/ironsource/dl;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "appKey", "userId", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "h", "Lcom/ironsource/r0;", "c", "Lcom/ironsource/r0;", "e", "()Lcom/ironsource/r0;", "(Lcom/ironsource/r0;)V", "applicationConfig", "Z", "()Z", "(Z)V", "adapterDebug", "g", "(Ljava/lang/String;)V", JsonStorageKeyNames.SESSION_ID_KEY, "f", "pluginType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class InitConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String appKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String userId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private InterfaceC13969r0 applicationConfig;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean adapterDebug;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private String sessionId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private String pluginType;

    public InitConfig(@NotNull String appKey, @NotNull String userId) {
        Intrinsics.m151744j(appKey, "appKey");
        Intrinsics.m151744j(userId, "userId");
        this.appKey = appKey;
        this.userId = userId;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InitConfig m98675a(InitConfig initConfig, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = initConfig.appKey;
        }
        if ((i3 & 2) != 0) {
            str2 = initConfig.userId;
        }
        return initConfig.m98676a(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InitConfig m98676a(@NotNull String appKey, @NotNull String userId) {
        Intrinsics.m151744j(appKey, "appKey");
        Intrinsics.m151744j(userId, "userId");
        return new InitConfig(appKey, userId);
    }

    /* JADX INFO: renamed from: a */
    public final <T> T m98677a(@NotNull InterfaceC13402dl<InitConfig, T> mapper) {
        Intrinsics.m151744j(mapper, "mapper");
        return mapper.mo94304a(this);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAppKey() {
        return this.appKey;
    }

    /* JADX INFO: renamed from: a */
    public final void m98679a(@Nullable InterfaceC13969r0 interfaceC13969r0) {
        this.applicationConfig = interfaceC13969r0;
    }

    /* JADX INFO: renamed from: a */
    public final void m98680a(@Nullable String str) {
        this.pluginType = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m98681a(boolean z2) {
        this.adapterDebug = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: b */
    public final void m98683b(@Nullable String str) {
        this.sessionId = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getAdapterDebug() {
        return this.adapterDebug;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m98685d() {
        return this.appKey;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final InterfaceC13969r0 getApplicationConfig() {
        return this.applicationConfig;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitConfig)) {
            return false;
        }
        InitConfig initConfig = (InitConfig) other;
        return Intrinsics.m151739e(this.appKey, initConfig.appKey) && Intrinsics.m151739e(this.userId, initConfig.userId);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getPluginType() {
        return this.pluginType;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final String m98689h() {
        return this.userId;
    }

    public int hashCode() {
        return (this.appKey.hashCode() * 31) + this.userId.hashCode();
    }

    @NotNull
    public String toString() {
        return "InitConfig(appKey=" + this.appKey + ", userId=" + this.userId + ')';
    }
}
