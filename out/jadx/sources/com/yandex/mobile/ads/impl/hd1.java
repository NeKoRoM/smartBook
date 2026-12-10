package com.yandex.mobile.ads.impl;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
final class hd1 extends AbstractC21708h {

    /* JADX INFO: renamed from: f */
    private final int f153164f;

    /* JADX INFO: renamed from: g */
    private final int f153165g;

    /* JADX INFO: renamed from: h */
    private final int[] f153166h;

    /* JADX INFO: renamed from: i */
    private final int[] f153167i;

    /* JADX INFO: renamed from: j */
    private final cy1[] f153168j;

    /* JADX INFO: renamed from: k */
    private final Object[] f153169k;

    /* JADX INFO: renamed from: l */
    private final HashMap<Object, Integer> f153170l;

    public hd1(List list, or1 or1Var) {
        super(or1Var);
        int size = list.size();
        this.f153166h = new int[size];
        this.f153167i = new int[size];
        this.f153168j = new cy1[size];
        this.f153169k = new Object[size];
        this.f153170l = new HashMap<>();
        Iterator it = list.iterator();
        int iMo135137b = 0;
        int iMo135125a = 0;
        int i3 = 0;
        while (it.hasNext()) {
            fs0 fs0Var = (fs0) it.next();
            this.f153168j[i3] = fs0Var.mo136461b();
            this.f153167i[i3] = iMo135137b;
            this.f153166h[i3] = iMo135125a;
            iMo135137b += this.f153168j[i3].mo135137b();
            iMo135125a += this.f153168j[i3].mo135125a();
            this.f153169k[i3] = fs0Var.mo136460a();
            this.f153170l.put(this.f153169k[i3], Integer.valueOf(i3));
            i3++;
        }
        this.f153164f = iMo135137b;
        this.f153165g = iMo135125a;
    }

    @Override // com.yandex.mobile.ads.impl.cy1
    /* JADX INFO: renamed from: a */
    public final int mo135125a() {
        return this.f153165g;
    }

    @Override // com.yandex.mobile.ads.impl.cy1
    /* JADX INFO: renamed from: b */
    public final int mo135137b() {
        return this.f153164f;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21708h
    /* JADX INFO: renamed from: b */
    protected final int mo136863b(int i3) {
        return u12.m141284a(this.f153166h, i3 + 1, false, false);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21708h
    /* JADX INFO: renamed from: b */
    protected final int mo136864b(Object obj) {
        Integer num = this.f153170l.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21708h
    /* JADX INFO: renamed from: c */
    protected final int mo136865c(int i3) {
        return u12.m141284a(this.f153167i, i3 + 1, false, false);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21708h
    /* JADX INFO: renamed from: d */
    protected final Object mo136866d(int i3) {
        return this.f153169k[i3];
    }

    /* JADX INFO: renamed from: d */
    final List<cy1> m136968d() {
        return Arrays.asList(this.f153168j);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21708h
    /* JADX INFO: renamed from: e */
    protected final int mo136867e(int i3) {
        return this.f153166h[i3];
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21708h
    /* JADX INFO: renamed from: f */
    protected final int mo136868f(int i3) {
        return this.f153167i[i3];
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21708h
    /* JADX INFO: renamed from: g */
    protected final cy1 mo136869g(int i3) {
        return this.f153168j[i3];
    }
}
