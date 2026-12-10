package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo
public final class TemperatureCache {

    /* JADX INFO: renamed from: a */
    private final Hct f83067a;

    /* JADX INFO: renamed from: b */
    private List f83068b;

    /* JADX INFO: renamed from: c */
    private List f83069c;

    /* JADX INFO: renamed from: d */
    private Map f83070d;

    public TemperatureCache(Hct hct) {
        this.f83067a = hct;
    }

    /* JADX INFO: renamed from: c */
    private Hct m76260c() {
        return (Hct) m76262e().get(0);
    }

    /* JADX INFO: renamed from: d */
    private List m76261d() {
        List list = this.f83069c;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (double d3 = 0.0d; d3 <= 360.0d; d3 += 1.0d) {
            arrayList.add(Hct.m75968a(d3, this.f83067a.m75971c(), this.f83067a.m75973e()));
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        this.f83069c = listUnmodifiableList;
        return listUnmodifiableList;
    }

    /* JADX INFO: renamed from: e */
    private List m76262e() {
        List list = this.f83068b;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList(m76261d());
        arrayList.add(this.f83067a);
        Collections.sort(arrayList, Comparator.comparing(new Function() { // from class: com.google.android.material.color.utilities.c3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83110a.m76265i((Hct) obj);
            }
        }, new Comparator() { // from class: com.google.android.material.color.utilities.d3
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((Double) obj).compareTo((Double) obj2);
            }
        }));
        this.f83068b = arrayList;
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    private Map m76263g() {
        Map map = this.f83070d;
        if (map != null) {
            return map;
        }
        ArrayList<Hct> arrayList = new ArrayList(m76261d());
        arrayList.add(this.f83067a);
        HashMap map2 = new HashMap();
        for (Hct hct : arrayList) {
            map2.put(hct, Double.valueOf(m76266j(hct)));
        }
        this.f83070d = map2;
        return map2;
    }

    /* JADX INFO: renamed from: h */
    private Hct m76264h() {
        return (Hct) m76262e().get(m76262e().size() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ Double m76265i(Hct hct) {
        return (Double) m76263g().get(hct);
    }

    /* JADX INFO: renamed from: j */
    public static double m76266j(Hct hct) {
        double[] dArrM75942h = ColorUtils.m75942h(hct.m75975h());
        return ((Math.pow(Math.hypot(dArrM75942h[1], dArrM75942h[2]), 1.07d) * 0.02d) * Math.cos(Math.toRadians(MathUtils.m76254e(MathUtils.m76254e(Math.toDegrees(Math.atan2(dArrM75942h[2], dArrM75942h[1]))) - 50.0d)))) - 0.5d;
    }

    /* JADX INFO: renamed from: b */
    public List m76267b(int i3, int i4) {
        int iRound = (int) Math.round(this.f83067a.m75972d());
        Hct hct = (Hct) m76261d().get(iRound);
        double dM76268f = m76268f(hct);
        ArrayList arrayList = new ArrayList();
        arrayList.add(hct);
        double dAbs = 0.0d;
        double dAbs2 = 0.0d;
        int i5 = 0;
        while (i5 < 360) {
            double dM76268f2 = m76268f((Hct) m76261d().get(MathUtils.m76255f(iRound + i5)));
            dAbs2 += Math.abs(dM76268f2 - dM76268f);
            i5++;
            dM76268f = dM76268f2;
        }
        double d3 = dAbs2 / ((double) i4);
        double dM76268f3 = m76268f(hct);
        int i6 = 1;
        while (arrayList.size() < i4) {
            Hct hct2 = (Hct) m76261d().get(MathUtils.m76255f(iRound + i6));
            double dM76268f4 = m76268f(hct2);
            dAbs += Math.abs(dM76268f4 - dM76268f3);
            boolean z2 = dAbs >= ((double) arrayList.size()) * d3;
            int i7 = 1;
            while (z2 && arrayList.size() < i4) {
                arrayList.add(hct2);
                z2 = dAbs >= ((double) (arrayList.size() + i7)) * d3;
                i7++;
            }
            i6++;
            if (i6 > 360) {
                while (arrayList.size() < i4) {
                    arrayList.add(hct2);
                }
                break;
            }
            dM76268f3 = dM76268f4;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.f83067a);
        int iFloor = (int) Math.floor((((double) i3) - 1.0d) / 2.0d);
        for (int i8 = 1; i8 < iFloor + 1; i8++) {
            int size = 0 - i8;
            while (size < 0) {
                size += arrayList.size();
            }
            if (size >= arrayList.size()) {
                size %= arrayList.size();
            }
            arrayList2.add(0, (Hct) arrayList.get(size));
        }
        int i9 = i3 - iFloor;
        for (int i10 = 1; i10 < i9; i10++) {
            int size2 = i10;
            while (size2 < 0) {
                size2 += arrayList.size();
            }
            if (size2 >= arrayList.size()) {
                size2 %= arrayList.size();
            }
            arrayList2.add((Hct) arrayList.get(size2));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: f */
    public double m76268f(Hct hct) {
        double dDoubleValue = ((Double) m76263g().get(m76264h())).doubleValue() - ((Double) m76263g().get(m76260c())).doubleValue();
        double dDoubleValue2 = ((Double) m76263g().get(hct)).doubleValue() - ((Double) m76263g().get(m76260c())).doubleValue();
        if (dDoubleValue == 0.0d) {
            return 0.5d;
        }
        return dDoubleValue2 / dDoubleValue;
    }
}
