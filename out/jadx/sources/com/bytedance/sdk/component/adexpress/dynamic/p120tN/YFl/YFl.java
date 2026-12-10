package com.bytedance.sdk.component.adexpress.dynamic.p120tN.YFl;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.p120tN.qsH;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes.dex */
public class YFl implements View.OnTouchListener {

    /* JADX INFO: renamed from: tN */
    private static int f64385tN = 10;
    private qsH AlY;

    /* JADX INFO: renamed from: Sg */
    private float f64386Sg;
    private float YFl;

    /* JADX INFO: renamed from: wN */
    private int f64389wN;

    /* JADX INFO: renamed from: vc */
    private RectF f64388vc = new RectF();
    private long DSW = 0;
    private final int qsH = 200;
    private final int NjR = 3;

    /* JADX INFO: renamed from: nc */
    private SoftReference<ViewGroup> f64387nc = new SoftReference<>(null);

    public YFl(qsH qsh, int i3, final ViewGroup viewGroup) {
        this.f64389wN = f64385tN;
        this.AlY = qsh;
        if (i3 > 0) {
            this.f64389wN = i3;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.tN.YFl.YFl.1
                @Override // java.lang.Runnable
                public void run() {
                    YFl.this.f64387nc = new SoftReference(viewGroup);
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
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f64388vc = YFl(this.f64387nc.get());
            this.YFl = motionEvent.getRawX();
            this.f64386Sg = motionEvent.getRawY();
            this.DSW = System.currentTimeMillis();
        } else if (action == 1) {
            RectF rectF = this.f64388vc;
            if (rectF != null && !rectF.contains(this.YFl, this.f64386Sg)) {
                return false;
            }
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float fAbs = Math.abs(rawX - this.YFl);
            float fAbs2 = Math.abs(rawY - this.f64386Sg);
            int i3 = this.f64389wN;
            if (fAbs >= i3 && fAbs2 >= i3) {
                qsH qsh2 = this.AlY;
                if (qsh2 != null) {
                    qsh2.YFl();
                }
            } else if ((System.currentTimeMillis() - this.DSW < 200 || (fAbs < 3.0f && fAbs2 < 3.0f)) && (qsh = this.AlY) != null) {
                qsh.YFl();
            }
        }
        return true;
    }
}
