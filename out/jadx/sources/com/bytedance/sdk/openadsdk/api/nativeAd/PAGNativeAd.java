package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.PAGClientBidding;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PAGNativeAd implements PAGClientBidding, PangleAd {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd$1 */
    /* JADX INFO: loaded from: classes10.dex */
    static class C64441 implements PAGNativeAdLoadListener {
        final /* synthetic */ PAGNativeAdLoadCallback YFl;

        C64441(PAGNativeAdLoadCallback pAGNativeAdLoadCallback) {
            this.YFl = pAGNativeAdLoadCallback;
        }

        /* JADX INFO: renamed from: onAdLoaded, reason: avoid collision after fix types in other method */
        public void onAdLoaded2(PAGNativeAd pAGNativeAd) {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        public /* bridge */ /* synthetic */ void onAdLoaded(PAGNativeAd pAGNativeAd) {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC6463wN
        public void onError(int i3, String str) {
            this.YFl.onError(new PAGErrorModel(i3, str));
        }
    }

    public static void loadAd(@NonNull String str, @NonNull PAGNativeRequest pAGNativeRequest, @NonNull PAGNativeAdLoadCallback pAGNativeAdLoadCallback) {
    }

    public static void loadAd(@NonNull String str, @NonNull PAGNativeRequest pAGNativeRequest, @NonNull PAGNativeAdLoadListener pAGNativeAdLoadListener) {
    }

    public abstract PAGNativeAdData getNativeAdData();

    public abstract void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable View view, PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback);

    public abstract void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable View view, PAGNativeAdInteractionListener pAGNativeAdInteractionListener);

    public abstract void showPrivacyActivity();
}
