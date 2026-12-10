package com.json;

import android.app.Activity;
import android.os.Handler;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.IronSourceBannerLayout;
import com.json.mediationsdk.testSuite.TestSuiteActivity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ct */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010%\u001a\u00020\u001d¢\u0006\u0004\b&\u0010'J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\n\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016J\u0010\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0007\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u000fH\u0016J(\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0016J\u0010\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\u000fH\u0016R\"\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u00040\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010#¨\u0006("}, m150671d2 = {"Lcom/ironsource/ct;", "Lcom/ironsource/ns$c;", "Lcom/ironsource/ns$d;", "Lcom/ironsource/ns$b;", "Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;", "activity", "Landroid/widget/RelativeLayout;", "a", "", "marginPercentageFromTop", "Landroid/widget/FrameLayout$LayoutParams;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "Lcom/ironsource/ts;", "loadAdConfig", "", "", "e", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "description", "", "width", "height", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "Ljava/lang/ref/WeakReference;", "mTestSuiteActivityWeakReference", "Landroid/os/Handler;", "Landroid/os/Handler;", "mHandler", "Landroid/widget/RelativeLayout;", "mBannerContainer", "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;", "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;", "mBannerLayout", "handler", "<init>", "(Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;Landroid/os/Handler;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13373ct implements C13849ns.c, C13849ns.d, C13849ns.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final WeakReference<TestSuiteActivity> mTestSuiteActivityWeakReference;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Handler mHandler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private RelativeLayout mBannerContainer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private IronSourceBannerLayout mBannerLayout;

    public C13373ct(@NotNull TestSuiteActivity activity, @NotNull Handler handler) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(handler, "handler");
        this.mTestSuiteActivityWeakReference = new WeakReference<>(activity);
        this.mHandler = handler;
    }

    /* JADX INFO: renamed from: a */
    private final RelativeLayout m94128a(TestSuiteActivity activity) {
        RelativeLayout relativeLayout = new RelativeLayout(activity);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        return relativeLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m94129a(C13373ct this$0) {
        RelativeLayout container;
        Intrinsics.m151744j(this$0, "this$0");
        RelativeLayout relativeLayout = this$0.mBannerContainer;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        TestSuiteActivity testSuiteActivityM94134f = this$0.m94134f();
        if (testSuiteActivityM94134f != null && (container = testSuiteActivityM94134f.getContainer()) != null) {
            container.removeView(this$0.mBannerContainer);
        }
        this$0.mBannerContainer = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m94130a(C13373ct this$0, TestSuiteActivity testSuiteActivity) {
        Intrinsics.m151744j(this$0, "this$0");
        RelativeLayout relativeLayout = this$0.mBannerContainer;
        if (relativeLayout != null) {
            relativeLayout.addView(this$0.mBannerLayout);
        }
        testSuiteActivity.getContainer().addView(this$0.mBannerContainer);
    }

    /* JADX INFO: renamed from: b */
    private final FrameLayout.LayoutParams m94131b(double marginPercentageFromTop) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = (int) (((double) C14338zs.f104944a.m99233a()) * marginPercentageFromTop);
        return layoutParams;
    }

    /* JADX INFO: renamed from: f */
    private final TestSuiteActivity m94134f() {
        return this.mTestSuiteActivityWeakReference.get();
    }

    @Override // com.json.C13849ns.b
    /* JADX INFO: renamed from: a */
    public void mo94135a(double marginPercentageFromTop) {
        if (this.mBannerContainer == null) {
            IronSourceBannerLayout ironSourceBannerLayout = this.mBannerLayout;
            if (ironSourceBannerLayout != null) {
                ironSourceBannerLayout.setLayoutParams(m94131b(marginPercentageFromTop));
            }
            final TestSuiteActivity testSuiteActivityM94134f = m94134f();
            if (testSuiteActivityM94134f != null) {
                this.mBannerContainer = m94128a(testSuiteActivityM94134f);
                this.mHandler.post(new Runnable() { // from class: com.ironsource.yv
                    @Override // java.lang.Runnable
                    public final void run() {
                        C13373ct.m94130a(this.f104788b, testSuiteActivityM94134f);
                    }
                });
            }
        }
    }

    @Override // com.json.C13849ns.c
    /* JADX INFO: renamed from: a */
    public void mo94136a(@NotNull C14116ts loadAdConfig) {
        Intrinsics.m151744j(loadAdConfig, "loadAdConfig");
        C14338zs c14338zs = C14338zs.f104944a;
        c14338zs.m99243a(IronSource.AD_UNIT.INTERSTITIAL, loadAdConfig);
        c14338zs.m99259g();
    }

    @Override // com.json.C13849ns.b
    /* JADX INFO: renamed from: a */
    public void mo94137a(@NotNull C14116ts loadAdConfig, @NotNull String description, int width, int height) {
        Intrinsics.m151744j(loadAdConfig, "loadAdConfig");
        Intrinsics.m151744j(description, "description");
        mo94139b();
        C14338zs c14338zs = C14338zs.f104944a;
        c14338zs.m99243a(IronSource.AD_UNIT.BANNER, loadAdConfig);
        TestSuiteActivity testSuiteActivityM94134f = m94134f();
        if (testSuiteActivityM94134f != null) {
            IronSourceBannerLayout ironSourceBannerLayoutM99235a = c14338zs.m99235a(testSuiteActivityM94134f, c14338zs.m99234a(description, width, height));
            this.mBannerLayout = ironSourceBannerLayoutM99235a;
            c14338zs.m99252b(ironSourceBannerLayoutM99235a);
        }
    }

    @Override // com.json.C13849ns.d
    /* JADX INFO: renamed from: a */
    public boolean mo94138a() {
        return C14338zs.f104944a.m99258f();
    }

    @Override // com.json.C13849ns.b
    /* JADX INFO: renamed from: b */
    public void mo94139b() {
        IronSourceBannerLayout ironSourceBannerLayout = this.mBannerLayout;
        if (ironSourceBannerLayout != null) {
            C14338zs.f104944a.m99244a(ironSourceBannerLayout);
        }
        this.mHandler.post(new Runnable() { // from class: com.ironsource.zv
            @Override // java.lang.Runnable
            public final void run() {
                C13373ct.m94129a(this.f104946b);
            }
        });
        this.mBannerLayout = null;
    }

    @Override // com.json.C13849ns.d
    /* JADX INFO: renamed from: b */
    public void mo94140b(@NotNull C14116ts loadAdConfig) {
        Intrinsics.m151744j(loadAdConfig, "loadAdConfig");
        C14338zs c14338zs = C14338zs.f104944a;
        c14338zs.m99243a(IronSource.AD_UNIT.REWARDED_VIDEO, loadAdConfig);
        c14338zs.m99260h();
    }

    @Override // com.json.C13849ns.c
    /* JADX INFO: renamed from: c */
    public void mo94141c() {
        C14338zs.f104944a.m99242a((Activity) this.mTestSuiteActivityWeakReference.get());
    }

    @Override // com.json.C13849ns.d
    /* JADX INFO: renamed from: d */
    public void mo94142d() {
        C14338zs.f104944a.m99251b((Activity) this.mTestSuiteActivityWeakReference.get());
    }

    @Override // com.json.C13849ns.c
    /* JADX INFO: renamed from: e */
    public boolean mo94143e() {
        return C14338zs.f104944a.m99257e();
    }
}
