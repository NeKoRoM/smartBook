package com.json;

import com.json.mediationsdk.logger.IronLog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.v0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0003B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J$\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006H\u0016R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\u000e"}, m150671d2 = {"Lcom/ironsource/v0;", "Lcom/ironsource/u0;", "", "a", "Lcom/ironsource/mi;", C14170v8.h.f104193p0, "", "loadParams", "", "Lcom/ironsource/nm;", "Lcom/ironsource/nm;", "networkLoadApi", "<init>", "(Lcom/ironsource/nm;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14162v0 implements InterfaceC14125u0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13843nm networkLoadApi;

    /* JADX INFO: renamed from: com.ironsource.v0$a */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/v0$a;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "LOAD_EXCEPTION", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f103946a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final int LOAD_EXCEPTION = 1000;

        private a() {
        }
    }

    public C14162v0(@NotNull InterfaceC13843nm networkLoadApi) {
        Intrinsics.m151744j(networkLoadApi, "networkLoadApi");
        this.networkLoadApi = networkLoadApi;
    }

    @Override // com.json.InterfaceC14125u0
    @NotNull
    /* JADX INFO: renamed from: a */
    public String mo98481a() {
        return this.networkLoadApi.mo97143a();
    }

    @Override // com.json.InterfaceC14125u0
    /* JADX INFO: renamed from: a */
    public void mo98482a(@NotNull C13802mi adInstance, @NotNull Map<String, String> loadParams) {
        Intrinsics.m151744j(adInstance, "adInstance");
        Intrinsics.m151744j(loadParams, "loadParams");
        try {
            this.networkLoadApi.mo97144a(adInstance, new C13917pm(null, false, 3, null));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.ADAPTER_API.verbose("load ad with identifier: " + adInstance.m96966e() + " failed. error: " + e3.getMessage());
            StringBuilder sb = new StringBuilder();
            sb.append("1000: loadAd failed: ");
            sb.append(e3.getMessage());
            String string = sb.toString();
            InterfaceC13294an interfaceC13294anM96963b = adInstance.m96963b();
            if (interfaceC13294anM96963b instanceof C13695lc) {
                InterfaceC13294an interfaceC13294anM96963b2 = adInstance.m96963b();
                Intrinsics.m151742h(interfaceC13294anM96963b2, "null cannot be cast to non-null type com.unity3d.ironsourceads.internal.FullScreenAdInstanceListenerWrapper");
                ((C13695lc) interfaceC13294anM96963b2).onInterstitialLoadFailed(string);
            } else if (interfaceC13294anM96963b instanceof C13367cn) {
                InterfaceC13294an interfaceC13294anM96963b3 = adInstance.m96963b();
                Intrinsics.m151742h(interfaceC13294anM96963b3, "null cannot be cast to non-null type com.unity3d.ironsourceads.internal.OnBannerListenerWrapper");
                ((C13367cn) interfaceC13294anM96963b3).onBannerLoadFail(string);
            }
        }
    }
}
