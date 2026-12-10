package com.google.android.exoplayer2.source.dash;

import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.source.dash.manifest.BaseUrl;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.Iterables;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class BaseUrlExclusionList {

    /* JADX INFO: renamed from: a */
    private final Map f77507a;

    /* JADX INFO: renamed from: b */
    private final Map f77508b;

    /* JADX INFO: renamed from: c */
    private final Map f77509c;

    /* JADX INFO: renamed from: d */
    private final Random f77510d;

    public BaseUrlExclusionList() {
        this(new Random());
    }

    BaseUrlExclusionList(Random random) {
        this.f77509c = new HashMap();
        this.f77510d = random;
        this.f77507a = new HashMap();
        this.f77508b = new HashMap();
    }

    /* JADX INFO: renamed from: b */
    private static void m71235b(Object obj, long j3, Map map) {
        if (map.containsKey(obj)) {
            j3 = Math.max(j3, ((Long) Util.m74036j((Long) map.get(obj))).longValue());
        }
        map.put(obj, Long.valueOf(j3));
    }

    /* JADX INFO: renamed from: c */
    private List m71236c(List list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m71239h(jElapsedRealtime, this.f77507a);
        m71239h(jElapsedRealtime, this.f77508b);
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            BaseUrl baseUrl = (BaseUrl) list.get(i3);
            if (!this.f77507a.containsKey(baseUrl.f77674b) && !this.f77508b.containsKey(Integer.valueOf(baseUrl.f77675c))) {
                arrayList.add(baseUrl);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static int m71237d(BaseUrl baseUrl, BaseUrl baseUrl2) {
        int iCompare = Integer.compare(baseUrl.f77675c, baseUrl2.f77675c);
        return iCompare != 0 ? iCompare : baseUrl.f77674b.compareTo(baseUrl2.f77674b);
    }

    /* JADX INFO: renamed from: f */
    public static int m71238f(List list) {
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < list.size(); i3++) {
            hashSet.add(Integer.valueOf(((BaseUrl) list.get(i3)).f77675c));
        }
        return hashSet.size();
    }

    /* JADX INFO: renamed from: h */
    private static void m71239h(long j3, Map map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j3) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            map.remove(arrayList.get(i3));
        }
    }

    /* JADX INFO: renamed from: k */
    private BaseUrl m71240k(List list) {
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ((BaseUrl) list.get(i4)).f77676d;
        }
        int iNextInt = this.f77510d.nextInt(i3);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            BaseUrl baseUrl = (BaseUrl) list.get(i6);
            i5 += baseUrl.f77676d;
            if (iNextInt < i5) {
                return baseUrl;
            }
        }
        return (BaseUrl) Iterables.m80393i(list);
    }

    /* JADX INFO: renamed from: e */
    public void m71241e(BaseUrl baseUrl, long j3) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j3;
        m71235b(baseUrl.f77674b, jElapsedRealtime, this.f77507a);
        int i3 = baseUrl.f77675c;
        if (i3 != Integer.MIN_VALUE) {
            m71235b(Integer.valueOf(i3), jElapsedRealtime, this.f77508b);
        }
    }

    /* JADX INFO: renamed from: g */
    public int m71242g(List list) {
        HashSet hashSet = new HashSet();
        List listM71236c = m71236c(list);
        for (int i3 = 0; i3 < listM71236c.size(); i3++) {
            hashSet.add(Integer.valueOf(((BaseUrl) listM71236c.get(i3)).f77675c));
        }
        return hashSet.size();
    }

    /* JADX INFO: renamed from: i */
    public void m71243i() {
        this.f77507a.clear();
        this.f77508b.clear();
        this.f77509c.clear();
    }

    /* JADX INFO: renamed from: j */
    public BaseUrl m71244j(List list) {
        List listM71236c = m71236c(list);
        if (listM71236c.size() < 2) {
            return (BaseUrl) Iterables.m80392h(listM71236c, null);
        }
        Collections.sort(listM71236c, new Comparator() { // from class: com.google.android.exoplayer2.source.dash.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return BaseUrlExclusionList.m71237d((BaseUrl) obj, (BaseUrl) obj2);
            }
        });
        ArrayList arrayList = new ArrayList();
        int i3 = ((BaseUrl) listM71236c.get(0)).f77675c;
        for (int i4 = 0; i4 < listM71236c.size(); i4++) {
            BaseUrl baseUrl = (BaseUrl) listM71236c.get(i4);
            if (i3 != baseUrl.f77675c) {
                if (arrayList.size() != 1) {
                    break;
                }
                return (BaseUrl) listM71236c.get(0);
            }
            arrayList.add(new Pair(baseUrl.f77674b, Integer.valueOf(baseUrl.f77676d)));
        }
        BaseUrl baseUrl2 = (BaseUrl) this.f77509c.get(arrayList);
        if (baseUrl2 != null) {
            return baseUrl2;
        }
        BaseUrl baseUrlM71240k = m71240k(listM71236c.subList(0, arrayList.size()));
        this.f77509c.put(arrayList, baseUrlM71240k);
        return baseUrlM71240k;
    }
}
