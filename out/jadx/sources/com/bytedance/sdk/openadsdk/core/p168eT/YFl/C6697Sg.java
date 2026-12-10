package com.bytedance.sdk.openadsdk.core.p168eT.YFl;

import android.text.TextUtils;
import com.bytedance.sdk.component.DSW.C5913Sg;
import com.bytedance.sdk.component.DSW.p111Sg.AbstractC5917tN;
import com.bytedance.sdk.component.DSW.p111Sg.C5915Sg;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.eT.YFl.Sg */
/* JADX INFO: loaded from: classes4.dex */
public class C6697Sg {
    private static volatile C6697Sg YFl;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.eT.YFl.Sg$YFl */
    /* JADX INFO: loaded from: classes13.dex */
    public interface YFl {
        void YFl(int i3, String str, String str2);

        void YFl(JSONObject jSONObject, String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59122Sg() {
        int iAlY = C6707lG.AlY().AlY();
        if (iAlY <= 0) {
            iAlY = 100;
        }
        List<com.bytedance.sdk.openadsdk.core.p168eT.YFl.YFl> listM59133Sg = C6698tN.YFl().m59133Sg();
        if (listM59133Sg == null || listM59133Sg.isEmpty() || iAlY >= listM59133Sg.size()) {
            if (listM59133Sg == null) {
                return;
            }
            listM59133Sg.size();
            return;
        }
        int size = (int) (listM59133Sg.size() - (iAlY * 0.75f));
        if (size <= 0) {
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (com.bytedance.sdk.openadsdk.core.p168eT.YFl.YFl yFl : listM59133Sg) {
            treeMap.put(yFl.AlY(), yFl);
        }
        HashSet hashSet = new HashSet();
        int i3 = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i3 < size) {
                i3++;
                com.bytedance.sdk.openadsdk.core.p168eT.YFl.YFl yFl2 = (com.bytedance.sdk.openadsdk.core.p168eT.YFl.YFl) entry.getValue();
                if (yFl2 != null) {
                    hashSet.add(yFl2.YFl());
                }
            }
        }
        YFl(hashSet);
    }

    /* JADX INFO: renamed from: Sg */
    private void m59123Sg(String str, String str2, String str3, String str4, String str5) {
        com.bytedance.sdk.openadsdk.core.p168eT.YFl.YFl yFl = new com.bytedance.sdk.openadsdk.core.p168eT.YFl.YFl();
        yFl.m59126tN(str).m59129wN(str3).AlY(str4).m59124Sg(str2).YFl(str5).YFl(Long.valueOf(System.currentTimeMillis()));
        C6698tN.YFl().YFl(yFl);
        m59122Sg();
    }

    public static C6697Sg YFl() {
        if (YFl == null) {
            synchronized (C6697Sg.class) {
                try {
                    if (YFl == null) {
                        YFl = new C6697Sg();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    private com.bytedance.sdk.openadsdk.core.p168eT.YFl.YFl YFl(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return C6698tN.YFl().YFl(str, str2);
    }

    private void YFl(final com.bytedance.sdk.openadsdk.core.p168eT.YFl.YFl yFl) {
        yFl.YFl(Long.valueOf(System.currentTimeMillis()));
        C6979mn.YFl(new qsH("updateTmplTime") { // from class: com.bytedance.sdk.openadsdk.core.eT.YFl.Sg.4
            @Override // java.lang.Runnable
            public void run() {
                C6698tN.YFl().YFl(yFl);
            }
        }, 10);
    }

    private void YFl(final String str, final String str2, final String str3, final String str4, final YFl yFl) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            if (yFl != null) {
                yFl.YFl(1, "template url or id  or md5 is empty", "net");
            }
        } else {
            C5915Sg c5915SgM56734tN = C6859tN.YFl().m59796Sg().m56734tN();
            c5915SgM56734tN.m56729Sg(str);
            c5915SgM56734tN.YFl(7);
            c5915SgM56734tN.YFl("load_ug_t");
            c5915SgM56734tN.YFl(new com.bytedance.sdk.component.DSW.YFl.YFl() { // from class: com.bytedance.sdk.openadsdk.core.eT.YFl.Sg.3
                @Override // com.bytedance.sdk.component.DSW.YFl.YFl
                public void YFl(AbstractC5917tN abstractC5917tN, C5913Sg c5913Sg) {
                    if (c5913Sg == null) {
                        return;
                    }
                    if (!c5913Sg.m56721vc()) {
                        YFl yFl2 = yFl;
                        if (yFl2 != null) {
                            yFl2.YFl(3, "net code error code is " + c5913Sg.YFl() + " message is " + c5913Sg.m56719Sg(), "net");
                            return;
                        }
                        return;
                    }
                    String strAlY = c5913Sg.AlY();
                    if (TextUtils.isEmpty(strAlY)) {
                        YFl yFl3 = yFl;
                        if (yFl3 != null) {
                            yFl3.YFl(3, "net data is null", "net");
                            return;
                        }
                        return;
                    }
                    C6698tN.YFl().YFl(new com.bytedance.sdk.openadsdk.core.p168eT.YFl.YFl().YFl(str2).m59124Sg(str3).m59126tN(str).m59129wN(str4).AlY(strAlY).YFl(Long.valueOf(System.currentTimeMillis())));
                    C6697Sg.this.m59122Sg();
                    if (yFl != null) {
                        try {
                            yFl.YFl(new JSONObject(strAlY), "net");
                        } catch (JSONException unused) {
                            yFl.YFl(2, "parse json exception data is".concat(String.valueOf(strAlY)), "net");
                        }
                    }
                }

                @Override // com.bytedance.sdk.component.DSW.YFl.YFl
                public void YFl(AbstractC5917tN abstractC5917tN, IOException iOException) {
                    YFl yFl2 = yFl;
                    if (yFl2 != null) {
                        yFl2.YFl(3, "net error " + iOException.getMessage(), "net");
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(String str, String str2, String str3, String str4, String str5) {
        if (YFl(str, str3) != null) {
            if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3)) {
                return;
            }
            m59123Sg(str2, str3, str5, str4, str);
            return;
        }
        if (TextUtils.isEmpty(str4)) {
            YFl(str2, str, str3, str5, (YFl) null);
        } else {
            m59123Sg(str2, str3, str5, str4, str);
        }
    }

    public String YFl(String str, String str2, String str3) {
        com.bytedance.sdk.openadsdk.core.p168eT.YFl.YFl YFl2 = YFl(str + "_" + str2, str3);
        if (YFl2 == null) {
            return null;
        }
        YFl(YFl2);
        return YFl2.m59130wN();
    }

    public Set<com.bytedance.sdk.openadsdk.core.p168eT.YFl.YFl> YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return C6698tN.YFl().YFl(str);
    }

    public void YFl(com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl yFl, String str) {
        if (yFl == null) {
            return;
        }
        if (TextUtils.isEmpty(yFl.YFl())) {
            YoT.YFl("UGTemplateManager", "save ugen template error : tmpId is empty");
            return;
        }
        final String str2 = str + "_" + yFl.YFl();
        final String strM59143tN = yFl.m59143tN();
        final String strM59141Sg = yFl.m59141Sg();
        final String strAlY = yFl.AlY();
        String strM59145wN = yFl.m59145wN();
        if (TextUtils.isEmpty(strM59145wN)) {
            if (str.equals("ad")) {
                strM59145wN = NjR.m58904Sg().AlY();
            } else if (str.equals("adv3")) {
                strM59145wN = NjR.m58904Sg().AlY() + "_v3";
            }
        }
        final String str3 = strM59145wN;
        C6979mn.YFl(new qsH("saveUGenTemplate") { // from class: com.bytedance.sdk.openadsdk.core.eT.YFl.Sg.1
            @Override // java.lang.Runnable
            public void run() {
                C6697Sg.this.YFl(str2, strM59143tN, strM59141Sg, strAlY, str3);
            }
        }, 10);
    }

    public void YFl(String str, String str2, String str3, String str4, String str5, final YFl yFl) {
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            if (yFl != null) {
                yFl.YFl(1, "id  or md5 is empty", "net");
                return;
            }
            return;
        }
        String str6 = str + "_" + str3;
        com.bytedance.sdk.openadsdk.core.p168eT.YFl.YFl YFl2 = YFl(str6, str4);
        if (YFl2 == null || TextUtils.isEmpty(YFl2.m59130wN())) {
            YFl(str2, str6, str4, str5, new YFl() { // from class: com.bytedance.sdk.openadsdk.core.eT.YFl.Sg.2
                @Override // com.bytedance.sdk.openadsdk.core.p168eT.YFl.C6697Sg.YFl
                public void YFl(int i3, String str7, String str8) {
                    YFl yFl2 = yFl;
                    if (yFl2 != null) {
                        yFl2.YFl(i3, str7, str8);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.p168eT.YFl.C6697Sg.YFl
                public void YFl(JSONObject jSONObject, String str7) {
                    YFl yFl2 = yFl;
                    if (yFl2 != null) {
                        yFl2.YFl(jSONObject, str7);
                    }
                }
            });
            return;
        }
        YFl(YFl2);
        if (yFl != null) {
            try {
                yFl.YFl(new JSONObject(YFl2.m59130wN()), "local");
            } catch (JSONException unused) {
                yFl.YFl(2, "parse json exception data is " + YFl2.m59130wN(), "local");
            }
        }
    }

    public void YFl(Set<String> set) {
        try {
            C6698tN.YFl().YFl(set);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
