package com.json;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.impressionData.ImpressionDataListener;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.Placement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.lk */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u001e\u001a\u00020\u001c¢\u0006\u0004\b&\u0010'J\u0006\u0010\u0004\u001a\u00020\u0003J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\t\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0010\u0010\t\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u000f\u001a\u00020\nH\u0016J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u001a\u0010\t\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0016J\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0010H\u0016R\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0016\u0010!\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010 R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, m150671d2 = {"Lcom/ironsource/lk;", "Lcom/ironsource/xj;", "Lcom/ironsource/hp;", "", "f", "Landroid/app/Activity;", "activity", "", C13633jo.f100855d, "a", "", "e", "Lcom/ironsource/mk;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/ironsource/mediationsdk/impressionData/ImpressionDataListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/unity3d/mediation/LevelPlayAdInfo;", "adInfo", "h", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "adAvailable", "i", "Lcom/ironsource/mediationsdk/model/Placement;", "placement", "onRewardedVideoAdStarted", "onRewardedVideoAdEnded", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/kk;", "Lcom/ironsource/kk;", "levelPlayRewardedVideoAd", "Lcom/ironsource/gp;", "Lcom/ironsource/gp;", "rewardedVideoAdController", "Lcom/ironsource/mk;", "g", "Lcom/ironsource/mediationsdk/impressionData/ImpressionDataListener;", "mImpressionDataListener", "<init>", "(Lcom/ironsource/kk;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13710lk extends AbstractC14255xj implements InterfaceC13561hp {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final C13666kk levelPlayRewardedVideoAd;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private C13524gp rewardedVideoAdController;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private InterfaceC13804mk listener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private ImpressionDataListener mImpressionDataListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13710lk(@NotNull C13666kk levelPlayRewardedVideoAd) {
        super(new C13647k1(IronSource.AD_UNIT.REWARDED_VIDEO, C14237x1.b.MEDIATION));
        Intrinsics.m151744j(levelPlayRewardedVideoAd, "levelPlayRewardedVideoAd");
        this.levelPlayRewardedVideoAd = levelPlayRewardedVideoAd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95911a(C13710lk this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        C13524gp c13524gp = null;
        if (this$0.getIsLoadAdCalled()) {
            IronLog.INTERNAL.warning(C13647k1.m95593a(this$0.getAdTools(), "Rewarded ad load already called", (String) null, 2, (Object) null));
            return;
        }
        this$0.m98952a(true);
        if (this$0.mo95221d()) {
            C13524gp c13524gp2 = this$0.rewardedVideoAdController;
            if (c13524gp2 == null) {
                Intrinsics.m151734B("rewardedVideoAdController");
            } else {
                c13524gp = c13524gp2;
            }
            c13524gp.m94936c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95912a(C13710lk this$0, Placement placement, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(placement, "$placement");
        Intrinsics.m151744j(adInfo, "$adInfo");
        InterfaceC13804mk interfaceC13804mk = this$0.listener;
        if (interfaceC13804mk != null) {
            interfaceC13804mk.m96982a(this$0.levelPlayRewardedVideoAd, placement, adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95913a(C13710lk this$0, InterfaceC13804mk interfaceC13804mk) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.listener = interfaceC13804mk;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95914a(C13710lk this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        InterfaceC13804mk interfaceC13804mk = this$0.listener;
        if (interfaceC13804mk != null) {
            interfaceC13804mk.m96987b(this$0.levelPlayRewardedVideoAd, adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95915a(C13710lk this$0, String str, Activity activity) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(activity, "$activity");
        Placement placementM95609g = this$0.getAdTools().m95609g(str);
        C13524gp c13524gp = this$0.rewardedVideoAdController;
        if (c13524gp == null) {
            Intrinsics.m151734B("rewardedVideoAdController");
            c13524gp = null;
        }
        c13524gp.m94933a(activity, placementM95609g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95916a(C13710lk this$0, boolean z2, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        InterfaceC13804mk interfaceC13804mk = this$0.listener;
        if (interfaceC13804mk != null) {
            interfaceC13804mk.m96984a(this$0.levelPlayRewardedVideoAd, z2, adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95917a(IronSourceError ironSourceError, C13710lk this$0) {
        InterfaceC13804mk interfaceC13804mk;
        Intrinsics.m151744j(this$0, "this$0");
        if (ironSourceError == null || (interfaceC13804mk = this$0.listener) == null) {
            return;
        }
        interfaceC13804mk.m96980a(this$0.levelPlayRewardedVideoAd, ironSourceError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95918a(IronSourceError ironSourceError, C13710lk this$0, LevelPlayAdInfo adInfo) {
        InterfaceC13804mk interfaceC13804mk;
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        if (ironSourceError == null || (interfaceC13804mk = this$0.listener) == null) {
            return;
        }
        interfaceC13804mk.m96981a(this$0.levelPlayRewardedVideoAd, ironSourceError, adInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m95919b(C13710lk this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC13804mk interfaceC13804mk = this$0.listener;
        if (interfaceC13804mk != null) {
            interfaceC13804mk.m96979a(this$0.levelPlayRewardedVideoAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m95920b(C13710lk this$0, Placement placement, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(placement, "$placement");
        Intrinsics.m151744j(adInfo, "$adInfo");
        InterfaceC13804mk interfaceC13804mk = this$0.listener;
        if (interfaceC13804mk != null) {
            interfaceC13804mk.m96986b(this$0.levelPlayRewardedVideoAd, placement, adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m95921b(C13710lk this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        InterfaceC13804mk interfaceC13804mk = this$0.listener;
        if (interfaceC13804mk != null) {
            interfaceC13804mk.m96989d(this$0.levelPlayRewardedVideoAd, adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m95922c(C13710lk this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC13804mk interfaceC13804mk = this$0.listener;
        if (interfaceC13804mk != null) {
            interfaceC13804mk.m96985b(this$0.levelPlayRewardedVideoAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m95923c(C13710lk this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        InterfaceC13804mk interfaceC13804mk = this$0.listener;
        if (interfaceC13804mk != null) {
            interfaceC13804mk.m96983a(this$0.levelPlayRewardedVideoAd, adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m95924d(C13710lk this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        InterfaceC13804mk interfaceC13804mk = this$0.listener;
        if (interfaceC13804mk != null) {
            interfaceC13804mk.m96988c(this$0.levelPlayRewardedVideoAd, adInfo);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m95939a(@NotNull final Activity activity, @Nullable final String placementName) {
        Intrinsics.m151744j(activity, "activity");
        m98950a(new Runnable() { // from class: com.ironsource.rx
            @Override // java.lang.Runnable
            public final void run() {
                C13710lk.m95915a(this.f102913b, placementName, activity);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m95940a(@Nullable ImpressionDataListener listener) {
        this.mImpressionDataListener = listener;
    }

    @Override // com.json.InterfaceC13561hp
    /* JADX INFO: renamed from: a */
    public void mo95251a(@Nullable final IronSourceError error) {
        m98954b(new Runnable() { // from class: com.ironsource.nx
            @Override // java.lang.Runnable
            public final void run() {
                C13710lk.m95917a(error, this);
            }
        });
    }

    @Override // com.json.InterfaceC13561hp
    /* JADX INFO: renamed from: a */
    public void mo95252a(@Nullable final IronSourceError error, @NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        m98954b(new Runnable() { // from class: com.ironsource.jx
            @Override // java.lang.Runnable
            public final void run() {
                C13710lk.m95918a(error, this, adInfo);
            }
        });
    }

    @Override // com.json.InterfaceC13561hp
    /* JADX INFO: renamed from: a */
    public void mo95253a(@NotNull final Placement placement, @NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(placement, "placement");
        Intrinsics.m151744j(adInfo, "adInfo");
        m98954b(new Runnable() { // from class: com.ironsource.hx
            @Override // java.lang.Runnable
            public final void run() {
                C13710lk.m95912a(this.f100601b, placement, adInfo);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m95941a(@Nullable final InterfaceC13804mk listener) {
        m98950a(new Runnable() { // from class: com.ironsource.mx
            @Override // java.lang.Runnable
            public final void run() {
                C13710lk.m95913a(this.f102198b, listener);
            }
        });
    }

    @Override // com.json.InterfaceC13561hp
    /* JADX INFO: renamed from: a */
    public void mo95254a(final boolean adAvailable, @NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        m98954b(new Runnable() { // from class: com.ironsource.tx
            @Override // java.lang.Runnable
            public final void run() {
                C13710lk.m95916a(this.f103760b, adAvailable, adInfo);
            }
        });
    }

    @Override // com.json.InterfaceC13561hp
    /* JADX INFO: renamed from: b */
    public void mo95255b(@NotNull final Placement placement, @NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(placement, "placement");
        Intrinsics.m151744j(adInfo, "adInfo");
        m98954b(new Runnable() { // from class: com.ironsource.kx
            @Override // java.lang.Runnable
            public final void run() {
                C13710lk.m95920b(this.f101020b, placement, adInfo);
            }
        });
    }

    @Override // com.json.InterfaceC13561hp
    /* JADX INFO: renamed from: d */
    public void mo95256d(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        m98954b(new Runnable() { // from class: com.ironsource.lx
            @Override // java.lang.Runnable
            public final void run() {
                C13710lk.m95914a(this.f101181b, adInfo);
            }
        });
    }

    @Override // com.json.AbstractC14255xj
    /* JADX INFO: renamed from: d */
    public boolean mo95221d() {
        C13715lp c13715lp = new C13715lp(getAdUnitId());
        m98949a(c13715lp);
        this.rewardedVideoAdController = new C13524gp(this, getAdTools(), c13715lp);
        ImpressionDataListener impressionDataListener = this.mImpressionDataListener;
        if (impressionDataListener == null) {
            return true;
        }
        C13709lj.m95904b().m95906a(impressionDataListener);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m95942e() {
        if (!getIsLoadAdCalled()) {
            return false;
        }
        C13524gp c13524gp = this.rewardedVideoAdController;
        if (c13524gp == null) {
            Intrinsics.m151734B("rewardedVideoAdController");
            c13524gp = null;
        }
        return c13524gp.m94934b().getIsReady();
    }

    /* JADX INFO: renamed from: f */
    public final void m95943f() {
        m98950a(new Runnable() { // from class: com.ironsource.ox
            @Override // java.lang.Runnable
            public final void run() {
                C13710lk.m95911a(this.f102460b);
            }
        });
    }

    @Override // com.json.InterfaceC13561hp
    /* JADX INFO: renamed from: f */
    public void mo95257f(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        m98954b(new Runnable() { // from class: com.ironsource.qx
            @Override // java.lang.Runnable
            public final void run() {
                C13710lk.m95921b(this.f102778b, adInfo);
            }
        });
    }

    @Override // com.json.InterfaceC13561hp
    /* JADX INFO: renamed from: h */
    public void mo95258h(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        m98954b(new Runnable() { // from class: com.ironsource.sx
            @Override // java.lang.Runnable
            public final void run() {
                C13710lk.m95923c(this.f103606b, adInfo);
            }
        });
    }

    @Override // com.json.InterfaceC13561hp
    /* JADX INFO: renamed from: i */
    public void mo95259i(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        m98954b(new Runnable() { // from class: com.ironsource.ux
            @Override // java.lang.Runnable
            public final void run() {
                C13710lk.m95924d(this.f103936b, adInfo);
            }
        });
    }

    @Override // com.json.InterfaceC13561hp
    public void onRewardedVideoAdEnded() {
        m98954b(new Runnable() { // from class: com.ironsource.ix
            @Override // java.lang.Runnable
            public final void run() {
                C13710lk.m95919b(this.f100758b);
            }
        });
    }

    @Override // com.json.InterfaceC13561hp
    public void onRewardedVideoAdStarted() {
        m98954b(new Runnable() { // from class: com.ironsource.px
            @Override // java.lang.Runnable
            public final void run() {
                C13710lk.m95922c(this.f102574b);
            }
        });
    }
}
