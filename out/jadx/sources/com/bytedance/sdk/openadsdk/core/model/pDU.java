package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.InterfaceC6075tN;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class pDU implements InterfaceC6075tN {
    public final float AlY;
    public final int DSW;

    /* JADX INFO: renamed from: EH */
    public final boolean f66753EH;

    /* JADX INFO: renamed from: GA */
    public JSONObject f66754GA;
    public final int NjR;

    /* JADX INFO: renamed from: Sg */
    public final float f66755Sg;
    public boolean Wwa;
    public final float YFl;
    public int YoT;

    /* JADX INFO: renamed from: eT */
    public final String f66756eT;

    /* JADX INFO: renamed from: lG */
    public JSONObject f66757lG;

    /* JADX INFO: renamed from: nc */
    public final int f66758nc;
    public SparseArray<AbstractViewOnClickListenerC6640tN.YFl> pDU;
    public final int qsH;
    public int rkt;

    /* JADX INFO: renamed from: tN */
    public final float f66759tN;

    /* JADX INFO: renamed from: vc */
    public final long f66760vc;

    /* JADX INFO: renamed from: wN */
    public final long f66761wN;

    /* JADX INFO: loaded from: classes4.dex */
    public static class YFl {
        private float AlY;
        private float DSW;

        /* JADX INFO: renamed from: EH */
        private int f66762EH;

        /* JADX INFO: renamed from: GA */
        private int f66763GA;
        private int NjR;

        /* JADX INFO: renamed from: Sg */
        private long f66764Sg;
        private boolean Wwa;
        private String YoT;

        /* JADX INFO: renamed from: eT */
        private int f66765eT;

        /* JADX INFO: renamed from: nc */
        private int f66767nc;
        private JSONObject pDU;
        private int qsH;
        private JSONObject rkt;

        /* JADX INFO: renamed from: tN */
        private long f66768tN;

        /* JADX INFO: renamed from: vc */
        private float f66769vc;

        /* JADX INFO: renamed from: wN */
        private float f66770wN;

        /* JADX INFO: renamed from: lG */
        private boolean f66766lG = false;
        protected SparseArray<AbstractViewOnClickListenerC6640tN.YFl> YFl = new SparseArray<>();

        public YFl AlY(float f3) {
            this.DSW = f3;
            return this;
        }

        public YFl AlY(int i3) {
            this.NjR = i3;
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public YFl m59459Sg(float f3) {
            this.f66770wN = f3;
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public YFl m59460Sg(int i3) {
            this.f66763GA = i3;
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public YFl m59461Sg(long j3) {
            this.f66768tN = j3;
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public YFl m59462Sg(JSONObject jSONObject) {
            this.rkt = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public YFl m59463Sg(boolean z2) {
            this.f66766lG = z2;
            return this;
        }

        public YFl YFl(float f3) {
            this.AlY = f3;
            return this;
        }

        public YFl YFl(int i3) {
            this.f66762EH = i3;
            return this;
        }

        public YFl YFl(long j3) {
            this.f66764Sg = j3;
            return this;
        }

        public YFl YFl(SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray) {
            this.YFl = sparseArray;
            return this;
        }

        public YFl YFl(String str) {
            this.YoT = str;
            return this;
        }

        public YFl YFl(JSONObject jSONObject) {
            this.pDU = jSONObject;
            return this;
        }

        public YFl YFl(boolean z2) {
            this.Wwa = z2;
            return this;
        }

        public pDU YFl() {
            return new pDU(this);
        }

        /* JADX INFO: renamed from: tN */
        public YFl m59464tN(float f3) {
            this.f66769vc = f3;
            return this;
        }

        /* JADX INFO: renamed from: tN */
        public YFl m59465tN(int i3) {
            this.qsH = i3;
            return this;
        }

        /* JADX INFO: renamed from: vc */
        public YFl m59466vc(int i3) {
            this.f66765eT = i3;
            return this;
        }

        /* JADX INFO: renamed from: wN */
        public YFl m59467wN(int i3) {
            this.f66767nc = i3;
            return this;
        }
    }

    private pDU(@NonNull YFl yFl) {
        this.Wwa = false;
        this.YFl = yFl.DSW;
        this.f66755Sg = yFl.f66769vc;
        this.f66759tN = yFl.f66770wN;
        this.AlY = yFl.AlY;
        this.f66761wN = yFl.f66768tN;
        this.f66760vc = yFl.f66764Sg;
        this.DSW = yFl.qsH;
        this.qsH = yFl.NjR;
        this.NjR = yFl.f66767nc;
        this.f66758nc = yFl.f66765eT;
        this.f66756eT = yFl.YoT;
        this.pDU = yFl.YFl;
        this.f66753EH = yFl.Wwa;
        this.YoT = yFl.f66763GA;
        this.f66754GA = yFl.pDU;
        this.rkt = yFl.f66762EH;
        this.f66757lG = yFl.rkt;
        this.Wwa = yFl.f66766lG;
    }
}
