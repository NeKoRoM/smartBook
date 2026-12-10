package com.bytedance.sdk.openadsdk.core.p165Sg;

import android.util.SparseArray;
import android.view.MotionEvent;
import com.bytedance.sdk.openadsdk.core.C6707lG;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Sg.vc */
/* JADX INFO: loaded from: classes12.dex */
public class C6641vc {

    /* JADX INFO: renamed from: EH */
    private static float f66311EH = 0.0f;

    /* JADX INFO: renamed from: GA */
    private static float f66312GA = 0.0f;

    /* JADX INFO: renamed from: lG */
    private static long f66313lG = 0;

    /* JADX INFO: renamed from: nc */
    public static int f66314nc = 8;
    private static float pDU;
    private static float rkt;
    public float YFl = -1.0f;

    /* JADX INFO: renamed from: Sg */
    public float f66315Sg = -1.0f;

    /* JADX INFO: renamed from: tN */
    public float f66318tN = -1.0f;
    public float AlY = -1.0f;

    /* JADX INFO: renamed from: wN */
    public long f66320wN = -1;

    /* JADX INFO: renamed from: vc */
    public long f66319vc = -1;
    public int DSW = -1;
    public int qsH = -1024;
    public int NjR = -1;

    /* JADX INFO: renamed from: eT */
    public boolean f66316eT = true;
    public SparseArray<AbstractViewOnClickListenerC6640tN.YFl> YoT = new SparseArray<>();
    private int Wwa = 0;

    /* JADX INFO: renamed from: qO */
    private int f66317qO = 0;

    static {
        if (C6707lG.YFl() != null) {
            f66314nc = C6707lG.m59190Sg();
        }
        f66312GA = 0.0f;
        pDU = 0.0f;
        f66311EH = 0.0f;
        rkt = 0.0f;
        f66313lG = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0074  */
    public void YFl(MotionEvent motionEvent) {
        int i3;
        this.qsH = motionEvent.getDeviceId();
        this.DSW = motionEvent.getToolType(0);
        this.NjR = motionEvent.getSource();
        int actionMasked = motionEvent.getActionMasked();
        int i4 = 1;
        if (actionMasked == 0) {
            this.Wwa = (int) motionEvent.getRawX();
            this.f66317qO = (int) motionEvent.getRawY();
            this.YFl = motionEvent.getRawX();
            this.f66315Sg = motionEvent.getRawY();
            this.f66320wN = System.currentTimeMillis();
            this.DSW = motionEvent.getToolType(0);
            this.qsH = motionEvent.getDeviceId();
            this.NjR = motionEvent.getSource();
            f66313lG = System.currentTimeMillis();
            this.f66316eT = true;
            i3 = 0;
        } else if (actionMasked == 1) {
            this.f66318tN = motionEvent.getRawX();
            this.AlY = motionEvent.getRawY();
            this.f66319vc = System.currentTimeMillis();
            if (Math.abs(this.f66318tN - this.Wwa) >= f66314nc || Math.abs(this.AlY - this.f66317qO) >= f66314nc) {
                this.f66316eT = false;
            }
            i3 = 3;
        } else if (actionMasked != 2) {
            i3 = actionMasked != 3 ? -1 : 4;
        } else {
            f66311EH += Math.abs(motionEvent.getX() - f66312GA);
            rkt += Math.abs(motionEvent.getY() - pDU);
            f66312GA = motionEvent.getX();
            pDU = motionEvent.getY();
            if (System.currentTimeMillis() - f66313lG > 200) {
                float f3 = f66311EH;
                int i5 = f66314nc;
                if (f3 <= i5 && rkt <= i5) {
                    i4 = 2;
                }
            } else {
                i4 = 2;
            }
            this.f66318tN = motionEvent.getRawX();
            this.AlY = motionEvent.getRawY();
            if (Math.abs(this.f66318tN - this.Wwa) >= f66314nc || Math.abs(this.AlY - this.f66317qO) >= f66314nc) {
                this.f66316eT = false;
            }
            i3 = i4;
        }
        this.YoT.put(motionEvent.getActionMasked(), new AbstractViewOnClickListenerC6640tN.YFl(i3, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
    }
}
