package com.bytedance.sdk.component.adexpress.dynamic.p120tN;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.sdk.component.adexpress.AlY;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6002nc;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN;
import com.bytedance.sdk.component.adexpress.dynamic.p120tN.YFl.ViewOnTouchListenerC6054Sg;
import com.bytedance.sdk.component.adexpress.dynamic.p120tN.YFl.ViewOnTouchListenerC6056tN;
import com.bytedance.sdk.component.adexpress.dynamic.p120tN.YFl.ViewOnTouchListenerC6057vc;
import com.bytedance.sdk.component.adexpress.dynamic.p120tN.YFl.ViewOnTouchListenerC6058wN;
import com.bytedance.sdk.component.adexpress.dynamic.p120tN.YFl.YFl;
import com.bytedance.sdk.component.adexpress.dynamic.p120tN.YFl.qsH;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import com.bytedance.sdk.component.adexpress.p124vc.C6085YI;
import com.bytedance.sdk.component.adexpress.p124vc.C6093qO;
import com.bytedance.sdk.component.adexpress.p124vc.C6096tN;
import com.bytedance.sdk.component.adexpress.p124vc.C6097vc;
import com.bytedance.sdk.component.adexpress.p124vc.Wwa;
import com.bytedance.sdk.component.utils.YoT;
import com.json.C14332zm;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes14.dex */
public class NjR extends FrameLayout implements qsH {
    private View AlY;
    private Wwa DSW;
    private int NjR;

    /* JADX INFO: renamed from: Sg */
    private AbstractC6044wN f64363Sg;
    private Context YFl;
    private C5982GA YoT;

    /* JADX INFO: renamed from: eT */
    private C6002nc f64364eT;

    /* JADX INFO: renamed from: nc */
    private boolean f64365nc;
    private View.OnTouchListener qsH;

    /* JADX INFO: renamed from: tN */
    private DSW f64366tN;

    /* JADX INFO: renamed from: vc */
    private String f64367vc;

    /* JADX INFO: renamed from: wN */
    private DSW f64368wN;

    public NjR(Context context, AbstractC6044wN abstractC6044wN, DSW dsw) {
        super(context);
        this.YFl = context;
        this.f64363Sg = abstractC6044wN;
        this.f64366tN = dsw;
        DSW();
    }

    public NjR(Context context, AbstractC6044wN abstractC6044wN, DSW dsw, C6002nc c6002nc, C5982GA c5982ga) {
        super(context);
        this.YFl = context;
        this.f64363Sg = abstractC6044wN;
        this.f64366tN = dsw;
        this.f64364eT = c6002nc;
        this.YoT = c5982ga;
        DSW();
    }

    private void DSW() {
        setBackgroundColor(0);
        setClipChildren(false);
        setClipToPadding(false);
        this.f64367vc = this.f64366tN.BPI();
        this.NjR = this.f64366tN.fIu();
        this.f64365nc = this.f64366tN.m57095RX();
        DSW dswYFl = C6061nc.YFl(this.YFl, this.f64363Sg, this.f64366tN, this.f64364eT, this.YoT);
        this.f64368wN = dswYFl;
        if (dswYFl != null) {
            this.AlY = dswYFl.mo57319tN();
            if (this.f64366tN.m57125zG()) {
                setBackgroundColor(Color.parseColor("#50000000"));
            }
            if (TextUtils.equals(this.f64367vc, "6")) {
                if (!this.f64366tN.m57121tQ() || TextUtils.isEmpty(this.f64366tN.m57108ib())) {
                    this.DSW = new Wwa(this.YFl, Color.parseColor("#99000000"));
                } else {
                    this.DSW = new Wwa(this.YFl, DSW.YFl(this.f64366tN.m57108ib()));
                }
                FrameLayout frameLayout = new FrameLayout(this.YFl);
                frameLayout.addView(this.DSW, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setClipChildren(true);
                addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.tN.NjR.1
                    @Override // java.lang.Runnable
                    public void run() {
                        NjR.this.DSW.m57368Sg();
                    }
                });
            }
            if (YFl(this.f64367vc) && AlY.m56889Sg()) {
                int color = Color.parseColor("#99000000");
                if (this.f64366tN.m57121tQ() && !TextUtils.isEmpty(this.f64366tN.m57108ib())) {
                    try {
                        color = DSW.YFl(this.f64366tN.m57108ib());
                    } catch (Exception unused) {
                    }
                }
                View view = new View(this.YFl);
                view.setBackgroundColor(color);
                addView(view, new FrameLayout.LayoutParams(-1, -1));
            }
            addView(this.f64368wN.mo57319tN());
            YFl(this.f64368wN.mo57319tN());
            setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NjR() {
        if (this.qsH != null) {
            setOnClickListener((View.OnClickListener) this.f64363Sg.getDynamicClickListener());
            performClick();
            if (this.f64366tN.m57101YP()) {
                return;
            }
            setVisibility(8);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void YFl(ViewGroup viewGroup) {
        if (this.AlY == null) {
            return;
        }
        String str = this.f64367vc;
        str.hashCode();
        byte b3 = -1;
        switch (str.hashCode()) {
            case 48:
                if (str.equals("0")) {
                    b3 = 0;
                }
                break;
            case 49:
                if (str.equals("1")) {
                    b3 = 1;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    b3 = 2;
                }
                break;
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                if (str.equals(CampaignEx.CLICKMODE_ON)) {
                    b3 = 3;
                }
                break;
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                if (str.equals("6")) {
                    b3 = 4;
                }
                break;
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                if (str.equals(C14332zm.f104889e)) {
                    b3 = 5;
                }
                break;
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                if (str.equals("8")) {
                    b3 = 6;
                }
                break;
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                if (str.equals("9")) {
                    b3 = 7;
                }
                break;
            case 1567:
                if (str.equals("10")) {
                    b3 = 8;
                }
                break;
            case 1568:
                if (str.equals("11")) {
                    b3 = 9;
                }
                break;
            case 1569:
                if (str.equals("12")) {
                    b3 = 10;
                }
                break;
            case 1570:
                if (str.equals("13")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 1571:
                if (str.equals("14")) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 1573:
                if (str.equals("16")) {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 1574:
                if (str.equals("17")) {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 1575:
                if (str.equals("18")) {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 1598:
                if (str.equals("20")) {
                    b3 = Ascii.DLE;
                }
                break;
            case 1600:
                if (str.equals("22")) {
                    b3 = 17;
                }
                break;
            case 1601:
                if (str.equals("23")) {
                    b3 = Ascii.DC2;
                }
                break;
            case 1602:
                if (str.equals("24")) {
                    b3 = 19;
                }
                break;
            case 1603:
                if (str.equals("25")) {
                    b3 = Ascii.DC4;
                }
                break;
            case 1607:
                if (str.equals("29")) {
                    b3 = Ascii.NAK;
                }
                break;
        }
        switch (b3) {
            case 0:
                this.qsH = new ViewOnTouchListenerC6058wN(this, this.NjR);
                setBackgroundColor(Color.parseColor("#80000000"));
                break;
            case 1:
            case 4:
                if (!this.f64366tN.m57121tQ() || TextUtils.isEmpty(this.f64366tN.m57108ib())) {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.qsH = new ViewOnTouchListenerC6057vc(this);
                break;
            case 2:
            case 5:
                setBackgroundColor(Color.parseColor("#80000000"));
                this.qsH = new ViewOnTouchListenerC6054Sg(this, this);
                break;
            case 3:
                if (!this.f64366tN.m57121tQ() || TextUtils.isEmpty(this.f64366tN.m57108ib())) {
                    setBackgroundColor(Color.parseColor("#80000000"));
                } else {
                    setBackgroundColor(DSW.YFl(this.f64366tN.m57108ib()));
                }
                this.qsH = new ViewOnTouchListenerC6056tN(this);
                this.AlY.setTag(2);
                break;
            case 6:
            case 9:
                this.f64363Sg.setClipChildren(false);
                this.f64363Sg.setClipChildren(false);
                ViewGroup viewGroup2 = (ViewGroup) this.f64363Sg.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                this.qsH = new ViewOnTouchListenerC6057vc(this);
                break;
            case 7:
            case 14:
                this.AlY.setTag(2);
                break;
            case 8:
                this.qsH = new com.bytedance.sdk.component.adexpress.dynamic.p120tN.YFl.AlY(this, this.NjR, this.f64365nc);
                break;
            case 10:
                this.qsH = new ViewOnTouchListenerC6056tN(this);
                this.AlY.setTag(2);
                break;
            case 11:
            case 19:
                if (this.f64367vc.equals("24") && AlY.m56889Sg()) {
                    this.f64363Sg.setClipChildren(false);
                    this.qsH = new ViewOnTouchListenerC6057vc(this);
                } else {
                    this.qsH = new ViewOnTouchListenerC6058wN(this, this.NjR);
                }
                break;
            case 12:
                this.qsH = new ViewOnTouchListenerC6054Sg(this, this);
                break;
            case 13:
                View view = this.AlY;
                if (view != null && (view instanceof C6093qO) && ((C6093qO) view).getShakeLayout() != null) {
                    ((C6093qO) this.AlY).getShakeLayout().setTag(2);
                }
                this.AlY.setTag(2);
                break;
            case 15:
                View view2 = this.AlY;
                if (view2 != null && (view2 instanceof C6085YI) && ((C6085YI) view2).getWriggleLayout() != null) {
                    ((C6085YI) this.AlY).getWriggleLayout().setTag(2);
                }
                this.AlY.setTag(2);
                break;
            case 16:
                this.qsH = new YFl(this, this.NjR, viewGroup);
                break;
            case 17:
                if (!AlY.m56889Sg()) {
                    this.qsH = new com.bytedance.sdk.component.adexpress.dynamic.p120tN.YFl.DSW(this, this.NjR, viewGroup);
                } else {
                    this.qsH = new qsH(this, this.f64365nc);
                }
                break;
            case 18:
                if (AlY.m56889Sg()) {
                    this.qsH = new ViewOnTouchListenerC6057vc(this);
                }
                break;
            case 20:
                if (AlY.m56889Sg()) {
                    this.qsH = new qsH(this, this.f64365nc);
                }
                break;
            case 21:
                View view3 = this.AlY;
                if (view3 != null && (view3 instanceof C6097vc) && ((C6097vc) view3).getShakeView() != null) {
                    ((C6097vc) this.AlY).getShakeView().setTag(2);
                }
                this.qsH = new ViewOnTouchListenerC6058wN(this, this.NjR);
                break;
        }
        View.OnTouchListener onTouchListener = this.qsH;
        if (onTouchListener != null) {
            setOnTouchListener(onTouchListener);
        }
        if (qsH()) {
            this.AlY.setTag(2);
            setOnClickListener((View.OnClickListener) this.f64363Sg.getDynamicClickListener());
        }
    }

    private boolean YFl(String str) {
        return TextUtils.equals(str, "24") || TextUtils.equals(str, "23") || TextUtils.equals(str, "25") || TextUtils.equals(str, "22") || TextUtils.equals(str, "1");
    }

    private boolean qsH() {
        return (this.f64366tN.m57095RX() || TextUtils.equals("9", this.f64367vc) || TextUtils.equals("16", this.f64367vc) || TextUtils.equals("17", this.f64367vc) || TextUtils.equals("18", this.f64367vc) || TextUtils.equals("20", this.f64367vc) || TextUtils.equals("29", this.f64367vc) || TextUtils.equals("10", this.f64367vc)) ? false : true;
    }

    public void AlY() {
        DSW dsw = this.f64368wN;
        if (dsw != null) {
            dsw.mo57318Sg();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.qsH
    /* JADX INFO: renamed from: Sg */
    public void mo57322Sg() {
        if (qsH()) {
            setOnClickListener((View.OnClickListener) this.f64363Sg.getDynamicClickListener());
            performClick();
            if (this.f64366tN.m57101YP()) {
                return;
            }
            setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.qsH
    public void YFl() {
        if (!TextUtils.equals(this.f64367vc, "6")) {
            if (TextUtils.equals(this.f64367vc, "20")) {
                postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.tN.NjR.3
                    @Override // java.lang.Runnable
                    public void run() {
                        NjR.this.NjR();
                    }
                }, 400L);
                return;
            } else {
                NjR();
                return;
            }
        }
        Wwa wwa = this.DSW;
        if (wwa != null) {
            wwa.m57369tN();
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.tN.NjR.2
                @Override // java.lang.Runnable
                public void run() {
                    NjR.this.NjR();
                }
            }, 300L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            DSW dsw = this.f64368wN;
            if (dsw != null) {
                dsw.mo57318Sg();
            }
        } catch (Exception e3) {
            YoT.m57490Sg(e3.getMessage());
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.qsH instanceof ViewOnTouchListenerC6056tN) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: tN */
    public void m57323tN() {
        DSW dsw = this.f64368wN;
        if (dsw != null) {
            dsw.YFl();
        }
    }

    /* JADX INFO: renamed from: vc */
    public void m57324vc() {
        if (this.AlY != null && TextUtils.equals(this.f64367vc, "2")) {
            View view = this.AlY;
            if (view instanceof C6096tN) {
                ((C6096tN) view).AlY();
            }
        }
    }

    /* JADX INFO: renamed from: wN */
    public void m57325wN() {
        if (this.AlY != null && TextUtils.equals(this.f64367vc, "2")) {
            View view = this.AlY;
            if (view instanceof C6096tN) {
                ((C6096tN) view).m57390tN();
            }
        }
    }
}
