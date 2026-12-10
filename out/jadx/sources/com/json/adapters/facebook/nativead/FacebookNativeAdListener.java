package com.json.adapters.facebook.nativead;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.ads.AdError;
import com.facebook.ads.InterfaceC7041Ad;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdListener;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.adapters.facebook.FacebookAdapter;
import com.json.environment.workerthread.WorkerManager;
import com.json.environment.workerthread.WorkerResult;
import com.json.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener;
import com.json.mediationsdk.adunit.adapter.utility.AdOptionsPosition;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import java.net.URL;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public class FacebookNativeAdListener implements NativeAdListener {
    private final AdOptionsPosition mAdOptionsPosition;
    private final Context mContext;
    private final NativeAdSmashListener mListener;
    private final String mPlacementId;

    /* JADX INFO: renamed from: com.ironsource.adapters.facebook.nativead.FacebookNativeAdListener$1 */
    /* JADX INFO: loaded from: classes14.dex */
    class CallableC129531 implements Callable<Drawable> {
        final /* synthetic */ NativeAd val$nativeAd;

        CallableC129531(NativeAd nativeAd) {
            this.val$nativeAd = nativeAd;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Drawable call() throws Exception {
            if (this.val$nativeAd.getAdIcon() == null || this.val$nativeAd.getAdIcon().getUrl() == null) {
                return null;
            }
            return new BitmapDrawable(FacebookNativeAdListener.this.mContext.getResources(), BitmapFactory.decodeStream(FirebasePerfUrlConnection.openStream(new URL(this.val$nativeAd.getAdIcon().getUrl()))));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adapters.facebook.nativead.FacebookNativeAdListener$2 */
    /* JADX INFO: loaded from: classes11.dex */
    class C129542 implements WorkerManager.WorkEndedListener<Drawable> {
        final /* synthetic */ NativeAd val$nativeAd;

        C129542(NativeAd nativeAd) {
            this.val$nativeAd = nativeAd;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ironsource.environment.workerthread.WorkerManager.WorkEndedListener
        public void onWorkCompleted(List<WorkerResult<Drawable>> list, long j3) {
            WorkerResult<Drawable> workerResult = list.get(0);
            FacebookNativeAdListener.this.handleOnAdLoaded(workerResult instanceof WorkerResult.Completed ? (Drawable) ((WorkerResult.Completed) workerResult).data : null, this.val$nativeAd);
        }

        @Override // com.ironsource.environment.workerthread.WorkerManager.WorkEndedListener
        public void onWorkFailed(String str) {
            IronLog.INTERNAL.verbose("error while trying to download the native ad icon resource - " + str);
            FacebookNativeAdListener.this.handleOnAdLoaded(null, this.val$nativeAd);
        }
    }

    public FacebookNativeAdListener(Context context, String str, AdOptionsPosition adOptionsPosition, NativeAdSmashListener nativeAdSmashListener) {
        this.mListener = nativeAdSmashListener;
        this.mPlacementId = str;
        this.mAdOptionsPosition = adOptionsPosition;
        this.mContext = context;
    }

    private void downloadDrawableFromUrlAndSendOnAdLoaded(NativeAd nativeAd) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOnAdLoaded(Drawable drawable, NativeAd nativeAd) {
    }

    @Override // com.facebook.ads.AdListener
    public void onAdClicked(InterfaceC7041Ad interfaceC7041Ad) {
        IronLog.ADAPTER_CALLBACK.verbose("mPlacementId = " + this.mPlacementId);
        NativeAdSmashListener nativeAdSmashListener = this.mListener;
        if (nativeAdSmashListener == null) {
            IronLog.INTERNAL.verbose("listener is null");
        } else {
            nativeAdSmashListener.onNativeAdClicked();
        }
    }

    @Override // com.facebook.ads.AdListener
    public void onAdLoaded(InterfaceC7041Ad interfaceC7041Ad) {
    }

    @Override // com.facebook.ads.AdListener
    public void onError(InterfaceC7041Ad interfaceC7041Ad, AdError adError) {
        IronLog.ADAPTER_CALLBACK.error("error = " + adError.getErrorCode() + ", " + adError.getErrorMessage());
        if (this.mListener == null) {
            IronLog.INTERNAL.verbose("listener is null");
        } else {
            this.mListener.onNativeAdLoadFailed(new IronSourceError(FacebookAdapter.isNoFillError(adError) ? IronSourceError.ERROR_NT_LOAD_NO_FILL : adError.getErrorCode(), adError.getErrorMessage()));
        }
    }

    @Override // com.facebook.ads.AdListener
    public void onLoggingImpression(InterfaceC7041Ad interfaceC7041Ad) {
        IronLog.ADAPTER_CALLBACK.verbose("mPlacementId = " + this.mPlacementId);
        NativeAdSmashListener nativeAdSmashListener = this.mListener;
        if (nativeAdSmashListener == null) {
            IronLog.INTERNAL.verbose("listener is null");
        } else {
            nativeAdSmashListener.onNativeAdShown();
        }
    }

    @Override // com.facebook.ads.NativeAdListener
    public void onMediaDownloaded(InterfaceC7041Ad interfaceC7041Ad) {
        IronLog.ADAPTER_CALLBACK.verbose("mPlacementId = " + this.mPlacementId);
    }
}
