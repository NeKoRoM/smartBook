package com.bytedance.sdk.openadsdk.core.p165Sg;

import android.graphics.Point;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.NjR.C6637tN;
import com.bytedance.sdk.openadsdk.core.settings.YoT;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Sg.tN */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractViewOnClickListenerC6640tN implements View.OnClickListener, View.OnTouchListener {
    private static float AlY = 0.0f;

    /* JADX INFO: renamed from: Sg */
    private static float f66297Sg = 0.0f;
    private static float YFl = 0.0f;

    /* JADX INFO: renamed from: hQ */
    protected static int f66298hQ = 8;

    /* JADX INFO: renamed from: tN */
    private static float f66299tN;

    /* JADX INFO: renamed from: wN */
    private static long f66300wN;

    /* JADX INFO: renamed from: mn */
    protected View f66305mn;
    protected float wXo = -1.0f;

    /* JADX INFO: renamed from: Ne */
    protected float f66302Ne = -1.0f;
    protected float VOe = -1.0f;

    /* JADX INFO: renamed from: bZ */
    protected float f66304bZ = -1.0f;
    protected long UZM = -1;

    /* JADX INFO: renamed from: YI */
    protected long f66303YI = -1;

    /* JADX INFO: renamed from: Ga */
    protected int f66301Ga = -1;
    protected int dXO = -1024;
    protected int Cfr = -1;

    /* JADX INFO: renamed from: pq */
    protected boolean f66306pq = true;

    /* JADX INFO: renamed from: zB */
    public SparseArray<YFl> f66308zB = new SparseArray<>();

    /* JADX INFO: renamed from: vc */
    private int f66307vc = 0;
    private int DSW = 0;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Sg.tN$YFl */
    /* JADX INFO: loaded from: classes12.dex */
    public static class YFl {
        public long AlY;

        /* JADX INFO: renamed from: Sg */
        public double f66309Sg;
        public int YFl;

        /* JADX INFO: renamed from: tN */
        public double f66310tN;

        public YFl(int i3, double d3, double d4, long j3) {
            this.YFl = i3;
            this.f66309Sg = d3;
            this.f66310tN = d4;
            this.AlY = j3;
        }
    }

    static {
        if (C6707lG.YFl() != null) {
            f66298hQ = C6707lG.m59190Sg();
        }
        YFl = 0.0f;
        f66297Sg = 0.0f;
        f66299tN = 0.0f;
        AlY = 0.0f;
        f66300wN = 0L;
    }

    private boolean YFl(View view, Point point) {
        int i3;
        int i4;
        int i5;
        int i6;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                View childAt = viewGroup.getChildAt(i7);
                if (C6639Sg.m58956tN(childAt)) {
                    int[] iArr = new int[2];
                    childAt.getLocationOnScreen(iArr);
                    return view.isShown() && (i3 = point.x) >= (i4 = iArr[0]) && i3 <= i4 + childAt.getWidth() && (i5 = point.y) >= (i6 = iArr[1]) && i5 <= i6 + childAt.getHeight();
                }
                if (YFl(childAt, point)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean DSW() {
        return this.f66306pq;
    }

    protected abstract void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<YFl> sparseArray, boolean z2);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (YoT.YFl()) {
            YFl(view, this.wXo, this.f66302Ne, this.VOe, this.f66304bZ, this.f66308zB, this.f66306pq);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0074  */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i3;
        this.dXO = motionEvent.getDeviceId();
        this.f66301Ga = motionEvent.getToolType(0);
        this.Cfr = motionEvent.getSource();
        int actionMasked = motionEvent.getActionMasked();
        int i4 = 1;
        if (actionMasked == 0) {
            this.f66307vc = (int) motionEvent.getRawX();
            this.DSW = (int) motionEvent.getRawY();
            this.wXo = motionEvent.getRawX();
            this.f66302Ne = motionEvent.getRawY();
            this.UZM = System.currentTimeMillis();
            this.f66301Ga = motionEvent.getToolType(0);
            this.dXO = motionEvent.getDeviceId();
            this.Cfr = motionEvent.getSource();
            f66300wN = System.currentTimeMillis();
            this.f66306pq = true;
            this.f66305mn = view;
            C6637tN.YFl(motionEvent);
            i3 = 0;
        } else if (actionMasked == 1) {
            this.VOe = motionEvent.getRawX();
            this.f66304bZ = motionEvent.getRawY();
            this.f66303YI = System.currentTimeMillis();
            if (Math.abs(this.VOe - this.f66307vc) >= f66298hQ || Math.abs(this.f66304bZ - this.DSW) >= f66298hQ) {
                this.f66306pq = false;
            }
            Point point = new Point((int) this.VOe, (int) this.f66304bZ);
            if (view != null && !C6639Sg.m58956tN(view) && YFl((View) view.getParent(), point)) {
                return true;
            }
            i3 = 3;
        } else if (actionMasked != 2) {
            i3 = actionMasked != 3 ? -1 : 4;
        } else {
            f66299tN += Math.abs(motionEvent.getX() - YFl);
            AlY += Math.abs(motionEvent.getY() - f66297Sg);
            YFl = motionEvent.getX();
            f66297Sg = motionEvent.getY();
            if (System.currentTimeMillis() - f66300wN > 200) {
                float f3 = f66299tN;
                int i5 = f66298hQ;
                if (f3 <= i5 && AlY <= i5) {
                    i4 = 2;
                }
            } else {
                i4 = 2;
            }
            this.VOe = motionEvent.getRawX();
            this.f66304bZ = motionEvent.getRawY();
            if (Math.abs(this.VOe - this.f66307vc) >= f66298hQ || Math.abs(this.f66304bZ - this.DSW) >= f66298hQ) {
                this.f66306pq = false;
            }
            i3 = i4;
        }
        this.f66308zB.put(motionEvent.getActionMasked(), new YFl(i3, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
        return false;
    }
}
