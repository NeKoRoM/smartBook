package com.json;

import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.IronSource;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ironsourceads.banner.BannerAdInfo;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.i6 */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0002\b\u0000\u0018\u00002\u00020\u0001BQ\b\u0000\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001a\u0012\b\b\u0002\u0010!\u001a\u00020\u001e\u0012\b\b\u0002\u0010%\u001a\u00020\"\u0012\b\b\u0002\u0010)\u001a\u00020&¢\u0006\u0004\b;\u0010<J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0004R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u001a\u0010\u0012\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\"\u0010/\u001a\u00020*8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b\u0014\u0010-\"\u0004\b\u0003\u0010.R(\u00106\u001a\b\u0012\u0004\u0012\u000201008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b\u001b\u00104\"\u0004\b\u0003\u00105R6\u0010:\u001a\b\u0012\u0004\u0012\u000207002\f\u00108\u001a\b\u0012\u0004\u0012\u000207008\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00103\u001a\u0004\b\u001f\u00104\"\u0004\b\u0006\u00105¨\u0006="}, m150671d2 = {"Lcom/ironsource/i6;", "Lcom/ironsource/v5;", "com/ironsource/i6$a", "a", "()Lcom/ironsource/i6$a;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "onBannerShowSuccess", "onBannerClick", "finalize", "Lcom/ironsource/mi;", "Lcom/ironsource/mi;", C14170v8.h.f104193p0, "Lcom/ironsource/jf;", "Lcom/ironsource/jf;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/ironsource/jf;", "container", "Lcom/ironsource/p4;", "c", "Lcom/ironsource/p4;", "auctionDataReporter", "Lcom/ironsource/j3;", "Lcom/ironsource/j3;", "analytics", "Lcom/ironsource/em;", "e", "Lcom/ironsource/em;", "networkDestroyAPI", "Lcom/ironsource/jt;", "f", "Lcom/ironsource/jt;", "threadManager", "Lcom/ironsource/mg;", "g", "Lcom/ironsource/mg;", "sessionDepthService", "Lcom/ironsource/mg$a;", "h", "Lcom/ironsource/mg$a;", "sessionDepthServiceEditor", "Lcom/unity3d/ironsourceads/banner/BannerAdInfo;", "i", "Lcom/unity3d/ironsourceads/banner/BannerAdInfo;", "()Lcom/unity3d/ironsourceads/banner/BannerAdInfo;", "(Lcom/unity3d/ironsourceads/banner/BannerAdInfo;)V", "adInfo", "Ljava/lang/ref/WeakReference;", "Lcom/ironsource/j6;", "j", "Ljava/lang/ref/WeakReference;", "()Ljava/lang/ref/WeakReference;", "(Ljava/lang/ref/WeakReference;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/widget/FrameLayout;", "value", CampaignEx.JSON_KEY_AD_K, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Lcom/ironsource/mi;Lcom/ironsource/jf;Lcom/ironsource/p4;Lcom/ironsource/j3;Lcom/ironsource/em;Lcom/ironsource/jt;Lcom/ironsource/mg;Lcom/ironsource/mg$a;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13579i6 implements InterfaceC14167v5 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13802mi adInstance;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13624jf container;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final C13899p4 auctionDataReporter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13612j3 analytics;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13440em networkDestroyAPI;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13638jt threadManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13800mg sessionDepthService;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13800mg.a sessionDepthServiceEditor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private BannerAdInfo adInfo;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private WeakReference<InterfaceC13615j6> listener;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private WeakReference<FrameLayout> view;

    /* JADX INFO: renamed from: com.ironsource.i6$a */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, m150671d2 = {"com/ironsource/i6$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "", "onViewAttachedToWindow", "onViewDetachedFromWindow", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View v2) {
            Intrinsics.m151744j(v2, "v");
            C13551hf size = C13579i6.this.getContainer().getSize();
            ((FrameLayout) v2).addView(C13579i6.this.getContainer(), 0, new FrameLayout.LayoutParams(size.m95162c(), size.m95160a(), 17));
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View v2) {
            Intrinsics.m151744j(v2, "v");
            ((FrameLayout) v2).removeAllViews();
        }
    }

    public C13579i6(@NotNull C13802mi adInstance, @NotNull C13624jf container, @NotNull C13899p4 auctionDataReporter, @NotNull InterfaceC13612j3 analytics, @NotNull InterfaceC13440em networkDestroyAPI, @NotNull InterfaceC13638jt threadManager, @NotNull InterfaceC13800mg sessionDepthService, @NotNull InterfaceC13800mg.a sessionDepthServiceEditor) {
        Intrinsics.m151744j(adInstance, "adInstance");
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(auctionDataReporter, "auctionDataReporter");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(networkDestroyAPI, "networkDestroyAPI");
        Intrinsics.m151744j(threadManager, "threadManager");
        Intrinsics.m151744j(sessionDepthService, "sessionDepthService");
        Intrinsics.m151744j(sessionDepthServiceEditor, "sessionDepthServiceEditor");
        this.adInstance = adInstance;
        this.container = container;
        this.auctionDataReporter = auctionDataReporter;
        this.analytics = analytics;
        this.networkDestroyAPI = networkDestroyAPI;
        this.threadManager = threadManager;
        this.sessionDepthService = sessionDepthService;
        this.sessionDepthServiceEditor = sessionDepthServiceEditor;
        String strM96967f = adInstance.m96967f();
        Intrinsics.m151743i(strM96967f, "adInstance.instanceId");
        String strM96966e = adInstance.m96966e();
        Intrinsics.m151743i(strM96966e, "adInstance.id");
        this.adInfo = new BannerAdInfo(strM96967f, strM96966e);
        this.listener = new WeakReference<>(null);
        this.view = new WeakReference<>(null);
        C13367cn c13367cn = new C13367cn();
        adInstance.m96961a(c13367cn);
        c13367cn.m94057a(this);
    }

    public /* synthetic */ C13579i6(C13802mi c13802mi, C13624jf c13624jf, C13899p4 c13899p4, InterfaceC13612j3 interfaceC13612j3, InterfaceC13440em interfaceC13440em, InterfaceC13638jt interfaceC13638jt, InterfaceC13800mg interfaceC13800mg, InterfaceC13800mg.a aVar, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(c13802mi, c13624jf, c13899p4, interfaceC13612j3, (i3 & 16) != 0 ? new C13484fm() : interfaceC13440em, (i3 & 32) != 0 ? C14176ve.f104298a : interfaceC13638jt, (i3 & 64) != 0 ? C13439el.INSTANCE.m94448d().mo94427k() : interfaceC13800mg, (i3 & 128) != 0 ? C13439el.INSTANCE.m94447a().mo94421e() : aVar);
    }

    /* JADX INFO: renamed from: a */
    private final a m95318a() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95319a(C13579i6 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC13347c3.d.INSTANCE.m93839b().mo93795a(this$0.analytics);
        this$0.networkDestroyAPI.mo94464a(this$0.adInstance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m95320b(C13579i6 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC13615j6 interfaceC13615j6 = this$0.listener.get();
        if (interfaceC13615j6 != null) {
            interfaceC13615j6.onBannerAdClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m95321c(C13579i6 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC13615j6 interfaceC13615j6 = this$0.listener.get();
        if (interfaceC13615j6 != null) {
            interfaceC13615j6.onBannerAdShown();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m95325a(@NotNull BannerAdInfo bannerAdInfo) {
        Intrinsics.m151744j(bannerAdInfo, "<set-?>");
        this.adInfo = bannerAdInfo;
    }

    /* JADX INFO: renamed from: a */
    public final void m95326a(@NotNull WeakReference<InterfaceC13615j6> weakReference) {
        Intrinsics.m151744j(weakReference, "<set-?>");
        this.listener = weakReference;
    }

    /* JADX INFO: renamed from: b */
    public final void m95327b() {
        AbstractC13377cx.m94144a(this.threadManager, new Runnable() { // from class: com.ironsource.ww
            @Override // java.lang.Runnable
            public final void run() {
                C13579i6.m95319a(this.f104477b);
            }
        }, 0L, 2, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m95328b(@NotNull WeakReference<FrameLayout> value) {
        Intrinsics.m151744j(value, "value");
        this.view = value;
        FrameLayout frameLayout = value.get();
        if (frameLayout != null) {
            frameLayout.addOnAttachStateChangeListener(m95318a());
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final BannerAdInfo getAdInfo() {
        return this.adInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final C13624jf getContainer() {
        return this.container;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final WeakReference<InterfaceC13615j6> m95331e() {
        return this.listener;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final WeakReference<FrameLayout> m95332f() {
        return this.view;
    }

    protected final void finalize() {
        m95327b();
    }

    @Override // com.json.InterfaceC14167v5
    public void onBannerClick() {
        InterfaceC13347c3.a.INSTANCE.m93805a().mo93795a(this.analytics);
        this.threadManager.mo95573a(new Runnable() { // from class: com.ironsource.vw
            @Override // java.lang.Runnable
            public final void run() {
                C13579i6.m95320b(this.f104390b);
            }
        });
    }

    @Override // com.json.InterfaceC14167v5
    public void onBannerShowSuccess() {
        InterfaceC13800mg interfaceC13800mg = this.sessionDepthService;
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        InterfaceC13347c3.a.INSTANCE.m93813f(new C13465f3.SessionDepth(interfaceC13800mg.mo95405a(ad_unit))).mo93795a(this.analytics);
        this.sessionDepthServiceEditor.mo95406b(ad_unit);
        this.auctionDataReporter.mo97370c("onBannerShowSuccess");
        this.threadManager.mo95573a(new Runnable() { // from class: com.ironsource.uw
            @Override // java.lang.Runnable
            public final void run() {
                C13579i6.m95321c(this.f103935b);
            }
        });
    }
}
