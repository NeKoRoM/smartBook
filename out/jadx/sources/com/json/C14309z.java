package com.json;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.json.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.z */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0010\u0010\u0012\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001e\u0010\u0012\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m150671d2 = {"Lcom/ironsource/z;", "Lcom/ironsource/w1;", "Lcom/ironsource/u1;", NotificationCompat.CATEGORY_EVENT, "", "", "", "a", "Lcom/ironsource/p2;", "Lcom/ironsource/p2;", "adTools", "Lcom/ironsource/y;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/y;", "instanceData", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;", "c", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;", "adapter", "<init>", "(Lcom/ironsource/p2;Lcom/ironsource/y;Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14309z implements InterfaceC14200w1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13897p2 adTools;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final AdInstanceData instanceData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final BaseAdAdapter<?, ?> adapter;

    public C14309z(@NotNull C13897p2 adTools, @NotNull AdInstanceData instanceData, @Nullable BaseAdAdapter<?, ?> baseAdAdapter) {
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(instanceData, "instanceData");
        this.adTools = adTools;
        this.instanceData = instanceData;
        this.adapter = baseAdAdapter;
    }

    @Override // com.json.InterfaceC14200w1
    @NotNull
    /* JADX INFO: renamed from: a */
    public Map<String, Object> mo94201a(@NotNull EnumC14126u1 event) {
        String adapterVersion;
        Intrinsics.m151744j(event, "event");
        HashMap map = new HashMap();
        try {
            BaseAdAdapter<?, ?> baseAdAdapter = this.adapter;
            String networkSDKVersion = "";
            if (baseAdAdapter != null) {
                AdapterBaseInterface networkAdapter = baseAdAdapter.getNetworkAdapter();
                Intrinsics.m151741g(networkAdapter);
                adapterVersion = networkAdapter.getAdapterVersion();
            } else {
                adapterVersion = "";
            }
            Intrinsics.m151743i(adapterVersion, "if (adapter != null) ada…!!.adapterVersion else \"\"");
            map.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, adapterVersion);
            BaseAdAdapter<?, ?> baseAdAdapter2 = this.adapter;
            if (baseAdAdapter2 != null) {
                AdapterBaseInterface networkAdapter2 = baseAdAdapter2.getNetworkAdapter();
                Intrinsics.m151741g(networkAdapter2);
                networkSDKVersion = networkAdapter2.getNetworkSDKVersion();
            }
            Intrinsics.m151741g(networkSDKVersion);
            map.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, networkSDKVersion);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(C13647k1.m95593a(this.adTools, "could not get adapter version for event data " + this.instanceData.getCom.unity3d.ads.metadata.InAppPurchaseMetaData.KEY_SIGNATURE java.lang.String(), (String) null, 2, (Object) null));
        }
        String strM98610i = this.instanceData.m98984j().m98610i();
        Intrinsics.m151743i(strM98610i, "instanceData.adapterConfig.subProviderId");
        map.put("spId", strM98610i);
        String strM98602a = this.instanceData.m98984j().m98602a();
        Intrinsics.m151743i(strM98602a, "instanceData.adapterConfig.adSourceNameForEvents");
        map.put(IronSourceConstants.EVENTS_PROVIDER, strM98602a);
        map.put("instanceType", Integer.valueOf(this.instanceData.getInstanceType()));
        String serverData = this.instanceData.m98988n().m94612j();
        C13897p2 c13897p2 = this.adTools;
        Intrinsics.m151743i(serverData, "serverData");
        String strM97359h = c13897p2.m97359h(serverData);
        if (!TextUtils.isEmpty(strM97359h)) {
            map.put("dynamicDemandSource", strM97359h);
        }
        map.put("sessionDepth", Integer.valueOf(this.instanceData.m98996v()));
        if (!TextUtils.isEmpty(this.instanceData.m98995u().getCustomNetwork())) {
            String customNetwork = this.instanceData.m98995u().getCustomNetwork();
            Intrinsics.m151743i(customNetwork, "instanceData.providerSettings.customNetwork");
            map.put(IronSourceConstants.EVENTS_CUSTOM_NETWORK_FIELD, customNetwork);
        }
        return map;
    }
}
