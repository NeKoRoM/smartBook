package com.applovin.mediation;

import com.applovin.impl.sdk.C5030n;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class MaxSegment {

    /* JADX INFO: renamed from: a */
    private final int f60972a;

    /* JADX INFO: renamed from: b */
    private final List f60973b;

    public MaxSegment(int i3, List<Integer> list) {
        this.f60972a = i3;
        this.f60973b = list;
        m54551a(i3);
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            m54551a(it.next().intValue());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m54551a(int i3) {
        if (i3 >= 0) {
            return;
        }
        C5030n.m52223h("MaxSegment", "Please ensure that the segment value entered is a non-negative number in the range of [0, 2147483647]: " + i3);
    }

    public int getKey() {
        return this.f60972a;
    }

    public List<Integer> getValues() {
        return this.f60973b;
    }

    public String toString() {
        return "MaxSegment{key=" + this.f60972a + ", values=" + this.f60973b + '}';
    }
}
