package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes10.dex */
public class Wwa {
    private float AlY;
    private int DSW;
    private final YFl YFl;

    /* JADX INFO: renamed from: eT */
    private boolean f67084eT;

    /* JADX INFO: renamed from: vc */
    private int f67087vc;

    /* JADX INFO: renamed from: wN */
    private float f67088wN;

    /* JADX INFO: renamed from: Sg */
    private final boolean f67083Sg = false;

    /* JADX INFO: renamed from: tN */
    private boolean f67086tN = false;
    private boolean qsH = true;
    private boolean NjR = false;

    /* JADX INFO: renamed from: nc */
    private final View.OnTouchListener f67085nc = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.Wwa.1
        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (Wwa.this.YFl.VOe()) {
                return !Wwa.this.f67086tN;
            }
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                Wwa wwa = Wwa.this;
                wwa.f67084eT = wwa.YFl(motionEvent);
                Wwa.this.AlY = x2;
                Wwa.this.f67088wN = y2;
                Wwa.this.f67087vc = (int) x2;
                Wwa.this.DSW = (int) y2;
                Wwa.this.qsH = true;
                if (Wwa.this.YFl != null && Wwa.this.f67086tN) {
                    Wwa.this.YFl.YFl(view, true);
                }
            } else if (action == 1) {
                if (Math.abs(x2 - Wwa.this.f67087vc) > 20.0f || Math.abs(y2 - Wwa.this.DSW) > 20.0f) {
                    Wwa.this.qsH = false;
                }
                Wwa.this.qsH = true;
                Wwa.this.NjR = false;
                Wwa.this.AlY = 0.0f;
                Wwa.this.f67088wN = 0.0f;
                Wwa.this.f67087vc = 0;
                if (Wwa.this.YFl != null) {
                    Wwa.this.YFl.YFl(view, Wwa.this.qsH);
                }
                Wwa.this.f67084eT = false;
            } else if (action == 3) {
                Wwa.this.f67084eT = false;
            }
            return !Wwa.this.f67086tN;
        }
    };

    /* JADX INFO: loaded from: classes3.dex */
    public interface YFl {
        boolean VOe();

        void YFl(View view, boolean z2);
    }

    public Wwa(YFl yFl) {
        this.YFl = yFl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean YFl(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        int iM60089tN = C6957GS.m60089tN(C6707lG.YFl().getApplicationContext());
        int iAlY = C6957GS.AlY(C6707lG.YFl().getApplicationContext());
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        float f3 = iM60089tN;
        if (rawX <= f3 * 0.01f || rawX >= f3 * 0.99f) {
            return true;
        }
        float f4 = iAlY;
        return rawY <= 0.01f * f4 || rawY >= f4 * 0.99f;
    }

    public void YFl(View view) {
        if (view != null) {
            view.setOnTouchListener(this.f67085nc);
        }
    }

    public void YFl(boolean z2) {
        this.f67086tN = z2;
    }
}
