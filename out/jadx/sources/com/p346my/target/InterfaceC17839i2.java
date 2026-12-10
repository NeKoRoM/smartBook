package com.p346my.target;

import android.content.Context;
import android.view.View;
import com.p346my.target.nativeads.NativeBannerAd;
import com.p346my.target.nativeads.banners.NativeBanner;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.i2 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC17839i2 {
    /* JADX INFO: renamed from: a */
    void mo116933a(NativeBannerAd.NativeBannerAdMediaListener nativeBannerAdMediaListener);

    /* JADX INFO: renamed from: b */
    String mo116934b();

    /* JADX INFO: renamed from: c */
    float mo116935c();

    /* JADX INFO: renamed from: d */
    NativeBanner mo116936d();

    void handleAdChoicesClick(Context context);

    void registerView(View view, List list, int i3);

    void unregisterView();
}
