package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.lc */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b!\u0010\"J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\b\u0010\b\u001a\u00020\u0004H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0015\u001a\u00020\u0004H\u0016J\b\u0010\u0016\u001a\u00020\u0004H\u0016J\u0012\u0010\u0017\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u0018\u001a\u00020\u0004H\u0016J\u001c\u0010\u001c\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, m150671d2 = {"Lcom/ironsource/lc;", "Lcom/ironsource/dn;", "Lcom/ironsource/mc;", "loadListener", "", "a", "Lcom/ironsource/nc;", "showListener", "onInterstitialInitSuccess", "", "description", "onInterstitialInitFailed", "Lcom/ironsource/mi;", C14170v8.h.f104193p0, "onInterstitialLoadSuccess", "onInterstitialLoadFailed", "onInterstitialOpen", "demandSourceId", "", "amount", "onInterstitialAdRewarded", "onInterstitialClose", "onInterstitialShowSuccess", "onInterstitialShowFailed", "onInterstitialClick", C14170v8.h.f104181j0, "Lorg/json/JSONObject;", C14170v8.h.f104185l0, "onInterstitialEventNotificationReceived", "Lcom/ironsource/mc;", "Ljava/lang/ref/WeakReference;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/ref/WeakReference;", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13695lc implements InterfaceC13404dn {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private InterfaceC13739mc loadListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private WeakReference<InterfaceC13833nc> showListener = new WeakReference<>(null);

    /* JADX INFO: renamed from: com.ironsource.lc$a */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/lc$a;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "AD_VISIBLE_EVENT_NAME", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f101103a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final String AD_VISIBLE_EVENT_NAME = "impressions";

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m95868a(@NotNull InterfaceC13739mc loadListener) {
        Intrinsics.m151744j(loadListener, "loadListener");
        this.loadListener = loadListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m95869a(@NotNull InterfaceC13833nc showListener) {
        Intrinsics.m151744j(showListener, "showListener");
        this.showListener = new WeakReference<>(showListener);
    }

    @Override // com.json.InterfaceC13404dn
    public void onInterstitialAdRewarded(@Nullable String demandSourceId, int amount) {
        InterfaceC13833nc interfaceC13833nc = this.showListener.get();
        if (interfaceC13833nc != null) {
            interfaceC13833nc.onAdInstanceDidReward(demandSourceId, amount);
        }
    }

    @Override // com.json.InterfaceC13404dn
    public void onInterstitialClick() {
        InterfaceC13833nc interfaceC13833nc = this.showListener.get();
        if (interfaceC13833nc != null) {
            interfaceC13833nc.onAdInstanceDidClick();
        }
    }

    @Override // com.json.InterfaceC13404dn
    public void onInterstitialClose() {
        InterfaceC13833nc interfaceC13833nc = this.showListener.get();
        if (interfaceC13833nc != null) {
            interfaceC13833nc.onAdInstanceDidDismiss();
        }
    }

    @Override // com.json.InterfaceC13404dn
    public void onInterstitialEventNotificationReceived(@Nullable String eventName, @Nullable JSONObject extData) {
        InterfaceC13833nc interfaceC13833nc;
        if (!Intrinsics.m151739e(eventName, "impressions") || (interfaceC13833nc = this.showListener.get()) == null) {
            return;
        }
        interfaceC13833nc.onAdInstanceDidBecomeVisible();
    }

    @Override // com.json.InterfaceC13404dn
    public void onInterstitialInitFailed(@Nullable String description) {
    }

    @Override // com.json.InterfaceC13404dn
    public void onInterstitialInitSuccess() {
    }

    @Override // com.json.InterfaceC13404dn
    public void onInterstitialLoadFailed(@NotNull String description) {
        Intrinsics.m151744j(description, "description");
        InterfaceC13739mc interfaceC13739mc = this.loadListener;
        if (interfaceC13739mc != null) {
            interfaceC13739mc.mo93762a(description);
        }
    }

    @Override // com.json.InterfaceC13404dn
    public void onInterstitialLoadSuccess(@NotNull C13802mi adInstance) {
        Intrinsics.m151744j(adInstance, "adInstance");
        InterfaceC13739mc interfaceC13739mc = this.loadListener;
        if (interfaceC13739mc != null) {
            interfaceC13739mc.mo93761a(adInstance);
        }
    }

    @Override // com.json.InterfaceC13404dn
    public void onInterstitialOpen() {
        InterfaceC13833nc interfaceC13833nc = this.showListener.get();
        if (interfaceC13833nc != null) {
            interfaceC13833nc.onAdInstanceDidShow();
        }
    }

    @Override // com.json.InterfaceC13404dn
    public void onInterstitialShowFailed(@Nullable String description) {
        InterfaceC13833nc interfaceC13833nc = this.showListener.get();
        if (interfaceC13833nc != null) {
            interfaceC13833nc.mo97097a(description);
        }
    }

    @Override // com.json.InterfaceC13404dn
    public void onInterstitialShowSuccess() {
    }
}
