package com.p346my.target;

import android.content.Context;
import android.view.View;
import com.p346my.target.nativeads.NativeAd;
import com.p346my.target.nativeads.banners.NativePromoBanner;
import com.p346my.target.nativeads.views.MediaAdView;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.h2 */
/* JADX INFO: loaded from: classes9.dex */
public interface InterfaceC17822h2 {
    /* JADX INFO: renamed from: a */
    void mo116905a(View view, List list, int i3, MediaAdView mediaAdView);

    /* JADX INFO: renamed from: a */
    void mo116906a(NativeAd.NativeAdMediaListener nativeAdMediaListener);

    /* JADX INFO: renamed from: b */
    String mo116907b();

    /* JADX INFO: renamed from: c */
    float mo116908c();

    /* JADX INFO: renamed from: e */
    NativePromoBanner mo116909e();

    void handleAdChoicesClick(Context context);

    void unregisterView();
}
