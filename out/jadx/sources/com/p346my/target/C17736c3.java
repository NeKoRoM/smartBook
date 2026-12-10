package com.p346my.target;

import com.yandex.mobile.ads.instream.InstreamAdBreakType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.my.target.c3 */
/* JADX INFO: loaded from: classes7.dex */
public class C17736c3 extends AbstractC17985q {

    /* JADX INFO: renamed from: b */
    public final HashMap f127935b;

    public C17736c3() {
        HashMap map = new HashMap();
        this.f127935b = map;
        map.put(InstreamAdBreakType.PREROLL, C17808g5.m116833a(InstreamAdBreakType.PREROLL));
        map.put(InstreamAdBreakType.PAUSEROLL, C17808g5.m116833a(InstreamAdBreakType.PAUSEROLL));
        map.put(InstreamAdBreakType.MIDROLL, C17808g5.m116833a(InstreamAdBreakType.MIDROLL));
        map.put(InstreamAdBreakType.POSTROLL, C17808g5.m116833a(InstreamAdBreakType.POSTROLL));
    }

    /* JADX INFO: renamed from: e */
    public static C17736c3 m116564e() {
        return new C17736c3();
    }

    @Override // com.p346my.target.AbstractC17985q
    /* JADX INFO: renamed from: a */
    public int mo116565a() {
        Iterator it = this.f127935b.values().iterator();
        int iMo116565a = 0;
        while (it.hasNext()) {
            iMo116565a += ((C17808g5) it.next()).mo116565a();
        }
        return iMo116565a;
    }

    /* JADX INFO: renamed from: a */
    public C17808g5 m116566a(String str) {
        return (C17808g5) this.f127935b.get(str);
    }

    /* JADX INFO: renamed from: c */
    public ArrayList m116567c() {
        return new ArrayList(this.f127935b.values());
    }

    /* JADX INFO: renamed from: d */
    public boolean m116568d() {
        for (C17808g5 c17808g5 : this.f127935b.values()) {
            if (c17808g5.mo116565a() > 0 || c17808g5.m116848i()) {
                return true;
            }
        }
        return false;
    }
}
