package com.bytedance.adsdk.ugeno.p103Sg;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.adsdk.ugeno.AlY.C5841wN;
import com.bytedance.adsdk.ugeno.DSW.C5842Sg;
import com.bytedance.adsdk.ugeno.DSW.C5843tN;
import com.bytedance.adsdk.ugeno.InterfaceC5887tN;
import com.bytedance.adsdk.ugeno.YFl.C5866tN;
import com.bytedance.adsdk.ugeno.YFl.InterfaceC5868wN;
import com.bytedance.adsdk.ugeno.YFl.YFl;
import com.bytedance.adsdk.ugeno.core.C5879nc;
import com.bytedance.adsdk.ugeno.core.C5882wN;
import com.bytedance.adsdk.ugeno.core.DSW;
import com.bytedance.adsdk.ugeno.core.EnumC5878eT;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.core.InterfaceC5870EH;
import com.bytedance.adsdk.ugeno.core.InterfaceC5871GA;
import com.bytedance.adsdk.ugeno.core.InterfaceC5881vc;
import com.bytedance.adsdk.ugeno.core.YoT;
import com.bytedance.adsdk.ugeno.core.p105Sg.AlY;
import com.bytedance.adsdk.ugeno.core.p105Sg.C5873Sg;
import com.bytedance.adsdk.ugeno.core.p105Sg.C5875wN;
import com.bytedance.adsdk.ugeno.core.p105Sg.InterfaceC5874tN;
import com.bytedance.adsdk.ugeno.core.qsH;
import com.bytedance.adsdk.ugeno.p106tN.C5888Sg;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.impl.C23480G2;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.Sg.Sg */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractViewOnTouchListenerC5858Sg<T extends View> implements View.OnTouchListener, YoT.InterfaceC5877Sg, YoT.YFl, InterfaceC5887tN {

    /* JADX INFO: renamed from: Af */
    private GradientDrawable f63507Af;
    protected YoT AfY;
    protected JSONObject AlY;
    protected float BPI;

    /* JADX INFO: renamed from: Bh */
    protected boolean f63508Bh;

    /* JADX INFO: renamed from: Bn */
    protected float f63509Bn;
    protected boolean Cfr;
    protected float Cqy;
    protected YFl<ViewGroup> DSW;
    protected float DjU;
    private boolean EAq;
    private boolean ECi;

    /* JADX INFO: renamed from: EH */
    protected float f63510EH;

    /* JADX INFO: renamed from: GA */
    protected float f63511GA;

    /* JADX INFO: renamed from: GS */
    protected ImageView.ScaleType f63512GS;

    /* JADX INFO: renamed from: Ga */
    protected float f63513Ga;
    private boolean Gmi;
    private boolean Gnp;

    @Deprecated
    private InterfaceC5874tN.YFl HVP;
    protected YFl Hjb;
    private boolean IXB;

    /* JADX INFO: renamed from: JB */
    private boolean f63514JB;
    private C5841wN JGG;

    /* JADX INFO: renamed from: JT */
    private InterfaceC5870EH f63515JT;

    /* JADX INFO: renamed from: Jc */
    protected int f63516Jc;

    @Deprecated
    private C5873Sg JwO;

    /* JADX INFO: renamed from: LL */
    private boolean f63517LL;

    /* JADX INFO: renamed from: Ld */
    protected boolean f63518Ld;

    /* JADX INFO: renamed from: Lx */
    private String f63519Lx;

    /* JADX INFO: renamed from: Ne */
    protected boolean f63520Ne;
    protected qsH NjR;

    /* JADX INFO: renamed from: PT */
    private com.bytedance.adsdk.ugeno.core.YFl f63521PT;

    /* JADX INFO: renamed from: RX */
    protected float f63522RX;
    protected Map<Integer, C5879nc> SVa;
    protected String Sco;

    /* JADX INFO: renamed from: Sg */
    protected Context f63523Sg;

    /* JADX INFO: renamed from: UI */
    protected boolean f63524UI;

    /* JADX INFO: renamed from: UT */
    protected float f63525UT;
    protected float UZM;

    /* JADX INFO: renamed from: Uv */
    private Map<String, com.bytedance.adsdk.ugeno.AlY.p098Sg.YFl> f63526Uv;

    /* JADX INFO: renamed from: VB */
    protected int f63527VB;
    private boolean VJb;
    protected boolean VOe;
    protected float Vmj;
    protected float Wwa;
    private boolean YFl;

    /* JADX INFO: renamed from: YI */
    protected float f63528YI;

    /* JADX INFO: renamed from: YP */
    protected float f63529YP;
    protected String YoT;
    protected float ZLB;

    /* JADX INFO: renamed from: ZS */
    private String f63530ZS;

    /* JADX INFO: renamed from: ZU */
    protected float f63531ZU;
    protected boolean aIu;
    private boolean agS;

    /* JADX INFO: renamed from: bZ */
    protected float f63532bZ;
    private boolean dBO;
    protected boolean dGX;

    /* JADX INFO: renamed from: dU */
    private boolean f63533dU;
    protected float dXO;

    /* JADX INFO: renamed from: dc */
    private boolean f63534dc;

    /* JADX INFO: renamed from: dd */
    protected float f63535dd;

    /* JADX INFO: renamed from: eT */
    protected String f63536eT;

    /* JADX INFO: renamed from: ep */
    private DSW f63537ep;
    protected float fIu;

    /* JADX INFO: renamed from: hQ */
    protected boolean f63538hQ;

    /* JADX INFO: renamed from: iY */
    protected boolean f63539iY;

    /* JADX INFO: renamed from: ib */
    protected ViewGroup.LayoutParams f63540ib;

    /* JADX INFO: renamed from: in */
    protected float f63541in;

    /* JADX INFO: renamed from: jz */
    protected com.bytedance.adsdk.ugeno.DSW.YFl.C28261YFl f63542jz;

    /* JADX INFO: renamed from: kA */
    protected InterfaceC5871GA f63543kA;

    /* JADX INFO: renamed from: ko */
    protected float f63544ko;

    /* JADX INFO: renamed from: lG */
    protected float f63545lG;

    /* JADX INFO: renamed from: lL */
    protected float f63546lL;

    /* JADX INFO: renamed from: lu */
    protected float f63547lu;

    /* JADX INFO: renamed from: mB */
    protected boolean f63548mB;

    /* JADX INFO: renamed from: mn */
    protected boolean f63549mn;

    /* JADX INFO: renamed from: nc */
    protected boolean f63550nc;

    /* JADX INFO: renamed from: ni */
    private boolean f63551ni;

    /* JADX INFO: renamed from: oa */
    private float f63552oa;
    protected float pDU;

    /* JADX INFO: renamed from: pm */
    @Deprecated
    private C5875wN f63553pm;

    /* JADX INFO: renamed from: pq */
    protected boolean f63554pq;

    /* JADX INFO: renamed from: qO */
    protected float f63555qO;

    /* JADX INFO: renamed from: qf */
    @Deprecated
    private AlY f63556qf;
    protected boolean qjy;
    protected C5882wN.YFl qsH;

    /* JADX INFO: renamed from: rE */
    protected InterfaceC5881vc f63557rE;
    protected float rkt;
    private boolean rog;

    /* JADX INFO: renamed from: tN */
    protected JSONObject f63558tN;

    /* JADX INFO: renamed from: tQ */
    protected boolean f63559tQ;
    private JSONObject toy;
    protected float uGS;

    /* JADX INFO: renamed from: vc */
    protected YFl<ViewGroup> f63560vc;

    /* JADX INFO: renamed from: wN */
    protected T f63561wN;
    protected boolean wXo;

    @Deprecated
    private com.bytedance.adsdk.ugeno.core.p105Sg.YFl wqc;

    /* JADX INFO: renamed from: ww */
    private boolean f63562ww;

    /* JADX INFO: renamed from: xg */
    private boolean f63563xg;

    /* JADX INFO: renamed from: yn */
    private boolean f63564yn;

    /* JADX INFO: renamed from: zB */
    protected int f63565zB;

    /* JADX INFO: renamed from: zG */
    protected float f63566zG;

    /* JADX INFO: renamed from: zl */
    private boolean f63567zl;

    /* JADX INFO: renamed from: zz */
    protected float f63568zz;

    public AbstractViewOnTouchListenerC5858Sg(Context context) {
        this(context, null);
    }

    public AbstractViewOnTouchListenerC5858Sg(Context context, YFl<ViewGroup> yFl) {
        this.f63511GA = -2.0f;
        this.pDU = -2.0f;
        this.f63516Jc = 0;
        this.f63559tQ = true;
        this.f63535dd = 0.0f;
        this.f63546lL = 0.0f;
        this.f63568zz = 0.0f;
        this.Vmj = 1.0f;
        this.f63541in = 1.0f;
        this.f63509Bn = 1.0f;
        this.uGS = 0.0f;
        this.ZLB = 0.0f;
        this.f63525UT = 0.0f;
        this.DjU = 0.0f;
        this.f63529YP = 1.0f;
        this.f63563xg = true;
        this.f63517LL = true;
        this.f63562ww = false;
        this.f63514JB = false;
        this.f63552oa = 12.0f;
        this.f63523Sg = context;
        this.f63560vc = yFl;
        this.SVa = new HashMap();
        this.f63507Af = new GradientDrawable();
        this.f63561wN = (T) AlY();
        this.f63526Uv = new HashMap();
    }

    private void BPI() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f63536eT);
        sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb.append(this.YoT);
        sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        if (m56530Sg(1)) {
            sb.append("1:");
            C5879nc c5879nc = this.SVa.get(1);
            if (c5879nc != null && c5879nc.m56597tN() != null) {
                sb.append(c5879nc.m56597tN().optString("type"));
            }
        } else {
            sb.append("0");
        }
        this.f63561wN.setContentDescription(sb);
    }

    private void YFl() {
        if (this.YFl) {
            this.f63561wN.setTranslationX(this.f63546lL);
        }
        if (this.Gnp) {
            this.f63561wN.setTranslationY(this.f63568zz);
        }
        if (this.f63551ni) {
            this.f63561wN.setScaleX(this.f63541in);
        }
        if (this.Gmi) {
            this.f63561wN.setScaleY(this.f63509Bn);
        }
        if (this.f63533dU) {
            this.f63561wN.setRotation(this.uGS);
        }
        if (this.ECi) {
            this.f63561wN.setRotationX(this.uGS);
        }
        if (this.VJb) {
            this.f63561wN.setRotationY(this.f63525UT);
        }
        if (this.IXB) {
            this.f63561wN.setAlpha(this.f63529YP);
        }
        float f3 = this.DjU;
        if (f3 != 0.0f) {
            this.f63561wN.setRotation(f3);
        }
    }

    /* JADX INFO: renamed from: ZU */
    private void m56515ZU() {
        C5879nc c5879nc;
        if (this.AfY == null || !m56530Sg(18) || (c5879nc = this.SVa.get(18)) == null) {
            return;
        }
        JSONObject jSONObjectM56597tN = c5879nc.m56597tN();
        if (jSONObjectM56597tN != null) {
            try {
                jSONObjectM56597tN.put("rotateZ", C5888Sg.YFl(jSONObjectM56597tN.optString("rotateZ"), this.AlY));
            } catch (JSONException unused) {
            }
        }
        this.AfY.YFl(c5879nc, this, this);
    }

    @Deprecated
    /* JADX INFO: renamed from: tN */
    private void m56516tN() {
        InterfaceC5874tN interfaceC5874tNAlY;
        this.f63561wN.setVisibility(this.f63516Jc);
        float f3 = this.DjU;
        if (f3 != 0.0f) {
            this.f63561wN.setRotation(f3);
        }
        C5882wN.YFl yFl = this.qsH;
        if (yFl != null && TextUtils.isEmpty(yFl.m56606Sg())) {
            this.f63561wN.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.adsdk.ugeno.Sg.Sg.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg = AbstractViewOnTouchListenerC5858Sg.this;
                    if (abstractViewOnTouchListenerC5858Sg.f63557rE != null) {
                        boolean unused = abstractViewOnTouchListenerC5858Sg.f63517LL;
                    }
                }
            });
        } else if (m56530Sg(1) && !this.EAq) {
            this.f63561wN.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.adsdk.ugeno.Sg.Sg.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg = AbstractViewOnTouchListenerC5858Sg.this;
                    if (abstractViewOnTouchListenerC5858Sg.AfY == null || !abstractViewOnTouchListenerC5858Sg.f63517LL) {
                        return;
                    }
                    AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg2 = AbstractViewOnTouchListenerC5858Sg.this;
                    YoT yoT = abstractViewOnTouchListenerC5858Sg2.AfY;
                    C5879nc c5879nc = abstractViewOnTouchListenerC5858Sg2.SVa.get(1);
                    AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg3 = AbstractViewOnTouchListenerC5858Sg.this;
                    yoT.YFl(c5879nc, abstractViewOnTouchListenerC5858Sg3, abstractViewOnTouchListenerC5858Sg3);
                }
            });
        }
        if (this.AfY != null && m56530Sg(4)) {
            if (m56530Sg(1)) {
                this.rog = true;
                this.f63556qf = new AlY(this.f63523Sg, this.SVa.get(4), this.SVa.get(1), this.rog);
            } else {
                this.f63556qf = new AlY(this.f63523Sg, this.SVa.get(4), this.rog);
            }
        }
        if (this.AfY != null && m56530Sg(1) && this.EAq) {
            this.JwO = new C5873Sg(this.f63523Sg, this.SVa.get(1));
        }
        m56515ZU();
        if (this.AfY != null && m56530Sg(3) && (interfaceC5874tNAlY = com.bytedance.adsdk.ugeno.AlY.YFl().AlY()) != null) {
            this.HVP = interfaceC5874tNAlY.YFl(this.f63523Sg);
            new Object() { // from class: com.bytedance.adsdk.ugeno.Sg.Sg.3
            };
        }
        if (this.AfY != null && m56530Sg(9)) {
            C5875wN c5875wN = new C5875wN(this.f63523Sg, this.SVa.get(9), this);
            this.f63553pm = c5875wN;
            c5875wN.YFl(this.AfY);
        }
        if (m56530Sg(10)) {
            com.bytedance.adsdk.ugeno.core.p105Sg.YFl yFl2 = new com.bytedance.adsdk.ugeno.core.p105Sg.YFl(this.f63523Sg, this.SVa.get(10), this);
            this.wqc = yFl2;
            yFl2.YFl(this.AfY);
        }
    }

    /* JADX INFO: renamed from: vc */
    private boolean m56518vc(String str) {
        return TextUtils.isEmpty(str) || !TextUtils.equals(str, MRAIDCommunicatorUtil.STATES_HIDDEN);
    }

    /* JADX INFO: renamed from: wN */
    private ImageView.ScaleType m56519wN(String str) {
        str.hashCode();
        if (str.equals("fit")) {
            this.f63512GS = ImageView.ScaleType.FIT_CENTER;
        } else if (str.equals("crop")) {
            this.f63512GS = ImageView.ScaleType.CENTER_CROP;
        } else {
            this.f63512GS = ImageView.ScaleType.FIT_XY;
        }
        return this.f63512GS;
    }

    /* JADX INFO: renamed from: zG */
    private void m56520zG() {
        float f3 = this.f63539iY ? this.BPI : this.f63531ZU;
        float f4 = this.f63508Bh ? this.f63544ko : this.f63531ZU;
        float f5 = this.dGX ? this.f63566zG : this.f63531ZU;
        float f6 = this.f63518Ld ? this.fIu : this.f63531ZU;
        this.f63507Af.setCornerRadii(new float[]{f3, f3, f4, f4, f6, f6, f5, f5});
    }

    public T AlY() {
        return null;
    }

    protected void AlY(int i3) {
        this.f63507Af.setShape(0);
        this.f63507Af.setColor(i3);
        m56520zG();
        this.f63507Af.setStroke((int) this.Cqy, this.f63527VB);
        this.f63561wN.setBackground(this.f63507Af);
    }

    public void AlY(String str) {
        this.YoT = str;
    }

    public String Cfr() {
        return this.f63536eT;
    }

    public void DSW() {
        com.bytedance.adsdk.ugeno.core.YFl yFl = this.f63521PT;
        if (yFl != null) {
            DSW dsw = new DSW(this.f63561wN, yFl);
            this.f63537ep = dsw;
            dsw.YFl();
        }
        YFl yFl2 = this.Hjb;
        if (yFl2 != null) {
            yFl2.YFl();
        }
        if (this.wqc != null && m56530Sg(10)) {
            this.wqc.YFl();
        }
        if (this.f63553pm == null || !m56530Sg(9)) {
            return;
        }
        this.f63553pm.YFl();
    }

    /* JADX INFO: renamed from: EH */
    public float m56521EH() {
        return this.f63509Bn;
    }

    /* JADX INFO: renamed from: GA */
    public float m56522GA() {
        return this.f63568zz;
    }

    /* JADX INFO: renamed from: GS */
    protected void mo56509GS() {
    }

    /* JADX INFO: renamed from: Ga */
    public boolean m56523Ga() {
        return this.f63550nc;
    }

    /* JADX INFO: renamed from: Ne */
    public JSONObject m56524Ne() {
        return this.f63558tN;
    }

    public T NjR() {
        return this.f63561wN;
    }

    public int Sco() {
        return this.f63565zB;
    }

    /* JADX INFO: renamed from: Sg */
    public AbstractViewOnTouchListenerC5858Sg m56525Sg(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg) {
        return (abstractViewOnTouchListenerC5858Sg.dXO() == null && (abstractViewOnTouchListenerC5858Sg instanceof YFl)) ? abstractViewOnTouchListenerC5858Sg : m56525Sg(abstractViewOnTouchListenerC5858Sg.dXO());
    }

    /* JADX INFO: renamed from: Sg */
    public AbstractViewOnTouchListenerC5858Sg<T> m56526Sg(String str) {
        return YFl(str);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: Sg */
    public void mo56466Sg() {
        VOe();
        mo56534eT();
        this.f63561wN.setVisibility(this.f63516Jc);
        YFl();
        m56516tN();
        C5841wN c5841wN = this.JGG;
        if (c5841wN != null) {
            c5841wN.m56478tN();
            this.JGG.YFl();
            this.JGG.m56477Sg();
        }
        this.f63561wN.setOnTouchListener(this);
        BPI();
        ViewGroup viewGroup = (ViewGroup) this.f63561wN.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(!this.f63563xg);
        }
        YFl yFl = this.Hjb;
        if (yFl != null) {
            yFl.m56562tN();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.InterfaceC5887tN
    /* JADX INFO: renamed from: Sg */
    public void mo56527Sg(int i3, int i4, int i5, int i6) {
        DSW dsw = this.f63537ep;
        if (dsw != null) {
            dsw.YFl(i3, i4);
        }
        YFl yFl = this.Hjb;
        if (yFl != null) {
            yFl.YFl(i3, i4);
        }
    }

    /* JADX INFO: renamed from: Sg */
    protected void m56528Sg(String str, String str2) {
        if (TextUtils.isEmpty(str2) || this.SVa == null) {
            return;
        }
        try {
            int iYFl = EnumC5878eT.YFl(str).YFl();
            C5879nc c5879nc = new C5879nc();
            c5879nc.YFl(iYFl);
            c5879nc.YFl(this);
            JSONObject jSONObject = new JSONObject(str2);
            if (iYFl == 3) {
                try {
                    this.f63552oa = Float.parseFloat(C5888Sg.YFl(jSONObject.optString("shakeAmplitude"), this.AlY));
                } catch (NumberFormatException unused) {
                    this.f63552oa = 12.0f;
                }
            }
            YoT yoT = this.AfY;
            if (!(yoT instanceof com.bytedance.adsdk.ugeno.core.YFl.YFl)) {
                YFl(iYFl, jSONObject, c5879nc);
            } else if (!((com.bytedance.adsdk.ugeno.core.YFl.YFl) yoT).YFl()) {
                YFl(iYFl, jSONObject, c5879nc);
            } else {
                c5879nc.YFl(jSONObject);
                this.SVa.put(Integer.valueOf(iYFl), c5879nc);
            }
        } catch (JSONException unused2) {
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m56529Sg(JSONObject jSONObject) {
        this.f63558tN = jSONObject;
    }

    /* JADX INFO: renamed from: Sg */
    public boolean m56530Sg(int i3) {
        Map<Integer, C5879nc> map = this.SVa;
        return map != null && map.containsKey(Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: UI */
    public float m56531UI() {
        T t2 = this.f63561wN;
        if (t2 instanceof InterfaceC5868wN) {
            return ((InterfaceC5868wN) t2).getShine();
        }
        return 0.0f;
    }

    public ViewGroup.LayoutParams UZM() {
        return this.f63540ib;
    }

    protected void VOe() {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmapYFl;
        if (TextUtils.isEmpty(this.Sco)) {
            if (this.qjy) {
                YFl(this.f63542jz);
                return;
            } else {
                this.f63507Af.setColor(this.f63565zB);
                AlY(this.f63565zB);
                return;
            }
        }
        if (!this.Sco.startsWith("local://")) {
            if (this.Sco.startsWith("http://") || this.Sco.startsWith("https://")) {
                mo56533bZ();
                return;
            }
            return;
        }
        String strReplace = this.Sco.replace("local://", "");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = this.f63548mB ? Bitmap.Config.ARGB_4444 : Bitmap.Config.RGB_565;
            options.inPurgeable = true;
            options.inInputShareable = true;
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(this.f63523Sg.getResources().openRawResource(com.bytedance.adsdk.ugeno.DSW.AlY.YFl(this.f63523Sg, strReplace)), null, options);
            if (!this.f63548mB || (bitmapYFl = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, bitmapDecodeStream, (int) this.f63547lu)) == null) {
                BitmapDrawable bitmapDrawable2 = new BitmapDrawable(this.f63523Sg.getResources(), bitmapDecodeStream);
                bitmapDrawable = bitmapDrawable2;
            } else {
                bitmapDrawable = new BitmapDrawable(this.f63523Sg.getResources(), bitmapYFl);
            }
            YFl(bitmapDrawable);
        } catch (Throwable unused) {
        }
    }

    public float Wwa() {
        return this.DjU;
    }

    protected AbstractViewOnTouchListenerC5858Sg<T> YFl(String str) {
        if (TextUtils.isEmpty(this.f63536eT) || !TextUtils.equals(this.f63536eT, str)) {
            return null;
        }
        return this;
    }

    @Override // com.bytedance.adsdk.ugeno.InterfaceC5887tN
    public void YFl(int i3, int i4, int i5, int i6) {
        if (this.f63515JT == null || this.f63534dc) {
            return;
        }
        this.f63534dc = true;
    }

    @Deprecated
    protected void YFl(int i3, JSONObject jSONObject, C5879nc c5879nc) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("success");
        if (jSONObjectOptJSONObject != null) {
            C5879nc c5879nc2 = new C5879nc();
            c5879nc2.YFl(jSONObjectOptJSONObject);
            c5879nc2.YFl(this);
            c5879nc.YFl(c5879nc2);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(C14170v8.f.f104067e);
        if (jSONObjectOptJSONObject2 != null) {
            C5879nc c5879nc3 = new C5879nc();
            c5879nc3.YFl(jSONObjectOptJSONObject2);
            c5879nc3.YFl(this);
            c5879nc.m56596Sg(c5879nc3);
        }
        c5879nc.YFl(jSONObject);
        this.SVa.put(Integer.valueOf(i3), c5879nc);
    }

    @Override // com.bytedance.adsdk.ugeno.InterfaceC5887tN
    public void YFl(Canvas canvas) {
        YFl yFl = this.Hjb;
        if (yFl != null) {
            yFl.YFl(canvas);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.InterfaceC5887tN
    public void YFl(Canvas canvas, IAnimation iAnimation) {
        DSW dsw = this.f63537ep;
        if (dsw != null) {
            dsw.YFl(canvas, iAnimation);
        }
    }

    protected void YFl(Drawable drawable) {
        this.f63561wN.setBackground(drawable);
    }

    public void YFl(ViewGroup.LayoutParams layoutParams) {
        T t2 = this.f63561wN;
        if (t2 != null) {
            t2.setLayoutParams(layoutParams);
        }
        this.f63540ib = layoutParams;
    }

    protected void YFl(com.bytedance.adsdk.ugeno.DSW.YFl.C28261YFl c28261YFl) {
        if (c28261YFl == null) {
            return;
        }
        this.f63507Af.setShape(0);
        this.f63507Af.setOrientation(c28261YFl.YFl);
        if (Build.VERSION.SDK_INT >= 29) {
            this.f63507Af.setColors(c28261YFl.f63445Sg, c28261YFl.f63446tN);
        } else {
            this.f63507Af.setColors(c28261YFl.f63445Sg);
        }
        m56520zG();
        this.f63507Af.setStroke((int) this.Cqy, this.f63527VB);
        this.f63561wN.setBackground(this.f63507Af);
    }

    public void YFl(YFl yFl) {
        this.f63560vc = yFl;
    }

    public void YFl(InterfaceC5870EH interfaceC5870EH) {
        this.f63515JT = interfaceC5870EH;
    }

    public void YFl(InterfaceC5871GA interfaceC5871GA) {
        this.f63543kA = interfaceC5871GA;
    }

    public void YFl(YoT yoT) {
        this.AfY = yoT;
    }

    @Override // com.bytedance.adsdk.ugeno.core.YoT.InterfaceC5877Sg
    public void YFl(C5879nc c5879nc) {
        YFl<ViewGroup> yFl;
        AbstractViewOnTouchListenerC5858Sg<T> abstractViewOnTouchListenerC5858SgM56526Sg;
        if (c5879nc == null || c5879nc.m56597tN() == null || !TextUtils.equals(c5879nc.m56597tN().optString("type"), "onDismiss")) {
            return;
        }
        String strOptString = c5879nc.m56597tN().optString("nodeId");
        m56542tN(8);
        this.DSW = (YFl) m56525Sg(this);
        if (TextUtils.isEmpty(strOptString) || (yFl = this.DSW) == null || (abstractViewOnTouchListenerC5858SgM56526Sg = yFl.m56526Sg(strOptString)) == null) {
            return;
        }
        abstractViewOnTouchListenerC5858SgM56526Sg.m56542tN(8);
    }

    public void YFl(qsH qsh) {
        this.NjR = qsh;
    }

    public void YFl(InterfaceC5881vc interfaceC5881vc) {
        this.f63557rE = interfaceC5881vc;
    }

    public void YFl(C5882wN.YFl yFl) {
        this.qsH = yFl;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void YFl(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        str.hashCode();
        byte b3 = -1;
        switch (str.hashCode()) {
            case -1964681502:
                if (str.equals("clickable")) {
                    b3 = 0;
                }
                break;
            case -1721943862:
                if (str.equals("translateX")) {
                    b3 = 1;
                }
                break;
            case -1721943861:
                if (str.equals("translateY")) {
                    b3 = 2;
                }
                break;
            case -1501175880:
                if (str.equals("paddingLeft")) {
                    b3 = 3;
                }
                break;
            case -1351184668:
                if (str.equals("onDelay")) {
                    b3 = 4;
                }
                break;
            case -1337252761:
                if (str.equals("onShake")) {
                    b3 = 5;
                }
                break;
            case -1337126126:
                if (str.equals("onSlide")) {
                    b3 = 6;
                }
                break;
            case -1336288090:
                if (str.equals("onTimer")) {
                    b3 = 7;
                }
                break;
            case -1335874424:
                if (str.equals("onTwist")) {
                    b3 = 8;
                }
                break;
            case -1332194002:
                if (str.equals(C23480G2.f163257g)) {
                    b3 = 9;
                }
                break;
            case -1291329255:
                if (str.equals("events")) {
                    b3 = 10;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case -1228066334:
                if (str.equals("borderTopLeftRadius")) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    b3 = Ascii.f52480CR;
                }
                break;
            case -1081309778:
                if (str.equals("margin")) {
                    b3 = Ascii.f52490SO;
                }
                break;
            case -1044792121:
                if (str.equals("marginTop")) {
                    b3 = Ascii.f52489SI;
                }
                break;
            case -1013407967:
                if (str.equals("onDown")) {
                    b3 = Ascii.DLE;
                }
                break;
            case -933876756:
                if (str.equals("backgroundDrawable")) {
                    b3 = 17;
                }
                break;
            case -925180581:
                if (str.equals("rotate")) {
                    b3 = Ascii.DC2;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b3 = 19;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b3 = Ascii.DC4;
                }
                break;
            case -806339567:
                if (str.equals("padding")) {
                    b3 = Ascii.NAK;
                }
                break;
            case -681357156:
                if (str.equals("triggerFunc")) {
                    b3 = Ascii.SYN;
                }
                break;
            case -289173127:
                if (str.equals("marginBottom")) {
                    b3 = Ascii.ETB;
                }
                break;
            case 3355:
                if (str.equals("id")) {
                    b3 = Ascii.CAN;
                }
                break;
            case 3176990:
                if (str.equals("i18n")) {
                    b3 = Ascii.f52481EM;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b3 = Ascii.SUB;
                }
                break;
            case 87811796:
                if (str.equals("backgroundImageBlur")) {
                    b3 = Ascii.ESC;
                }
                break;
            case 90130308:
                if (str.equals("paddingTop")) {
                    b3 = Ascii.f52483FS;
                }
                break;
            case 94750088:
                if (str.equals("click")) {
                    b3 = Ascii.f52484GS;
                }
                break;
            case 105871684:
                if (str.equals("onTap")) {
                    b3 = Ascii.f52488RS;
                }
                break;
            case 108285963:
                if (str.equals("ratio")) {
                    b3 = Ascii.f52492US;
                }
                break;
            case 109250890:
                if (str.equals("scale")) {
                    b3 = 32;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    b3 = 33;
                }
                break;
            case 202355100:
                if (str.equals("paddingBottom")) {
                    b3 = 34;
                }
                break;
            case 320386138:
                if (str.equals("onLoadMore")) {
                    b3 = 35;
                }
                break;
            case 333432965:
                if (str.equals("borderTopRightRadius")) {
                    b3 = 36;
                }
                break;
            case 529642498:
                if (str.equals("overflow")) {
                    b3 = 37;
                }
                break;
            case 581268560:
                if (str.equals("borderBottomLeftRadius")) {
                    b3 = 38;
                }
                break;
            case 588239831:
                if (str.equals("borderBottomRightRadius")) {
                    b3 = 39;
                }
                break;
            case 713848971:
                if (str.equals("paddingRight")) {
                    b3 = 40;
                }
                break;
            case 722830999:
                if (str.equals("borderColor")) {
                    b3 = 41;
                }
                break;
            case 741115130:
                if (str.equals("borderWidth")) {
                    b3 = 42;
                }
                break;
            case 843948038:
                if (str.equals("onExposure")) {
                    b3 = 43;
                }
                break;
            case 975087886:
                if (str.equals("marginRight")) {
                    b3 = 44;
                }
                break;
            case 1052832078:
                if (str.equals("translate")) {
                    b3 = 45;
                }
                break;
            case 1087723621:
                if (str.equals("onAnimation")) {
                    b3 = 46;
                }
                break;
            case 1118509956:
                if (str.equals("animation")) {
                    b3 = 47;
                }
                break;
            case 1151851515:
                if (str.equals("animatorSet")) {
                    b3 = 48;
                }
                break;
            case 1158381436:
                if (str.equals("onPullToRefresh")) {
                    b3 = 49;
                }
                break;
            case 1287124693:
                if (str.equals(TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                    b3 = 50;
                }
                break;
            case 1292595405:
                if (str.equals("backgroundImage")) {
                    b3 = 51;
                }
                break;
            case 1301532860:
                if (str.equals("backgroundScale")) {
                    b3 = 52;
                }
                break;
            case 1349188574:
                if (str.equals("borderRadius")) {
                    b3 = 53;
                }
                break;
            case 1384173149:
                if (str.equals("rotateX")) {
                    b3 = 54;
                }
                break;
            case 1384173150:
                if (str.equals("rotateY")) {
                    b3 = 55;
                }
                break;
            case 1384173151:
                if (str.equals("rotateZ")) {
                    b3 = 56;
                }
                break;
            case 1490730380:
                if (str.equals("onScroll")) {
                    b3 = 57;
                }
                break;
            case 1671308008:
                if (str.equals("disable")) {
                    b3 = 58;
                }
                break;
            case 1685004456:
                if (str.equals("onLongTap")) {
                    b3 = 59;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    b3 = 60;
                }
                break;
            case 1970934485:
                if (str.equals("marginLeft")) {
                    b3 = 61;
                }
                break;
            case 1997542747:
                if (str.equals("availability")) {
                    b3 = 62;
                }
                break;
        }
        switch (b3) {
            case 0:
                this.f63517LL = C5843tN.YFl(str2, true);
                break;
            case 1:
                this.YFl = true;
                this.f63546lL = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, C5843tN.YFl(str2, 0.0f));
                break;
            case 2:
                this.Gnp = true;
                this.f63568zz = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, C5843tN.YFl(str2, 0.0f));
                break;
            case 3:
                this.UZM = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, str2);
                this.Cfr = true;
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 16:
            case 30:
            case C24020c9.f164483J /* 35 */:
            case 43:
            case 46:
            case 49:
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
            case 59:
                m56528Sg(str, str2);
                break;
            case 9:
            case 50:
                if (!com.bytedance.adsdk.ugeno.DSW.YFl.m56480tN(str2)) {
                    this.f63565zB = com.bytedance.adsdk.ugeno.DSW.YFl.YFl(str2, 0);
                    this.qjy = false;
                } else {
                    this.qjy = true;
                    this.f63542jz = com.bytedance.adsdk.ugeno.DSW.YFl.m56479Sg(str2);
                }
                break;
            case 10:
                this.JGG = C5841wN.YFl(this, str2);
                break;
            case 11:
                this.IXB = true;
                this.f63529YP = C5843tN.YFl(str2, 1.0f);
                break;
            case 12:
                this.BPI = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, str2);
                this.f63539iY = true;
                break;
            case 13:
                if (TextUtils.equals(str2, "match_parent")) {
                    this.pDU = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.pDU = -2.0f;
                } else {
                    this.pDU = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, str2);
                }
                this.f63514JB = true;
                break;
            case 14:
                this.f63510EH = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, str2);
                break;
            case 15:
                this.Wwa = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, str2);
                this.f63520Ne = true;
                break;
            case 17:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                this.Sco = str2;
                break;
            case 18:
                this.f63533dU = true;
                this.uGS = C5843tN.YFl(str2, 0.0f);
                break;
            case 19:
                this.f63551ni = true;
                this.f63541in = C5843tN.YFl(str2, 0.0f);
                break;
            case 20:
                this.Gmi = true;
                this.f63509Bn = C5843tN.YFl(str2, 0.0f);
                break;
            case 21:
                this.f63532bZ = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, str2);
                break;
            case 22:
                this.f63519Lx = str2;
                break;
            case 23:
                this.f63555qO = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, str2);
                this.VOe = true;
                break;
            case 24:
                this.f63536eT = str2;
                break;
            case 25:
                this.toy = C5842Sg.YFl(str2, (JSONObject) null);
                break;
            case 26:
                this.YoT = str2;
                break;
            case 27:
                float fYFl = C5843tN.YFl(str2, 0.0f);
                this.f63547lu = fYFl;
                if (fYFl > 0.0f) {
                    this.f63548mB = true;
                }
                break;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                this.f63513Ga = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, str2);
                this.f63554pq = true;
                break;
            case 29:
                this.f63530ZS = str2;
                break;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                this.f63522RX = C5843tN.YFl(str2, 0.0f);
                break;
            case 32:
                this.f63551ni = true;
                this.Gmi = true;
                float[] fArrM56566tN = C5866tN.m56566tN(str2);
                this.f63541in = fArrM56566tN[0];
                this.f63509Bn = fArrM56566tN[1];
                break;
            case 33:
                if (TextUtils.equals(str2, "match_parent")) {
                    this.f63511GA = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.f63511GA = -2.0f;
                } else {
                    this.f63511GA = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, str2);
                }
                this.f63562ww = true;
                break;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                this.dXO = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, str2);
                this.f63549mn = true;
                break;
            case 36:
                this.f63544ko = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, str2);
                this.f63508Bh = true;
                break;
            case 37:
                this.f63563xg = m56518vc(str2);
                break;
            case C24020c9.f164484K /* 38 */:
                this.f63566zG = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, str2);
                this.dGX = true;
                break;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                this.fIu = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, str2);
                this.f63518Ld = true;
                break;
            case 40:
                this.f63528YI = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, str2);
                this.f63538hQ = true;
                break;
            case 41:
                this.f63527VB = com.bytedance.adsdk.ugeno.DSW.YFl.YFl(str2);
                break;
            case 42:
                this.Cqy = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, str2);
                break;
            case 44:
                this.f63545lG = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, str2);
                this.wXo = true;
                break;
            case 45:
                this.YFl = true;
                this.Gnp = true;
                float[] fArrM56566tN2 = C5866tN.m56566tN(str2);
                this.f63546lL = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, fArrM56566tN2[0]);
                this.f63568zz = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, fArrM56566tN2[1]);
                break;
            case 47:
                try {
                    this.Hjb = new YFl(this.f63523Sg, this, C5866tN.YFl(new JSONObject(str2)));
                } catch (JSONException unused) {
                    return;
                }
                break;
            case 48:
                this.f63521PT = com.bytedance.adsdk.ugeno.core.YFl.YFl(str2, this);
                break;
            case IronSourceConstants.SET_USER_ID /* 52 */:
                this.f63524UI = true;
                this.f63512GS = m56519wN(str2);
                break;
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                this.f63531ZU = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, str2);
                break;
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                this.ECi = true;
                this.ZLB = C5843tN.YFl(str2, 0.0f);
                break;
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                this.VJb = true;
                this.f63525UT = C5843tN.YFl(str2, 0.0f);
                break;
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                this.DjU = C5843tN.YFl(str2, 0.0f);
                break;
            case 58:
                this.f63564yn = C5843tN.YFl(str2, false);
                break;
            case C13864o6.f102389f /* 60 */:
                if (TextUtils.equals("visible", str2)) {
                    this.f63516Jc = 0;
                } else if (TextUtils.equals("invisible", str2)) {
                    this.f63516Jc = 4;
                } else if (TextUtils.equals("gone", str2) || TextUtils.equals(MRAIDCommunicatorUtil.STATES_HIDDEN, str2)) {
                    this.f63516Jc = 8;
                }
                break;
            case 61:
                this.rkt = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(this.f63523Sg, str2);
                this.aIu = true;
                break;
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
                this.f63559tQ = !TextUtils.equals(str2, "unavailable");
                break;
        }
    }

    public void YFl(JSONObject jSONObject) {
        JSONObject jSONObject2;
        this.AlY = jSONObject;
        JSONObject jSONObject3 = this.f63558tN;
        if (jSONObject3 == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject3.keys();
        YFl<ViewGroup> yFl = this.f63560vc;
        YFl.C28263YFl c28263YFlMo56504tN = yFl instanceof YFl ? yFl.mo56504tN() : null;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strYFl = C5888Sg.YFl(this.f63558tN.optString(next), jSONObject);
            YFl(next, strYFl);
            if (c28263YFlMo56504tN != null) {
                c28263YFlMo56504tN.YFl(this.f63523Sg, next, strYFl);
            }
        }
        if (c28263YFlMo56504tN != null) {
            YFl(c28263YFlMo56504tN.YFl());
        }
        JSONObject jSONObject4 = this.toy;
        if (jSONObject4 == null || (jSONObject2 = this.AlY) == null) {
            return;
        }
        try {
            jSONObject2.put("i18n", jSONObject4);
        } catch (JSONException unused) {
        }
    }

    public void YFl(boolean z2) {
        this.f63550nc = z2;
    }

    @Override // com.bytedance.adsdk.ugeno.InterfaceC5887tN
    public int[] YFl(int i3, int i4) {
        if (this.f63522RX > 0.0f) {
            if (this.f63562ww) {
                int size = View.MeasureSpec.getSize(i3);
                float f3 = this.f63522RX;
                if (f3 != 0.0f) {
                    i4 = View.MeasureSpec.makeMeasureSpec((int) (size / f3), 1073741824);
                }
            } else if (this.f63514JB) {
                int size2 = View.MeasureSpec.getSize(i4);
                float f4 = this.f63522RX;
                if (f4 != 0.0f) {
                    i3 = View.MeasureSpec.makeMeasureSpec((int) (size2 * f4), 1073741824);
                }
            }
        }
        if (this.f63515JT != null && !this.agS) {
            this.agS = true;
        }
        return new int[]{i3, i4};
    }

    /* JADX INFO: renamed from: YI */
    public C5882wN.YFl m56532YI() {
        return this.qsH;
    }

    public float YoT() {
        return this.f63546lL;
    }

    public float aIu() {
        return this.f63531ZU;
    }

    /* JADX INFO: renamed from: bZ */
    protected void mo56533bZ() {
        com.bytedance.adsdk.ugeno.AlY.YFl().m56469Sg().YFl(this.NjR, this.Sco, new com.bytedance.adsdk.ugeno.YFl.InterfaceC28264YFl() { // from class: com.bytedance.adsdk.ugeno.Sg.Sg.4
            @Override // com.bytedance.adsdk.ugeno.YFl.InterfaceC28264YFl
            public void YFl(final Bitmap bitmap) {
                if (bitmap != null) {
                    AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg = AbstractViewOnTouchListenerC5858Sg.this;
                    if (!abstractViewOnTouchListenerC5858Sg.f63548mB) {
                        com.bytedance.adsdk.ugeno.DSW.qsH.YFl(new Runnable() { // from class: com.bytedance.adsdk.ugeno.Sg.Sg.4.2
                            @Override // java.lang.Runnable
                            public void run() {
                                AbstractViewOnTouchListenerC5858Sg.this.YFl(new BitmapDrawable(bitmap));
                            }
                        });
                        return;
                    }
                    final Bitmap bitmapYFl = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(abstractViewOnTouchListenerC5858Sg.f63523Sg, bitmap, (int) abstractViewOnTouchListenerC5858Sg.f63547lu);
                    if (bitmapYFl != null) {
                        com.bytedance.adsdk.ugeno.DSW.qsH.YFl(new Runnable() { // from class: com.bytedance.adsdk.ugeno.Sg.Sg.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AbstractViewOnTouchListenerC5858Sg.this.YFl(new BitmapDrawable(bitmapYFl));
                            }
                        });
                    }
                }
            }
        });
    }

    public YFl dXO() {
        return this.f63560vc;
    }

    /* JADX INFO: renamed from: eT */
    protected void mo56534eT() {
        this.f63561wN.setPadding((int) (this.Cfr ? this.UZM : this.f63532bZ), (int) (this.f63554pq ? this.f63513Ga : this.f63532bZ), (int) (this.f63538hQ ? this.f63528YI : this.f63532bZ), (int) (this.f63549mn ? this.dXO : this.f63532bZ));
    }

    /* JADX INFO: renamed from: hQ */
    public String m56535hQ() {
        return this.YoT;
    }

    /* JADX INFO: renamed from: lG */
    public float m56536lG() {
        return this.f63525UT;
    }

    /* JADX INFO: renamed from: lu */
    protected void mo56510lu() {
    }

    /* JADX INFO: renamed from: mB */
    public float m56537mB() {
        T t2 = this.f63561wN;
        if (t2 instanceof InterfaceC5868wN) {
            return ((InterfaceC5868wN) t2).getRipple();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: mn */
    public int m56538mn() {
        return (int) this.pDU;
    }

    /* JADX INFO: renamed from: nc */
    public JSONObject m56539nc() {
        return this.AlY;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        AlY alY;
        YoT yoT;
        C5873Sg c5873Sg;
        int action = motionEvent.getAction();
        if (action == 0) {
            mo56509GS();
        } else if (action == 1 || action == 3) {
            mo56510lu();
        }
        InterfaceC5871GA interfaceC5871GA = this.f63543kA;
        if (interfaceC5871GA != null) {
            interfaceC5871GA.YFl(this, motionEvent);
        }
        if (m56530Sg(17) && motionEvent.getAction() == 0) {
            this.AfY.YFl(this.SVa.get(17), this, this);
        }
        if (m56530Sg(1) && this.EAq && (yoT = this.AfY) != null && (c5873Sg = this.JwO) != null) {
            return c5873Sg.YFl(yoT, this, motionEvent);
        }
        YoT yoT2 = this.AfY;
        if (yoT2 != null && (alY = this.f63556qf) != null) {
            return alY.YFl(yoT2, this, motionEvent);
        }
        C5841wN c5841wN = this.JGG;
        if (c5841wN != null) {
            return c5841wN.YFl(motionEvent);
        }
        return false;
    }

    public float pDU() {
        return this.f63541in;
    }

    /* JADX INFO: renamed from: pq */
    public int m56540pq() {
        return (int) this.f63511GA;
    }

    /* JADX INFO: renamed from: qO */
    public float m56541qO() {
        return this.f63529YP;
    }

    public void qsH() {
        DSW dsw = this.f63537ep;
        if (dsw != null) {
            dsw.m56569Sg();
        }
        YFl yFl = this.Hjb;
        if (yFl != null) {
            yFl.m56561Sg();
        }
    }

    public float rkt() {
        return this.ZLB;
    }

    /* JADX INFO: renamed from: tN */
    public void m56542tN(int i3) {
        this.f63561wN.setVisibility(i3);
    }

    /* JADX INFO: renamed from: tN */
    public void m56543tN(String str) {
        this.f63536eT = str;
    }

    @Override // com.bytedance.adsdk.ugeno.InterfaceC5887tN
    /* JADX INFO: renamed from: vc */
    public void mo56544vc() {
        if (this.f63515JT == null || this.f63567zl) {
            return;
        }
        this.f63567zl = true;
    }

    @Override // com.bytedance.adsdk.ugeno.InterfaceC5887tN
    /* JADX INFO: renamed from: wN */
    public void mo56545wN() {
        if (this.f63515JT == null || this.dBO) {
            return;
        }
        this.dBO = true;
    }

    public YoT wXo() {
        return this.AfY;
    }

    /* JADX INFO: renamed from: zB */
    public boolean m56546zB() {
        return this.f63559tQ;
    }
}
