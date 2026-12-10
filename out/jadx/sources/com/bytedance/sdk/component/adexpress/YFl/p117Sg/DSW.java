package com.bytedance.sdk.component.adexpress.YFl.p117Sg;

import android.text.TextUtils;
import com.bytedance.sdk.component.DSW.C5913Sg;
import com.bytedance.sdk.component.DSW.p111Sg.C5915Sg;
import com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN;
import com.bytedance.sdk.component.adexpress.YFl.YFl.YFl;
import com.bytedance.sdk.component.adexpress.YFl.p118tN.AlY;
import com.bytedance.sdk.component.adexpress.YFl.p118tN.C5998Sg;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.YoT;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class DSW {
    private static volatile DSW YFl;

    /* JADX INFO: renamed from: Sg */
    private AtomicBoolean f64134Sg = new AtomicBoolean(false);

    private DSW() {
    }

    /* JADX INFO: renamed from: Sg */
    private void m57012Sg() {
        if (YFl.YFl().m57048tN() == null) {
            return;
        }
        int iYFl = YFl.YFl().m57048tN().YFl();
        if (iYFl <= 0) {
            iYFl = 100;
        }
        List<C5998Sg> listM57037Sg = C5993vc.YFl().m57037Sg();
        if (listM57037Sg == null || listM57037Sg.isEmpty() || iYFl >= listM57037Sg.size()) {
            if (listM57037Sg == null) {
                return;
            }
            listM57037Sg.size();
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (C5998Sg c5998Sg : listM57037Sg) {
            treeMap.put(c5998Sg.DSW(), c5998Sg);
        }
        HashSet hashSet = new HashSet();
        int size = (int) (listM57037Sg.size() - (iYFl * 0.75f));
        int i3 = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i3 < size) {
                i3++;
                ((Long) entry.getKey()).longValue();
                C5998Sg c5998Sg2 = (C5998Sg) entry.getValue();
                if (c5998Sg2 != null) {
                    hashSet.add(c5998Sg2.m57064Sg());
                }
            }
        }
        YFl(hashSet);
        this.f64134Sg.set(false);
    }

    /* JADX INFO: renamed from: Sg */
    private void m57013Sg(String str, String str2, String str3, String str4, String str5, String str6) {
        C5993vc.YFl().YFl(new C5998Sg().YFl(str).m57063Sg(str2).m57065tN(str3).AlY(str4).m57069wN(str5).m57067vc(str6).YFl(Long.valueOf(System.currentTimeMillis())), false);
        m57012Sg();
    }

    public static DSW YFl() {
        if (YFl == null) {
            synchronized (DSW.class) {
                try {
                    if (YFl == null) {
                        YFl = new DSW();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    private void YFl(String str, String str2, String str3) {
        JSONObject jSONObjectM57014tN;
        if (TextUtils.isEmpty(str) || (jSONObjectM57014tN = m57014tN(str)) == null) {
            return;
        }
        String strOptString = jSONObjectM57014tN.optString("md5");
        String strOptString2 = jSONObjectM57014tN.optString("version");
        String strOptString3 = jSONObjectM57014tN.optString("data");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
            return;
        }
        C5998Sg c5998SgYFl = new C5998Sg().YFl(str2).m57063Sg(str3).m57065tN(strOptString).AlY(str).m57069wN(strOptString3).m57067vc(strOptString2).YFl(Long.valueOf(System.currentTimeMillis()));
        C5993vc.YFl().YFl(c5998SgYFl, false);
        m57012Sg();
        if (qsH.YFl(strOptString2)) {
            c5998SgYFl.m57067vc(strOptString2);
            C5994wN.m57040Sg().YFl(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void YFl(String str, String str2, String str3, String str4, String str5, String str6) {
        if (YFl(str) != null) {
            if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
                m57013Sg(str6, str, str3, str2, str4, str5);
            }
            return;
        } else if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3)) {
            YFl(str2, str6, str);
        } else {
            m57013Sg(str6, str, str3, str2, str4, str5);
        }
        boolean zYFl = qsH.YFl(str5);
        if (!C5991Sg.m57025wN() || zYFl) {
            C5994wN.m57040Sg().YFl(true);
        }
    }

    /* JADX INFO: renamed from: tN */
    private JSONObject m57014tN(String str) {
        InterfaceC5996tN interfaceC5996tNM57048tN = YFl.YFl().m57048tN();
        if (interfaceC5996tNM57048tN == null) {
            return null;
        }
        C5915Sg c5915SgDSW = interfaceC5996tNM57048tN.DSW();
        c5915SgDSW.m56729Sg(str);
        C5913Sg c5913SgYFl = c5915SgDSW.YFl();
        if (c5913SgYFl != null) {
            try {
                if (c5913SgYFl.m56721vc() && c5913SgYFl.AlY() != null) {
                    return new JSONObject(c5913SgYFl.AlY());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Sg */
    public Set<String> m57015Sg(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return C5993vc.YFl().m57038Sg(str);
    }

    public C5998Sg YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return C5993vc.YFl().YFl(str);
    }

    public void YFl(AlY alY, String str) {
        if (alY == null) {
            YoT.YFl("TmplDiffManager", "saveTemplate error: tplInfo == null");
            return;
        }
        final String str2 = alY.YFl;
        final String str3 = alY.f64153tN;
        final String str4 = alY.f64152Sg;
        final String str5 = alY.AlY;
        final String str6 = alY.f64155wN;
        final String strQsH = TextUtils.isEmpty(str) ? YFl.YFl().m57048tN() != null ? YFl.YFl().m57048tN().qsH() : "" : str;
        if (TextUtils.isEmpty(str2)) {
            YoT.YFl("TmplDiffManager", "saveTemplate error:tmpId is empty");
        } else {
            com.bytedance.sdk.component.adexpress.AlY.AlY.YFl(new qsH("saveTemplate") { // from class: com.bytedance.sdk.component.adexpress.YFl.Sg.DSW.1
                @Override // java.lang.Runnable
                public void run() {
                    DSW.this.YFl(str2, str3, str4, str5, str6, strQsH);
                }
            }, 10);
        }
    }

    public void YFl(Set<String> set) {
        try {
            C5993vc.YFl().YFl(set);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
