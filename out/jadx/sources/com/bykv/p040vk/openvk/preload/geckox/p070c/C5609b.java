package com.bykv.p040vk.openvk.preload.geckox.p070c;

import com.bykv.p040vk.openvk.preload.p054a.C5507a;
import com.bykv.p040vk.openvk.preload.p054a.C5552f;
import com.bykv.p040vk.openvk.preload.p054a.C5553g;
import com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.C5529n;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.c.b */
/* JADX INFO: loaded from: classes7.dex */
public final class C5609b {

    /* JADX INFO: renamed from: b */
    private static C5609b f62766b = new C5609b();

    /* JADX INFO: renamed from: a */
    public C5552f f62767a;

    private C5609b() {
        C5507a c5507a;
        C5507a c5507a2;
        C5507a c5507a3;
        C5553g c5553g = new C5553g();
        c5553g.m55955a(Boolean.class, new C5608a());
        c5553g.m55955a(Boolean.TYPE, new C5608a());
        ArrayList arrayList = new ArrayList(c5553g.f62624e.size() + c5553g.f62625f.size() + 3);
        arrayList.addAll(c5553g.f62624e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(c5553g.f62625f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        String str = c5553g.f62627h;
        int i3 = c5553g.f62628i;
        int i4 = c5553g.f62629j;
        if (str == null || "".equals(str.trim())) {
            if (i3 != 2 && i4 != 2) {
                C5507a c5507a4 = new C5507a(Date.class, i3, i4);
                C5507a c5507a5 = new C5507a(Timestamp.class, i3, i4);
                C5507a c5507a6 = new C5507a(java.sql.Date.class, i3, i4);
                c5507a = c5507a4;
                c5507a2 = c5507a5;
                c5507a3 = c5507a6;
            }
            this.f62767a = new C5552f(c5553g.f62620a, c5553g.f62622c, c5553g.f62623d, c5553g.f62626g, c5553g.f62630k, c5553g.f62634o, c5553g.f62632m, c5553g.f62633n, c5553g.f62635p, c5553g.f62631l, c5553g.f62621b, c5553g.f62627h, c5553g.f62628i, c5553g.f62629j, c5553g.f62624e, c5553g.f62625f, arrayList);
        }
        c5507a = new C5507a(Date.class, str);
        c5507a2 = new C5507a(Timestamp.class, str);
        c5507a3 = new C5507a(java.sql.Date.class, str);
        arrayList.add(C5529n.m55838a(Date.class, c5507a));
        arrayList.add(C5529n.m55838a(Timestamp.class, c5507a2));
        arrayList.add(C5529n.m55838a(java.sql.Date.class, c5507a3));
        this.f62767a = new C5552f(c5553g.f62620a, c5553g.f62622c, c5553g.f62623d, c5553g.f62626g, c5553g.f62630k, c5553g.f62634o, c5553g.f62632m, c5553g.f62633n, c5553g.f62635p, c5553g.f62631l, c5553g.f62621b, c5553g.f62627h, c5553g.f62628i, c5553g.f62629j, c5553g.f62624e, c5553g.f62625f, arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static C5609b m56051a() {
        return f62766b;
    }
}
