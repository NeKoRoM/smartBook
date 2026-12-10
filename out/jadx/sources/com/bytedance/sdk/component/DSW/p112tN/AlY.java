package com.bytedance.sdk.component.DSW.p112tN;

import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class AlY {
    public boolean YFl = false;

    /* JADX INFO: renamed from: Sg */
    public boolean f63876Sg = true;

    /* JADX INFO: renamed from: tN */
    public Map<String, Integer> f63879tN = null;
    public Map<String, String> AlY = null;

    /* JADX INFO: renamed from: wN */
    public int f63881wN = 10;

    /* JADX INFO: renamed from: vc */
    public int f63880vc = 1;
    public int DSW = 1;
    public int qsH = 10;
    public int NjR = 1;

    /* JADX INFO: renamed from: nc */
    public int f63878nc = 1;

    /* JADX INFO: renamed from: eT */
    public int f63877eT = 900;
    public int YoT = 120;

    /* JADX INFO: renamed from: GA */
    public String f63875GA = null;
    public int pDU = 0;

    /* JADX INFO: renamed from: EH */
    public long f63874EH = 0;

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(" localEnable: ");
        sb.append(this.YFl);
        sb.append(" probeEnable: ");
        sb.append(this.f63876Sg);
        sb.append(" hostFilter: ");
        Map<String, Integer> map = this.f63879tN;
        sb.append(map != null ? map.size() : 0);
        sb.append(" hostMap: ");
        Map<String, String> map2 = this.AlY;
        sb.append(map2 != null ? map2.size() : 0);
        sb.append(" reqTo: ");
        sb.append(this.f63881wN);
        sb.append("#");
        sb.append(this.f63880vc);
        sb.append("#");
        sb.append(this.DSW);
        sb.append(" reqErr: ");
        sb.append(this.qsH);
        sb.append("#");
        sb.append(this.NjR);
        sb.append("#");
        sb.append(this.f63878nc);
        sb.append(" updateInterval: ");
        sb.append(this.f63877eT);
        sb.append(" updateRandom: ");
        sb.append(this.YoT);
        sb.append(" httpBlack: ");
        sb.append(this.f63875GA);
        return sb.toString();
    }
}
