package com.kursx.smartbook.ads;

import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.AbstractC2380a;
import androidx.p504lifecycle.DefaultLifecycleObserver;
import androidx.p504lifecycle.LifecycleOwner;
import com.json.mediationsdk.IronSource;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import dagger.hilt.android.scopes.ActivityScoped;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@ActivityScoped
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/ads/IronSourceAds;", "", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/kursx/smartbook/ads/Ads;", AbstractC16378b.JSON_KEY_ADS, "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/kursx/smartbook/ads/Ads;)V", "", "c", "()V", "a", "Landroidx/fragment/app/FragmentActivity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/ads/Ads;", "", "Z", "activityInitialized", "ads_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class IronSourceAds {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final FragmentActivity activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Ads ads;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean activityInitialized;

    public IronSourceAds(FragmentActivity activity, Ads ads) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(ads, "ads");
        this.activity = activity;
        this.ads = ads;
    }

    /* JADX INFO: renamed from: c */
    public final void m100088c() {
        this.ads.m100069b();
        if (this.activityInitialized) {
            return;
        }
        this.activity.getLifecycle().mo31327a(new DefaultLifecycleObserver() { // from class: com.kursx.smartbook.ads.IronSourceAds$initActivity$1
            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: K */
            public /* synthetic */ void mo17045K(LifecycleOwner lifecycleOwner) {
                AbstractC2380a.m31504f(this, lifecycleOwner);
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: g */
            public void mo17047g(LifecycleOwner owner) {
                Intrinsics.m151744j(owner, "owner");
                if (this.f105689b.ads.m100073f()) {
                    IronSource.onResume(this.f105689b.activity);
                }
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: i */
            public void mo17048i(LifecycleOwner owner) {
                Intrinsics.m151744j(owner, "owner");
                if (this.f105689b.ads.m100073f()) {
                    IronSource.onPause(this.f105689b.activity);
                }
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: p */
            public /* synthetic */ void mo17052p(LifecycleOwner lifecycleOwner) {
                AbstractC2380a.m31500b(this, lifecycleOwner);
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: q */
            public /* synthetic */ void mo17053q(LifecycleOwner lifecycleOwner) {
                AbstractC2380a.m31503e(this, lifecycleOwner);
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: r */
            public /* synthetic */ void mo17054r(LifecycleOwner lifecycleOwner) {
                AbstractC2380a.m31499a(this, lifecycleOwner);
            }
        });
    }
}
