package com.bytedance.sdk.openadsdk.component;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.C6136wN;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.NjR.AbstractC6474tN;
import com.bytedance.sdk.openadsdk.component.NjR.C6475vc;
import com.bytedance.sdk.openadsdk.component.NjR.C6476wN;
import com.bytedance.sdk.openadsdk.component.YFl.C6479Sg;
import com.bytedance.sdk.openadsdk.component.qsH.C6481tN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6709EH;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg;
import com.bytedance.sdk.openadsdk.core.p176wN.qsH;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.rkt;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.p178lG.YFl.C6855Sg;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.pDU;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.tN */
/* JADX INFO: loaded from: classes6.dex */
public class C6577tN {
    protected final FrameLayout AlY;
    protected int DSW;

    /* JADX INFO: renamed from: EH */
    private C6839lG f66015EH;

    /* JADX INFO: renamed from: GA */
    private qsH f66016GA;

    /* JADX INFO: renamed from: Ga */
    private View f66017Ga;

    /* JADX INFO: renamed from: Ne */
    private com.bytedance.sdk.openadsdk.core.p176wN.AlY f66018Ne;
    protected final com.bytedance.sdk.openadsdk.component.qsH.YFl NjR;

    /* JADX INFO: renamed from: Sg */
    protected final Wwa f66019Sg;
    private com.bytedance.sdk.openadsdk.core.p176wN.AlY UZM;
    private C6481tN VOe;
    private float Wwa;
    protected final Activity YFl;

    /* JADX INFO: renamed from: YI */
    private rkt f66020YI;
    private PAGLogoView YoT;

    @NonNull
    private final com.bytedance.sdk.openadsdk.component.NjR.qsH aIu = new com.bytedance.sdk.openadsdk.component.NjR.qsH();

    /* JADX INFO: renamed from: bZ */
    private qsH f66021bZ;

    /* JADX INFO: renamed from: eT */
    private ImageView f66022eT;

    /* JADX INFO: renamed from: lG */
    private qsH f66023lG;

    /* JADX INFO: renamed from: nc */
    private RelativeLayout f66024nc;
    private ImageView pDU;

    /* JADX INFO: renamed from: qO */
    private float f66025qO;
    protected FrameLayout qsH;
    private qsH rkt;

    /* JADX INFO: renamed from: tN */
    protected final boolean f66026tN;

    /* JADX INFO: renamed from: vc */
    protected final int f66027vc;

    /* JADX INFO: renamed from: wN */
    protected final com.bytedance.sdk.openadsdk.component.YFl f66028wN;
    private View wXo;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.tN$Sg */
    public static class Sg implements pDU.YFl {
        private final WeakReference<C6577tN> YFl;

        public Sg(C6577tN c6577tN) {
            this.YFl = new WeakReference<>(c6577tN);
        }

        @Override // com.bytedance.sdk.openadsdk.utils.pDU.YFl
        public void YFl() {
        }

        @Override // com.bytedance.sdk.openadsdk.utils.pDU.YFl
        public void YFl(C6855Sg c6855Sg) {
            C6577tN c6577tN;
            if (!c6855Sg.AlY() || (c6577tN = this.YFl.get()) == null) {
                return;
            }
            c6577tN.YFl(c6855Sg);
            if (c6855Sg.m59794Sg() != null) {
                c6577tN.YFl(c6855Sg.YFl());
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.tN$YFl */
    /* JADX INFO: loaded from: classes5.dex */
    public class YFl implements C6579vc.AlY {
        WeakReference<Activity> YFl;

        YFl(Activity activity) {
            this.YFl = new WeakReference<>(activity);
        }

        @Override // com.bytedance.sdk.openadsdk.component.C6579vc.AlY
        public void YFl(Bitmap bitmap) {
            if (this.YFl.get() == null || this.YFl.get().isFinishing()) {
                return;
            }
            C6577tN.this.YFl(bitmap);
        }
    }

    public C6577tN(Activity activity, Wwa wwa, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.YFl yFl, int i3, boolean z2, com.bytedance.sdk.openadsdk.component.qsH.YFl yFl2) {
        this.YFl = activity;
        this.f66019Sg = wwa;
        this.AlY = frameLayout;
        this.DSW = i3;
        this.f66026tN = z2;
        this.f66028wN = yFl;
        this.f66027vc = wwa.mo59319kU();
        this.NjR = yFl2;
    }

    private void DSW() {
        if (this.rkt != null) {
            if (this.f66019Sg.mo59314in() != null && !TextUtils.isEmpty(this.f66019Sg.mo59314in().m59502Sg())) {
                this.rkt.setText(this.f66019Sg.mo59314in().m59502Sg());
            } else if (TextUtils.isEmpty(this.f66019Sg.mo59371zG())) {
                this.rkt.setVisibility(8);
            } else {
                this.rkt.setText(this.f66019Sg.mo59371zG());
            }
        }
        if (this.f66023lG != null) {
            if (TextUtils.isEmpty(this.f66019Sg.Hjb())) {
                this.f66023lG.setVisibility(8);
            } else {
                this.f66023lG.setText(this.f66019Sg.Hjb());
            }
        }
        if (this.f66015EH != null && this.f66019Sg.dGX() != null && !TextUtils.isEmpty(this.f66019Sg.dGX().YFl())) {
            C6859tN.YFl().YFl(this.f66019Sg.dGX().YFl(), this.f66019Sg.dGX().m59200Sg(), this.f66019Sg.dGX().m59203tN(), this.f66015EH, this.f66019Sg);
        }
        this.f66028wN.mo58108tN();
    }

    /* JADX INFO: renamed from: Sg */
    private void m58614Sg(int i3) {
        C6957GS.YFl((View) this.qsH, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                this.pDU.setImageDrawable(new BitmapDrawable(C6707lG.YFl().getResources(), bitmap));
            } catch (Throwable unused) {
                YoT.YFl("AppOpenAdNativeManager", "open_ad", "bindBackGroundImage error");
            }
        }
    }

    private void qsH() {
        C6709EH c6709eh = this.f66019Sg.mo59284VB().get(0);
        pDU.YFl(new com.bytedance.sdk.openadsdk.p178lG.YFl(c6709eh.YFl(), c6709eh.DSW()), c6709eh.m59200Sg(), c6709eh.m59203tN(), new Sg(this), com.bytedance.sdk.openadsdk.component.DSW.YFl.m58298Sg(TextUtils.isEmpty(c6709eh.DSW()) ? C6136wN.YFl(c6709eh.YFl()) : c6709eh.DSW()).getParent(), 25);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x008f  */
    /* JADX INFO: renamed from: vc */
    private void m58615vc() {
        boolean z2;
        this.aIu.YFl();
        this.f66016GA.setText(this.f66019Sg.mo59325lL());
        if (this.f66019Sg.mo59293Zu()) {
            DSW();
            return;
        }
        if (this.f66026tN) {
            m58614Sg(0);
            YFl(8);
            if (YFl(this.qsH)) {
                this.f66028wN.mo58108tN();
            } else {
                this.f66028wN.AlY();
            }
            C6579vc.YFl(this.f66019Sg, new YFl(this.YFl), 25);
        } else {
            m58614Sg(8);
            YFl(0);
            qsH();
            this.f66028wN.mo58108tN();
        }
        boolean z3 = true;
        if (this.f66021bZ == null) {
            z2 = false;
        } else {
            if (!TextUtils.isEmpty(this.f66019Sg.mo59371zG())) {
                this.f66021bZ.setText(this.f66019Sg.mo59371zG());
            } else if (this.f66019Sg.mo59314in() != null) {
                this.f66021bZ.setText(this.f66019Sg.mo59314in().m59502Sg());
            } else {
                z2 = false;
            }
            z2 = true;
        }
        if (this.UZM != null) {
            C6859tN.YFl().YFl(this.f66019Sg.dGX(), this.UZM, this.f66019Sg);
        }
        rkt rktVar = this.f66020YI;
        if (rktVar != null) {
            C6957GS.YFl((TextView) null, rktVar, this.f66019Sg);
            if (this.f66019Sg.mo59314in() == null || this.f66019Sg.mo59314in().AlY() < 0.0d) {
                this.f66020YI.setVisibility(8);
                z3 = z2;
            }
        } else {
            z3 = z2;
        }
        View view = this.f66017Ga;
        if (view != null) {
            view.setVisibility(z3 ? 0 : 8);
        }
    }

    public int AlY() {
        return -1;
    }

    /* JADX INFO: renamed from: Sg */
    public void mo58311Sg() {
        if (this.f66019Sg.mo59290ZS()) {
            this.f66028wN.mo58108tN();
        } else {
            m58615vc();
        }
    }

    public JSONObject YFl(JSONObject jSONObject) {
        return null;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void YFl() {
        this.YoT.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.tN.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    C6577tN c6577tN = C6577tN.this;
                    TTWebsiteActivity.YFl(c6577tN.YFl, c6577tN.f66019Sg, "open_ad");
                } catch (Throwable th) {
                    YoT.YFl("AppOpenAdNativeManager", th.getMessage());
                }
            }
        });
        this.wXo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.tN.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.bytedance.sdk.openadsdk.component.YFl yFl = C6577tN.this.f66028wN;
                if (yFl != null) {
                    yFl.mo58107Sg(view);
                }
            }
        });
        this.f66018Ne.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.tN.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.bytedance.sdk.openadsdk.component.YFl yFl = C6577tN.this.f66028wN;
                if (yFl != null) {
                    yFl.YFl(view);
                }
            }
        });
        if (this.f66019Sg.mo59290ZS()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.YFl.YFl YFl2 = C6479Sg.YFl(this.f66019Sg, this.YFl, this.NjR);
        YFl2.YFl(new C6639Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.component.tN.5
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg.YFl
            public void YFl(View view, int i3) {
                C6577tN.this.f66028wN.mo58109wN();
            }
        });
        YFl2.YFl(this.VOe);
        if (this.f66019Sg.YoT() == 1) {
            this.f66024nc.setOnClickListener(YFl2);
            this.f66024nc.setOnTouchListener(YFl2);
        }
        this.f66016GA.setOnClickListener(YFl2);
        this.f66016GA.setOnTouchListener(YFl2);
    }

    public void YFl(float f3, float f4) {
        this.f66025qO = f3;
        this.Wwa = f4;
    }

    void YFl(int i3) {
        C6957GS.YFl((View) this.f66022eT, i3);
    }

    public void YFl(int i3, int i4, boolean z2) {
        com.bytedance.sdk.openadsdk.core.p176wN.AlY alY = this.f66018Ne;
        if (alY == null) {
            return;
        }
        int i5 = z2 ? 0 : 8;
        if (alY.getVisibility() != i5) {
            this.f66018Ne.setVisibility(i5);
        }
    }

    public void YFl(ViewGroup viewGroup) {
        AbstractC6474tN alY = new com.bytedance.sdk.openadsdk.component.NjR.AlY(this.YFl);
        int iMo59245GA = this.f66019Sg.mo59245GA();
        if (iMo59245GA == 5) {
            alY = new C6475vc(this.YFl);
        } else if (iMo59245GA == 4) {
            alY = new C6476wN(this.YFl, this.f66019Sg);
        }
        this.f66024nc = alY;
        viewGroup.addView(alY);
        this.pDU = alY.getBackImage();
        this.qsH = alY.getVideoContainer();
        this.f66022eT = alY.getImageView();
        this.f66016GA = alY.getClickButton();
        this.YoT = alY.getAdLogo();
        this.f66021bZ = alY.getAdTitleTextView();
        this.UZM = alY.getAdIconView();
        this.f66020YI = alY.getScoreBar();
        this.f66017Ga = alY.getOverlayLayout();
        if (this.f66019Sg.mo59293Zu()) {
            this.f66015EH = alY.getIconOnlyView();
            this.rkt = alY.getTitle();
            this.f66023lG = alY.getContent();
        }
        if (alY.getDspAdChoice() != null) {
            alY.getDspAdChoice().YFl(14, this.f66019Sg);
        }
        if (!this.f66019Sg.mo59290ZS()) {
            this.aIu.YFl(alY, this.f66019Sg, this.f66025qO, this.Wwa, this.f66026tN);
        }
        this.wXo = alY.getTopDisLike();
        this.f66018Ne = alY.getTopSkip();
        if (alY instanceof C6476wN) {
            ((C6476wN) alY).setRenderListener(new C6476wN.YFl() { // from class: com.bytedance.sdk.openadsdk.component.tN.1
                @Override // com.bytedance.sdk.openadsdk.component.NjR.C6476wN.YFl
                public void YFl(View view, int i3) {
                    C6577tN.this.f66028wN.mo58109wN();
                }
            });
        }
    }

    void YFl(C6855Sg c6855Sg) {
        if (c6855Sg.m59794Sg() != null) {
            this.f66022eT.setImageBitmap(c6855Sg.m59794Sg());
            return;
        }
        if (this.f66019Sg.mo59284VB() == null || this.f66019Sg.mo59284VB().get(0) == null) {
            return;
        }
        Drawable drawableYFl = pDU.YFl(c6855Sg.m59795tN(), this.f66019Sg.mo59284VB().get(0).m59200Sg());
        this.f66022eT.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.f66022eT.setImageDrawable(drawableYFl);
    }

    protected boolean YFl(FrameLayout frameLayout) {
        C6481tN c6481tN = new C6481tN(this.YFl);
        this.VOe = c6481tN;
        c6481tN.YFl(frameLayout, this.f66019Sg);
        this.VOe.YFl(this.f66028wN);
        try {
            return this.VOe.YFl();
        } catch (Throwable th) {
            YoT.YFl("AppOpenAdNativeManager", "open_ad", "ttAppOpenAd playVideo error: " + th.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: tN */
    public void mo58312tN() {
        C6481tN c6481tN = this.VOe;
        if (c6481tN != null) {
            c6481tN.m58317vc();
        }
    }

    /* JADX INFO: renamed from: wN */
    public C6481tN m58616wN() {
        return this.VOe;
    }
}
