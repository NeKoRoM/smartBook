package com.applovin.impl;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.sh */
/* JADX INFO: loaded from: classes5.dex */
final class C5095sh extends AbstractC4196b {

    /* JADX INFO: renamed from: g */
    private final int f58711g;

    /* JADX INFO: renamed from: h */
    private final int f58712h;

    /* JADX INFO: renamed from: i */
    private final int[] f58713i;

    /* JADX INFO: renamed from: j */
    private final int[] f58714j;

    /* JADX INFO: renamed from: k */
    private final AbstractC4370fo[] f58715k;

    /* JADX INFO: renamed from: l */
    private final Object[] f58716l;

    /* JADX INFO: renamed from: m */
    private final HashMap f58717m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5095sh(Collection collection, InterfaceC5245wj interfaceC5245wj) {
        super(false, interfaceC5245wj);
        int iMo48072b = 0;
        int size = collection.size();
        this.f58713i = new int[size];
        this.f58714j = new int[size];
        this.f58715k = new AbstractC4370fo[size];
        this.f58716l = new Object[size];
        this.f58717m = new HashMap();
        Iterator it = collection.iterator();
        int iMo48066a = 0;
        int i3 = 0;
        while (it.hasNext()) {
            InterfaceC4286de interfaceC4286de = (InterfaceC4286de) it.next();
            this.f58715k[i3] = interfaceC4286de.mo46518b();
            this.f58714j[i3] = iMo48072b;
            this.f58713i[i3] = iMo48066a;
            iMo48072b += this.f58715k[i3].mo48072b();
            iMo48066a += this.f58715k[i3].mo48066a();
            this.f58716l[i3] = interfaceC4286de.mo46517a();
            this.f58717m.put(this.f58716l[i3], Integer.valueOf(i3));
            i3++;
        }
        this.f58711g = iMo48072b;
        this.f58712h = iMo48066a;
    }

    @Override // com.applovin.impl.AbstractC4370fo
    /* JADX INFO: renamed from: a */
    public int mo48066a() {
        return this.f58712h;
    }

    @Override // com.applovin.impl.AbstractC4370fo
    /* JADX INFO: renamed from: b */
    public int mo48072b() {
        return this.f58711g;
    }

    @Override // com.applovin.impl.AbstractC4196b
    /* JADX INFO: renamed from: b */
    protected int mo46332b(Object obj) {
        Integer num = (Integer) this.f58717m.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.applovin.impl.AbstractC4196b
    /* JADX INFO: renamed from: d */
    protected int mo46335d(int i3) {
        return AbstractC5288xp.m53922a(this.f58713i, i3 + 1, false, false);
    }

    /* JADX INFO: renamed from: d */
    List m52514d() {
        return Arrays.asList(this.f58715k);
    }

    @Override // com.applovin.impl.AbstractC4196b
    /* JADX INFO: renamed from: e */
    protected int mo46336e(int i3) {
        return AbstractC5288xp.m53922a(this.f58714j, i3 + 1, false, false);
    }

    @Override // com.applovin.impl.AbstractC4196b
    /* JADX INFO: renamed from: f */
    protected Object mo46337f(int i3) {
        return this.f58716l[i3];
    }

    @Override // com.applovin.impl.AbstractC4196b
    /* JADX INFO: renamed from: g */
    protected int mo46338g(int i3) {
        return this.f58713i[i3];
    }

    @Override // com.applovin.impl.AbstractC4196b
    /* JADX INFO: renamed from: h */
    protected int mo46339h(int i3) {
        return this.f58714j[i3];
    }

    @Override // com.applovin.impl.AbstractC4196b
    /* JADX INFO: renamed from: i */
    protected AbstractC4370fo mo46340i(int i3) {
        return this.f58715k[i3];
    }
}
