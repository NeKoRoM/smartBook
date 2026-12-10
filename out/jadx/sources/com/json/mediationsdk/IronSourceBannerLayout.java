package com.json.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.json.C13732m5;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.sdk.LevelPlayBannerListener;

/* JADX INFO: loaded from: classes6.dex */
public class IronSourceBannerLayout extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private View f101358a;

    /* JADX INFO: renamed from: b */
    private ISBannerSize f101359b;

    /* JADX INFO: renamed from: c */
    private String f101360c;

    /* JADX INFO: renamed from: d */
    private Activity f101361d;

    /* JADX INFO: renamed from: e */
    private boolean f101362e;

    /* JADX INFO: renamed from: f */
    private boolean f101363f;

    /* JADX INFO: renamed from: g */
    private InterfaceC13742a f101364g;

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.IronSourceBannerLayout$a */
    public interface InterfaceC13742a {
        void onWindowFocusChanged(boolean z2);
    }

    public IronSourceBannerLayout(Activity activity, ISBannerSize iSBannerSize) {
        super(activity);
        this.f101362e = false;
        this.f101363f = false;
        this.f101361d = activity;
        this.f101359b = iSBannerSize == null ? ISBannerSize.BANNER : iSBannerSize;
    }

    public IronSourceBannerLayout(Context context) {
        super(context);
        this.f101362e = false;
        this.f101363f = false;
    }

    /* JADX INFO: renamed from: a */
    protected void m96172a() {
        this.f101362e = true;
        this.f101361d = null;
        this.f101359b = null;
        this.f101360c = null;
        this.f101358a = null;
        this.f101364g = null;
        removeBannerListener();
    }

    /* JADX INFO: renamed from: b */
    protected IronSourceBannerLayout m96173b() {
        IronSourceBannerLayout ironSourceBannerLayout = new IronSourceBannerLayout(this.f101361d, this.f101359b);
        ironSourceBannerLayout.setPlacementName(this.f101360c);
        return ironSourceBannerLayout;
    }

    public Activity getActivity() {
        return this.f101361d;
    }

    public LevelPlayBannerListener getLevelPlayBannerListener() {
        return C13732m5.m96006a().m96031b();
    }

    public String getPlacementName() {
        return this.f101360c;
    }

    public ISBannerSize getSize() {
        return this.f101359b;
    }

    public InterfaceC13742a getWindowFocusChangedListener() {
        return this.f101364g;
    }

    public boolean isDestroyed() {
        return this.f101362e;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        InterfaceC13742a interfaceC13742a = this.f101364g;
        if (interfaceC13742a != null) {
            interfaceC13742a.onWindowFocusChanged(z2);
        }
    }

    public void removeBannerListener() {
        IronLog.API.info();
        C13732m5.m96006a().m96030a((LevelPlayBannerListener) null);
    }

    public void setBannerSize(ISBannerSize iSBannerSize) {
        this.f101359b = iSBannerSize;
    }

    @Deprecated
    public void setLevelPlayBannerListener(LevelPlayBannerListener levelPlayBannerListener) {
        IronLog.API.info();
        C13732m5.m96006a().m96030a(levelPlayBannerListener);
    }

    public void setPlacementName(String str) {
        this.f101360c = str;
    }

    public void setWindowFocusChangedListener(InterfaceC13742a interfaceC13742a) {
        this.f101364g = interfaceC13742a;
    }
}
