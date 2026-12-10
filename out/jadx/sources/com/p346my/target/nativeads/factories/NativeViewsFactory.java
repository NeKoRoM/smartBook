package com.p346my.target.nativeads.factories;

import android.content.Context;
import androidx.annotation.NonNull;
import com.p346my.target.nativeads.views.IconAdView;
import com.p346my.target.nativeads.views.MediaAdView;
import com.p346my.target.nativeads.views.NativeAdCardView;
import com.p346my.target.nativeads.views.NativeAdChoicesView;
import com.p346my.target.nativeads.views.NativeAdView;
import com.p346my.target.nativeads.views.NativeBannerAdView;
import com.p346my.target.nativeads.views.PromoCardRecyclerView;

/* JADX INFO: loaded from: classes10.dex */
public class NativeViewsFactory {
    private NativeViewsFactory() {
    }

    @NonNull
    public static IconAdView getIconAdView(@NonNull Context context) {
        return new IconAdView(context);
    }

    @NonNull
    public static MediaAdView getMediaAdView(@NonNull Context context) {
        return new MediaAdView(context);
    }

    @NonNull
    public static NativeAdCardView getNativeAdCardView(@NonNull Context context) {
        return new NativeAdCardView(context);
    }

    @NonNull
    public static NativeAdChoicesView getNativeAdChoicesView(@NonNull Context context) {
        return new NativeAdChoicesView(context);
    }

    @NonNull
    public static NativeAdView getNativeAdView(@NonNull Context context) {
        return new NativeAdView(context, null, 0, false, -1.0f, -1);
    }

    @NonNull
    public static NativeAdView getNativeAdViewWithExtendedCards(float f3, int i3, @NonNull Context context) {
        return new NativeAdView(context, null, 0, true, f3, i3);
    }

    @NonNull
    public static NativeAdView getNativeAdViewWithExtendedCards(@NonNull Context context) {
        return new NativeAdView(context, null, 0, true, -1.0f, -1);
    }

    @NonNull
    public static NativeBannerAdView getNativeBannerAdView(@NonNull Context context) {
        return new NativeBannerAdView(context);
    }

    @NonNull
    public static PromoCardRecyclerView getPromoCardRecyclerView(float f3, int i3, @NonNull Context context) {
        return new PromoCardRecyclerView(context, null, 0, f3, i3);
    }

    @NonNull
    public static PromoCardRecyclerView getPromoCardRecyclerView(@NonNull Context context) {
        return new PromoCardRecyclerView(context);
    }
}
