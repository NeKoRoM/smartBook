package com.json;

import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.ug */
/* JADX INFO: loaded from: classes13.dex */
public class C14141ug {

    /* JADX INFO: renamed from: a */
    private final C14237x1 f103899a;

    public C14141ug(C14237x1 c14237x1) {
        this.f103899a = c14237x1;
    }

    /* JADX INFO: renamed from: a */
    public void m98521a() {
        this.f103899a.m98883a(EnumC14126u1.INIT_SUCCESS, null);
    }

    /* JADX INFO: renamed from: a */
    public void m98522a(int i3, String str) {
        HashMap map = new HashMap();
        map.put("errorCode", Integer.valueOf(i3));
        map.put("reason", str);
        this.f103899a.m98883a(EnumC14126u1.INIT_FAILED, map);
    }

    /* JADX INFO: renamed from: a */
    public void m98523a(long j3) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        this.f103899a.m98883a(EnumC14126u1.INIT_ENDED, map);
    }

    /* JADX INFO: renamed from: a */
    public void m98524a(String str, String str2) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_EXT1, str + "|" + str2);
        this.f103899a.m98883a(EnumC14126u1.INIT_STARTED, map);
    }
}
