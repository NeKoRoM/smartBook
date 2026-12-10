package com.json.mediationsdk.demandOnly;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.json.C13688l5;
import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.ISBannerSize;
import com.json.mediationsdk.logger.IronLog;

/* JADX INFO: loaded from: classes14.dex */
public class ISDemandOnlyBannerLayout extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private View f101471a;

    /* JADX INFO: renamed from: b */
    private ISBannerSize f101472b;

    /* JADX INFO: renamed from: c */
    private String f101473c;

    /* JADX INFO: renamed from: d */
    private Activity f101474d;

    /* JADX INFO: renamed from: e */
    private boolean f101475e;

    /* JADX INFO: renamed from: f */
    private C13688l5 f101476f;

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout$a */
    /* JADX INFO: loaded from: classes7.dex */
    class RunnableC13749a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f101477a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FrameLayout.LayoutParams f101478b;

        RunnableC13749a(View view, FrameLayout.LayoutParams layoutParams) {
            this.f101477a = view;
            this.f101478b = layoutParams;
        }

        @Override // java.lang.Runnable
        public void run() {
            ISDemandOnlyBannerLayout.this.removeAllViews();
            ViewParent parent = this.f101477a.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f101477a);
            }
            ISDemandOnlyBannerLayout.this.f101471a = this.f101477a;
            ISDemandOnlyBannerLayout.this.addView(this.f101477a, 0, this.f101478b);
        }
    }

    public ISDemandOnlyBannerLayout(Activity activity, ISBannerSize iSBannerSize) {
        super(activity);
        this.f101475e = false;
        this.f101474d = activity;
        this.f101472b = iSBannerSize == null ? ISBannerSize.BANNER : iSBannerSize;
        this.f101476f = new C13688l5();
    }

    private ISDemandOnlyBannerLayout(Context context) {
        super(context);
        this.f101475e = false;
    }

    /* JADX INFO: renamed from: a */
    protected void m96274a() {
        this.f101475e = true;
        this.f101474d = null;
        this.f101472b = null;
        this.f101473c = null;
        this.f101471a = null;
        removeBannerListener();
    }

    /* JADX INFO: renamed from: a */
    void m96275a(View view, FrameLayout.LayoutParams layoutParams) {
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new RunnableC13749a(view, layoutParams));
    }

    public Activity getActivity() {
        return this.f101474d;
    }

    public ISDemandOnlyBannerListener getBannerDemandOnlyListener() {
        return this.f101476f.m93688a();
    }

    public View getBannerView() {
        return this.f101471a;
    }

    public C13688l5 getListener() {
        return this.f101476f;
    }

    public String getPlacementName() {
        return this.f101473c;
    }

    public ISBannerSize getSize() {
        return this.f101472b;
    }

    public boolean isDestroyed() {
        return this.f101475e;
    }

    public void removeBannerListener() {
        IronLog.API.info();
        this.f101476f.m93691b((Object) null);
    }

    public void setBannerDemandOnlyListener(ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
        IronLog.API.info();
        this.f101476f.m93691b(iSDemandOnlyBannerListener);
    }

    public void setPlacementName(String str) {
        this.f101473c = str;
    }
}
