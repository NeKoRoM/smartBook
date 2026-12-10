package com.bytedance.sdk.component.adexpress.YFl.p117Sg;

import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.adexpress.AlY.C5976nc;
import com.bytedance.sdk.component.adexpress.YFl.p118tN.AlY;
import com.bytedance.sdk.component.adexpress.YFl.p118tN.C5998Sg;
import com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.C6135vc;
import com.bytedance.sdk.component.utils.C6136wN;
import com.bytedance.sdk.component.utils.YoT;
import com.json.C13832nb;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.YFl.Sg.Sg */
/* JADX INFO: loaded from: classes7.dex */
public class C5991Sg {
    static Object YFl = new Object();

    public static YFl AlY() {
        return C5994wN.m57040Sg().m57045vc();
    }

    public static String AlY(String str) {
        YFl yFl;
        YFl yFlAlY = AlY();
        if (yFlAlY == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return m57024vc();
        }
        Map<String, YFl> mapYFl = yFlAlY.YFl();
        if (mapYFl == null || mapYFl.size() <= 0 || (yFl = mapYFl.get(str)) == null) {
            return null;
        }
        return yFl.AlY();
    }

    private static File DSW(String str) {
        List<Pair<String, String>> listM57078Sg;
        YFl.C5999Sg c5999SgM57076wN = AlY().m57076wN();
        if (c5999SgM57076wN == null || (listM57078Sg = c5999SgM57076wN.m57078Sg()) == null || listM57078Sg.size() <= 0) {
            return null;
        }
        for (Pair<String, String> pair : listM57078Sg) {
            Object obj = pair.second;
            if (obj != null && ((String) obj).equals(str)) {
                return new File(C5994wN.qsH(), (String) pair.first);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Sg */
    private static File m57016Sg(String str, String str2) {
        YFl yFl;
        YFl yFlAlY = AlY();
        if (yFlAlY == null || !m57025wN()) {
            return null;
        }
        Map<String, YFl> mapYFl = yFlAlY.YFl();
        if (mapYFl.size() == 0 || (yFl = mapYFl.get(str)) == null) {
            return null;
        }
        for (YFl.C28277YFl c28277YFl : yFl.m57075vc()) {
            if (c28277YFl.YFl() != null && c28277YFl.YFl().equals(str2)) {
                File file = new File(C5994wN.qsH(), C6136wN.YFl(c28277YFl.YFl()));
                String strYFl = C6136wN.YFl(file);
                if (c28277YFl.m57080Sg() == null || !c28277YFl.m57080Sg().equals(strYFl)) {
                    return null;
                }
                return file;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Sg */
    public static Set<String> m57017Sg(String str) {
        return DSW.YFl().m57015Sg(str);
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57018Sg() {
        try {
            qsH.AlY();
            File fileQsH = C5994wN.qsH();
            if (fileQsH == null || !fileQsH.exists()) {
                return;
            }
            if (fileQsH.getParentFile() != null) {
                C6135vc.m57516tN(fileQsH.getParentFile());
            } else {
                C6135vc.m57516tN(fileQsH);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static boolean m57019Sg(JSONObject jSONObject) {
        Object objOpt;
        return (jSONObject == null || (objOpt = jSONObject.opt("xTemplate")) == null || TextUtils.isEmpty(objOpt.toString())) ? false : true;
    }

    public static YFl YFl(String str, C5976nc.YFl yFl, String str2, String str3) {
        File fileM57023vc;
        YFl yFl2 = new YFl();
        if (TextUtils.isEmpty(str3)) {
            fileM57023vc = null;
        } else {
            fileM57023vc = m57016Sg(str3, str);
            if (fileM57023vc != null) {
                yFl2.YFl(1);
            }
        }
        if (fileM57023vc == null && (fileM57023vc = DSW(str)) != null) {
            yFl2.YFl(3);
        }
        if (fileM57023vc == null && (fileM57023vc = m57023vc(str)) != null) {
            yFl2.YFl(2);
        }
        if (TextUtils.isEmpty(str3)) {
            if (!m57026wN(str)) {
                yFl2.YFl(6);
            }
        } else if (!YFl(str, str3)) {
            yFl2.YFl(4);
        }
        yFl2.m57027Sg();
        if (fileM57023vc != null) {
            try {
                yFl2.YFl(new WebResourceResponse(yFl.YFl(), C13832nb.f102272N, new FileInputStream(fileM57023vc)));
            } catch (Throwable th) {
                YoT.YFl("TTDynamic", "get html WebResourceResponse error", th);
            }
        }
        return yFl2;
    }

    public static C5998Sg YFl(String str) {
        return DSW.YFl().YFl(str);
    }

    public static void YFl() {
        C5994wN.m57040Sg();
    }

    public static void YFl(AlY alY) {
        DSW.YFl().YFl(alY, alY.f64154vc);
    }

    private static void YFl(final C5998Sg c5998Sg) {
        com.bytedance.sdk.component.adexpress.AlY.AlY.YFl(new qsH("updateTmplTime") { // from class: com.bytedance.sdk.component.adexpress.YFl.Sg.Sg.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (C5991Sg.YFl) {
                    C5993vc.YFl().YFl(c5998Sg, true);
                }
            }
        }, 10);
    }

    private static boolean YFl(String str, String str2) {
        YFl yFlAlY;
        YFl yFl;
        if (!m57025wN() || (yFlAlY = AlY()) == null) {
            return false;
        }
        Map<String, YFl> mapYFl = yFlAlY.YFl();
        if (mapYFl.size() == 0 || (yFl = mapYFl.get(str2)) == null) {
            return false;
        }
        for (YFl.C28277YFl c28277YFl : yFl.m57075vc()) {
            if (c28277YFl != null && TextUtils.equals(str, c28277YFl.YFl())) {
                return true;
            }
        }
        return false;
    }

    public static boolean YFl(JSONObject jSONObject) {
        Object objOpt;
        return (jSONObject == null || (objOpt = jSONObject.opt("template_Plugin")) == null || TextUtils.isEmpty(objOpt.toString())) ? false : true;
    }

    /* JADX INFO: renamed from: tN */
    public static C5998Sg m57020tN(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C5998Sg c5998SgYFl = DSW.YFl().YFl(str);
        if (c5998SgYFl != null) {
            c5998SgYFl.YFl(Long.valueOf(System.currentTimeMillis()));
            YFl(c5998SgYFl);
        }
        return c5998SgYFl;
    }

    /* JADX INFO: renamed from: tN */
    public static String m57021tN() {
        return C5993vc.m57036tN();
    }

    /* JADX INFO: renamed from: tN */
    public static boolean m57022tN(JSONObject jSONObject) {
        Object objOpt;
        if (jSONObject == null) {
            return false;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                    if (jSONObjectOptJSONObject == null || (objOpt = jSONObjectOptJSONObject.opt("template_Plugin")) == null || TextUtils.isEmpty(objOpt.toString())) {
                        return false;
                    }
                }
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: vc */
    private static File m57023vc(String str) {
        if (!m57025wN()) {
            return null;
        }
        for (YFl.C28277YFl c28277YFl : AlY().m57075vc()) {
            if (c28277YFl.YFl() != null && c28277YFl.YFl().equals(str)) {
                File file = new File(C5994wN.qsH(), C6136wN.YFl(c28277YFl.YFl()));
                String strYFl = C6136wN.YFl(file);
                if (c28277YFl.m57080Sg() == null || !c28277YFl.m57080Sg().equals(strYFl)) {
                    return null;
                }
                return file;
            }
        }
        return null;
    }

    @Deprecated
    /* JADX INFO: renamed from: vc */
    private static String m57024vc() {
        YFl yFlAlY = AlY();
        if (yFlAlY == null) {
            return null;
        }
        return yFlAlY.AlY();
    }

    /* JADX INFO: renamed from: wN */
    public static boolean m57025wN() {
        return C5994wN.m57040Sg().m57046wN();
    }

    /* JADX INFO: renamed from: wN */
    private static boolean m57026wN(String str) {
        YFl yFlAlY;
        List<YFl.C28277YFl> listM57075vc;
        if (!m57025wN() || (yFlAlY = AlY()) == null || (listM57075vc = yFlAlY.m57075vc()) == null) {
            return false;
        }
        for (YFl.C28277YFl c28277YFl : listM57075vc) {
            if (c28277YFl != null && TextUtils.equals(str, c28277YFl.YFl())) {
                return true;
            }
        }
        return false;
    }
}
