package com.applovin.impl;

import com.applovin.impl.sdk.C5030n;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacerSettings;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.applovin.impl.yc */
/* JADX INFO: loaded from: classes11.dex */
public class C5312yc {

    /* JADX INFO: renamed from: a */
    private final C5168ug f60642a = new C5168ug();

    /* JADX INFO: renamed from: b */
    private final TreeSet f60643b = new TreeSet();

    /* JADX INFO: renamed from: c */
    private final Map f60644c = new HashMap();

    /* JADX INFO: renamed from: d */
    private int f60645d;

    /* JADX INFO: renamed from: e */
    private int f60646e;

    public C5312yc(MaxAdPlacerSettings maxAdPlacerSettings) {
        m54133a(maxAdPlacerSettings);
    }

    /* JADX INFO: renamed from: a */
    private int m54131a(int i3, boolean z2) {
        int iM53001c = this.f60642a.m53001c(Integer.valueOf(i3));
        if (!z2) {
            int i4 = i3 + iM53001c;
            while (iM53001c < this.f60642a.size() && i4 >= ((Integer) this.f60642a.m52996a(iM53001c)).intValue()) {
                i4++;
                iM53001c++;
            }
        }
        return iM53001c;
    }

    /* JADX INFO: renamed from: a */
    private void m54132a(int i3, int i4) {
        if (this.f60644c.containsKey(Integer.valueOf(i3))) {
            this.f60644c.put(Integer.valueOf(i4), (MaxAd) this.f60644c.get(Integer.valueOf(i3)));
            this.f60643b.add(Integer.valueOf(i4));
            this.f60644c.remove(Integer.valueOf(i3));
            this.f60643b.remove(Integer.valueOf(i3));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m54133a(MaxAdPlacerSettings maxAdPlacerSettings) {
        if (!maxAdPlacerSettings.hasValidPositioning()) {
            C5030n.m52223h("MaxAdPlacerData", "No positioning info was provided with ad placer settings. You must set at least (1) one or more fixed positions or (2) a repeating interval greater than or equal to 2 for the ad placer to determine where to position ads.");
            return;
        }
        this.f60642a.addAll(maxAdPlacerSettings.getFixedPositions());
        if (!maxAdPlacerSettings.isRepeatingEnabled()) {
            return;
        }
        int repeatingInterval = maxAdPlacerSettings.getRepeatingInterval();
        if (this.f60642a.isEmpty()) {
            this.f60642a.add(Integer.valueOf(repeatingInterval - 1));
        }
        int iIntValue = ((Integer) this.f60642a.m52995a()).intValue();
        while (true) {
            iIntValue += repeatingInterval;
            if (this.f60642a.size() >= maxAdPlacerSettings.getMaxAdCount()) {
                return;
            } else {
                this.f60642a.add(Integer.valueOf(iIntValue));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public MaxAd m54134a(int i3) {
        return (MaxAd) this.f60644c.get(Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: a */
    public void m54135a() {
        this.f60644c.clear();
        this.f60643b.clear();
    }

    /* JADX INFO: renamed from: a */
    public void m54136a(MaxAd maxAd, int i3) {
        this.f60644c.put(Integer.valueOf(i3), maxAd);
        this.f60643b.add(Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: a */
    public void m54137a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            this.f60644c.remove(num);
            this.f60643b.remove(num);
        }
    }

    /* JADX INFO: renamed from: b */
    public int m54138b(int i3) {
        if (i3 == 0) {
            return 0;
        }
        return i3 + m54131a(i3 - 1, false);
    }

    /* JADX INFO: renamed from: b */
    public Collection m54139b() {
        return new TreeSet((SortedSet) this.f60643b);
    }

    /* JADX INFO: renamed from: b */
    public void m54140b(int i3, int i4) {
        m54149i(i3);
        m54146f(i4);
    }

    /* JADX INFO: renamed from: c */
    public int m54141c() {
        int i3 = this.f60645d;
        if (i3 != -1 && this.f60646e != -1) {
            while (i3 <= this.f60646e) {
                if (m54147g(i3) && !m54148h(i3)) {
                    return i3;
                }
                i3++;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public int m54142c(int i3) {
        return i3 + m54131a(i3, false);
    }

    /* JADX INFO: renamed from: c */
    public void m54143c(int i3, int i4) {
        this.f60645d = i3;
        this.f60646e = i4;
    }

    /* JADX INFO: renamed from: d */
    public int m54144d(int i3) {
        if (m54147g(i3)) {
            return -1;
        }
        return i3 - m54131a(i3, true);
    }

    /* JADX INFO: renamed from: e */
    public Collection m54145e(int i3) {
        return new TreeSet((SortedSet) this.f60643b.tailSet(Integer.valueOf(i3), false));
    }

    /* JADX INFO: renamed from: f */
    public void m54146f(int i3) {
        int iM52999b = this.f60642a.m52999b(Integer.valueOf(i3));
        for (int size = this.f60642a.size() - 1; size >= iM52999b; size--) {
            Integer num = (Integer) this.f60642a.m52996a(size);
            int iIntValue = num.intValue() + 1;
            m54132a(num.intValue(), iIntValue);
            this.f60642a.m52997a(size, Integer.valueOf(iIntValue));
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m54147g(int i3) {
        return this.f60642a.contains(Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: h */
    public boolean m54148h(int i3) {
        return this.f60643b.contains(Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: i */
    public void m54149i(int i3) {
        int iM52999b = this.f60642a.m52999b(Integer.valueOf(i3));
        if (m54147g(i3)) {
            this.f60644c.remove(Integer.valueOf(i3));
            this.f60643b.remove(Integer.valueOf(i3));
            this.f60642a.m53000b(iM52999b);
        }
        while (iM52999b < this.f60642a.size()) {
            Integer num = (Integer) this.f60642a.m52996a(iM52999b);
            int iIntValue = num.intValue() - 1;
            m54132a(num.intValue(), iIntValue);
            this.f60642a.m52997a(iM52999b, Integer.valueOf(iIntValue));
            iM52999b++;
        }
    }
}
