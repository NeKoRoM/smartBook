package com.bytedance.sdk.openadsdk.AlY.YFl;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.p129vc.YFl.p131Sg.InterfaceC6149Sg;
import com.bytedance.sdk.component.p129vc.YFl.p131Sg.InterfaceC6151tN;
import com.bytedance.sdk.component.p129vc.YFl.p131Sg.p133tN.C6152Sg;
import com.bytedance.sdk.component.qsH.p127tN.AbstractRunnableC6115Sg;
import com.bytedance.sdk.component.utils.C6136wN;
import com.bytedance.sdk.openadsdk.AlY.C6249wN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.InterfaceC6741qO;
import com.bytedance.sdk.openadsdk.core.settings.rkt;
import com.bytedance.sdk.openadsdk.pDU.p184tN.C6899tN;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.YFl.nc */
/* JADX INFO: loaded from: classes.dex */
public class C6238nc implements InterfaceC6151tN {

    /* JADX INFO: renamed from: Sg */
    private final C6239tN f64981Sg = C6239tN.YFl();
    public InterfaceC6741qO<com.bytedance.sdk.openadsdk.AlY.YFl> YFl;

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl>> AlY(List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> list) {
        HashMap<String, List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl>> map = new HashMap<>();
        new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            com.bytedance.sdk.component.p129vc.YFl.AlY.YFl yFl = list.get(i3);
            JSONObject jSONObjectDSW = yFl.DSW();
            if (jSONObjectDSW != null) {
                String strOptString = jSONObjectDSW.optString("app_log_url");
                List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> arrayList = map.get(strOptString);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    map.put(strOptString, arrayList);
                }
                arrayList.add(yFl);
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean YFl(List<com.bytedance.sdk.openadsdk.AlY.YFl> list, C6249wN c6249wN) {
        int i3;
        return !m57864tN(list) && (i3 = c6249wN.f65150Sg) >= 400 && i3 < 500;
    }

    /* JADX INFO: renamed from: tN */
    private boolean m57864tN(List<com.bytedance.sdk.openadsdk.AlY.YFl> list) {
        JSONObject jSONObjectMo57846tN;
        if (list == null || list.size() == 0 || (jSONObjectMo57846tN = list.get(0).mo57846tN()) == null) {
            return true;
        }
        return TextUtils.isEmpty(jSONObjectMo57846tN.optString("app_log_url"));
    }

    /* JADX INFO: renamed from: Sg */
    public C6249wN m57865Sg(List<C6899tN.YFl> list) {
        if (this.YFl == null) {
            this.YFl = C6707lG.m59192tN();
        }
        if (list == null || list.size() == 0 || !com.bytedance.sdk.openadsdk.core.settings.YoT.YFl()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<C6899tN.YFl> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().f67264Sg);
            }
            jSONObject.put("stats_list", jSONArray);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put("ts", jCurrentTimeMillis);
            jSONObject.put("req_sign", C6136wN.YFl(String.valueOf(jCurrentTimeMillis).concat("stats_list")));
        } catch (Exception unused) {
        }
        return this.YFl.YFl(jSONObject);
    }

    public C6249wN YFl(List<com.bytedance.sdk.openadsdk.AlY.YFl> list) {
        if (this.YFl == null) {
            this.YFl = C6707lG.m59192tN();
        }
        if (this.YFl == null) {
            return null;
        }
        int iVmj = rkt.JwO().Vmj();
        if (3 == iVmj) {
            return this.YFl.YFl(this.f64981Sg.YFl(this.f64981Sg.YFl(list, false), System.currentTimeMillis(), this.f64981Sg.m57874Sg(), true), this.f64981Sg.YFl(list), true);
        }
        if (2 != iVmj) {
            return this.YFl.YFl(this.f64981Sg.YFl(list, System.currentTimeMillis(), this.f64981Sg.m57874Sg(), false), this.f64981Sg.YFl(list), false);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObjectM57874Sg = this.f64981Sg.m57874Sg();
        this.YFl.YFl(this.f64981Sg.YFl(this.f64981Sg.YFl(list, true), jCurrentTimeMillis, jSONObjectM57874Sg, true), this.f64981Sg.YFl(list), true);
        return this.YFl.YFl(this.f64981Sg.YFl(this.f64981Sg.m57873Sg(list), jCurrentTimeMillis, jSONObjectM57874Sg, false), this.f64981Sg.YFl(list), false);
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.p131Sg.InterfaceC6151tN
    public void YFl(final List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> list, @Nullable final InterfaceC6149Sg interfaceC6149Sg) {
        com.bytedance.sdk.component.p129vc.YFl.AlY.YFl yFl;
        if (list == null || list.isEmpty() || (yFl = list.get(0)) == null) {
            return;
        }
        byte bAlY = yFl.AlY();
        final ArrayList arrayList = new ArrayList();
        if (bAlY == 0) {
            C6979mn.YFl(new AbstractRunnableC6115Sg(7, "upload_ad_event") { // from class: com.bytedance.sdk.openadsdk.AlY.YFl.nc.1
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it;
                    try {
                        it = C6238nc.this.AlY(list).entrySet().iterator();
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.YoT.YFl("OverSeaEventUploadImp", th.getMessage());
                        it = null;
                    }
                    if (it == null) {
                        InterfaceC6149Sg interfaceC6149Sg2 = interfaceC6149Sg;
                        if (interfaceC6149Sg2 != null) {
                            interfaceC6149Sg2.YFl(arrayList);
                            return;
                        }
                        return;
                    }
                    while (it.hasNext()) {
                        try {
                            YFl.YFl(YFl.AlY);
                            List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> list2 = (List) ((Map.Entry) it.next()).getValue();
                            ArrayList arrayList2 = new ArrayList();
                            for (com.bytedance.sdk.component.p129vc.YFl.AlY.YFl yFl2 : list2) {
                                arrayList2.add(new com.bytedance.sdk.openadsdk.AlY.YFl(yFl2.mo57532tN(), yFl2.DSW()));
                            }
                            C6249wN c6249wNYFl = C6238nc.this.YFl(arrayList2);
                            if (interfaceC6149Sg != null && c6249wNYFl != null) {
                                boolean z2 = c6249wNYFl.AlY;
                                if (C6238nc.this.YFl(arrayList2, c6249wNYFl)) {
                                    z2 = true;
                                }
                                arrayList.add(new com.bytedance.sdk.component.p129vc.YFl.p131Sg.p133tN.YFl(new C6152Sg(c6249wNYFl.YFl, c6249wNYFl.f65150Sg, c6249wNYFl.f65151tN, z2, ""), list2));
                                if (c6249wNYFl.f65150Sg == 200) {
                                    YFl.YFl(YFl.AlY, true);
                                } else if (z2) {
                                    YFl.YFl(YFl.AlY, false);
                                }
                            }
                        } catch (Throwable th2) {
                            com.bytedance.sdk.component.utils.YoT.YFl("OverSeaEventUploadImp", th2.getMessage());
                        }
                    }
                    InterfaceC6149Sg interfaceC6149Sg3 = interfaceC6149Sg;
                    if (interfaceC6149Sg3 != null) {
                        interfaceC6149Sg3.YFl(arrayList);
                    }
                }
            });
            return;
        }
        if (bAlY == 1) {
            final ArrayList arrayList2 = new ArrayList();
            for (com.bytedance.sdk.component.p129vc.YFl.AlY.YFl yFl2 : list) {
                arrayList2.add(new C6899tN.YFl(yFl2.mo57532tN(), yFl2.DSW()));
            }
            YFl.YFl(YFl.f64978wN);
            if (arrayList2.size() > 0) {
                C6979mn.YFl(new AbstractRunnableC6115Sg(6, "upload_stats_event") { // from class: com.bytedance.sdk.openadsdk.AlY.YFl.nc.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C6249wN c6249wNM57865Sg = C6238nc.this.m57865Sg(arrayList2);
                        if (interfaceC6149Sg == null || c6249wNM57865Sg == null) {
                            return;
                        }
                        arrayList.add(new com.bytedance.sdk.component.p129vc.YFl.p131Sg.p133tN.YFl(new C6152Sg(c6249wNM57865Sg.YFl, c6249wNM57865Sg.f65150Sg, c6249wNM57865Sg.f65151tN, c6249wNM57865Sg.AlY, ""), list));
                        interfaceC6149Sg.YFl(arrayList);
                        if (c6249wNM57865Sg.f65150Sg == 200) {
                            YFl.YFl(YFl.f64978wN, true);
                        } else if (c6249wNM57865Sg.AlY) {
                            YFl.YFl(YFl.f64978wN, false);
                        }
                    }
                });
            }
        }
    }
}
