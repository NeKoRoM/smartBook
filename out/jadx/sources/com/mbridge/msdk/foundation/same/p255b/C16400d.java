package com.mbridge.msdk.foundation.same.p255b;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.b.d */
/* JADX INFO: loaded from: classes13.dex */
public final class C16400d extends AbstractC16398b {
    public C16400d(String str) {
        super(str);
    }

    @Override // com.mbridge.msdk.foundation.same.p255b.AbstractC16398b
    /* JADX INFO: renamed from: a */
    protected final List<C16397a> mo112500a() {
        ArrayList<C16397a> arrayList = new ArrayList<>();
        m112499a(arrayList, EnumC16399c.MBRIDGE_RES_MANAGER_DIR, "mb/res");
        m112499a(arrayList, EnumC16399c.AD_MOVIES, "mb/res/Movies").m112493a(EnumC16399c.MBRIDGE_VC, "mb/res/.MBridge_VC");
        C16397a c16397aM112499a = m112499a(arrayList, EnumC16399c.AD_MBRIDGE_700, "mb/res/.mbridge700");
        c16397aM112499a.m112493a(EnumC16399c.MBRIDGE_700_IMG, "mb/res/img");
        c16397aM112499a.m112493a(EnumC16399c.MBRIDGE_700_IMG_PICASSO, "mb/res/picasso");
        c16397aM112499a.m112493a(EnumC16399c.MBRIDGE_700_RES, "mb/res/res");
        c16397aM112499a.m112493a(EnumC16399c.MBRIDGE_700_HTML, "mb/res/html");
        c16397aM112499a.m112493a(EnumC16399c.MBRIDGE_700_XML, "mb/res/xml");
        c16397aM112499a.m112493a(EnumC16399c.MBRIDGE_700_CONFIG, "mb/config");
        EnumC16399c enumC16399c = EnumC16399c.MBRIDGE_OTHER;
        m112499a(arrayList, enumC16399c, "mb/other");
        m112499a(arrayList, EnumC16399c.MBRIDGE_CRASH_INFO, "mb/crashinfo");
        m112499a(arrayList, enumC16399c, "mb/other");
        return arrayList;
    }
}
