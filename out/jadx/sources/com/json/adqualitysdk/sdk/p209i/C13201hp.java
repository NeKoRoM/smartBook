package com.json.adqualitysdk.sdk.p209i;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hp */
/* JADX INFO: loaded from: classes3.dex */
public final class C13201hp {

    /* JADX INFO: renamed from: ﻐ */
    private int f98460;

    /* JADX INFO: renamed from: ﾇ */
    private List<List<Field>> f98461;

    public C13201hp() {
        ArrayList arrayList = new ArrayList();
        this.f98461 = arrayList;
        int i3 = (-1) + 1;
        this.f98460 = i3;
        arrayList.add(i3, new ArrayList());
    }

    /* JADX INFO: renamed from: ﻐ */
    final void m92749(Field field) {
        this.f98461.get(this.f98460).remove(field);
    }

    /* JADX INFO: renamed from: ﻛ */
    final void m92750() {
        int i3 = this.f98460 + 1;
        this.f98460 = i3;
        this.f98461.add(i3, new ArrayList());
    }

    /* JADX INFO: renamed from: ｋ */
    final void m92751() {
        this.f98461.remove(this.f98460);
        this.f98460--;
    }

    /* JADX INFO: renamed from: ﾇ */
    final void m92752(Field field) {
        this.f98461.get(this.f98460).add(field);
    }

    /* JADX INFO: renamed from: ﾒ */
    final List<List<Field>> m92753() {
        return this.f98461;
    }
}
