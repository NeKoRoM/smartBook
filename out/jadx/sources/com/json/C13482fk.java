package com.json;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.fk */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0002J\u0006\u0010\b\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\fR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0013R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, m150671d2 = {"Lcom/ironsource/fk;", "", "", C13633jo.f100855d, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "adUnitId", "a", "h", "Lcom/ironsource/jk;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/ironsource/hk;", "Lcom/ironsource/hk;", C13672kq.f100979i, "Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "f", "()Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "nativeAdViewBinder", "g", "()Ljava/lang/String;", "title", C14170v8.h.f104136F0, "c", "body", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "callToAction", "Lcom/ironsource/gk$a;", "e", "()Lcom/ironsource/gk$a;", "icon", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13482fk {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13556hk nativeAd;

    /* JADX INFO: renamed from: com.ironsource.fk$a */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\u0006\u001a\u00020\tR\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\n¨\u0006\u000e"}, m150671d2 = {"Lcom/ironsource/fk$a;", "", "", C13633jo.f100855d, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "adUnitId", "a", "Lcom/ironsource/jk;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/ironsource/fk;", "Lcom/ironsource/fk;", C13672kq.f100979i, "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private C13482fk nativeAd = new C13482fk(null);

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m94702a(@NotNull InterfaceC13629jk listener) {
            Intrinsics.m151744j(listener, "listener");
            this.nativeAd.m94694a(listener);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m94703a(@NotNull String adUnitId) {
            Intrinsics.m151744j(adUnitId, "adUnitId");
            this.nativeAd.m94690a(adUnitId);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final C13482fk getNativeAd() {
            return this.nativeAd;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final a m94705b(@NotNull String placementName) {
            Intrinsics.m151744j(placementName, "placementName");
            this.nativeAd.m94692b(placementName);
            return this;
        }
    }

    private C13482fk() {
        this.nativeAd = new C13556hk(this);
    }

    public /* synthetic */ C13482fk(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m94690a(String adUnitId) {
        this.nativeAd.m98951a(adUnitId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m94692b(String placementName) {
        this.nativeAd.m95220b(placementName);
    }

    /* JADX INFO: renamed from: a */
    public final void m94693a() {
        this.nativeAd.m95222f();
    }

    /* JADX INFO: renamed from: a */
    public final void m94694a(@Nullable InterfaceC13629jk listener) {
        this.nativeAd.m95218a(listener);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m94695b() {
        return this.nativeAd.m95223g();
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m94696c() {
        return this.nativeAd.m95224h();
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m94697d() {
        return this.nativeAd.m95225i();
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final InterfaceC13519gk.a m94698e() {
        return this.nativeAd.m95226j();
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final AdapterNativeAdViewBinder m94699f() {
        return this.nativeAd.getNativeAdViewBinder();
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public final String m94700g() {
        return this.nativeAd.m95229l();
    }

    /* JADX INFO: renamed from: h */
    public final void m94701h() {
        this.nativeAd.m95230m();
    }
}
