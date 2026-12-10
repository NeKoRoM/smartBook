package com.json;

import com.json.mediationsdk.AbstractAdapter;
import com.json.mediationsdk.C13747c;
import com.json.mediationsdk.NetworkData;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.json.mediationsdk.adunit.adapter.internal.AdapterNetworkDataInterface;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.dm, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÂ\u0003J\u000e\u0010\u0005\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tJ\u0010\u0010\u0005\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u001f\u0010\u0005\u001a\u00020\u00002\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0017"}, m150671d2 = {"Lcom/ironsource/dm;", "", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lorg/json/JSONObject;", "a", "Lcom/ironsource/mediationsdk/v;", "networkData", "", "Lcom/ironsource/mediationsdk/AbstractAdapter;", "adapter", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseWrapper;", "adapterWrapper", "networkDataMap", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/concurrent/ConcurrentHashMap;", "<init>", "(Ljava/util/concurrent/ConcurrentHashMap;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final /* data */ class NetworkDataStore {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final ConcurrentHashMap<String, JSONObject> networkDataMap;

    /* JADX WARN: Multi-variable type inference failed */
    public NetworkDataStore() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public NetworkDataStore(@NotNull ConcurrentHashMap<String, JSONObject> networkDataMap) {
        Intrinsics.m151744j(networkDataMap, "networkDataMap");
        this.networkDataMap = networkDataMap;
    }

    public /* synthetic */ NetworkDataStore(ConcurrentHashMap concurrentHashMap, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new ConcurrentHashMap() : concurrentHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ NetworkDataStore m94305a(NetworkDataStore networkDataStore, ConcurrentHashMap concurrentHashMap, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            concurrentHashMap = networkDataStore.networkDataMap;
        }
        return networkDataStore.m94307a((ConcurrentHashMap<String, JSONObject>) concurrentHashMap);
    }

    /* JADX INFO: renamed from: a */
    private final ConcurrentHashMap<String, JSONObject> m94306a() {
        return this.networkDataMap;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final NetworkDataStore m94307a(@NotNull ConcurrentHashMap<String, JSONObject> networkDataMap) {
        Intrinsics.m151744j(networkDataMap, "networkDataMap");
        return new NetworkDataStore(networkDataMap);
    }

    /* JADX INFO: renamed from: a */
    public final void m94308a(@NotNull AbstractAdapter adapter) {
        Intrinsics.m151744j(adapter, "adapter");
        Set<Map.Entry<String, JSONObject>> setEntrySet = this.networkDataMap.entrySet();
        Intrinsics.m151743i(setEntrySet, "networkDataMap.entries");
        ArrayList<Map.Entry> arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (C13747c.m96223a((String) ((Map.Entry) obj).getKey(), adapter)) {
                arrayList.add(obj);
            }
        }
        for (Map.Entry entry : arrayList) {
            Object key = entry.getKey();
            Intrinsics.m151743i(key, "it.key");
            Object value = entry.getValue();
            Intrinsics.m151743i(value, "it.value");
            adapter.setNetworkData(new NetworkData((String) key, (JSONObject) value));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m94309a(@Nullable AdapterBaseWrapper adapterWrapper) {
        Set<Map.Entry<String, JSONObject>> setEntrySet = this.networkDataMap.entrySet();
        Intrinsics.m151743i(setEntrySet, "networkDataMap.entries");
        ArrayList<Map.Entry> arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (C13747c.m96224a((String) ((Map.Entry) obj).getKey(), adapterWrapper)) {
                arrayList.add(obj);
            }
        }
        for (Map.Entry entry : arrayList) {
            AdapterBaseInterface adapterBaseInterface = adapterWrapper != null ? adapterWrapper.getAdapterBaseInterface() : null;
            Intrinsics.m151742h(adapterBaseInterface, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNetworkDataInterface");
            Object key = entry.getKey();
            Intrinsics.m151743i(key, "it.key");
            Object value = entry.getValue();
            Intrinsics.m151743i(value, "it.value");
            ((AdapterNetworkDataInterface) adapterBaseInterface).setNetworkData(new NetworkData((String) key, (JSONObject) value));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m94310a(@NotNull NetworkData networkData) {
        Intrinsics.m151744j(networkData, "networkData");
        if (!this.networkDataMap.containsKey(networkData.getNetworkName())) {
            this.networkDataMap.put(networkData.getNetworkName(), networkData.getNetworkData());
            return;
        }
        try {
            ConcurrentHashMap<String, JSONObject> concurrentHashMap = this.networkDataMap;
            String networkName = networkData.getNetworkName();
            JSONObject jSONObject = this.networkDataMap.get(networkData.getNetworkName());
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            JSONObject jSONObjectDeepMergeJSONObjects = IronSourceUtils.deepMergeJSONObjects(jSONObject, networkData.getNetworkData());
            Intrinsics.m151743i(jSONObjectDeepMergeJSONObjects, "deepMergeJSONObjects(\n  …), networkData.allData())");
            concurrentHashMap.put(networkName, jSONObjectDeepMergeJSONObjects);
        } catch (Exception e3) {
            IronLog.INTERNAL.error("error while merging network data: " + e3.getMessage());
        }
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NetworkDataStore) && Intrinsics.m151739e(this.networkDataMap, ((NetworkDataStore) other).networkDataMap);
    }

    public int hashCode() {
        return this.networkDataMap.hashCode();
    }

    @NotNull
    public String toString() {
        return "NetworkDataStore(networkDataMap=" + this.networkDataMap + ')';
    }
}
