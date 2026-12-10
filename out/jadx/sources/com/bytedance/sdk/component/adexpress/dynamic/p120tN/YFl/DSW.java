package com.bytedance.sdk.component.adexpress.dynamic.p120tN.YFl;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.AlY;
import com.bytedance.sdk.component.adexpress.dynamic.p120tN.qsH;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes13.dex */
public class DSW implements View.OnTouchListener {

    /* JADX INFO: renamed from: tN */
    private static int f64375tN = 10;
    private qsH AlY;

    /* JADX INFO: renamed from: Sg */
    private float f64376Sg;
    private float YFl;

    /* JADX INFO: renamed from: wN */
    private int f64379wN;

    /* JADX INFO: renamed from: vc */
    private RectF f64378vc = new RectF();
    private long DSW = 0;
    private final int qsH = 200;
    private final int NjR = 3;

    /* JADX INFO: renamed from: nc */
    private SoftReference<View> f64377nc = new SoftReference<>(null);

    public DSW(qsH qsh, int i3, final ViewGroup viewGroup) {
        this.f64379wN = f64375tN;
        this.AlY = qsh;
        if (i3 > 0) {
            this.f64379wN = i3;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.tN.YFl.DSW.1
                @Override // java.lang.Runnable
                public void run() {
                    View viewFindViewById = viewGroup.findViewById(2097610746);
                    DSW.this.f64377nc = new SoftReference(viewFindViewById);
                }
            });
        }
    }

    private RectF YFl(View view) {
        if (view == null) {
            return new RectF();
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        return new RectF(i3, iArr[1], i3 + view.getWidth(), iArr[1] + view.getHeight());
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        qsH qsh;
        qsH qsh2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f64378vc = YFl(this.f64377nc.get());
            this.YFl = motionEvent.getRawX();
            this.f64376Sg = motionEvent.getRawY();
            this.DSW = System.currentTimeMillis();
        } else if (action == 1) {
            RectF rectF = this.f64378vc;
            if (rectF != null && !rectF.contains(this.YFl, this.f64376Sg)) {
                return false;
            }
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float fAbs = Math.abs(rawX - this.YFl);
            float fAbs2 = Math.abs(rawY - this.f64376Sg);
            int iM56895Sg = com.bytedance.sdk.component.adexpress.AlY.qsH.m56895Sg(AlY.YFl(), Math.abs(rawX - this.YFl));
            int i3 = f64375tN;
            if (fAbs < i3 || fAbs2 < i3) {
                if ((System.currentTimeMillis() - this.DSW < 200 || (fAbs < 3.0f && fAbs2 < 3.0f)) && (qsh = this.AlY) != null) {
                    qsh.YFl();
                }
            } else if (rawX > this.YFl && iM56895Sg > this.f64379wN && (qsh2 = this.AlY) != null) {
                qsh2.YFl();
            }
        }
        return true;
    }
}
