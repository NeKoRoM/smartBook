package com.unity3d.ironsourceads.banner;

import android.content.Context;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13579i6;
import com.json.InterfaceC13615j6;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019B\u0011\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u001aJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0007\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001b"}, m150671d2 = {"Lcom/unity3d/ironsourceads/banner/BannerAdView;", "Landroid/widget/FrameLayout;", "Lcom/ironsource/j6;", "", "onBannerAdClicked", "onBannerAdShown", "Lcom/ironsource/i6;", "a", "Lcom/ironsource/i6;", "bannerAdViewInternal", "Lcom/unity3d/ironsourceads/banner/BannerAdViewListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/unity3d/ironsourceads/banner/BannerAdViewListener;", "getListener", "()Lcom/unity3d/ironsourceads/banner/BannerAdViewListener;", "setListener", "(Lcom/unity3d/ironsourceads/banner/BannerAdViewListener;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/unity3d/ironsourceads/banner/BannerAdInfo;", "getAdInfo", "()Lcom/unity3d/ironsourceads/banner/BannerAdInfo;", "adInfo", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "(Lcom/ironsource/i6;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class BannerAdView extends FrameLayout implements InterfaceC13615j6 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private C13579i6 bannerAdViewInternal;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private BannerAdViewListener listener;

    private BannerAdView(Context context) {
        super(context);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BannerAdView(@NotNull C13579i6 bannerAdViewInternal) {
        Intrinsics.m151744j(bannerAdViewInternal, "bannerAdViewInternal");
        Context context = bannerAdViewInternal.getContainer().getContext();
        Intrinsics.m151743i(context, "bannerAdViewInternal.container.context");
        this(context);
        this.bannerAdViewInternal = bannerAdViewInternal;
        bannerAdViewInternal.m95326a(new WeakReference<>(this));
        bannerAdViewInternal.m95328b(new WeakReference<>(this));
    }

    @NotNull
    public final BannerAdInfo getAdInfo() {
        C13579i6 c13579i6 = this.bannerAdViewInternal;
        if (c13579i6 == null) {
            Intrinsics.m151734B("bannerAdViewInternal");
            c13579i6 = null;
        }
        return c13579i6.getAdInfo();
    }

    @Nullable
    public final BannerAdViewListener getListener() {
        return this.listener;
    }

    @Override // com.json.InterfaceC13615j6
    public void onBannerAdClicked() {
        BannerAdViewListener bannerAdViewListener = this.listener;
        if (bannerAdViewListener != null) {
            bannerAdViewListener.onBannerAdClicked(this);
        }
    }

    @Override // com.json.InterfaceC13615j6
    public void onBannerAdShown() {
        BannerAdViewListener bannerAdViewListener = this.listener;
        if (bannerAdViewListener != null) {
            bannerAdViewListener.onBannerAdShown(this);
        }
    }

    public final void setListener(@Nullable BannerAdViewListener bannerAdViewListener) {
        this.listener = bannerAdViewListener;
    }
}
