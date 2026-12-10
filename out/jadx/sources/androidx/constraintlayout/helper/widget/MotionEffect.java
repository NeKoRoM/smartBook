package androidx.constraintlayout.helper.widget;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.constraintlayout.motion.widget.KeyAttributes;
import androidx.constraintlayout.motion.widget.KeyPosition;
import androidx.constraintlayout.motion.widget.MotionController;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class MotionEffect extends MotionHelper {

    /* JADX INFO: renamed from: p */
    private float f33357p;

    /* JADX INFO: renamed from: q */
    private int f33358q;

    /* JADX INFO: renamed from: r */
    private int f33359r;

    /* JADX INFO: renamed from: s */
    private int f33360s;

    /* JADX INFO: renamed from: t */
    private int f33361t;

    /* JADX INFO: renamed from: u */
    private boolean f33362u;

    /* JADX INFO: renamed from: v */
    private int f33363v;

    /* JADX INFO: renamed from: w */
    private int f33364w;

    /* JADX WARN: Code duplicated, block: B:46:0x0162  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:92:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e5  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0186, code lost:
    
        if (r14 == 0.0f) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x019a, code lost:
    
        if (r14 == 0.0f) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01aa, code lost:
    
        if (r15 == 0.0f) goto L57;
     */
    @Override // androidx.constraintlayout.motion.widget.MotionHelper
    /* JADX INFO: renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo25573D(MotionLayout motionLayout, HashMap map) {
        KeyAttributes keyAttributes;
        KeyAttributes keyAttributes2;
        KeyAttributes keyAttributes3;
        int i3;
        HashMap map2 = map;
        View[] viewArrM26115n = m26115n((ConstraintLayout) getParent());
        if (viewArrM26115n == null) {
            Log.v("FadeMove", Debug.m25598a() + " views = null");
            return;
        }
        KeyAttributes keyAttributes4 = new KeyAttributes();
        KeyAttributes keyAttributes5 = new KeyAttributes();
        keyAttributes4.m25649R("alpha", Float.valueOf(this.f33357p));
        keyAttributes5.m25649R("alpha", Float.valueOf(this.f33357p));
        keyAttributes4.m25612g(this.f33358q);
        keyAttributes5.m25612g(this.f33359r);
        KeyPosition keyPosition = new KeyPosition();
        keyPosition.m25612g(this.f33358q);
        keyPosition.m25697m(0);
        keyPosition.m25698n("percentX", 0);
        keyPosition.m25698n("percentY", 0);
        KeyPosition keyPosition2 = new KeyPosition();
        keyPosition2.m25612g(this.f33359r);
        keyPosition2.m25697m(0);
        int i4 = 1;
        keyPosition2.m25698n("percentX", 1);
        keyPosition2.m25698n("percentY", 1);
        KeyAttributes keyAttributes6 = null;
        if (this.f33360s > 0) {
            keyAttributes = new KeyAttributes();
            keyAttributes2 = new KeyAttributes();
            keyAttributes.m25649R("translationX", Integer.valueOf(this.f33360s));
            keyAttributes.m25612g(this.f33359r);
            keyAttributes2.m25649R("translationX", 0);
            keyAttributes2.m25612g(this.f33359r - 1);
        } else {
            keyAttributes = null;
            keyAttributes2 = null;
        }
        if (this.f33361t > 0) {
            keyAttributes6 = new KeyAttributes();
            keyAttributes3 = new KeyAttributes();
            keyAttributes6.m25649R("translationY", Integer.valueOf(this.f33361t));
            keyAttributes6.m25612g(this.f33359r);
            keyAttributes3.m25649R("translationY", 0);
            keyAttributes3.m25612g(this.f33359r - 1);
        } else {
            keyAttributes3 = null;
        }
        int i5 = this.f33364w;
        if (i5 == -1) {
            int[] iArr = new int[4];
            for (View view : viewArrM26115n) {
                MotionController motionController = (MotionController) map2.get(view);
                if (motionController != null) {
                    float fM25791n = motionController.m25791n() - motionController.m25795t();
                    float fM25792o = motionController.m25792o() - motionController.m25796u();
                    if (fM25792o < 0.0f) {
                        iArr[1] = iArr[1] + 1;
                    }
                    if (fM25792o > 0.0f) {
                        iArr[0] = iArr[0] + 1;
                    }
                    if (fM25791n > 0.0f) {
                        iArr[3] = iArr[3] + 1;
                    }
                    if (fM25791n < 0.0f) {
                        iArr[2] = iArr[2] + 1;
                    }
                }
            }
            int i6 = iArr[0];
            i5 = 0;
            for (int i7 = 4; i4 < i7; i7 = 4) {
                int i8 = iArr[i4];
                if (i6 < i8) {
                    i6 = i8;
                    i5 = i4;
                }
                i4++;
            }
        }
        int i9 = 0;
        while (i9 < viewArrM26115n.length) {
            MotionController motionController2 = (MotionController) map2.get(viewArrM26115n[i9]);
            if (motionController2 != null) {
                float fM25791n2 = motionController2.m25791n() - motionController2.m25795t();
                float fM25792o2 = motionController2.m25792o() - motionController2.m25796u();
                if (i5 == 0) {
                    if (fM25792o2 > 0.0f) {
                        if (this.f33362u) {
                        }
                    }
                    i3 = this.f33363v;
                    if (i3 == -1) {
                        motionController2.m25779a(keyAttributes4);
                        motionController2.m25779a(keyAttributes5);
                        motionController2.m25779a(keyPosition);
                        motionController2.m25779a(keyPosition2);
                        if (this.f33360s > 0) {
                            motionController2.m25779a(keyAttributes);
                            motionController2.m25779a(keyAttributes2);
                        }
                        if (this.f33361t > 0) {
                            motionController2.m25779a(keyAttributes6);
                            motionController2.m25779a(keyAttributes3);
                        }
                    } else {
                        motionLayout.m25842M(i3, motionController2);
                    }
                } else if (i5 == 1) {
                    if (fM25792o2 < 0.0f) {
                        if (this.f33362u) {
                        }
                    }
                    i3 = this.f33363v;
                    if (i3 == -1) {
                        motionController2.m25779a(keyAttributes4);
                        motionController2.m25779a(keyAttributes5);
                        motionController2.m25779a(keyPosition);
                        motionController2.m25779a(keyPosition2);
                        if (this.f33360s > 0) {
                            motionController2.m25779a(keyAttributes);
                            motionController2.m25779a(keyAttributes2);
                        }
                        if (this.f33361t > 0) {
                            motionController2.m25779a(keyAttributes6);
                            motionController2.m25779a(keyAttributes3);
                        }
                    } else {
                        motionLayout.m25842M(i3, motionController2);
                    }
                } else if (i5 == 2) {
                    if (fM25791n2 < 0.0f) {
                        if (this.f33362u) {
                        }
                    }
                    i3 = this.f33363v;
                    if (i3 == -1) {
                        motionController2.m25779a(keyAttributes4);
                        motionController2.m25779a(keyAttributes5);
                        motionController2.m25779a(keyPosition);
                        motionController2.m25779a(keyPosition2);
                        if (this.f33360s > 0) {
                            motionController2.m25779a(keyAttributes);
                            motionController2.m25779a(keyAttributes2);
                        }
                        if (this.f33361t > 0) {
                            motionController2.m25779a(keyAttributes6);
                            motionController2.m25779a(keyAttributes3);
                        }
                    } else {
                        motionLayout.m25842M(i3, motionController2);
                    }
                } else if (i5 != 3 || fM25791n2 <= 0.0f || (this.f33362u && fM25792o2 != 0.0f)) {
                    i3 = this.f33363v;
                    if (i3 == -1) {
                        motionController2.m25779a(keyAttributes4);
                        motionController2.m25779a(keyAttributes5);
                        motionController2.m25779a(keyPosition);
                        motionController2.m25779a(keyPosition2);
                        if (this.f33360s > 0) {
                            motionController2.m25779a(keyAttributes);
                            motionController2.m25779a(keyAttributes2);
                        }
                        if (this.f33361t > 0) {
                            motionController2.m25779a(keyAttributes6);
                            motionController2.m25779a(keyAttributes3);
                        }
                    } else {
                        motionLayout.m25842M(i3, motionController2);
                    }
                }
            }
            i9++;
            map2 = map;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper
    /* JADX INFO: renamed from: x */
    public boolean mo25574x() {
        return true;
    }
}
