package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class ny0 {
    /* JADX INFO: renamed from: a */
    public static double m139265a(@NotNull List imageValues) {
        Object next;
        Intrinsics.m151744j(imageValues, "imageValues");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(imageValues, 10));
        Iterator it = imageValues.iterator();
        while (true) {
            double dM138871f = 0.0d;
            if (!it.hasNext()) {
                break;
            }
            mf0 mf0Var = (mf0) it.next();
            if (mf0Var.m138866a() != 0) {
                dM138871f = ((double) mf0Var.m138871f()) / ((double) mf0Var.m138866a());
            }
            arrayList.add(Double.valueOf(dM138871f));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(MathKt.m151830c(((Number) it2.next()).doubleValue() * ((double) 1000))));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it3 = arrayList2.iterator();
        while (true) {
            int iIntValue = 1;
            if (!it3.hasNext()) {
                break;
            }
            int iIntValue2 = ((Number) it3.next()).intValue();
            Integer numValueOf = Integer.valueOf(iIntValue2);
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(iIntValue2));
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            linkedHashMap.put(numValueOf, Integer.valueOf(iIntValue));
        }
        Iterator it4 = linkedHashMap.entrySet().iterator();
        if (it4.hasNext()) {
            next = it4.next();
            if (it4.hasNext()) {
                int iIntValue3 = ((Number) ((Map.Entry) next).getValue()).intValue();
                do {
                    Object next2 = it4.next();
                    int iIntValue4 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                    if (iIntValue3 < iIntValue4) {
                        next = next2;
                        iIntValue3 = iIntValue4;
                    }
                } while (it4.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        Integer num2 = entry != null ? (Integer) entry.getValue() : null;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            int iIntValue5 = ((Number) entry2.getValue()).intValue();
            if (num2 != null && iIntValue5 == num2.intValue()) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap2.size());
        Iterator it5 = linkedHashMap2.entrySet().iterator();
        while (it5.hasNext()) {
            arrayList3.add(Double.valueOf(((double) ((Number) ((Map.Entry) it5.next()).getKey()).intValue()) / ((double) 1000)));
        }
        List listC1 = CollectionsKt.m151115c1(arrayList3);
        int size = listC1.size();
        int i3 = size / 2;
        if (arrayList3.isEmpty()) {
            return 0.0d;
        }
        int i4 = size % 2;
        if (i4 + ((((i4 ^ 2) & ((-i4) | i4)) >> 31) & 2) == 1) {
            return ((Number) listC1.get(i3)).doubleValue();
        }
        return (((Number) listC1.get(i3 - 1)).doubleValue() + ((Number) listC1.get(i3)).doubleValue()) / ((double) 2);
    }
}
