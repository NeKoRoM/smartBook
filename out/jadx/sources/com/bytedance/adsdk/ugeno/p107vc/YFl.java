package com.bytedance.adsdk.ugeno.p107vc;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.qsH.AbstractC5883Sg;
import com.bytedance.adsdk.ugeno.qsH.C5886tN;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes7.dex */
public abstract class YFl<T> extends FrameLayout implements C5886tN.AlY {
    private int AlY;
    private int DSW;

    /* JADX INFO: renamed from: EH */
    private int f63730EH;

    /* JADX INFO: renamed from: GA */
    private boolean f63731GA;
    private float NjR;

    /* JADX INFO: renamed from: Sg */
    protected C5886tN f63732Sg;
    private C28269YFl Wwa;
    protected List<T> YFl;
    private boolean YoT;
    private final Runnable aIu;

    /* JADX INFO: renamed from: eT */
    private boolean f63733eT;

    /* JADX INFO: renamed from: lG */
    private com.bytedance.adsdk.ugeno.p107vc.YFl.YFl f63734lG;

    /* JADX INFO: renamed from: nc */
    private boolean f63735nc;
    private int pDU;

    /* JADX INFO: renamed from: qO */
    private InterfaceC5893tN f63736qO;
    private String qsH;
    private int rkt;

    /* JADX INFO: renamed from: tN */
    private int f63737tN;

    /* JADX INFO: renamed from: vc */
    private int f63738vc;

    /* JADX INFO: renamed from: wN */
    private int f63739wN;
    private final Runnable wXo;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.vc.YFl$Sg */
    /* JADX INFO: loaded from: classes11.dex */
    class C5892Sg extends C5886tN {
        public C5892Sg(Context context) {
            super(context);
        }

        @Override // com.bytedance.adsdk.ugeno.qsH.C5886tN, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (!YFl.this.f63731GA) {
                return false;
            }
            try {
                return super.onInterceptTouchEvent(motionEvent);
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.qsH.C5886tN, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!YFl.this.f63731GA) {
                return false;
            }
            try {
                return super.onTouchEvent(motionEvent);
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.vc.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes12.dex */
    class C28269YFl extends AbstractC5883Sg {
        C28269YFl() {
        }

        @Override // com.bytedance.adsdk.ugeno.qsH.AbstractC5883Sg
        public float YFl(int i3) {
            if (YFl.this.NjR <= 0.0f) {
                return 1.0f;
            }
            return 1.0f / YFl.this.NjR;
        }

        @Override // com.bytedance.adsdk.ugeno.qsH.AbstractC5883Sg
        public int YFl() {
            if (YFl.this.YoT) {
                return Integer.MAX_VALUE;
            }
            return YFl.this.YFl.size();
        }

        @Override // com.bytedance.adsdk.ugeno.qsH.AbstractC5883Sg
        public int YFl(Object obj) {
            return -2;
        }

        @Override // com.bytedance.adsdk.ugeno.qsH.AbstractC5883Sg
        public Object YFl(ViewGroup viewGroup, int i3) {
            View viewYFl = YFl.this.YFl(i3, AlY.YFl(YFl.this.YoT, i3, YFl.this.YFl.size()));
            viewGroup.addView(viewYFl);
            return viewYFl;
        }

        @Override // com.bytedance.adsdk.ugeno.qsH.AbstractC5883Sg
        public void YFl(ViewGroup viewGroup, int i3, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // com.bytedance.adsdk.ugeno.qsH.AbstractC5883Sg
        public boolean YFl(View view, Object obj) {
            return view == obj;
        }
    }

    public YFl(Context context) {
        super(context);
        this.YFl = new CopyOnWriteArrayList();
        this.f63737tN = 2000;
        this.AlY = UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
        this.f63739wN = 10;
        this.f63738vc = -1;
        this.DSW = -1;
        this.qsH = "normal";
        this.NjR = 1.0f;
        this.f63735nc = true;
        this.f63733eT = true;
        this.YoT = true;
        this.f63731GA = true;
        this.pDU = 0;
        this.f63730EH = 0;
        this.rkt = 0;
        this.aIu = new Runnable() { // from class: com.bytedance.adsdk.ugeno.vc.YFl.1
            @Override // java.lang.Runnable
            public void run() {
                int currentItem = YFl.this.f63732Sg.getCurrentItem() + 1;
                if (YFl.this.YoT) {
                    if (currentItem >= Integer.MAX_VALUE) {
                        YFl.this.f63732Sg.YFl(1073741823, false);
                        return;
                    } else {
                        YFl.this.f63732Sg.YFl(currentItem, true);
                        return;
                    }
                }
                if (currentItem >= YFl.this.f63732Sg.getAdapter().YFl()) {
                    YFl.this.f63732Sg.YFl(0, false);
                } else {
                    YFl.this.f63732Sg.YFl(currentItem, true);
                }
            }
        };
        this.wXo = new Runnable() { // from class: com.bytedance.adsdk.ugeno.vc.YFl.2
            @Override // java.lang.Runnable
            public void run() {
                if (YFl.this.f63733eT) {
                    int currentItem = YFl.this.f63732Sg.getCurrentItem() + 1;
                    if (YFl.this.YoT) {
                        if (currentItem >= Integer.MAX_VALUE) {
                            YFl.this.f63732Sg.YFl(1073741823, false);
                        } else {
                            YFl.this.f63732Sg.YFl(currentItem, true);
                        }
                        YFl yFl = YFl.this;
                        yFl.postDelayed(yFl.wXo, YFl.this.f63737tN);
                        return;
                    }
                    if (currentItem >= YFl.this.f63732Sg.getAdapter().YFl()) {
                        YFl.this.f63732Sg.YFl(0, false);
                        YFl yFl2 = YFl.this;
                        yFl2.postDelayed(yFl2.wXo, YFl.this.f63737tN);
                    } else {
                        YFl.this.f63732Sg.YFl(currentItem, true);
                        YFl yFl3 = YFl.this;
                        yFl3.postDelayed(yFl3.wXo, YFl.this.f63737tN);
                    }
                }
            }
        };
        this.f63732Sg = new C5892Sg(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.f63732Sg, layoutParams);
        com.bytedance.adsdk.ugeno.p107vc.YFl.YFl yFl = new com.bytedance.adsdk.ugeno.p107vc.YFl.YFl(context);
        this.f63734lG = yFl;
        addView(yFl);
    }

    public YFl AlY(int i3) {
        this.f63739wN = i3;
        YFl(this.qsH, i3, this.f63738vc, this.DSW, true);
        return this;
    }

    public abstract View DSW(int i3);

    public void NjR(int i3) {
        YFl(this.qsH, this.f63739wN, this.f63738vc, this.DSW, true);
        if (this.Wwa == null) {
            this.Wwa = new C28269YFl();
            this.f63732Sg.YFl((C5886tN.AlY) this);
            this.f63732Sg.setAdapter(this.Wwa);
        }
        if (this.YoT) {
            if (i3 >= Integer.MAX_VALUE) {
                this.f63732Sg.YFl(1073741823, false);
                return;
            } else {
                this.f63732Sg.YFl(i3, true);
                return;
            }
        }
        if (i3 < 0 || i3 >= this.YFl.size()) {
            return;
        }
        this.f63732Sg.YFl(i3, true);
    }

    /* JADX INFO: renamed from: Sg */
    public YFl m56630Sg(int i3) {
        this.f63734lG.setSelectedColor(i3);
        return this;
    }

    /* JADX INFO: renamed from: Sg */
    public YFl m56631Sg(boolean z2) {
        this.f63735nc = z2;
        return this;
    }

    /* JADX INFO: renamed from: Sg */
    public void m56632Sg() {
        removeCallbacks(this.wXo);
        postDelayed(this.wXo, this.f63737tN);
    }

    public View YFl(int i3, int i4) {
        if (this.YFl.size() == 0) {
            return new View(getContext());
        }
        View viewDSW = DSW(i4);
        FrameLayout frameLayout = new FrameLayout(getContext());
        if (viewDSW instanceof ViewGroup) {
            frameLayout.setClipChildren(true);
        }
        if (viewDSW.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewDSW.getParent()).removeView(viewDSW);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(viewDSW, layoutParams);
        frameLayout.addView(new View(getContext()), new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    public YFl YFl(float f3) {
        this.NjR = f3;
        return this;
    }

    public YFl YFl(int i3) {
        this.f63737tN = i3;
        m56632Sg();
        return this;
    }

    public YFl<T> YFl(T t2) {
        if (t2 != null) {
            this.YFl.add(t2);
            if (this.f63735nc) {
                this.f63734lG.m56639Sg();
            }
        }
        C28269YFl c28269YFl = this.Wwa;
        if (c28269YFl != null) {
            c28269YFl.m56610tN();
            this.f63734lG.YFl(this.pDU, this.f63732Sg.getCurrentItem());
        }
        return this;
    }

    public YFl YFl(String str) {
        this.qsH = str;
        YFl(str, this.f63739wN, this.f63738vc, this.DSW, true);
        return this;
    }

    public YFl YFl(boolean z2) {
        this.f63733eT = z2;
        m56632Sg();
        return this;
    }

    public void YFl() {
        YFl(this.qsH, this.f63739wN, this.f63738vc, this.DSW, true);
        if (this.Wwa == null) {
            this.Wwa = new C28269YFl();
            this.f63732Sg.YFl((C5886tN.AlY) this);
            this.f63732Sg.setAdapter(this.Wwa);
        }
        int i3 = this.pDU;
        if (i3 < 0 || i3 >= this.YFl.size()) {
            this.pDU = 0;
        }
        int i4 = this.YoT ? this.pDU + 1073741823 : this.pDU;
        this.f63732Sg.YFl(i4, true);
        if (!this.YoT) {
            qsH(i4);
        }
        if (this.f63733eT) {
            m56632Sg();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.qsH.C5886tN.AlY
    public void YFl(int i3, float f3, int i4) {
        if (this.f63736qO != null) {
            AlY.YFl(this.YoT, i3, this.YFl.size());
        }
    }

    public void YFl(String str, int i3, int i4, int i5, boolean z2) {
        C28269YFl c28269YFl = this.Wwa;
        if (c28269YFl != null) {
            c28269YFl.m56610tN();
        }
        setClipChildren(false);
        this.f63732Sg.setClipChildren(false);
        this.f63732Sg.setPageMargin(i3);
        ViewGroup.LayoutParams layoutParams = this.f63732Sg.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = i4 + i3;
            marginLayoutParams.rightMargin = i5 + i3;
            this.f63732Sg.setLayoutParams(layoutParams);
        }
        if (TextUtils.equals(str, "linear")) {
            this.f63732Sg.YFl(false, (C5886tN.wN) new com.bytedance.adsdk.ugeno.p107vc.p108Sg.YFl());
        } else {
            this.f63732Sg.YFl(false, (C5886tN.wN) null);
        }
        this.f63732Sg.setOffscreenPageLimit((int) this.NjR);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f63733eT) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 3 || action == 4) {
                m56632Sg();
            } else if (action == 0) {
                m56635tN();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public AbstractC5883Sg getAdapter() {
        return this.f63732Sg.getAdapter();
    }

    public int getCurrentItem() {
        return this.f63732Sg.getCurrentItem();
    }

    public C5886tN getViewPager() {
        return this.f63732Sg;
    }

    @Override // com.bytedance.adsdk.ugeno.qsH.C5886tN.AlY
    public void qsH(int i3) {
        if (this.f63736qO != null) {
            int iYFl = AlY.YFl(this.YoT, i3, this.YFl.size());
            this.f63736qO.YFl(this.YoT, iYFl, i3, iYFl == 0, iYFl == this.YFl.size() - 1);
        }
        if (this.f63735nc) {
            this.f63734lG.YFl(i3);
        }
    }

    public void setOnPageChangeListener(InterfaceC5893tN interfaceC5893tN) {
        this.f63736qO = interfaceC5893tN;
    }

    /* JADX INFO: renamed from: tN */
    public YFl m56633tN(int i3) {
        this.f63734lG.setUnSelectedColor(i3);
        return this;
    }

    /* JADX INFO: renamed from: tN */
    public YFl m56634tN(boolean z2) {
        this.f63734lG.setLoop(z2);
        if (this.YoT != z2) {
            int iYFl = AlY.YFl(z2, this.f63732Sg.getCurrentItem(), this.YFl.size());
            this.YoT = z2;
            C28269YFl c28269YFl = this.Wwa;
            if (c28269YFl != null) {
                c28269YFl.m56610tN();
                this.f63732Sg.setCurrentItem(iYFl);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: tN */
    public void m56635tN() {
        removeCallbacks(this.wXo);
    }

    /* JADX INFO: renamed from: vc */
    public YFl m56636vc(int i3) {
        this.DSW = i3;
        YFl(this.qsH, this.f63739wN, this.f63738vc, i3, true);
        return this;
    }

    /* JADX INFO: renamed from: wN */
    public YFl m56637wN(int i3) {
        this.f63738vc = i3;
        YFl(this.qsH, this.f63739wN, i3, this.DSW, true);
        return this;
    }
}
