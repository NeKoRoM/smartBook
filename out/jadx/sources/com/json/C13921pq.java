package com.json;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.adapters.ironsource.IronSourceLoadParameters;
import com.json.mediationsdk.C13784p;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.pq */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u001e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, m150671d2 = {"Lcom/ironsource/pq;", "Lcom/ironsource/wm;", "Landroid/content/Context;", "context", "Lcom/ironsource/iq;", "initRequest", "Lcom/ironsource/hq;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", IronSourceLoadParameters.Constants.DEMAND_ONLY, "", "a", "Lcom/ironsource/bq;", "sdkInitResponse", "c", "Lcom/ironsource/cr;", "serverResponse", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "onInitFailed", "Lcom/ironsource/sq;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/sq;", "tools", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13921pq implements InterfaceC14221wm {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13921pq f102566a = new C13921pq();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final C14077sq tools = new C14077sq();

    /* JADX INFO: renamed from: com.ironsource.pq$a */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\b"}, m150671d2 = {"com/ironsource/pq$a", "Lcom/ironsource/hq;", "Lcom/ironsource/bq;", "sdkConfig", "", "a", "Lcom/ironsource/dq;", "error", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements InterfaceC13562hq {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC13562hq f102568a;

        a(InterfaceC13562hq interfaceC13562hq) {
            this.f102568a = interfaceC13562hq;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m97529a(C13334bq sdkConfig, InterfaceC13562hq listener) {
            Intrinsics.m151744j(sdkConfig, "$sdkConfig");
            Intrinsics.m151744j(listener, "$listener");
            C13921pq.f102566a.m97510a(sdkConfig, listener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m97530a(InterfaceC13562hq listener, SdkError error) {
            Intrinsics.m151744j(listener, "$listener");
            Intrinsics.m151744j(error, "$error");
            listener.mo95261a(error);
        }

        @Override // com.json.InterfaceC13562hq
        /* JADX INFO: renamed from: a */
        public void mo95260a(@NotNull final C13334bq sdkConfig) {
            Intrinsics.m151744j(sdkConfig, "sdkConfig");
            C14077sq c14077sq = C13921pq.tools;
            final InterfaceC13562hq interfaceC13562hq = this.f102568a;
            c14077sq.m98281a(new Runnable() { // from class: com.ironsource.c00
                @Override // java.lang.Runnable
                public final void run() {
                    C13921pq.a.m97529a(sdkConfig, interfaceC13562hq);
                }
            });
        }

        @Override // com.json.InterfaceC13562hq
        /* JADX INFO: renamed from: a */
        public void mo95261a(@NotNull final SdkError error) {
            Intrinsics.m151744j(error, "error");
            C14077sq c14077sq = C13921pq.tools;
            final InterfaceC13562hq interfaceC13562hq = this.f102568a;
            c14077sq.m98292d(new Runnable() { // from class: com.ironsource.b00
                @Override // java.lang.Runnable
                public final void run() {
                    C13921pq.a.m97530a(interfaceC13562hq, error);
                }
            });
        }
    }

    private C13921pq() {
    }

    /* JADX INFO: renamed from: a */
    private final void m97509a(Context context, SdkInitRequest initRequest, final InterfaceC13562hq listener, boolean demandOnly) {
        String strM95403f = initRequest.m95403f();
        if (strM95403f == null || strM95403f.length() <= 0) {
            initRequest = new SdkInitRequest(initRequest.m95401d(), C13784p.m96581m().m96657o(), CollectionsKt.m151143r1(initRequest.m95402e()));
        } else {
            C13784p.m96581m().m96665t(initRequest.m95403f());
        }
        C13784p c13784pM96581m = C13784p.m96581m();
        String strM95401d = initRequest.m95401d();
        IronSource.AD_UNIT[] ad_unitArr = (IronSource.AD_UNIT[]) initRequest.m95402e().toArray(new IronSource.AD_UNIT[0]);
        final IronSourceError ironSourceErrorM96604a = c13784pM96581m.m96604a(context, strM95401d, demandOnly, null, this, (IronSource.AD_UNIT[]) Arrays.copyOf(ad_unitArr, ad_unitArr.length));
        if (ironSourceErrorM96604a == null || ironSourceErrorM96604a.getErrorCode() == 2020) {
            C13884oq.f102432a.m97319a(context, initRequest, new a(listener));
            return;
        }
        if (ironSourceErrorM96604a.getErrorCode() == 2040) {
            C13371cr c13371crM96651h = C13784p.m96581m().m96651h();
            if (c13371crM96651h != null) {
                m97510a(new C13334bq(new C13635jq(c13371crM96651h)), listener);
                return;
            }
        } else if (ironSourceErrorM96604a.getErrorCode() == 2030) {
            C13884oq.f102432a.m97322e();
            return;
        }
        tools.m98292d(new Runnable() { // from class: com.ironsource.a00
            @Override // java.lang.Runnable
            public final void run() {
                C13921pq.m97513a(listener, ironSourceErrorM96604a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m97510a(final C13334bq sdkInitResponse, final InterfaceC13562hq listener) {
        if (C13784p.m96581m().m96628a(false, sdkInitResponse.m93766d())) {
            tools.m98292d(new Runnable() { // from class: com.ironsource.xz
                @Override // java.lang.Runnable
                public final void run() {
                    C13921pq.m97512a(listener, sdkInitResponse);
                }
            });
        } else {
            tools.m98292d(new Runnable() { // from class: com.ironsource.wz
                @Override // java.lang.Runnable
                public final void run() {
                    C13921pq.m97511a(listener);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97511a(InterfaceC13562hq listener) {
        Intrinsics.m151744j(listener, "$listener");
        listener.mo95261a(new SdkError(IronSourceError.ERROR_LEGACY_INIT_POST_FAILED, "An unknown error has occurred"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97512a(InterfaceC13562hq listener, C13334bq sdkInitResponse) {
        Intrinsics.m151744j(listener, "$listener");
        Intrinsics.m151744j(sdkInitResponse, "$sdkInitResponse");
        listener.mo95260a(sdkInitResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97513a(InterfaceC13562hq listener, IronSourceError error) {
        Intrinsics.m151744j(listener, "$listener");
        Intrinsics.m151743i(error, "error");
        listener.mo95261a(new SdkError(error));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97514a(IronSourceError error) {
        Intrinsics.m151744j(error, "$error");
        C13884oq.f102432a.m97321b(new SdkError(error));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m97516b(Context context, SdkInitRequest initRequest, InterfaceC13562hq listener) {
        Intrinsics.m151744j(context, "$context");
        Intrinsics.m151744j(initRequest, "$initRequest");
        Intrinsics.m151744j(listener, "$listener");
        f102566a.m97509a(context, initRequest, listener, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m97517b(C13371cr serverResponse) {
        Intrinsics.m151744j(serverResponse, "$serverResponse");
        C13884oq.f102432a.m97320a(new C13635jq(serverResponse));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m97519d(Context context, SdkInitRequest initRequest, InterfaceC13562hq listener) {
        Intrinsics.m151744j(context, "$context");
        Intrinsics.m151744j(initRequest, "$initRequest");
        Intrinsics.m151744j(listener, "$listener");
        C13784p c13784pM96581m = C13784p.m96581m();
        String strM95401d = initRequest.m95401d();
        IronSource.AD_UNIT[] ad_unitArr = (IronSource.AD_UNIT[]) initRequest.m95402e().toArray(new IronSource.AD_UNIT[0]);
        List<IronSource.AD_UNIT> validAdUnitsList = c13784pM96581m.m96607a(context, strM95401d, false, (IronSource.AD_UNIT[]) Arrays.copyOf(ad_unitArr, ad_unitArr.length));
        Intrinsics.m151743i(validAdUnitsList, "validAdUnitsList");
        initRequest.m95398a(validAdUnitsList);
        f102566a.m97509a(context, initRequest, listener, true);
    }

    /* JADX INFO: renamed from: a */
    public final void m97526a(@NotNull final Context context, @NotNull final SdkInitRequest initRequest, @NotNull final InterfaceC13562hq listener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(initRequest, "initRequest");
        Intrinsics.m151744j(listener, "listener");
        tools.m98288c(new Runnable() { // from class: com.ironsource.uz
            @Override // java.lang.Runnable
            public final void run() {
                C13921pq.m97516b(context, initRequest, listener);
            }
        });
    }

    @Override // com.json.InterfaceC14221wm
    /* JADX INFO: renamed from: a */
    public void mo97527a(@NotNull final C13371cr serverResponse) {
        Intrinsics.m151744j(serverResponse, "serverResponse");
        tools.m98281a(new Runnable() { // from class: com.ironsource.vz
            @Override // java.lang.Runnable
            public final void run() {
                C13921pq.m97517b(serverResponse);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final void m97528c(@NotNull final Context context, @NotNull final SdkInitRequest initRequest, @NotNull final InterfaceC13562hq listener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(initRequest, "initRequest");
        Intrinsics.m151744j(listener, "listener");
        tools.m98288c(new Runnable() { // from class: com.ironsource.yz
            @Override // java.lang.Runnable
            public final void run() {
                C13921pq.m97519d(context, initRequest, listener);
            }
        });
    }

    @Override // com.json.InterfaceC14221wm
    public void onInitFailed(@NotNull final IronSourceError error) {
        Intrinsics.m151744j(error, "error");
        tools.m98281a(new Runnable() { // from class: com.ironsource.zz
            @Override // java.lang.Runnable
            public final void run() {
                C13921pq.m97514a(error);
            }
        });
    }
}
