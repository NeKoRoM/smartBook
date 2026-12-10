package com.bytedance.sdk.openadsdk.VOe.YFl;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.VOe.YFl.wN */
/* JADX INFO: loaded from: classes3.dex */
public class C6287wN {
    private static final Map<Integer, AbstractC6284Sg> YFl = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.VOe.YFl.wN$YFl */
    /* JADX INFO: loaded from: classes9.dex */
    public static class YFl {

        /* JADX INFO: renamed from: Sg */
        public int f65265Sg = -1;
        public int YFl;

        public YFl(int i3) {
            this.YFl = i3;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static Integer m58003Sg(Wwa wwa) {
        return Integer.valueOf((wwa.ivp() + wwa.mo59374zz()).hashCode());
    }

    /* JADX INFO: renamed from: Sg */
    public static void m58004Sg(Integer num) {
        YFl.remove(num);
    }

    private static AbstractC6284Sg YFl(View view, Wwa wwa, boolean z2, YFl yFl) {
        if (view == null || wwa == null || wwa.mo59374zz() == null) {
            return null;
        }
        Integer numM58003Sg = m58003Sg(wwa);
        Map<Integer, AbstractC6284Sg> map = YFl;
        if (!map.containsKey(numM58003Sg)) {
            AbstractC6284Sg abstractC6284SgYFl = AbstractC6284Sg.YFl(z2, numM58003Sg, view, wwa, yFl);
            map.put(numM58003Sg, abstractC6284SgYFl);
            return abstractC6284SgYFl;
        }
        AbstractC6284Sg abstractC6284Sg = map.get(numM58003Sg);
        if (abstractC6284Sg != null) {
            abstractC6284Sg.YFl(view);
        }
        return abstractC6284Sg;
    }

    public static AbstractC6284Sg YFl(Integer num) {
        return YFl.get(num);
    }

    public static void YFl(View view, Wwa wwa, YFl yFl) {
        if (view == null || wwa == null || wwa.HVP()) {
            return;
        }
        boolean zM58005tN = m58005tN(wwa);
        if (C6711Ne.m59213Sg(wwa) && yFl != null) {
            yFl.YFl = -1;
        }
        YFl(YFl(view, wwa, zM58005tN, yFl));
    }

    private static void YFl(AbstractC6284Sg abstractC6284Sg) {
        if (abstractC6284Sg == null) {
            return;
        }
        abstractC6284Sg.YFl();
    }

    public static void YFl(AbstractC6284Sg abstractC6284Sg, int i3) {
        if (abstractC6284Sg == null) {
            return;
        }
        abstractC6284Sg.YFl(i3);
    }

    public static void YFl(Wwa wwa) {
        if (wwa == null || wwa.mo59374zz() == null) {
            return;
        }
        Integer numM58003Sg = m58003Sg(wwa);
        Map<Integer, AbstractC6284Sg> map = YFl;
        AbstractC6284Sg abstractC6284Sg = map.get(numM58003Sg);
        if (abstractC6284Sg != null) {
            abstractC6284Sg.m57998nc();
        }
        m58004Sg(numM58003Sg);
        if (map.size() <= 0) {
            DSW.YFl();
        }
    }

    public static void YFl(Wwa wwa, int i3) {
        if (wwa == null || wwa.mo59374zz() == null) {
            return;
        }
        YFl(YFl.get(m58003Sg(wwa)), i3);
    }

    /* JADX INFO: renamed from: tN */
    private static boolean m58005tN(Wwa wwa) {
        if (wwa == null) {
            return false;
        }
        String strYFl = Sco.YFl(wwa);
        return ((!"open_ad".equals(strYFl) && !"fullscreen_interstitial_ad".equals(strYFl) && !"rewarded_video".equals(strYFl)) || C6711Ne.m59213Sg(wwa) || wwa.rkt() == 5 || wwa.rkt() == 33 || !Wwa.m59383wN(wwa) || wwa.BPI() == null) ? false : true;
    }
}
