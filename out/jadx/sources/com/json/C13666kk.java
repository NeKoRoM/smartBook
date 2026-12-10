package com.json;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.impressionData.ImpressionDataListener;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.kk */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u001c\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0007J\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0006\u0010\u0005\u001a\u00020\u0002R\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0014"}, m150671d2 = {"Lcom/ironsource/kk;", "", "", "adUnitId", "", "a", "c", "Landroid/app/Activity;", "activity", C13633jo.f100855d, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/mk;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/ironsource/mediationsdk/impressionData/ImpressionDataListener;", "Lcom/ironsource/lk;", "Lcom/ironsource/lk;", "rewardedVideoAd", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13666kk {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13710lk rewardedVideoAd;

    /* JADX INFO: renamed from: com.ironsource.kk$a */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0004\u001a\u00020\u0007R\u0016\u0010\t\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\b¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/kk$a;", "", "Lcom/ironsource/mk;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "a", "", "adUnitId", "Lcom/ironsource/kk;", "Lcom/ironsource/kk;", "rewardedVideo", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private C13666kk rewardedVideo = new C13666kk(null);

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m95727a(@Nullable InterfaceC13804mk listener) {
            this.rewardedVideo.m95724a(listener);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m95728a(@NotNull String adUnitId) {
            Intrinsics.m151744j(adUnitId, "adUnitId");
            this.rewardedVideo.m95719a(adUnitId);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final C13666kk getRewardedVideo() {
            return this.rewardedVideo;
        }
    }

    private C13666kk() {
        this.rewardedVideoAd = new C13710lk(this);
    }

    public /* synthetic */ C13666kk(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m95717a(C13666kk c13666kk, Activity activity, String str, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        c13666kk.m95722a(activity, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m95719a(String adUnitId) {
        this.rewardedVideoAd.m98951a(adUnitId);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m95720a() {
        return this.rewardedVideoAd.getAdUnitId();
    }

    @JvmOverloads
    /* JADX INFO: renamed from: a */
    public final void m95721a(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        m95717a(this, activity, null, 2, null);
    }

    @JvmOverloads
    /* JADX INFO: renamed from: a */
    public final void m95722a(@NotNull Activity activity, @Nullable String placementName) {
        Intrinsics.m151744j(activity, "activity");
        this.rewardedVideoAd.m95939a(activity, placementName);
    }

    /* JADX INFO: renamed from: a */
    public final void m95723a(@Nullable ImpressionDataListener listener) {
        this.rewardedVideoAd.m95940a(listener);
    }

    /* JADX INFO: renamed from: a */
    public final void m95724a(@Nullable InterfaceC13804mk listener) {
        this.rewardedVideoAd.m95941a(listener);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m95725b() {
        return this.rewardedVideoAd.m95942e();
    }

    /* JADX INFO: renamed from: c */
    public final void m95726c() {
        this.rewardedVideoAd.m95943f();
    }
}
