package com.json.mediationsdk;

import com.json.mediationsdk.model.NetworkSettings;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.h */
/* JADX INFO: loaded from: classes.dex */
public class C13770h {

    /* JADX INFO: renamed from: c */
    public static final int f101688c = -1;

    /* JADX INFO: renamed from: d */
    public static final int f101689d = 0;

    /* JADX INFO: renamed from: a */
    private ConcurrentHashMap<String, ArrayList<a>> f101690a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    private int f101691b;

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.h$a */
    /* JADX INFO: loaded from: classes11.dex */
    public enum a {
        ISAuctionPerformanceDidntAttemptToLoad,
        ISAuctionPerformanceFailedToLoad,
        ISAuctionPerformanceLoadedSuccessfully,
        ISAuctionPerformanceFailedToShow,
        ISAuctionPerformanceShowedSuccessfully,
        ISAuctionPerformanceNotPartOfWaterfall
    }

    public C13770h(List<NetworkSettings> list, int i3) {
        this.f101691b = i3;
        for (NetworkSettings networkSettings : list) {
            this.f101690a.put(networkSettings.getProviderName(), new ArrayList<>());
        }
    }

    /* JADX INFO: renamed from: a */
    public String mo95613a(String str) {
        ArrayList<a> arrayList = this.f101690a.get(str);
        String string = "";
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<a> it = arrayList.iterator();
            StringBuilder sb = new StringBuilder();
            while (true) {
                sb.append(string);
                sb.append(it.next().ordinal());
                string = sb.toString();
                if (!it.hasNext()) {
                    break;
                }
                string = string + StringUtils.COMMA;
                sb = new StringBuilder();
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: a */
    public void m96403a(ConcurrentHashMap<String, a> concurrentHashMap) {
        if (this.f101691b == 0) {
            return;
        }
        for (String str : this.f101690a.keySet()) {
            a aVar = a.ISAuctionPerformanceNotPartOfWaterfall;
            if (concurrentHashMap.containsKey(str)) {
                aVar = concurrentHashMap.get(str);
            }
            ArrayList<a> arrayList = this.f101690a.get(str);
            if (this.f101691b != -1 && arrayList.size() == this.f101691b) {
                arrayList.remove(0);
            }
            arrayList.add(aVar);
        }
    }
}
