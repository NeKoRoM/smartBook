package com.bytedance.sdk.openadsdk.core.YoT;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.YoT.p166Sg.C6648Sg;
import com.bytedance.sdk.openadsdk.core.YoT.p166Sg.C6649tN;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public class AlY {

    /* JADX INFO: renamed from: GA */
    private final YFl f66334GA;
    private boolean Wwa;
    private boolean aIu;

    /* JADX INFO: renamed from: lG */
    private Wwa f66337lG;

    /* JADX INFO: renamed from: qO */
    private boolean f66339qO;
    private long rkt;
    private String wXo;
    public List<C6649tN> YFl = new ArrayList();

    /* JADX INFO: renamed from: Sg */
    public List<C6649tN> f66335Sg = new ArrayList();

    /* JADX INFO: renamed from: tN */
    public List<C6649tN> f66340tN = new ArrayList();
    public List<C6649tN> AlY = new ArrayList();

    /* JADX INFO: renamed from: wN */
    public List<C6649tN> f66342wN = new ArrayList();

    /* JADX INFO: renamed from: vc */
    public List<C6649tN> f66341vc = new ArrayList();
    public List<C6649tN> DSW = new ArrayList();
    public List<C6649tN> qsH = new ArrayList();
    public List<C6649tN> NjR = new ArrayList();

    /* JADX INFO: renamed from: nc */
    public List<C6649tN> f66338nc = new ArrayList();

    /* JADX INFO: renamed from: eT */
    public List<C6648Sg> f66336eT = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.YoT.p166Sg.YFl> YoT = new ArrayList();
    private final AtomicBoolean pDU = new AtomicBoolean(false);

    /* JADX INFO: renamed from: EH */
    private final AtomicBoolean f66333EH = new AtomicBoolean(false);

    public AlY(YFl yFl) {
        this.f66334GA = yFl;
    }

    /* JADX INFO: renamed from: Sg */
    private JSONArray m58982Sg() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<C6648Sg> it = this.f66336eT.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m58998Sg());
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: Sg */
    private void m58983Sg(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, str);
            C6247tN.m57909Sg(this.f66337lG, this.wXo, "vast_play_track", jSONObject);
        } catch (Throwable unused) {
        }
    }

    private void YFl(long j3, List<C6649tN> list, com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl yFl) {
        YFl(j3, list, yFl, null);
    }

    private void YFl(long j3, List<C6649tN> list, com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl yFl, C6649tN.Sg sg) {
        YFl yFl2 = this.f66334GA;
        C6649tN.YFl(list, yFl, j3, yFl2 != null ? yFl2.DSW() : null, sg);
    }

    private void YFl(final C6661vc c6661vc, final int i3) {
        com.bytedance.sdk.component.utils.DSW.m57468Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.YoT.AlY.1
            @Override // java.lang.Runnable
            public void run() {
                C6661vc c6661vc2 = c6661vc;
                if (c6661vc2 != null) {
                    c6661vc2.YFl(i3);
                }
            }
        });
    }

    /* JADX INFO: renamed from: tN */
    private JSONArray m58984tN() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<com.bytedance.sdk.openadsdk.core.YoT.p166Sg.YFl> it = this.YoT.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().YFl());
        }
        return jSONArray;
    }

    public void AlY(long j3) {
        YFl(j3, this.f66342wN, null, new C6649tN.Sg("video_progress", this.f66337lG, 1.0f));
    }

    public void AlY(List<C6649tN> list) {
        this.f66342wN.addAll(list);
    }

    public void DSW(long j3) {
        YFl(j3, this.qsH, null, new C6649tN.Sg("click", this.f66337lG));
    }

    public void DSW(List<C6649tN> list) {
        this.qsH.addAll(list);
    }

    public void NjR(long j3) {
        YFl(j3, this.f66338nc, (com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl) null);
    }

    public void NjR(List<com.bytedance.sdk.openadsdk.core.YoT.p166Sg.YFl> list) {
        this.YoT.addAll(list);
        Collections.sort(this.YoT);
    }

    /* JADX INFO: renamed from: Sg */
    public void m58985Sg(long j3) {
        YFl(j3, this.f66340tN, (com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl) null);
    }

    /* JADX INFO: renamed from: Sg */
    public void m58986Sg(List<C6649tN> list) {
        this.f66340tN.addAll(list);
    }

    public List<C6649tN> YFl(long j3, float f3) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < this.f66336eT.size(); i3++) {
            C6648Sg c6648Sg = this.f66336eT.get(i3);
            if (c6648Sg.YFl(f3)) {
                arrayList.add(c6648Sg);
            }
        }
        for (int i4 = 0; i4 < this.YoT.size(); i4++) {
            com.bytedance.sdk.openadsdk.core.YoT.p166Sg.YFl yFl = this.YoT.get(i4);
            if (yFl.YFl(j3)) {
                arrayList.add(yFl);
            }
        }
        return arrayList;
    }

    public JSONObject YFl() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorTrackers", C6649tN.YFl(this.YFl));
        jSONObject.put("impressionTrackers", C6649tN.YFl(this.f66335Sg));
        jSONObject.put("pauseTrackers", C6649tN.YFl(this.f66340tN));
        jSONObject.put("resumeTrackers", C6649tN.YFl(this.AlY));
        jSONObject.put("completeTrackers", C6649tN.YFl(this.f66342wN));
        jSONObject.put("closeTrackers", C6649tN.YFl(this.f66341vc));
        jSONObject.put("skipTrackers", C6649tN.YFl(this.DSW));
        jSONObject.put("clickTrackers", C6649tN.YFl(this.qsH));
        jSONObject.put("muteTrackers", C6649tN.YFl(this.NjR));
        jSONObject.put("unMuteTrackers", C6649tN.YFl(this.f66338nc));
        jSONObject.put("fractionalTrackers", m58982Sg());
        jSONObject.put("absoluteTrackers", m58984tN());
        return jSONObject;
    }

    public void YFl(long j3) {
        if (this.pDU.compareAndSet(false, true)) {
            YFl(j3, this.f66335Sg, null, new C6649tN.Sg("show_impression", this.f66337lG));
        }
    }

    public void YFl(long j3, long j4, C6661vc c6661vc) {
        if (System.currentTimeMillis() - this.rkt >= 1000 && j3 >= 0 && j4 > 0) {
            this.rkt = System.currentTimeMillis();
            float f3 = j3 / j4;
            List<C6649tN> listYFl = YFl(j3, f3);
            if (f3 >= 0.25f && !this.Wwa) {
                m58983Sg("firstQuartile");
                this.Wwa = true;
                if (c6661vc != null) {
                    YFl(c6661vc, 6);
                }
                f3 = 0.25f;
            } else if (f3 >= 0.5f && !this.f66339qO) {
                m58983Sg(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
                this.f66339qO = true;
                if (c6661vc != null) {
                    YFl(c6661vc, 7);
                }
                f3 = 0.5f;
            } else if (f3 >= 0.75f && !this.aIu) {
                m58983Sg("thirdQuartile");
                this.aIu = true;
                if (c6661vc != null) {
                    YFl(c6661vc, 8);
                }
                f3 = 0.75f;
            }
            if (f3 < 0.03f) {
                f3 = 0.0f;
            }
            YFl(j3, listYFl, null, new C6649tN.Sg("video_progress", this.f66337lG, f3));
        }
    }

    public void YFl(AlY alY) {
        m58988nc(alY.YFl);
        YFl(alY.f66335Sg);
        m58986Sg(alY.f66340tN);
        m58990tN(alY.AlY);
        AlY(alY.f66342wN);
        m58994wN(alY.f66341vc);
        m58992vc(alY.DSW);
        DSW(alY.qsH);
        m58987eT(alY.NjR);
        YoT(alY.f66338nc);
        qsH(alY.f66336eT);
        NjR(alY.YoT);
    }

    public void YFl(com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl yFl) {
        YFl(-1L, this.YFl, yFl);
    }

    public void YFl(Wwa wwa) {
        this.f66337lG = wwa;
    }

    public void YFl(String str) {
        this.wXo = str;
    }

    public void YFl(String str, float f3) {
        if (TextUtils.isEmpty(str) || f3 < 0.0f) {
            return;
        }
        qsH(Collections.singletonList(new C6648Sg.YFl(str, f3).YFl()));
    }

    public void YFl(String str, long j3) {
        if (TextUtils.isEmpty(str) || j3 < 0) {
            return;
        }
        NjR(Collections.singletonList(new com.bytedance.sdk.openadsdk.core.YoT.p166Sg.YFl.C28301YFl(str, j3).YFl()));
    }

    public void YFl(List<C6649tN> list) {
        this.f66335Sg.addAll(list);
    }

    public void YFl(JSONObject jSONObject) {
        m58988nc(C6649tN.YFl(jSONObject.optJSONArray("errorTrackers")));
        YFl(C6649tN.YFl(jSONObject.optJSONArray("impressionTrackers")));
        m58986Sg(C6649tN.YFl(jSONObject.optJSONArray("pauseTrackers"), true));
        m58990tN(C6649tN.YFl(jSONObject.optJSONArray("resumeTrackers"), true));
        AlY(C6649tN.YFl(jSONObject.optJSONArray("completeTrackers")));
        m58994wN(C6649tN.YFl(jSONObject.optJSONArray("closeTrackers")));
        m58992vc(C6649tN.YFl(jSONObject.optJSONArray("skipTrackers")));
        DSW(C6649tN.YFl(jSONObject.optJSONArray("clickTrackers")));
        m58987eT(C6649tN.YFl(jSONObject.optJSONArray("muteTrackers"), true));
        YoT(C6649tN.YFl(jSONObject.optJSONArray("unMuteTrackers"), true));
        qsH(C6649tN.m59000Sg(jSONObject.optJSONArray("fractionalTrackers")));
        NjR(C6649tN.m59004tN(jSONObject.optJSONArray("absoluteTrackers")));
    }

    public void YoT(List<C6649tN> list) {
        this.f66338nc.addAll(list);
    }

    /* JADX INFO: renamed from: eT */
    public void m58987eT(List<C6649tN> list) {
        this.NjR.addAll(list);
    }

    /* JADX INFO: renamed from: nc */
    public void m58988nc(List<C6649tN> list) {
        this.YFl.addAll(list);
    }

    public void qsH(long j3) {
        YFl(j3, this.NjR, (com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl) null);
    }

    public void qsH(List<C6648Sg> list) {
        this.f66336eT.addAll(list);
        Collections.sort(this.f66336eT);
    }

    /* JADX INFO: renamed from: tN */
    public void m58989tN(long j3) {
        YFl(j3, this.AlY, (com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl) null);
    }

    /* JADX INFO: renamed from: tN */
    public void m58990tN(List<C6649tN> list) {
        this.AlY.addAll(list);
    }

    /* JADX INFO: renamed from: vc */
    public void m58991vc(long j3) {
        YFl(j3, this.DSW, (com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl) null);
    }

    /* JADX INFO: renamed from: vc */
    public void m58992vc(List<C6649tN> list) {
        this.DSW.addAll(list);
    }

    /* JADX INFO: renamed from: wN */
    public void m58993wN(long j3) {
        if (this.f66333EH.compareAndSet(false, true)) {
            YFl(j3, this.f66341vc, (com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl) null);
        }
    }

    /* JADX INFO: renamed from: wN */
    public void m58994wN(List<C6649tN> list) {
        this.f66341vc.addAll(list);
    }
}
