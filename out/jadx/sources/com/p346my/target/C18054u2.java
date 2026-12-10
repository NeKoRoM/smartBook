package com.p346my.target;

import com.yandex.mobile.ads.instream.InstreamAdBreakType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.my.target.u2 */
/* JADX INFO: loaded from: classes5.dex */
public class C18054u2 extends AbstractC17985q {

    /* JADX INFO: renamed from: b */
    public final HashMap f129255b;

    public C18054u2() {
        HashMap map = new HashMap();
        this.f129255b = map;
        map.put(InstreamAdBreakType.PREROLL, C17857j3.m117034b(InstreamAdBreakType.PREROLL));
        map.put(InstreamAdBreakType.PAUSEROLL, C17857j3.m117034b(InstreamAdBreakType.PAUSEROLL));
        map.put(InstreamAdBreakType.MIDROLL, C17857j3.m117034b(InstreamAdBreakType.MIDROLL));
        map.put(InstreamAdBreakType.POSTROLL, C17857j3.m117034b(InstreamAdBreakType.POSTROLL));
    }

    /* JADX INFO: renamed from: e */
    public static C18054u2 m117997e() {
        return new C18054u2();
    }

    @Override // com.p346my.target.AbstractC17985q
    /* JADX INFO: renamed from: a */
    public int mo116565a() {
        Iterator it = this.f129255b.values().iterator();
        int iMo116565a = 0;
        while (it.hasNext()) {
            iMo116565a += ((C17857j3) it.next()).mo116565a();
        }
        return iMo116565a;
    }

    /* JADX INFO: renamed from: a */
    public C17857j3 m117998a(String str) {
        return (C17857j3) this.f129255b.get(str);
    }

    /* JADX INFO: renamed from: c */
    public ArrayList m117999c() {
        return new ArrayList(this.f129255b.values());
    }

    /* JADX INFO: renamed from: d */
    public boolean m118000d() {
        for (C17857j3 c17857j3 : this.f129255b.values()) {
            if (c17857j3.mo116565a() > 0 || c17857j3.m117048i()) {
                return true;
            }
        }
        return false;
    }
}
