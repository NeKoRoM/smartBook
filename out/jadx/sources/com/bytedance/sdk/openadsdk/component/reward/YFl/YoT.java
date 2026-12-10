package com.bytedance.sdk.openadsdk.component.reward.YFl;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.view.View;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.openadsdk.activity.AbstractC6421vc;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes6.dex */
public class YoT {
    private YFl AlY;

    /* JADX INFO: renamed from: Sg */
    private final com.bytedance.sdk.openadsdk.component.reward.YFl.YFl f65839Sg;
    protected int YFl;

    /* JADX INFO: renamed from: tN */
    private boolean f65840tN = true;

    /* JADX INFO: loaded from: classes14.dex */
    private static abstract class YFl implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: Sg */
        private int f65843Sg;
        private int YFl;

        private YFl() {
        }

        abstract void YFl(int i3, int i4);

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            int i11 = i5 - i3;
            int i12 = i6 - i4;
            if (i11 == this.YFl && i12 == this.f65843Sg) {
                return;
            }
            this.YFl = i11;
            this.f65843Sg = i12;
            YFl(i11, i12);
        }
    }

    public YoT(com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl) {
        this.YFl = 0;
        this.f65839Sg = yFl;
        m58459tN();
        if (yFl.YFl == 2) {
            return;
        }
        try {
            this.YFl = C6957GS.AlY(yFl.f65810UI, C6957GS.YFl());
            if (!yFl.f65810UI.getWindow().hasFeature(1)) {
                yFl.f65810UI.requestWindowFeature(1);
            }
            yFl.f65810UI.getWindow().addFlags(16777344);
            if (yFl.Cqy == 2 || !C6957GS.m60092tN(yFl.f65810UI)) {
                yFl.f65810UI.getWindow().addFlags(1024);
            }
        } catch (Throwable th) {
            Log.e("TTAD.RFSM", "init: ", th);
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private void AlY() {
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65839Sg;
        if (yFl.Cqy != 2) {
            YFl(yFl.f65810UI, 1);
        } else if (yFl.f65833tQ) {
            YFl(yFl.f65810UI, 8);
        } else {
            YFl(yFl.f65810UI, 0);
        }
    }

    /* JADX INFO: renamed from: Sg */
    private float[] m58458Sg(int i3) {
        float fM58460vc = m58460vc();
        float fM58461wN = m58461wN();
        int i4 = this.f65839Sg.Cqy;
        if ((i4 == 1) != (fM58460vc > fM58461wN)) {
            float f3 = fM58460vc + fM58461wN;
            fM58461wN = f3 - fM58461wN;
            fM58460vc = f3 - fM58461wN;
        }
        if (i4 == 1) {
            fM58460vc -= i3;
        } else {
            fM58461wN -= i3;
        }
        return new float[]{fM58461wN, fM58460vc};
    }

    private static void YFl(Activity activity, int i3) {
        if (activity.getRequestedOrientation() == i3) {
            return;
        }
        activity.setRequestedOrientation(i3);
    }

    /* JADX INFO: renamed from: tN */
    private void m58459tN() {
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65839Sg;
        yFl.f65812VB = yFl.f65809Sg.qjy();
        if (26 != Build.VERSION.SDK_INT) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.f65839Sg;
            yFl2.Cqy = yFl2.f65809Sg.SVa();
        } else if (this.f65839Sg.f65810UI.getResources().getConfiguration().orientation == 1) {
            this.f65839Sg.Cqy = 1;
        } else {
            this.f65839Sg.Cqy = 2;
        }
    }

    /* JADX INFO: renamed from: vc */
    private float m58460vc() {
        return C6957GS.AlY(this.f65839Sg.f65810UI, C6957GS.NjR(this.f65839Sg.f65810UI));
    }

    /* JADX INFO: renamed from: wN */
    private float m58461wN() {
        return C6957GS.AlY(this.f65839Sg.f65810UI, C6957GS.m60088nc(this.f65839Sg.f65810UI));
    }

    /* JADX INFO: renamed from: Sg */
    public void mo58373Sg() {
        if (this.AlY != null) {
            this.f65839Sg.f65810UI.getWindow().getDecorView().removeOnLayoutChangeListener(this.AlY);
            this.AlY = null;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void mo58374Sg(HandlerC6128bZ handlerC6128bZ) {
        try {
            AbstractC6421vc abstractC6421vc = this.f65839Sg.f65811UT;
            if (abstractC6421vc == null || abstractC6421vc.NjR <= 0) {
                final boolean z2 = true;
                final boolean z3 = this.f65840tN && C6707lG.AlY().mo59628GS() == 1;
                if (!this.f65840tN || !C6957GS.m60092tN(this.f65839Sg.f65810UI)) {
                    z2 = false;
                }
                if (z2 || z3) {
                    if (this.AlY == null) {
                        this.AlY = new YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.YoT.2
                            boolean YFl;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super();
                            }

                            /* JADX WARN: Code duplicated, block: B:28:0x00e9 A[Catch: all -> 0x010c, TryCatch #0 {all -> 0x010c, blocks: (B:2:0x0000, B:4:0x000b, B:6:0x001f, B:8:0x006a, B:10:0x0088, B:12:0x0097, B:14:0x00ab, B:15:0x00af, B:26:0x00e3, B:28:0x00e9, B:29:0x00ee, B:31:0x00fc, B:16:0x00b2, B:18:0x00bc, B:20:0x00d0, B:22:0x00d4, B:23:0x00da, B:25:0x00de, B:33:0x0102, B:35:0x0106, B:7:0x0045), top: B:38:0x0000 }] */
                            /* JADX WARN: Code duplicated, block: B:31:0x00fc A[Catch: all -> 0x010c, TryCatch #0 {all -> 0x010c, blocks: (B:2:0x0000, B:4:0x000b, B:6:0x001f, B:8:0x006a, B:10:0x0088, B:12:0x0097, B:14:0x00ab, B:15:0x00af, B:26:0x00e3, B:28:0x00e9, B:29:0x00ee, B:31:0x00fc, B:16:0x00b2, B:18:0x00bc, B:20:0x00d0, B:22:0x00d4, B:23:0x00da, B:25:0x00de, B:33:0x0102, B:35:0x0106, B:7:0x0045), top: B:38:0x0000 }] */
                            /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
                            @Override // com.bytedance.sdk.openadsdk.component.reward.YFl.YoT.YFl
                            void YFl(int i3, int i4) {
                                int iAbs;
                                float fYFl;
                                try {
                                    if (YoT.this.f65839Sg.Cqy == 2 && YoT.this.f65839Sg.f65810UI.getResources().getConfiguration().orientation == 2) {
                                        iAbs = Math.abs(C6957GS.m60088nc(YoT.this.f65839Sg.f65810UI) - YoT.this.f65839Sg.f65810UI.getWindow().getDecorView().getWidth());
                                    } else {
                                        iAbs = Math.abs(C6957GS.NjR(YoT.this.f65839Sg.f65810UI) - YoT.this.f65839Sg.f65810UI.getWindow().getDecorView().getHeight());
                                    }
                                    View decorView = YoT.this.f65839Sg.f65810UI.getWindow().getDecorView();
                                    int paddingLeft = decorView.getPaddingLeft();
                                    int paddingRight = decorView.getPaddingRight();
                                    int paddingBottom = decorView.getPaddingBottom();
                                    if (iAbs != 0) {
                                        if (this.YFl) {
                                            decorView.setPadding(paddingLeft, 0, paddingRight, paddingBottom);
                                            this.YFl = false;
                                            return;
                                        }
                                        return;
                                    }
                                    int paddingTop = decorView.getPaddingTop();
                                    if (YoT.this.f65839Sg.Cqy != 1 || YoT.this.f65839Sg.f65810UI.getResources().getConfiguration().orientation != 1) {
                                        if (YoT.this.f65839Sg.Cqy == 2 && YoT.this.f65839Sg.f65810UI.getResources().getConfiguration().orientation == 2) {
                                            if (z2) {
                                                paddingLeft += (int) C6957GS.YFl();
                                            }
                                            if (z3) {
                                                fYFl = C6957GS.YFl();
                                            }
                                        }
                                        if (decorView.isAttachedToWindow()) {
                                            decorView.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                                            this.YFl = true;
                                        }
                                        if (YoT.this.f65839Sg.f65812VB == 100.0f) {
                                            decorView.setBackgroundColor(-16777216);
                                        }
                                    }
                                    fYFl = C6957GS.YFl();
                                    paddingTop += (int) fYFl;
                                    if (decorView.isAttachedToWindow()) {
                                        decorView.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                                        this.YFl = true;
                                    }
                                    if (YoT.this.f65839Sg.f65812VB == 100.0f) {
                                        decorView.setBackgroundColor(-16777216);
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        };
                    }
                    this.f65839Sg.f65810UI.getWindow().getDecorView().addOnLayoutChangeListener(this.AlY);
                }
                this.f65840tN = false;
            }
        } catch (Exception unused) {
        }
    }

    public void YFl() {
        C6957GS.YFl(this.f65839Sg.f65810UI);
        this.f65839Sg.f65810UI.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.YoT.3
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i3) {
                if (i3 == 0) {
                    try {
                        if (YoT.this.f65839Sg.f65810UI.isFinishing()) {
                            return;
                        }
                        YoT.this.f65839Sg.f65810UI.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.YoT.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                C6957GS.YFl(YoT.this.f65839Sg.f65810UI);
                            }
                        }, 2500L);
                    } catch (Exception e3) {
                        com.bytedance.sdk.component.utils.YoT.YFl("TTAD.RFSM", e3.getMessage());
                    }
                }
            }
        });
    }

    public void YFl(HandlerC6128bZ handlerC6128bZ) {
        if (handlerC6128bZ == null) {
            return;
        }
        handlerC6128bZ.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.YoT.1
            @Override // java.lang.Runnable
            public void run() {
                View viewFindViewById;
                try {
                    View decorView = YoT.this.f65839Sg.f65810UI.getWindow().getDecorView();
                    if (decorView == null || (viewFindViewById = decorView.findViewById(R.id.statusBarBackground)) == null) {
                        return;
                    }
                    viewFindViewById.setVisibility(8);
                } catch (Exception unused) {
                }
            }
        }, 300L);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
    public void YFl(boolean z2) {
        float fMin;
        float fMax;
        int iMax;
        int iMax2;
        int i3;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 != 26) {
            if (i4 == 27) {
                try {
                    AlY();
                } catch (Throwable unused) {
                }
            } else {
                AlY();
            }
        }
        float fM58461wN = m58461wN();
        float fM58460vc = m58460vc();
        if (this.f65839Sg.Cqy == 2) {
            fMin = Math.max(fM58461wN, fM58460vc);
            fMax = Math.min(fM58461wN, fM58460vc);
        } else {
            fMin = Math.min(fM58461wN, fM58460vc);
            fMax = Math.max(fM58461wN, fM58460vc);
        }
        Activity activity = this.f65839Sg.f65810UI;
        int iAlY = C6957GS.AlY(activity, C6957GS.YFl());
        if (this.f65839Sg.Cqy != 2) {
            if (C6957GS.m60092tN(activity)) {
                fMax -= iAlY;
            }
        } else if (C6957GS.m60092tN(activity)) {
            fMin -= iAlY;
        }
        if (z2) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65839Sg;
            yFl.f65805Jc = (int) fMin;
            yFl.f65808RX = (int) fMax;
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.f65839Sg;
        int i5 = 20;
        if (yFl2.Cqy != 2) {
            float f3 = yFl2.f65812VB;
            if (f3 == 0.0f || f3 == 100.0f) {
                i5 = 0;
                iMax = 0;
                iMax2 = 0;
                i3 = 0;
            } else {
                iMax2 = (int) Math.max((fMax - (((fMin - 20.0f) - 20.0f) / f3)) / 2.0f, 0.0f);
                i3 = iMax2;
                iMax = 20;
            }
        } else {
            float f4 = yFl2.f65812VB;
            if (f4 == 0.0f || f4 == 100.0f) {
                i5 = 0;
                iMax = 0;
                iMax2 = 0;
                i3 = 0;
            } else {
                iMax = (int) Math.max((fMin - (((fMax - 20.0f) - 20.0f) * f4)) / 2.0f, 0.0f);
                i5 = iMax;
                iMax2 = 20;
                i3 = 20;
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = this.f65839Sg;
        float f5 = i5;
        float f6 = iMax;
        yFl3.f65805Jc = (int) ((fMin - f5) - f6);
        float f7 = iMax2;
        float f8 = i3;
        yFl3.f65808RX = (int) ((fMax - f7) - f8);
        activity.getWindow().getDecorView().setPadding(C6957GS.m60090tN(activity, f5), C6957GS.m60090tN(activity, f7), C6957GS.m60090tN(activity, f6), C6957GS.m60090tN(activity, f8));
    }

    public float[] YFl(int i3) {
        float[] fArrM58458Sg = new float[2];
        Activity activity = this.f65839Sg.f65810UI;
        View decorView = activity.getWindow().getDecorView();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 35 || this.f65839Sg.f65809Sg.qjy() != 100.0f) {
            fArrM58458Sg[0] = decorView.getWidth() - (decorView.getPaddingLeft() * 2);
            fArrM58458Sg[1] = decorView.getHeight() - (decorView.getPaddingTop() * 2);
        } else {
            fArrM58458Sg[0] = decorView.getWidth() - decorView.getPaddingLeft();
            fArrM58458Sg[1] = decorView.getHeight() - decorView.getPaddingTop();
        }
        fArrM58458Sg[0] = C6957GS.AlY(activity, fArrM58458Sg[0]);
        float fAlY = C6957GS.AlY(activity, fArrM58458Sg[1]);
        fArrM58458Sg[1] = fAlY;
        if (fArrM58458Sg[0] < 10.0f || fAlY < 10.0f) {
            fArrM58458Sg = m58458Sg(this.YFl);
        }
        if (i4 != 26 && i4 != 27 && activity.getResources() != null && activity.getResources().getConfiguration() != null) {
            if ((activity.getResources().getConfiguration().orientation == 2 ? 2 : 1) != i3) {
                if (i3 == 2) {
                    float f3 = fArrM58458Sg[0];
                    float f4 = fArrM58458Sg[1];
                    if (f3 < f4) {
                        fArrM58458Sg[1] = f3;
                        fArrM58458Sg[0] = f4;
                    }
                } else {
                    float f5 = fArrM58458Sg[0];
                    float f6 = fArrM58458Sg[1];
                    if (f5 > f6) {
                        fArrM58458Sg[1] = f5;
                        fArrM58458Sg[0] = f6;
                    }
                }
            }
        }
        return fArrM58458Sg;
    }
}
