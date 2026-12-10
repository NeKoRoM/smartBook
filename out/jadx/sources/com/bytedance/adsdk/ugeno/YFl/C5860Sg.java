package com.bytedance.adsdk.ugeno.YFl;

import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.YFl.Sg */
/* JADX INFO: loaded from: classes4.dex */
public class C5860Sg {
    private String AlY;
    private String DSW;

    /* JADX INFO: renamed from: Sg */
    private long f63590Sg;
    private Map<String, TreeMap<Float, String>> YFl;
    private JSONObject qsH;

    /* JADX INFO: renamed from: tN */
    private int f63591tN;

    /* JADX INFO: renamed from: vc */
    private String f63592vc;

    /* JADX INFO: renamed from: wN */
    private long f63593wN;

    public int AlY() {
        return this.f63591tN;
    }

    public String DSW() {
        return this.DSW;
    }

    /* JADX INFO: renamed from: Sg */
    public Map<String, TreeMap<Float, String>> m56550Sg() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: Sg */
    public void m56551Sg(long j3) {
        this.f63593wN = j3;
    }

    /* JADX INFO: renamed from: Sg */
    public void m56552Sg(String str) {
        this.f63592vc = str;
    }

    public JSONObject YFl() {
        return this.qsH;
    }

    public void YFl(int i3) {
        this.f63591tN = i3;
    }

    public void YFl(long j3) {
        this.f63590Sg = j3;
    }

    public void YFl(String str) {
        this.AlY = str;
    }

    public void YFl(Map<String, TreeMap<Float, String>> map) {
        this.YFl = map;
    }

    public void YFl(JSONObject jSONObject) {
        this.qsH = jSONObject;
    }

    /* JADX INFO: renamed from: tN */
    public long m56553tN() {
        return this.f63590Sg;
    }

    /* JADX INFO: renamed from: tN */
    public void m56554tN(String str) {
        this.DSW = str;
    }

    public String toString() {
        return "AnimationModel{mKeyFramesMap=" + this.YFl + ", mDuration=" + this.f63590Sg + ", mPlayCount=" + this.f63591tN + ", mPlayDirection=" + this.AlY + ", mDelay=" + this.f63593wN + ", mTransformOrigin='" + this.f63592vc + "', mTimingFunction='" + this.DSW + "'}";
    }

    /* JADX INFO: renamed from: vc */
    public long m56555vc() {
        return this.f63593wN;
    }

    /* JADX INFO: renamed from: wN */
    public String m56556wN() {
        return this.AlY;
    }
}
