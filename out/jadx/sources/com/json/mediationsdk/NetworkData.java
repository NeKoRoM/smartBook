package com.json.mediationsdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13627ji;
import com.json.C13657kb;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.json.mediationsdk.adunit.adapter.internal.AdapterNetworkDataInterface;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.v, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0010\u0012\u0006\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0002J\u0018\u0010\t\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002H\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016J-\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0016\u001a\u00020\u0010H\u0016J&\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002J\u0006\u0010\t\u001a\u00020\u0005R\u0017\u0010\u0019\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0006\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006\u001f"}, m150671d2 = {"Lcom/ironsource/mediationsdk/v;", "Lcom/ironsource/mediationsdk/AdapterNetworkData;", "", "Lcom/ironsource/mediationsdk/AbstractAdapter;", "adapters", "", "a", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseWrapper;", "networkAdapters", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "adUnit", "Lorg/json/JSONObject;", "networkDataByAdUnit", "allData", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "desiredKey", "Ljava/lang/Class;", "valueType", "dataByKeyIgnoreCase", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "toString", "Ljava/lang/String;", "()Ljava/lang/String;", "networkName", "Lorg/json/JSONObject;", "networkData", "data", "<init>", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class NetworkData implements AdapterNetworkData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String networkName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final JSONObject networkData;

    public NetworkData(@NotNull String networkName, @NotNull JSONObject data) {
        Intrinsics.m151744j(networkName, "networkName");
        Intrinsics.m151744j(data, "data");
        this.networkName = networkName;
        this.networkData = new JSONObject(data.toString());
    }

    /* JADX INFO: renamed from: a */
    private final void m96813a(Collection<? extends AbstractAdapter> adapters) {
        List listR0 = CollectionsKt.m151142r0(adapters);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listR0) {
            if (C13747c.m96223a(this.networkName, (AbstractAdapter) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractAdapter) it.next()).setNetworkData(this);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m96814b(Collection<? extends AdapterBaseWrapper> networkAdapters) {
        List listR0 = CollectionsKt.m151142r0(networkAdapters);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listR0) {
            if (C13747c.m96224a(this.networkName, (AdapterBaseWrapper) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((AdapterBaseWrapper) it.next()).getAdapterBaseInterface());
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (obj2 instanceof AdapterNetworkDataInterface) {
                arrayList3.add(obj2);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            ((AdapterNetworkDataInterface) it2.next()).setNetworkData(this);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getNetworkName() {
        return this.networkName;
    }

    /* JADX INFO: renamed from: a */
    public final void m96816a(@NotNull Collection<? extends AbstractAdapter> adapters, @NotNull Collection<? extends AdapterBaseWrapper> networkAdapters) {
        Intrinsics.m151744j(adapters, "adapters");
        Intrinsics.m151744j(networkAdapters, "networkAdapters");
        try {
            m96813a(adapters);
            m96814b(networkAdapters);
        } catch (Exception e3) {
            IronLog.INTERNAL.error("error while setting network data: " + e3.getMessage());
        }
    }

    @Override // com.json.mediationsdk.AdapterNetworkData
    @NotNull
    /* JADX INFO: renamed from: allData, reason: from getter */
    public JSONObject getNetworkData() {
        return this.networkData;
    }

    /* JADX INFO: renamed from: b */
    public final void m96817b() {
        Iterator<String> itKeys = this.networkData.keys();
        Intrinsics.m151743i(itKeys, "networkData.keys()");
        String strE0 = CollectionsKt.m151091E0(SequencesKt.m157807O(SequencesKt.m157779c(itKeys)), StringUtils.COMMA, null, null, 0, null, null, 62, null);
        C13627ji.m95518i().mo94818a(new C13657kb(57, IronSourceUtils.getMediationAdditionalData(false).put(IronSourceConstants.EVENTS_EXT1, this.networkName + " - " + strE0)));
    }

    @Override // com.json.mediationsdk.AdapterNetworkData
    @Nullable
    public <T> T dataByKeyIgnoreCase(@NotNull String desiredKey, @NotNull Class<T> valueType) {
        Object next;
        Intrinsics.m151744j(desiredKey, "desiredKey");
        Intrinsics.m151744j(valueType, "valueType");
        Iterator<String> itKeys = getNetworkData().keys();
        Intrinsics.m151743i(itKeys, "allData()\n          .keys()");
        Iterator f180295a = SequencesKt.m157779c(itKeys).getF180295a();
        do {
            if (!f180295a.hasNext()) {
                next = null;
                break;
            }
            next = f180295a.next();
        } while (!StringsKt.m157954A((String) next, desiredKey, true));
        String str = (String) next;
        if (str == null) {
            return null;
        }
        Object objOpt = getNetworkData().opt(str);
        if (!valueType.isInstance(objOpt)) {
            objOpt = null;
        }
        if (objOpt != null) {
            return valueType.cast(objOpt);
        }
        return null;
    }

    @Override // com.json.mediationsdk.AdapterNetworkData
    @NotNull
    public JSONObject networkDataByAdUnit(@NotNull IronSource.AD_UNIT adUnit) {
        Intrinsics.m151744j(adUnit, "adUnit");
        JSONObject jSONObjectOptJSONObject = this.networkData.optJSONObject(adUnit.toString());
        return jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
    }

    @NotNull
    public String toString() {
        return "NetworkData(networkName=" + this.networkName + ", networkData=" + this.networkData + ')';
    }
}
