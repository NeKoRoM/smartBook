package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class YoT {

    /* JADX INFO: renamed from: f */
    private static final Set f62153f = new HashSet();

    /* JADX INFO: renamed from: g */
    private static final Set f62154g = new HashSet();

    /* JADX INFO: renamed from: a */
    private final ArrayList f62155a;

    /* JADX INFO: renamed from: b */
    private final int f62156b;

    /* JADX INFO: renamed from: c */
    private int f62157c = -1;

    /* JADX INFO: renamed from: d */
    private int f62158d;

    /* JADX INFO: renamed from: e */
    private final int f62159e;

    /* JADX INFO: loaded from: classes5.dex */
    public class YFl {

        /* JADX INFO: renamed from: a */
        final String f62160a;

        /* JADX INFO: renamed from: b */
        int f62161b;

        YFl(String str) {
            this.f62160a = str;
        }

        /* JADX INFO: renamed from: a */
        void m55499a() {
            YoT.f62154g.add(this.f62160a);
        }

        /* JADX INFO: renamed from: b */
        void m55500b() {
            YoT.f62153f.add(this.f62160a);
        }

        public String toString() {
            return this.f62160a;
        }
    }

    YoT(String str) {
        ArrayList arrayList = new ArrayList(1);
        this.f62155a = arrayList;
        arrayList.add(new YFl(str));
        this.f62156b = 1;
        this.f62159e = 1;
    }

    YoT(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("urls can't be empty");
        }
        int size = list.size();
        this.f62156b = size;
        this.f62155a = new ArrayList(size);
        Iterator it = list.iterator();
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        while (it.hasNext()) {
            String str = (String) it.next();
            YFl yFl = new YFl(str);
            if (f62153f.contains(str)) {
                arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                arrayList2.add(yFl);
            } else if (f62154g.contains(str)) {
                arrayList = arrayList == null ? new ArrayList() : arrayList;
                arrayList.add(yFl);
            } else {
                this.f62155a.add(yFl);
            }
        }
        if (arrayList != null) {
            this.f62155a.addAll(arrayList);
        }
        if (arrayList2 != null) {
            this.f62155a.addAll(arrayList2);
        }
        Integer num = C5481wN.f62213k;
        this.f62159e = (num == null || num.intValue() <= 0) ? this.f62156b >= 2 ? 1 : 2 : num.intValue();
    }

    /* JADX INFO: renamed from: b */
    YFl m55497b() {
        if (!m55498c()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f62157c + 1;
        if (i3 >= this.f62156b - 1) {
            this.f62157c = -1;
            this.f62158d++;
        } else {
            this.f62157c = i3;
        }
        YFl yFl = (YFl) this.f62155a.get(i3);
        yFl.f62161b = (this.f62158d * this.f62156b) + this.f62157c;
        return yFl;
    }

    /* JADX INFO: renamed from: c */
    boolean m55498c() {
        return this.f62158d < this.f62159e;
    }
}
