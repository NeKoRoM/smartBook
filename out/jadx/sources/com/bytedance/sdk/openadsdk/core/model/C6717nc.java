package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.nc */
/* JADX INFO: loaded from: classes14.dex */
public class C6717nc {
    private final int[] AlY;
    private final float DSW;

    /* JADX INFO: renamed from: EH */
    private final SparseArray<AbstractViewOnClickListenerC6640tN.YFl> f66732EH;

    /* JADX INFO: renamed from: GA */
    private final int f66733GA;
    private final long NjR;

    /* JADX INFO: renamed from: Sg */
    private final int[] f66734Sg;
    private final String Wwa;
    private final int[] YFl;
    private final int YoT;

    /* JADX INFO: renamed from: eT */
    private final int f66735eT;

    /* JADX INFO: renamed from: lG */
    private final JSONObject f66736lG;

    /* JADX INFO: renamed from: nc */
    private final long f66737nc;
    private final int pDU;

    /* JADX INFO: renamed from: qO */
    private final JSONObject f66738qO;
    private final float qsH;
    private final int rkt;

    /* JADX INFO: renamed from: tN */
    private final int[] f66739tN;

    /* JADX INFO: renamed from: vc */
    private final float f66740vc;

    /* JADX INFO: renamed from: wN */
    private final float f66741wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.nc$YFl */
    /* JADX INFO: loaded from: classes.dex */
    public static class YFl {
        private long AlY;
        private float DSW;

        /* JADX INFO: renamed from: EH */
        private int f66742EH;

        /* JADX INFO: renamed from: GA */
        private int[] f66743GA;

        /* JADX INFO: renamed from: Ne */
        private JSONObject f66744Ne;
        private float NjR;

        /* JADX INFO: renamed from: Sg */
        int f66745Sg;
        private int Wwa;
        float YFl;
        private int[] YoT;
        private int aIu;

        /* JADX INFO: renamed from: eT */
        private int[] f66746eT;

        /* JADX INFO: renamed from: lG */
        private SparseArray<AbstractViewOnClickListenerC6640tN.YFl> f66747lG;

        /* JADX INFO: renamed from: nc */
        private int[] f66748nc;
        private int pDU;

        /* JADX INFO: renamed from: qO */
        private String f66749qO;
        private float qsH;
        private int rkt;

        /* JADX INFO: renamed from: tN */
        float f66750tN;

        /* JADX INFO: renamed from: vc */
        private float f66751vc;

        /* JADX INFO: renamed from: wN */
        private long f66752wN;
        private JSONObject wXo;

        public YFl AlY(float f3) {
            this.DSW = f3;
            return this;
        }

        public YFl AlY(int i3) {
            this.pDU = i3;
            return this;
        }

        public YFl AlY(int[] iArr) {
            this.f66743GA = iArr;
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public YFl m59438Sg(float f3) {
            this.f66750tN = f3;
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public YFl m59439Sg(int i3) {
            this.Wwa = i3;
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public YFl m59440Sg(long j3) {
            this.f66752wN = j3;
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public YFl m59441Sg(JSONObject jSONObject) {
            this.f66744Ne = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public YFl m59442Sg(int[] iArr) {
            this.f66746eT = iArr;
            return this;
        }

        public YFl YFl(float f3) {
            this.YFl = f3;
            return this;
        }

        public YFl YFl(int i3) {
            this.aIu = i3;
            return this;
        }

        public YFl YFl(long j3) {
            this.AlY = j3;
            return this;
        }

        public YFl YFl(SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray) {
            this.f66747lG = sparseArray;
            return this;
        }

        public YFl YFl(String str) {
            this.f66749qO = str;
            return this;
        }

        public YFl YFl(JSONObject jSONObject) {
            this.wXo = jSONObject;
            return this;
        }

        public YFl YFl(int[] iArr) {
            this.f66748nc = iArr;
            return this;
        }

        public C6717nc YFl() {
            return new C6717nc(this);
        }

        /* JADX INFO: renamed from: tN */
        public YFl m59443tN(float f3) {
            this.f66751vc = f3;
            return this;
        }

        /* JADX INFO: renamed from: tN */
        public YFl m59444tN(int i3) {
            this.f66745Sg = i3;
            return this;
        }

        /* JADX INFO: renamed from: tN */
        public YFl m59445tN(int[] iArr) {
            this.YoT = iArr;
            return this;
        }

        /* JADX INFO: renamed from: vc */
        public YFl m59446vc(float f3) {
            this.NjR = f3;
            return this;
        }

        /* JADX INFO: renamed from: vc */
        public YFl m59447vc(int i3) {
            this.rkt = i3;
            return this;
        }

        /* JADX INFO: renamed from: wN */
        public YFl m59448wN(float f3) {
            this.qsH = f3;
            return this;
        }

        /* JADX INFO: renamed from: wN */
        public YFl m59449wN(int i3) {
            this.f66742EH = i3;
            return this;
        }
    }

    private C6717nc(@NonNull YFl yFl) {
        this.YFl = yFl.f66746eT;
        this.f66734Sg = yFl.YoT;
        this.AlY = yFl.f66743GA;
        this.f66739tN = yFl.f66748nc;
        this.f66741wN = yFl.NjR;
        this.f66740vc = yFl.qsH;
        this.DSW = yFl.DSW;
        this.qsH = yFl.f66751vc;
        this.NjR = yFl.f66752wN;
        this.f66737nc = yFl.AlY;
        this.f66735eT = yFl.pDU;
        this.YoT = yFl.f66742EH;
        this.f66733GA = yFl.rkt;
        this.pDU = yFl.Wwa;
        this.f66732EH = yFl.f66747lG;
        this.Wwa = yFl.f66749qO;
        this.rkt = yFl.aIu;
        this.f66736lG = yFl.wXo;
        this.f66738qO = yFl.f66744Ne;
    }

    public static JSONObject YFl(SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, int i3) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (sparseArray != null) {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    AbstractViewOnClickListenerC6640tN.YFl yFlValueAt = sparseArray.valueAt(i4);
                    if (yFlValueAt != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("force", Double.valueOf(yFlValueAt.f66310tN)).putOpt("mr", Double.valueOf(yFlValueAt.f66309Sg)).putOpt("phase", Integer.valueOf(yFlValueAt.YFl)).putOpt("ts", Long.valueOf(yFlValueAt.AlY));
                        jSONArray.put(jSONObject2);
                        jSONObject.putOpt("ftc", Integer.valueOf(i3)).putOpt("info", jSONArray);
                    }
                }
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public JSONObject YFl() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = this.f66738qO;
            if (jSONObject2 != null) {
                try {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.putOpt(next, this.f66738qO.opt(next));
                    }
                } catch (Exception unused) {
                }
            }
            int[] iArr = this.YFl;
            if (iArr != null && iArr.length == 2) {
                jSONObject.putOpt("ad_x", Integer.valueOf(iArr[0])).putOpt("ad_y", Integer.valueOf(this.YFl[1]));
            }
            int[] iArr2 = this.f66734Sg;
            if (iArr2 != null && iArr2.length == 2) {
                jSONObject.putOpt("width", Integer.valueOf(iArr2[0])).putOpt("height", Integer.valueOf(this.f66734Sg[1]));
            }
            int[] iArr3 = this.f66739tN;
            if (iArr3 != null && iArr3.length == 2) {
                jSONObject.putOpt("button_x", Integer.valueOf(iArr3[0])).putOpt("button_y", Integer.valueOf(this.f66739tN[1]));
            }
            int[] iArr4 = this.AlY;
            if (iArr4 != null && iArr4.length == 2) {
                jSONObject.putOpt("button_width", Integer.valueOf(iArr4[0])).putOpt("button_height", Integer.valueOf(this.AlY[1]));
            }
            jSONObject.putOpt("down_x", Float.toString(this.f66741wN)).putOpt("down_y", Float.toString(this.f66740vc)).putOpt("up_x", Float.toString(this.DSW)).putOpt("up_y", Float.toString(this.qsH)).putOpt("down_time", Long.valueOf(this.NjR)).putOpt("up_time", Long.valueOf(this.f66737nc)).putOpt("toolType", Integer.valueOf(this.f66735eT)).putOpt("deviceId", Integer.valueOf(this.YoT)).putOpt("source", Integer.valueOf(this.f66733GA)).putOpt("ft", YFl(this.f66732EH, this.pDU)).putOpt("click_area_type", this.Wwa);
            int i3 = this.rkt;
            if (i3 > 0) {
                jSONObject.putOpt("areaType", Integer.valueOf(i3));
            }
            JSONObject jSONObject3 = this.f66736lG;
            if (jSONObject3 != null) {
                jSONObject.putOpt("rectInfo", jSONObject3);
            }
        } catch (Exception unused2) {
        }
        return jSONObject;
    }
}
