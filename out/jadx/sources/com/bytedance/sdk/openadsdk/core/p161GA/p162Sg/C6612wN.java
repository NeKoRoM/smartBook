package com.bytedance.sdk.openadsdk.core.p161GA.p162Sg;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5493Sg;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5500Sg;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc.AlY;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc.InterfaceC5502Sg;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc.SurfaceHolderCallbackC5503tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc.YFl;
import com.bytedance.sdk.component.p138wN.InterfaceC6197eT;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.NjR.C6277Sg;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.DSW;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.YoT.C6647Sg;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg;
import com.bytedance.sdk.openadsdk.core.p168eT.C6700tN;
import com.bytedance.sdk.openadsdk.core.settings.rkt;
import com.bytedance.sdk.openadsdk.core.widget.C6841qO;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.Sco;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.GA.Sg.wN */
/* JADX INFO: loaded from: classes.dex */
public class C6612wN implements InterfaceC5493Sg<Wwa>, YFl, HandlerC6128bZ.YFl, com.bytedance.sdk.openadsdk.core.p165Sg.YFl.InterfaceC28300YFl, com.bytedance.sdk.openadsdk.core.widget.Wwa.YFl, C6841qO.Sg {
    InterfaceC5502Sg AlY;
    boolean Cfr;
    View DSW;

    /* JADX INFO: renamed from: EH */
    TextView f66176EH;

    /* JADX INFO: renamed from: GA */
    com.bytedance.sdk.openadsdk.core.widget.YFl f66177GA;

    /* JADX INFO: renamed from: GS */
    private C6611vc.YFl f66178GS;

    /* JADX INFO: renamed from: Ga */
    C6841qO f66179Ga;

    /* JADX INFO: renamed from: Ne */
    boolean f66180Ne;
    View NjR;
    boolean Sco;

    /* JADX INFO: renamed from: Sg */
    protected final int f66181Sg;
    Wwa UZM;
    int VOe;
    int Wwa;
    protected final int YFl;

    /* JADX INFO: renamed from: YI */
    Context f66182YI;
    View YoT;
    int aIu;

    /* JADX INFO: renamed from: bZ */
    int f66183bZ;
    YFl dXO;

    /* JADX INFO: renamed from: eT */
    ImageView f66184eT;

    /* JADX INFO: renamed from: hQ */
    InterfaceC6291vc f66185hQ;

    /* JADX INFO: renamed from: lG */
    int f66186lG;

    /* JADX INFO: renamed from: lu */
    private long f66187lu;

    /* JADX INFO: renamed from: mB */
    private final String f66188mB;

    /* JADX INFO: renamed from: mn */
    com.bytedance.sdk.openadsdk.core.p165Sg.YFl f66189mn;

    /* JADX INFO: renamed from: nc */
    View f66190nc;
    TextView pDU;

    /* JADX INFO: renamed from: pq */
    InterfaceC5494tN f66191pq;

    /* JADX INFO: renamed from: qO */
    int f66192qO;
    ImageView qsH;
    TextView rkt;

    /* JADX INFO: renamed from: tN */
    ViewGroup f66193tN;

    /* JADX INFO: renamed from: vc */
    View f66194vc;

    /* JADX INFO: renamed from: wN */
    ImageView f66195wN;
    boolean wXo;

    /* JADX INFO: renamed from: zB */
    com.bytedance.sdk.openadsdk.core.p165Sg.YFl f66196zB;

    public C6612wN(Context context, ViewGroup viewGroup, boolean z2, int i3, Wwa wwa, InterfaceC5494tN interfaceC5494tN) {
        this(context, viewGroup, z2, i3, wwa, interfaceC5494tN, true);
    }

    public C6612wN(Context context, ViewGroup viewGroup, boolean z2, int i3, Wwa wwa, InterfaceC5494tN interfaceC5494tN, boolean z3) {
        this.YFl = 228;
        this.f66181Sg = 160;
        this.wXo = true;
        this.Cfr = true;
        this.Sco = true;
        this.f66188mB = Build.MODEL;
        if (this instanceof AlY) {
            return;
        }
        this.f66182YI = C6707lG.YFl().getApplicationContext();
        AlY(z3);
        this.f66193tN = viewGroup;
        this.wXo = z2;
        this.f66183bZ = i3;
        this.f66191pq = interfaceC5494tN;
        this.UZM = wwa;
        AlY(8);
        YFl(context, this.f66193tN);
        AlY();
        YoT();
    }

    private boolean UZM() {
        return Wwa.m59383wN(this.UZM) && (!C6700tN.YFl(this.UZM.UZM()) ? this.UZM.mo59327lu() == null : this.UZM.mo59280UI() == null) && this.UZM.mo59295bZ() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(final int i3, final String str, final Wwa wwa) {
        C6247tN.YFl(new qsH("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.wN.7
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", i3);
                    jSONObject.put("description", i3 + StringUtils.PROCESS_POSTFIX_DELIMITER + str);
                    jSONObject.put("url", C6612wN.this.UZM.dGX().YFl());
                } catch (Throwable unused) {
                }
                C6247tN.m57909Sg(C6612wN.this.UZM, C6612wN.this.UZM != null ? Sco.m60123tN(wwa.mo59283Uv()) : null, "load_vast_icon_fail", jSONObject);
            }
        });
    }

    /* JADX INFO: renamed from: vc */
    private void m58854vc(int i3) {
        C6957GS.YFl(this.YoT, i3);
    }

    /* JADX INFO: renamed from: wN */
    private int m58855wN(int i3) {
        if (this.f66192qO <= 0 || this.aIu <= 0) {
            return 0;
        }
        int iM60090tN = C6957GS.m60090tN(this.f66182YI, 228.0f);
        int iM60090tN2 = C6957GS.m60090tN(this.f66182YI, 160.0f);
        int i4 = (int) (this.aIu * ((i3 * 1.0f) / this.f66192qO));
        if (i4 > iM60090tN) {
            return iM60090tN;
        }
        return i4 < iM60090tN2 ? iM60090tN2 : i4;
    }

    void AlY() {
        this.AlY.mo55767a(this);
        this.f66195wN.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.wN.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C6612wN.this.rkt()) {
                    TextView textView = C6612wN.this.rkt;
                    if (textView == null || textView.getVisibility() != 0) {
                        C6612wN c6612wN = C6612wN.this;
                        c6612wN.dXO.YFl(c6612wN, view);
                    }
                }
            }
        });
    }

    public void AlY(int i3) {
        this.VOe = i3;
        C6957GS.YFl((View) this.f66193tN, i3);
    }

    public void AlY(boolean z2) {
        this.Cfr = z2;
        if (z2) {
            com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl = this.f66189mn;
            if (yFl != null) {
                yFl.YFl(true);
            }
            com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl2 = this.f66196zB;
            if (yFl2 != null) {
                yFl2.YFl(true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl3 = this.f66189mn;
        if (yFl3 != null) {
            yFl3.YFl(false);
        }
        com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl4 = this.f66196zB;
        if (yFl4 != null) {
            yFl4.YFl(false);
        }
    }

    public void DSW() {
        Wwa wwa;
        C6957GS.m60095vc(this.f66194vc);
        C6957GS.m60095vc(this.DSW);
        if (this.qsH != null && (wwa = this.UZM) != null && wwa.BPI() != null && this.UZM.BPI().m55743x() != null) {
            C6957GS.m60095vc(this.qsH);
            C6859tN.YFl().YFl(this.UZM.BPI().m55743x(), this.UZM.BPI().m55710E(), this.UZM.BPI().m55730k(), this.qsH, this.UZM);
        }
        if (this.f66195wN.getVisibility() == 0) {
            C6957GS.YFl((View) this.f66195wN, 8);
        }
    }

    /* JADX INFO: renamed from: EH */
    public void m58856EH() {
        C6841qO c6841qO = this.f66179Ga;
        if (c6841qO != null) {
            c6841qO.YFl(false);
        }
    }

    /* JADX INFO: renamed from: GA */
    public InterfaceC5502Sg m58857GA() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: Ne */
    public boolean m58858Ne() {
        return this.f66180Ne;
    }

    public void NjR() {
        AlY(8);
        if (m58861bZ()) {
            this.AlY.setVisibility(8);
        }
        ImageView imageView = this.qsH;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        AlY(8);
        C6957GS.YFl(this.f66190nc, 8);
        C6957GS.YFl((View) this.f66184eT, 8);
        C6957GS.YFl(this.YoT, 8);
        C6957GS.YFl((View) this.f66177GA, 8);
        C6957GS.YFl((View) this.pDU, 8);
        C6957GS.YFl((View) this.f66176EH, 8);
        C6841qO c6841qO = this.f66179Ga;
        if (c6841qO != null) {
            c6841qO.YFl(true);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5493Sg
    /* JADX INFO: renamed from: Sg */
    public void mo55656Sg() {
        C6957GS.m60097wN(this.f66194vc);
        C6957GS.m60097wN(this.DSW);
        ImageView imageView = this.qsH;
        if (imageView != null) {
            C6957GS.m60097wN(imageView);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m58859Sg(int i3, int i4) {
        ViewGroup.LayoutParams layoutParams = this.f66193tN.getLayoutParams();
        if (i3 == -1 || i3 == -2 || i3 > 0) {
            layoutParams.width = i3;
        }
        if (i4 == -1 || i4 == -2 || i4 > 0) {
            layoutParams.height = i4;
        }
        this.f66193tN.setLayoutParams(layoutParams);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo55768Sg(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.AlY.getHolder()) {
            return;
        }
        this.f66180Ne = false;
        if (rkt()) {
            this.dXO.mo58763Sg(this, surfaceHolder);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void mo58753Sg(@Nullable ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: Sg */
    public void mo58754Sg(boolean z2) {
    }

    /* JADX INFO: renamed from: Sg */
    public void m58860Sg(boolean z2, boolean z3) {
        ImageView imageView = this.f66195wN;
        if (imageView != null) {
            if (z2) {
                imageView.setImageDrawable(com.bytedance.sdk.openadsdk.utils.qsH.YFl(this.f66182YI, "tt_play_movebar_textpage"));
            } else {
                imageView.setImageDrawable(com.bytedance.sdk.openadsdk.utils.qsH.YFl(this.f66182YI, "tt_stop_movebar_textpage"));
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    public boolean mo58755Sg(int i3) {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.Wwa.YFl
    public boolean VOe() {
        C6841qO c6841qO = this.f66179Ga;
        return c6841qO != null && c6841qO.YFl();
    }

    @TargetApi(14)
    public void Wwa() {
        C6957GS.YFl((View) this.f66193tN, 0);
        InterfaceC5502Sg interfaceC5502Sg = this.AlY;
        if (interfaceC5502Sg != null) {
            C6957GS.YFl(interfaceC5502Sg.getView(), 0);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5493Sg
    public void YFl() {
        YFl(false, this.wXo);
        m58863qO();
    }

    public void YFl(int i3) {
    }

    public void YFl(int i3, int i4) {
        if (i3 == -1) {
            i3 = C6957GS.m60089tN(this.f66182YI);
        }
        if (i3 <= 0) {
            return;
        }
        this.f66186lG = i3;
        if (wXo() || mo58757nc() || (this.f66183bZ & 8) == 8) {
            this.Wwa = i4;
        } else {
            this.Wwa = m58855wN(i3);
        }
        m58859Sg(this.f66186lG, this.Wwa);
    }

    public void YFl(long j3) {
    }

    public void YFl(long j3, long j4) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.ViewGroup, android.widget.RelativeLayout] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.View, com.bykv.vk.openvk.YFl.YFl.YFl.vc.Sg] */
    void YFl(Context context, View view) {
        System.currentTimeMillis();
        Wwa wwa = this.UZM;
        if ((wwa == null || ((!wwa.Xrd() && !this.UZM.mo59310hf()) || rkt.JwO().mo59635PT())) && view != null) {
            view.setKeepScreenOn(true);
        }
        InterfaceC5494tN interfaceC5494tN = this.f66191pq;
        ?? surfaceHolderCallbackC5503tN = (interfaceC5494tN == null || !interfaceC5494tN.mo55666lG()) ? new SurfaceHolderCallbackC5503tN(this.f66182YI) : new AlY(this.f66182YI);
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout) view).addView(surfaceHolderCallbackC5503tN, 0, layoutParams);
        }
        C6957GS.YFl((View) surfaceHolderCallbackC5503tN, 8);
        this.AlY = surfaceHolderCallbackC5503tN;
        this.f66195wN = (ImageView) view.findViewById(C6956GA.f67451Lx);
        this.f66194vc = view.findViewById(C6956GA.f67503qf);
        this.DSW = view.findViewById(C6956GA.f67476ep);
        this.qsH = (ImageView) view.findViewById(C6956GA.HVP);
        this.NjR = view.findViewById(C6956GA.f67500pm);
        System.currentTimeMillis();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc.YFl
    public void YFl(SurfaceTexture surfaceTexture, int i3, int i4) {
        this.f66180Ne = true;
        if (rkt()) {
            this.dXO.YFl(this, surfaceTexture);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5493Sg
    public void YFl(Drawable drawable) {
        ViewGroup viewGroup = this.f66193tN;
        if (viewGroup != null) {
            viewGroup.setBackgroundDrawable(drawable);
        }
    }

    public void YFl(Message message) {
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc.YFl
    public void YFl(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.AlY.getHolder()) {
            return;
        }
        this.f66180Ne = true;
        if (rkt()) {
            this.dXO.YFl(this, surfaceHolder);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc.YFl
    public void YFl(SurfaceHolder surfaceHolder, int i3, int i4, int i5) {
        if (surfaceHolder != this.AlY.getHolder()) {
            return;
        }
        rkt();
    }

    void YFl(View view, Context context) {
        View view2;
        if (view == null || context == null || (view2 = this.NjR) == null || view2.getParent() == null || this.f66190nc != null) {
            return;
        }
        this.f66190nc = this.NjR;
        this.f66184eT = (ImageView) view.findViewById(C6956GA.JwO);
        this.YoT = view.findViewById(C6956GA.wqc);
        this.f66177GA = (com.bytedance.sdk.openadsdk.core.widget.YFl) view.findViewById(C6956GA.f67466ZU);
        this.pDU = (TextView) view.findViewById(C6956GA.BPI);
        this.f66176EH = (TextView) view.findViewById(C6956GA.f67513zG);
        this.rkt = (TextView) view.findViewById(C6956GA.f67487ko);
    }

    public void YFl(View view, boolean z2) {
    }

    public void YFl(@Nullable ViewGroup viewGroup) {
    }

    public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.YFl yFl) {
        if (yFl instanceof YFl) {
            this.dXO = (YFl) yFl;
            pDU();
        }
    }

    public void YFl(PAGNativeAd pAGNativeAd) {
        com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl = this.f66189mn;
        if (yFl != null) {
            yFl.YFl(pAGNativeAd);
        }
        com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl2 = this.f66196zB;
        if (yFl2 != null) {
            yFl2.YFl(pAGNativeAd);
        }
    }

    public void YFl(C6611vc.YFl yFl) {
        this.f66178GS = yFl;
    }

    /* JADX WARN: Code duplicated, block: B:94:0x021a  */
    @SuppressLint({"ClickableViewAccessibility"})
    public void YFl(final Wwa wwa, WeakReference<Context> weakReference, boolean z2) {
        String strMo59302dd;
        Wwa wwa2;
        Wwa wwa3;
        if (wwa == null) {
            return;
        }
        YFl(false, this.wXo);
        YFl(this.f66193tN, C6707lG.YFl());
        View view = this.f66190nc;
        if (view != null) {
            C6957GS.YFl(view, 0);
        }
        ImageView imageView = this.f66184eT;
        if (imageView != null) {
            C6957GS.YFl((View) imageView, 0);
        }
        C6957GS.YFl(this.YoT, 0);
        if (this.f66184eT != null && (wwa3 = this.UZM) != null && wwa3.BPI() != null && this.UZM.BPI().m55743x() != null) {
            C6859tN.YFl().YFl(this.UZM.BPI().m55743x(), this.UZM.BPI().m55710E(), this.UZM.BPI().m55730k(), this.f66184eT, wwa);
        }
        if (!TextUtils.isEmpty(wwa.mo59371zG())) {
            strMo59302dd = wwa.mo59371zG();
        } else if (TextUtils.isEmpty(wwa.Hjb())) {
            strMo59302dd = !TextUtils.isEmpty(wwa.mo59302dd()) ? wwa.mo59302dd() : "";
        } else {
            strMo59302dd = wwa.Hjb();
        }
        if (this.f66177GA != null && (wwa2 = this.UZM) != null && wwa2.dGX() != null && this.UZM.dGX().YFl() != null) {
            C6957GS.YFl((View) this.f66177GA, 0);
            C6957GS.YFl((View) this.pDU, 4);
            Wwa wwa4 = this.UZM;
            if (wwa4 == null || !wwa4.mo59368yn()) {
                C6859tN.YFl().YFl(this.UZM.dGX(), this.f66177GA, wwa);
            } else {
                com.bytedance.sdk.openadsdk.NjR.AlY.YFl(this.UZM.dGX()).mo57738tN(2).YFl(new C6277Sg(wwa, this.UZM.dGX().YFl(), new com.bytedance.sdk.component.p138wN.rkt<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.wN.5
                    @Override // com.bytedance.sdk.component.p138wN.rkt
                    public void YFl(int i3, String str, @Nullable Throwable th) {
                        C6612wN.this.YFl(i3, str, wwa);
                    }

                    @Override // com.bytedance.sdk.component.p138wN.rkt
                    public void YFl(InterfaceC6197eT<Bitmap> interfaceC6197eT) {
                        if (interfaceC6197eT == null || interfaceC6197eT.mo57732Sg() == null) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.core.widget.YFl yFl = C6612wN.this.f66177GA;
                        if (yFl != null) {
                            yFl.setImageBitmap(interfaceC6197eT.mo57732Sg());
                        }
                        C6247tN.m57909Sg(C6612wN.this.UZM, C6612wN.this.UZM != null ? Sco.m60123tN(wwa.mo59283Uv()) : null, "load_vast_icon_success", (JSONObject) null);
                    }
                }));
                if (this.UZM.mo59235Af() != null && this.UZM.mo59235Af().m59010Sg() != null) {
                    this.UZM.mo59235Af().m59010Sg().m59033Sg(0L);
                }
            }
            Wwa wwa5 = this.UZM;
            if (wwa5 != null && wwa5.mo59368yn()) {
                try {
                    this.f66177GA.setTag(570425345, "VAST_ICON");
                } catch (Throwable unused) {
                }
            }
            Wwa wwa6 = this.UZM;
            if (wwa6 != null && wwa6.mo59235Af() != null && this.UZM.mo59235Af().m59010Sg() != null) {
                final C6647Sg c6647SgM59010Sg = this.UZM.mo59235Af().m59010Sg();
                com.bytedance.sdk.openadsdk.core.widget.YFl yFl = this.f66177GA;
                if (yFl != null) {
                    yFl.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.wN.6
                        @Override // java.lang.Runnable
                        public void run() {
                            C6647Sg c6647Sg;
                            com.bytedance.sdk.openadsdk.core.widget.YFl yFl2 = C6612wN.this.f66177GA;
                            if (yFl2 == null || !yFl2.isShown() || (c6647Sg = c6647SgM59010Sg) == null) {
                                return;
                            }
                            c6647Sg.m59033Sg(C6612wN.this.getVideoProgress());
                        }
                    });
                }
            }
            if (UZM()) {
                this.f66177GA.setOnClickListener(this.f66196zB);
                this.f66177GA.setOnTouchListener(this.f66196zB);
            } else {
                this.f66177GA.setOnClickListener(this.f66189mn);
                this.f66177GA.setOnTouchListener(this.f66189mn);
            }
        } else if (!TextUtils.isEmpty(strMo59302dd)) {
            C6957GS.YFl((View) this.f66177GA, 4);
            C6957GS.YFl((View) this.pDU, 0);
            TextView textView = this.pDU;
            if (textView != null) {
                textView.setText(strMo59302dd.substring(0, 1));
                if (UZM()) {
                    this.pDU.setOnClickListener(this.f66196zB);
                    this.pDU.setOnTouchListener(this.f66196zB);
                } else {
                    this.pDU.setOnClickListener(this.f66189mn);
                    this.pDU.setOnTouchListener(this.f66189mn);
                }
            }
        }
        if (this.f66176EH != null && !TextUtils.isEmpty(strMo59302dd)) {
            this.f66176EH.setText(strMo59302dd);
            this.f66176EH.setTag(570425345, "VAST_TITLE");
        }
        C6957GS.YFl((View) this.f66176EH, 0);
        C6957GS.YFl((View) this.rkt, 0);
        String strMo59325lL = wwa.mo59325lL();
        if (TextUtils.isEmpty(strMo59325lL)) {
            int iMo59320ko = wwa.mo59320ko();
            if (iMo59320ko == 2 || iMo59320ko == 3) {
                strMo59325lL = C6133qO.YFl(this.f66182YI, "tt_video_mobile_go_detail");
            } else if (iMo59320ko == 4) {
                strMo59325lL = C6133qO.YFl(this.f66182YI, "tt_video_download_apk");
            } else if (iMo59320ko == 5) {
                strMo59325lL = C6133qO.YFl(this.f66182YI, "tt_video_dial_phone");
            } else if (iMo59320ko != 8) {
                strMo59325lL = C6133qO.YFl(this.f66182YI, "tt_video_mobile_go_detail");
            } else {
                strMo59325lL = C6133qO.YFl(this.f66182YI, "tt_video_mobile_go_detail");
            }
        }
        TextView textView2 = this.rkt;
        if (textView2 != null) {
            textView2.setText(strMo59325lL);
            this.rkt.setOnClickListener(this.f66189mn);
            this.rkt.setOnTouchListener(this.f66189mn);
        }
        if (this.Sco) {
            return;
        }
        m58854vc(4);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5493Sg
    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ void YFl(Object obj, WeakReference weakReference, boolean z2) {
        YFl((Wwa) obj, (WeakReference<Context>) weakReference, z2);
    }

    public void YFl(String str) {
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5493Sg
    public void YFl(boolean z2) {
        this.Sco = z2;
    }

    public void YFl(boolean z2, boolean z3) {
        C6957GS.YFl((View) this.f66195wN, 8);
    }

    public void YFl(boolean z2, boolean z3, boolean z4) {
        C6957GS.YFl((View) this.f66195wN, (!z2 || this.f66194vc.getVisibility() == 0) ? 8 : 0);
    }

    public boolean YFl(int i3, C5500Sg c5500Sg, boolean z2) {
        C6841qO c6841qO = this.f66179Ga;
        return c6841qO == null || c6841qO.YFl(i3, c5500Sg, z2);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc.YFl
    public boolean YFl(SurfaceTexture surfaceTexture) {
        this.f66180Ne = false;
        if (!rkt()) {
            return true;
        }
        this.dXO.mo58762Sg(this, surfaceTexture);
        return true;
    }

    void YoT() {
        String str;
        int i3;
        com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl;
        String str2 = this.Cfr ? "embeded_ad" : "embeded_ad_landingpage";
        if (this.UZM.TMt()) {
            str = "rewarded_video";
            i3 = 7;
        } else if (this.UZM.mo59315iv()) {
            str = "fullscreen_interstitial_ad";
            i3 = 5;
        } else if (this.UZM.mo59310hf()) {
            str = "banner_ad";
            i3 = 2;
        } else {
            str = str2;
            i3 = 1;
        }
        if (this.UZM.mo59320ko() == 4) {
            this.f66185hQ = DSW.YFl(this.f66182YI, this.UZM, str);
        }
        com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl2 = new com.bytedance.sdk.openadsdk.core.p165Sg.YFl(this.f66182YI, this.UZM, str, i3);
        this.f66189mn = yFl2;
        yFl2.YFl(this);
        this.f66189mn.m58964Sg(true);
        if (this.Cfr) {
            this.f66189mn.YFl(true);
        } else {
            this.f66189mn.YFl(false);
            this.f66189mn.m58965tN(true);
        }
        this.f66189mn.YFl(this.f66191pq);
        this.f66189mn.AlY(true);
        this.f66189mn.YFl(new C6639Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.wN.1
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg.YFl
            public void YFl(View view, int i4) {
                if (C6612wN.this.f66178GS != null) {
                    C6612wN.this.f66178GS.YFl(view, i4);
                }
            }
        });
        InterfaceC6291vc interfaceC6291vc = this.f66185hQ;
        if (interfaceC6291vc != null && (yFl = this.f66189mn) != null) {
            yFl.YFl(interfaceC6291vc);
        }
        if (UZM()) {
            com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl3 = new com.bytedance.sdk.openadsdk.core.p165Sg.YFl(this.f66182YI, this.UZM, str, i3) { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.wN.2
                @Override // com.bytedance.sdk.openadsdk.core.p165Sg.YFl
                /* JADX INFO: renamed from: Sg */
                public boolean mo58867Sg() {
                    C6841qO c6841qO = C6612wN.this.f66179Ga;
                    boolean zYFl = c6841qO != null ? c6841qO.YFl() : false;
                    C6612wN.this.f66195wN.getVisibility();
                    return zYFl || C6612wN.this.f66195wN.getVisibility() == 0;
                }

                @Override // com.bytedance.sdk.openadsdk.core.p165Sg.YFl
                /* JADX INFO: renamed from: tN */
                public boolean mo58868tN() {
                    View view = C6612wN.this.f66190nc;
                    if (view != null && view.getVisibility() == 0) {
                        return true;
                    }
                    View view2 = C6612wN.this.YoT;
                    if (view2 != null && view2.getVisibility() == 0) {
                        return true;
                    }
                    com.bytedance.sdk.openadsdk.core.widget.YFl yFl4 = C6612wN.this.f66177GA;
                    if (yFl4 != null && yFl4.getVisibility() == 0) {
                        return true;
                    }
                    TextView textView = C6612wN.this.pDU;
                    return textView != null && textView.getVisibility() == 0;
                }
            };
            this.f66196zB = yFl3;
            yFl3.YFl(new C6639Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.wN.3
                @Override // com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg.YFl
                public void YFl(View view, int i4) {
                    if (C6612wN.this.f66178GS != null) {
                        C6612wN.this.f66178GS.YFl(view, i4);
                    }
                }
            });
            this.f66196zB.m58964Sg(true);
            this.f66196zB.YFl(this.Cfr);
            this.f66196zB.YFl(this.f66191pq);
            this.f66196zB.AlY(true);
            InterfaceC6291vc interfaceC6291vc2 = this.f66185hQ;
            if (interfaceC6291vc2 != null) {
                this.f66196zB.YFl(interfaceC6291vc2);
            }
            this.f66196zB.YFl(this);
        }
    }

    public void aIu() {
        ImageView imageView = this.f66184eT;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        com.bytedance.sdk.openadsdk.core.widget.YFl yFl = this.f66177GA;
        if (yFl != null) {
            yFl.setImageBitmap(null);
        }
    }

    /* JADX INFO: renamed from: bZ */
    boolean m58861bZ() {
        return (this.f66183bZ & 4) != 4 || this.wXo;
    }

    /* JADX INFO: renamed from: eT */
    public void mo58756eT() {
        YFl(true, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p165Sg.YFl.InterfaceC28300YFl
    public long getVideoProgress() {
        if (this.f66187lu <= 0) {
            Wwa wwa = this.UZM;
            if (wwa != null && wwa.BPI() != null) {
                this.f66187lu = (long) (this.UZM.BPI().m55713H() * 1000.0d);
            }
            InterfaceC5494tN interfaceC5494tN = this.f66191pq;
            if (interfaceC5494tN != null) {
                this.f66187lu = interfaceC5494tN.qsH();
            }
        }
        return this.f66187lu;
    }

    /* JADX INFO: renamed from: lG */
    public void m58862lG() {
        C6957GS.m60095vc(this.f66194vc);
        C6957GS.m60095vc(this.DSW);
        if (this.f66195wN.getVisibility() == 0) {
            C6957GS.YFl((View) this.f66195wN, 8);
        }
    }

    /* JADX INFO: renamed from: nc */
    public boolean mo58757nc() {
        return false;
    }

    void pDU() {
        if (this.dXO == null || this.f66179Ga != null) {
            return;
        }
        System.currentTimeMillis();
        C6841qO c6841qO = new C6841qO();
        this.f66179Ga = c6841qO;
        c6841qO.YFl(this.f66182YI, this.f66193tN);
        this.f66179Ga.YFl(this.dXO, this);
        System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: qO */
    void m58863qO() {
        try {
            C6957GS.YFl(this.f66190nc, 8);
            C6957GS.YFl((View) this.f66184eT, 8);
            C6957GS.YFl(this.YoT, 8);
            C6957GS.YFl((View) this.f66177GA, 8);
            C6957GS.YFl((View) this.pDU, 8);
            C6957GS.YFl((View) this.f66176EH, 8);
            C6957GS.YFl((View) this.rkt, 8);
        } catch (Exception unused) {
        }
    }

    public void qsH() {
        C6957GS.m60097wN(this.f66194vc);
    }

    boolean rkt() {
        if (this.dXO != null) {
            return true;
        }
        YoT.YFl("NewLiveViewLayout", "callback is null");
        return false;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5493Sg
    /* JADX INFO: renamed from: tN */
    public View mo55657tN() {
        return this.f66193tN;
    }

    /* JADX INFO: renamed from: tN */
    public void m58864tN(int i3) {
        C6957GS.YFl((View) this.f66193tN, 0);
        InterfaceC5502Sg interfaceC5502Sg = this.AlY;
        if (interfaceC5502Sg != null) {
            interfaceC5502Sg.setVisibility(i3);
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m58865tN(int i3, int i4) {
        this.f66192qO = i3;
        this.aIu = i4;
    }

    /* JADX INFO: renamed from: tN */
    public void m58866tN(@Nullable ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.f66193tN.getParent() == null) {
            viewGroup.addView(this.f66193tN);
        }
        AlY(0);
    }

    /* JADX INFO: renamed from: tN */
    public void mo58758tN(boolean z2) {
    }

    /* JADX INFO: renamed from: vc */
    public void mo58759vc() {
    }

    /* JADX INFO: renamed from: wN */
    public void mo58760wN() {
    }

    public boolean wXo() {
        return this.wXo;
    }
}
