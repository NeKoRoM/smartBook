package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.my.target.z8 */
/* JADX INFO: loaded from: classes12.dex */
public class C18140z8 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f129669a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f129670b;

    /* JADX INFO: renamed from: c */
    public int f129671c = -1;

    public C18140z8(C17762da c17762da) {
        ArrayList arrayList = new ArrayList();
        for (C17743ca c17743ca : c17762da.m116690b("playheadTimerValue")) {
            if (c17743ca instanceof C17725b9) {
                arrayList.add((C17725b9) c17743ca);
            }
        }
        this.f129669a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f129670b = arrayList2;
        c17762da.m116692b(arrayList2);
    }

    /* JADX INFO: renamed from: a */
    public static C18140z8 m118409a(C17762da c17762da) {
        return new C18140z8(c17762da);
    }

    /* JADX INFO: renamed from: a */
    public void m118410a(int i3, int i4, Context context) {
        if (i4 < 0 || i3 < 0 || i3 == this.f129671c) {
            return;
        }
        this.f129671c = i3;
        if (!this.f129669a.isEmpty() && i3 != 0) {
            Iterator it = this.f129669a.iterator();
            while (it.hasNext()) {
                m118411a(i3, (C17725b9) it.next(), context);
            }
        }
        ArrayList arrayList = new ArrayList();
        while (!this.f129670b.isEmpty()) {
            ArrayList arrayList2 = this.f129670b;
            if (((C17724b8) arrayList2.get(arrayList2.size() - 1)).m116515e() > i3) {
                break;
            }
            ArrayList arrayList3 = this.f129670b;
            arrayList.add((C17724b8) arrayList3.remove(arrayList3.size() - 1));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        C17779ea.m116730a(arrayList, context);
    }

    /* JADX INFO: renamed from: a */
    public final void m118411a(int i3, C17725b9 c17725b9, Context context) {
        int iM116522f = c17725b9.m116522f();
        int iM116520d = c17725b9.m116520d();
        if (iM116522f <= i3) {
            if ((iM116520d == 0 || iM116520d >= i3) && (i3 - iM116522f) % c17725b9.m116521e() == 0) {
                String strReplace = c17725b9.m116623b().replace("[CONTENTPLAYHEAD]", String.valueOf(i3));
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                C17779ea.m116731c(strReplace, context);
            }
        }
    }
}
