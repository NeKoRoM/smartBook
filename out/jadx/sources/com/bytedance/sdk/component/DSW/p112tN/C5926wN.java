package com.bytedance.sdk.component.DSW.p112tN;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.DSW.AlY.AlY;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.component.DSW.tN.wN */
/* JADX INFO: loaded from: classes12.dex */
public class C5926wN {
    private static final Object AlY = new Object();

    /* JADX INFO: renamed from: Sg */
    private AlY f63903Sg = new AlY();
    private Context YFl;

    /* JADX INFO: renamed from: tN */
    private boolean f63904tN;

    /* JADX INFO: renamed from: wN */
    private int f63905wN;

    public C5926wN(Context context, boolean z2, int i3) {
        this.YFl = context;
        this.f63904tN = z2;
        this.f63905wN = i3;
    }

    /* JADX INFO: renamed from: Sg */
    private AlY m56761Sg(JSONObject jSONObject) {
        try {
            AlY alY = new AlY();
            if (jSONObject.has("local_enable")) {
                alY.YFl = jSONObject.getInt("local_enable") != 0;
            }
            if (jSONObject.has("probe_enable")) {
                alY.f63876Sg = jSONObject.getInt("probe_enable") != 0;
            }
            if (jSONObject.has("local_host_filter")) {
                JSONArray jSONArray = jSONObject.getJSONArray("local_host_filter");
                HashMap map = new HashMap();
                if (jSONArray.length() > 0) {
                    for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                        String string = jSONArray.getString(i3);
                        if (!TextUtils.isEmpty(string)) {
                            map.put(string, 0);
                        }
                    }
                }
                alY.f63879tN = map;
            } else {
                alY.f63879tN = null;
            }
            if (jSONObject.has("host_replace_map")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("host_replace_map");
                HashMap map2 = new HashMap();
                if (jSONObject2.length() > 0) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String string2 = jSONObject2.getString(next);
                        if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string2)) {
                            map2.put(next, string2);
                        }
                    }
                }
                alY.AlY = map2;
            } else {
                alY.AlY = null;
            }
            alY.f63881wN = jSONObject.optInt("req_to_cnt", alY.f63881wN);
            alY.f63880vc = jSONObject.optInt("req_to_api_cnt", alY.f63880vc);
            alY.DSW = jSONObject.optInt("req_to_ip_cnt", alY.DSW);
            alY.qsH = jSONObject.optInt("req_err_cnt", alY.qsH);
            alY.NjR = jSONObject.optInt("req_err_api_cnt", alY.NjR);
            alY.f63878nc = jSONObject.optInt("req_err_ip_cnt", alY.f63878nc);
            alY.f63877eT = jSONObject.optInt("update_interval", alY.f63877eT);
            alY.YoT = jSONObject.optInt("update_random_range", alY.YoT);
            alY.f63875GA = jSONObject.optString("http_code_black", alY.f63875GA);
            return alY;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m56762Sg() {
        try {
            String strYFl = AlY.YFl(this.YFl, 1, this.f63905wN);
            if (TextUtils.isEmpty(strYFl)) {
                return;
            }
            AlY alYM56761Sg = m56761Sg(new JSONObject(strYFl));
            if (alYM56761Sg != null) {
                alYM56761Sg.toString();
            }
            if (alYM56761Sg != null) {
                this.f63903Sg = alYM56761Sg;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void YFl() {
        if (this.f63904tN) {
            String string = this.YFl.getSharedPreferences(qsH.YFl().YFl(this.f63905wN).YFl(), 0).getString("tnc_config_str", null);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            try {
                AlY alYM56761Sg = m56761Sg(new JSONObject(string));
                if (alYM56761Sg != null) {
                    this.f63903Sg = alYM56761Sg;
                }
                if (alYM56761Sg == null) {
                    return;
                }
                alYM56761Sg.toString();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:84:0x016e A[EXC_TOP_SPLITTER, FINALLY_INSNS, SYNTHETIC] */
    public void YFl(JSONObject jSONObject) {
        Object obj;
        JSONObject jSONObject2;
        if (this.f63904tN) {
            qsH.YFl().YFl(this.f63905wN).m56760wN();
            try {
                try {
                    boolean z2 = jSONObject.optInt("ttnet_url_dispatcher_enabled", 0) > 0;
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ttnet_dispatch_actions");
                    if (qsH.YFl().YFl(this.f63905wN).m56758tN() && z2 && jSONArrayOptJSONArray != null) {
                        ArrayList<JSONObject> arrayList = new ArrayList();
                        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                            JSONObject jSONObject3 = ((JSONObject) jSONArrayOptJSONArray.get(i3)).getJSONObject("param");
                            if (jSONObject3.optString("service_name", "").equals("idc_selection")) {
                                arrayList.add(jSONObject3.getJSONObject("strategy_info"));
                            }
                        }
                        if (arrayList.isEmpty()) {
                            jSONObject2 = null;
                        } else {
                            jSONObject2 = new JSONObject();
                            for (JSONObject jSONObject4 : arrayList) {
                                Iterator<String> itKeys = jSONObject4.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    jSONObject2.put(next, jSONObject4.getString(next));
                                }
                            }
                        }
                    } else {
                        jSONObject2 = null;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tnc_config");
                    if (jSONObjectOptJSONObject != null || jSONObject2 != null) {
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                            jSONObjectOptJSONObject.put("host_replace_map", jSONObject2);
                        } else if (jSONObject2 != null) {
                            jSONObjectOptJSONObject.put("host_replace_map", jSONObject2);
                        }
                    }
                    AlY alYM56761Sg = m56761Sg(jSONObjectOptJSONObject);
                    if (alYM56761Sg != null) {
                        alYM56761Sg.toString();
                    }
                    if (alYM56761Sg == null) {
                        synchronized (AlY) {
                            this.YFl.getSharedPreferences(qsH.YFl().YFl(this.f63905wN).YFl(), 0).edit().putString("tnc_config_str", "").apply();
                            AlY.YFl(this.YFl, 1, "", this.f63905wN);
                        }
                        return;
                    } else {
                        this.f63903Sg = alYM56761Sg;
                        String string = jSONObjectOptJSONObject.toString();
                        synchronized (AlY) {
                            this.YFl.getSharedPreferences(qsH.YFl().YFl(this.f63905wN).YFl(), 0).edit().putString("tnc_config_str", string).apply();
                            AlY.YFl(this.YFl, 1, string, this.f63905wN);
                        }
                        return;
                    }
                } catch (Throwable unused) {
                    this.f63903Sg = new AlY();
                    synchronized (obj) {
                        return;
                    }
                }
            } finally {
                synchronized (AlY) {
                    this.YFl.getSharedPreferences(qsH.YFl().YFl(this.f63905wN).YFl(), 0).edit().putString("tnc_config_str", "").apply();
                    AlY.YFl(this.YFl, 1, "", this.f63905wN);
                }
            }
            synchronized (AlY) {
                this.YFl.getSharedPreferences(qsH.YFl().YFl(this.f63905wN).YFl(), 0).edit().putString("tnc_config_str", "").apply();
                AlY.YFl(this.YFl, 1, "", this.f63905wN);
            }
        }
    }

    /* JADX INFO: renamed from: tN */
    public AlY m56763tN() {
        return this.f63903Sg;
    }
}
