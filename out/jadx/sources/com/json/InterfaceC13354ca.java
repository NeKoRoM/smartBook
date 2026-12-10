package com.json;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.ISBannerSize;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.json.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.json.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ca */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003\n\f\rJ7\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/ca;", "", "Landroid/content/Context;", "context", "", "appKey", "", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", C13971r2.f102796c, "", "a", "(Landroid/content/Context;Ljava/lang/String;[Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13354ca {

    /* JADX INFO: renamed from: com.ironsource.ca$a */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH&J&\u0010\u0007\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH&J0\u0010\u0007\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/ca$a;", "", "Landroid/app/Activity;", "activity", "Lcom/ironsource/mediationsdk/ISBannerSize;", "size", "Lcom/ironsource/mediationsdk/demandOnly/ISDemandOnlyBannerLayout;", "a", "", "instanceId", "", "c", "banner", "adm", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public interface a {
        @Nullable
        /* JADX INFO: renamed from: a */
        ISDemandOnlyBannerLayout mo93880a(@Nullable Activity activity, @Nullable ISBannerSize size);

        /* JADX INFO: renamed from: a */
        void mo93881a(@Nullable Activity activity, @Nullable ISDemandOnlyBannerLayout banner, @Nullable String instanceId);

        /* JADX INFO: renamed from: a */
        void mo93882a(@Nullable Activity activity, @Nullable ISDemandOnlyBannerLayout banner, @Nullable String instanceId, @Nullable String adm);

        /* JADX INFO: renamed from: c */
        void mo93883c(@Nullable String instanceId);
    }

    /* JADX INFO: renamed from: com.ironsource.ca$b */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\u001c\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J&\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0002H&J\u0012\u0010\t\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH&J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/ca$b;", "", "", "instanceId", "", "f", "Landroid/app/Activity;", "activity", "", "a", "adm", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/mediationsdk/demandOnly/ISDemandOnlyInterstitialListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo93884a(@Nullable Activity activity, @Nullable String instanceId);

        /* JADX INFO: renamed from: a */
        void mo93885a(@Nullable ISDemandOnlyInterstitialListener listener);

        /* JADX INFO: renamed from: b */
        void mo93886b(@Nullable Activity activity, @Nullable String instanceId, @Nullable String adm);

        /* JADX INFO: renamed from: b */
        void mo93887b(@Nullable String instanceId);

        /* JADX INFO: renamed from: f */
        boolean mo93888f(@Nullable String instanceId);
    }

    /* JADX INFO: renamed from: com.ironsource.ca$c */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\u001c\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J&\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0002H&J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH&J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/ca$c;", "", "", "instanceId", "", "j", "Landroid/app/Activity;", "activity", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "adm", "a", "Lcom/ironsource/mediationsdk/demandOnly/ISDemandOnlyRewardedVideoListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo93889a(@Nullable Activity activity, @Nullable String instanceId, @Nullable String adm);

        /* JADX INFO: renamed from: a */
        void mo93890a(@Nullable ISDemandOnlyRewardedVideoListener listener);

        /* JADX INFO: renamed from: a */
        void mo93891a(@Nullable String instanceId);

        /* JADX INFO: renamed from: b */
        void mo93892b(@Nullable Activity activity, @Nullable String instanceId);

        /* JADX INFO: renamed from: j */
        boolean mo93893j(@Nullable String instanceId);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    String mo93878a(@NotNull Context context);

    /* JADX INFO: renamed from: a */
    void mo93879a(@NotNull Context context, @NotNull String appKey, @NotNull IronSource.AD_UNIT... adUnits);
}
