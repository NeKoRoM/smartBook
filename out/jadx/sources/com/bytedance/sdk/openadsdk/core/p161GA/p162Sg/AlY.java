package com.bytedance.sdk.openadsdk.core.p161GA.p162Sg;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p049wN.YFl;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.widget.C6841qO;
import com.bytedance.sdk.openadsdk.core.widget.Wwa;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.qsH;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class AlY extends C6612wN {
    private float AfY;
    private TextView BPI;

    /* JADX INFO: renamed from: Bh */
    private View f66103Bh;

    /* JADX INFO: renamed from: Bn */
    private float f66104Bn;
    private TextView Cqy;
    private final int DjU;

    /* JADX INFO: renamed from: GS */
    private TextView f66105GS;
    private final Rect Gmi;
    private ColorStateList Gnp;
    private int Hjb;

    /* JADX INFO: renamed from: Jc */
    private final HandlerC6128bZ f66106Jc;

    /* JADX INFO: renamed from: Ld */
    private TextView f66107Ld;

    /* JADX INFO: renamed from: RX */
    private boolean f66108RX;
    private float SVa;

    /* JADX INFO: renamed from: UI */
    private TextView f66109UI;

    /* JADX INFO: renamed from: UT */
    private final int f66110UT;

    /* JADX INFO: renamed from: VB */
    private ImageView f66111VB;
    private final Rect Vmj;

    /* JADX INFO: renamed from: YP */
    private final Wwa f66112YP;
    private int ZLB;

    /* JADX INFO: renamed from: ZU */
    private TextView f66113ZU;
    private SeekBar dGX;

    /* JADX INFO: renamed from: dU */
    private final Rect f66114dU;

    /* JADX INFO: renamed from: dd */
    private int f66115dd;
    private ImageView fIu;

    /* JADX INFO: renamed from: iY */
    private TextView f66116iY;

    /* JADX INFO: renamed from: ib */
    private int f66117ib;

    /* JADX INFO: renamed from: in */
    private ColorStateList f66118in;

    /* JADX INFO: renamed from: jz */
    private float f66119jz;

    /* JADX INFO: renamed from: kA */
    private ColorStateList f66120kA;

    /* JADX INFO: renamed from: ko */
    private View f66121ko;

    /* JADX INFO: renamed from: lL */
    private int f66122lL;

    /* JADX INFO: renamed from: lu */
    private ImageView f66123lu;

    /* JADX INFO: renamed from: mB */
    private View f66124mB;

    /* JADX INFO: renamed from: ni */
    private float f66125ni;
    private final Rect qjy;

    /* JADX INFO: renamed from: rE */
    private final View.OnTouchListener f66126rE;

    /* JADX INFO: renamed from: tQ */
    private boolean f66127tQ;
    private final Rect uGS;

    /* JADX INFO: renamed from: zG */
    private ImageView f66128zG;

    /* JADX INFO: renamed from: zz */
    private int f66129zz;

    public AlY(Context context, ViewGroup viewGroup, boolean z2, int i3, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, InterfaceC5494tN interfaceC5494tN, boolean z3) {
        super(context, viewGroup, z2, i3, wwa, interfaceC5494tN, z3);
        this.f66106Jc = new HandlerC6128bZ(this);
        this.f66108RX = false;
        this.f66127tQ = false;
        this.f66117ib = 0;
        this.Hjb = 0;
        this.f66115dd = 0;
        this.f66122lL = 0;
        this.f66129zz = 0;
        this.Vmj = new Rect();
        this.uGS = new Rect();
        this.ZLB = 0;
        this.f66126rE = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.AlY.7
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 2) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                } else if (actionMasked == 3) {
                    view.getParent().requestDisallowInterceptTouchEvent(false);
                }
                return false;
            }
        };
        this.qjy = new Rect();
        this.Gmi = new Rect();
        this.f66114dU = new Rect();
        this.f66182YI = C6707lG.YFl().getApplicationContext();
        AlY(z3);
        this.f66193tN = viewGroup;
        this.wXo = z2;
        Wwa wwa2 = new Wwa(this);
        this.f66112YP = wwa2;
        wwa2.YFl(this.wXo);
        DisplayMetrics displayMetrics = this.f66182YI.getResources().getDisplayMetrics();
        this.f66110UT = displayMetrics.widthPixels;
        this.DjU = displayMetrics.heightPixels;
        this.f66183bZ = i3;
        this.f66191pq = interfaceC5494tN;
        this.UZM = wwa;
        AlY(8);
        YFl(context, this.f66193tN);
        AlY();
        YoT();
    }

    private void UZM() {
        DisplayMetrics displayMetrics = this.f66182YI.getResources().getDisplayMetrics();
        TextView textView = this.Cqy;
        if (textView != null) {
            this.AfY = textView.getTextSize();
            this.Cqy.setTextSize(2, 14.0f);
            ColorStateList textColors = this.Cqy.getTextColors();
            this.f66120kA = textColors;
            if (textColors != null) {
                this.Cqy.setTextColor(-1);
            }
            this.SVa = this.Cqy.getAlpha();
            this.Cqy.setAlpha(0.85f);
            this.Cqy.setShadowLayer(0.0f, C6957GS.m60090tN(this.f66182YI, 0.5f), C6957GS.m60090tN(this.f66182YI, 0.5f), C6133qO.DSW(this.f66182YI, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams = this.Cqy.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.qjy.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                C6957GS.YFl(this.Cqy, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.qjy.top, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), this.qjy.bottom);
            }
        }
        TextView textView2 = this.f66107Ld;
        if (textView2 != null) {
            this.f66119jz = textView2.getTextSize();
            this.f66107Ld.setTextSize(2, 14.0f);
            ColorStateList textColors2 = this.f66107Ld.getTextColors();
            this.Gnp = textColors2;
            if (textColors2 != null) {
                this.f66107Ld.setTextColor(-1);
            }
            this.f66125ni = this.f66107Ld.getAlpha();
            this.f66107Ld.setAlpha(0.85f);
            this.f66107Ld.setShadowLayer(0.0f, C6957GS.m60090tN(this.f66182YI, 0.5f), C6957GS.m60090tN(this.f66182YI, 0.5f), C6133qO.DSW(this.f66182YI, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams2 = this.f66107Ld.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                this.Gmi.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                TextView textView3 = this.f66107Ld;
                int iApplyDimension = (int) TypedValue.applyDimension(1, 14.0f, displayMetrics);
                Rect rect = this.Gmi;
                C6957GS.YFl(textView3, iApplyDimension, rect.top, rect.right, rect.bottom);
            }
        }
        ImageView imageView = this.f66111VB;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                this.f66114dU.set(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
                ImageView imageView2 = this.f66111VB;
                Rect rect2 = this.f66114dU;
                C6957GS.YFl(imageView2, rect2.left, rect2.top, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.f66114dU.bottom);
            }
        }
        ImageView imageView3 = this.f66111VB;
        if (imageView3 != null) {
            imageView3.setImageDrawable(C6133qO.m57505tN(this.f66182YI, "tt_shrink_fullscreen"));
        }
        TextView textView4 = this.f66113ZU;
        if (textView4 != null) {
            ColorStateList textColors3 = textView4.getTextColors();
            this.f66118in = textColors3;
            if (textColors3 != null) {
                this.f66113ZU.setTextColor(-1);
            }
            this.f66104Bn = this.f66113ZU.getAlpha();
            this.f66113ZU.setAlpha(0.85f);
            ViewGroup.LayoutParams layoutParams4 = this.f66113ZU.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                this.uGS.set(marginLayoutParams4.leftMargin, marginLayoutParams4.topMargin, marginLayoutParams4.rightMargin, marginLayoutParams4.bottomMargin);
                TextView textView5 = this.f66113ZU;
                int iApplyDimension2 = (int) TypedValue.applyDimension(1, 1.0f, displayMetrics);
                Rect rect3 = this.Gmi;
                C6957GS.YFl(textView5, iApplyDimension2, rect3.top, rect3.right, rect3.bottom);
            }
        }
        View view = this.f66124mB;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            this.ZLB = layoutParams5.height;
            layoutParams5.height = (int) TypedValue.applyDimension(1, 49.0f, displayMetrics);
            this.f66124mB.setLayoutParams(layoutParams5);
            this.f66124mB.setBackgroundResource(C6133qO.AlY(this.f66182YI, "tt_shadow_fullscreen_top"));
        }
        m58860Sg(false, true);
    }

    /* JADX INFO: renamed from: YI */
    private void m58751YI() {
        TextView textView = this.Cqy;
        if (textView != null) {
            textView.setTextSize(0, this.AfY);
            ColorStateList colorStateList = this.f66120kA;
            if (colorStateList != null) {
                this.Cqy.setTextColor(colorStateList);
            }
            this.Cqy.setAlpha(this.SVa);
            this.Cqy.setShadowLayer(C6957GS.m60090tN(this.f66182YI, 1.0f), 0.0f, 0.0f, C6133qO.DSW(this.f66182YI, "tt_72000000"));
            TextView textView2 = this.Cqy;
            Rect rect = this.qjy;
            C6957GS.YFl(textView2, rect.left, rect.top, rect.right, rect.bottom);
        }
        TextView textView3 = this.f66107Ld;
        if (textView3 != null) {
            textView3.setTextSize(0, this.f66119jz);
            ColorStateList colorStateList2 = this.Gnp;
            if (colorStateList2 != null) {
                this.f66107Ld.setTextColor(colorStateList2);
            }
            this.f66107Ld.setAlpha(this.f66125ni);
            this.f66107Ld.setShadowLayer(C6957GS.m60090tN(this.f66182YI, 1.0f), 0.0f, 0.0f, C6133qO.DSW(this.f66182YI, "tt_72000000"));
            TextView textView4 = this.f66107Ld;
            Rect rect2 = this.Gmi;
            C6957GS.YFl(textView4, rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        ImageView imageView = this.f66111VB;
        if (imageView != null) {
            Rect rect3 = this.f66114dU;
            C6957GS.YFl(imageView, rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
        ImageView imageView2 = this.f66111VB;
        if (imageView2 != null) {
            imageView2.setImageDrawable(C6133qO.m57505tN(this.f66182YI, "tt_enlarge_video"));
        }
        TextView textView5 = this.f66113ZU;
        if (textView5 != null) {
            ColorStateList colorStateList3 = this.f66118in;
            if (colorStateList3 != null) {
                textView5.setTextColor(colorStateList3);
            }
            this.f66113ZU.setAlpha(this.f66104Bn);
            TextView textView6 = this.f66113ZU;
            Rect rect4 = this.Gmi;
            C6957GS.YFl(textView6, rect4.left, rect4.top, rect4.right, rect4.bottom);
        }
        View view = this.f66124mB;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = this.ZLB;
            this.f66124mB.setLayoutParams(layoutParams);
            this.f66124mB.setBackground(qsH.YFl(this.f66182YI, "tt_video_black_desc_gradient"));
        }
        m58860Sg(false, true);
    }

    /* JADX INFO: renamed from: wN */
    private void m58752wN(boolean z2) {
        if (z2) {
            UZM();
        } else {
            m58751YI();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    @SuppressLint({"ClickableViewAccessibility"})
    protected void AlY() {
        super.AlY();
        this.f66112YP.YFl(this.f66193tN);
        C6957GS.YFl((View) this.f66123lu, (this.wXo || (this.f66183bZ & 1) == 1) ? 8 : 0);
        this.f66123lu.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.AlY.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (AlY.this.rkt()) {
                    AlY alY = AlY.this;
                    alY.dXO.mo58765tN(alY, view);
                }
            }
        });
        C6957GS.YFl((View) this.f66105GS, (!this.wXo || (this.f66183bZ & 2) == 2) ? 0 : 8);
        this.f66105GS.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.AlY.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (AlY.this.rkt()) {
                    AlY alY = AlY.this;
                    alY.dXO.AlY(alY, view);
                }
            }
        });
        this.f66128zG.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.AlY.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (AlY.this.rkt()) {
                    AlY alY = AlY.this;
                    alY.dXO.mo55658wN(alY, view);
                }
            }
        });
        this.fIu.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.AlY.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AlY.this.m58860Sg(false, true);
                AlY.this.qsH();
                AlY.this.DSW();
                AlY.this.rkt();
            }
        });
        this.f66111VB.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.AlY.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (AlY.this.rkt()) {
                    AlY alY = AlY.this;
                    alY.dXO.mo58764Sg(alY, view);
                }
            }
        });
        this.dGX.setThumbOffset(0);
        this.dGX.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.AlY.6
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i3, boolean z2) {
                if (AlY.this.rkt()) {
                    AlY alY = AlY.this;
                    alY.dXO.YFl(alY, i3, z2);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                if (!AlY.this.f66108RX && AlY.this.f66182YI != null) {
                    seekBar.setThumb(qsH.YFl(C6707lG.YFl(), "tt_seek_thumb_press"));
                }
                if (AlY.this.rkt()) {
                    seekBar.setThumbOffset(0);
                    AlY alY = AlY.this;
                    alY.dXO.mo58761Sg(alY, seekBar.getProgress());
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (!AlY.this.f66108RX && AlY.this.f66182YI != null) {
                    seekBar.setThumb(qsH.YFl(C6707lG.YFl(), "tt_seek_thumb_normal"));
                }
                if (AlY.this.rkt()) {
                    seekBar.setThumbOffset(0);
                    AlY alY = AlY.this;
                    alY.dXO.YFl(alY, seekBar.getProgress());
                }
            }
        });
        this.dGX.setOnTouchListener(this.f66126rE);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    public void DSW() {
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa;
        C6957GS.m60095vc(this.f66194vc);
        C6957GS.m60095vc(this.DSW);
        C6957GS.m60097wN(this.f66121ko);
        if (this.qsH != null && (wwa = this.UZM) != null && wwa.BPI() != null && this.UZM.BPI().m55743x() != null) {
            C6957GS.m60095vc(this.qsH);
            C6859tN.YFl().YFl(this.UZM.BPI().m55743x(), this.UZM.BPI().m55710E(), this.UZM.BPI().m55730k(), this.qsH, this.UZM);
        }
        if (this.f66195wN.getVisibility() == 0) {
            C6957GS.YFl((View) this.f66195wN, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    public void NjR() {
        this.dGX.setProgress(0);
        this.dGX.setSecondaryProgress(0);
        this.f66107Ld.setText(C6133qO.YFl(this.f66182YI, "tt_00_00"));
        this.Cqy.setText(C6133qO.YFl(this.f66182YI, "tt_00_00"));
        AlY(8);
        if (m58861bZ()) {
            this.AlY.setVisibility(8);
        }
        ImageView imageView = this.qsH;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        AlY(8);
        C6957GS.YFl(this.f66103Bh, 8);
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

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    /* JADX INFO: renamed from: Sg */
    public void mo58753Sg(@Nullable ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        YoT.YFl("FullScreen", "Detail exitFullScreen.....");
        if (viewGroup == null || (viewGroup2 = this.f66193tN) == null || !(viewGroup2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        this.f66108RX = false;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f66193tN.getLayoutParams();
        marginLayoutParams.width = this.f66115dd;
        marginLayoutParams.height = this.f66122lL;
        marginLayoutParams.leftMargin = this.Hjb;
        marginLayoutParams.topMargin = this.f66117ib;
        this.f66193tN.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(3, this.f66129zz);
            viewGroup.setLayoutParams(layoutParams2);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            Rect rect = this.Vmj;
            C6957GS.YFl(viewGroup, rect.left, rect.top, rect.right, rect.bottom);
        }
        mo58754Sg(true);
        this.f66111VB.setImageDrawable(C6133qO.m57505tN(this.f66182YI, "tt_enlarge_video"));
        this.dGX.setThumb(qsH.YFl(this.f66182YI, "tt_seek_thumb_normal"));
        this.dGX.setThumbOffset(0);
        YFl.m55655c(this.f66193tN, true);
        m58752wN(this.f66108RX);
        C6957GS.YFl(this.f66124mB, 8);
        if ((this.f66183bZ & 2) == 2) {
            C6957GS.YFl((View) this.f66105GS, 0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    /* JADX INFO: renamed from: Sg */
    public void mo58754Sg(boolean z2) {
        int i3 = mo58757nc() ? this.DjU : this.f66186lG;
        int iM60090tN = mo58757nc() ? this.f66110UT : this.Wwa;
        if (this.aIu <= 0 || this.f66192qO <= 0 || i3 <= 0) {
            return;
        }
        if (!wXo() && !mo58757nc() && (this.f66183bZ & 8) != 8) {
            iM60090tN = C6957GS.m60090tN(this.f66182YI, 228.0f);
        }
        int i4 = this.f66192qO;
        int i5 = this.aIu;
        int i6 = (int) (i5 * ((i3 * 1.0f) / i4));
        if (i6 > iM60090tN) {
            i3 = (int) (i4 * ((iM60090tN * 1.0f) / i5));
        } else {
            iM60090tN = i6;
        }
        if (!z2 && !mo58757nc()) {
            i3 = this.f66186lG;
            iM60090tN = this.Wwa;
        }
        this.AlY.YFl(i3, iM60090tN);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    /* JADX INFO: renamed from: Sg */
    public boolean mo58755Sg(int i3) {
        SeekBar seekBar = this.dGX;
        return seekBar != null && i3 > seekBar.getSecondaryProgress();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN, com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5493Sg
    public void YFl() {
        YFl(false, this.wXo);
        m58863qO();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    public void YFl(int i3) {
        View view = this.f66103Bh;
        if (view == null || view.getVisibility() != 0) {
            this.dGX.setProgress(i3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    public void YFl(long j3) {
        this.Cqy.setText(YFl.m55654b(j3));
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    public void YFl(long j3, long j4) {
        this.f66107Ld.setText(YFl.m55654b(j4));
        this.Cqy.setText(YFl.m55654b(j3));
        this.dGX.setProgress(YFl.m55653a(j3, j4));
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    protected void YFl(Context context, View view) {
        super.YFl(context, view);
        this.f66105GS = (TextView) view.findViewById(C6956GA.TMt);
        this.f66123lu = (ImageView) view.findViewById(C6956GA.dBO);
        this.f66124mB = view.findViewById(C6956GA.f67514zl);
        this.f66128zG = (ImageView) view.findViewById(C6956GA.f67472dc);
        this.f66109UI = (TextView) view.findViewById(C6956GA.agS);
        this.f66113ZU = (TextView) view.findViewById(C6956GA.f67449LL);
        this.BPI = (TextView) view.findViewById(C6956GA.f67509ww);
        this.f66121ko = view.findViewById(C6956GA.EAq);
        this.fIu = (ImageView) view.findViewById(C6956GA.rog);
        TextView textView = (TextView) view.findViewById(C6956GA.f67446JT);
        this.f66116iY = textView;
        textView.setText(C6133qO.YFl(context, "tt_video_retry_des_txt"));
        this.dGX = (SeekBar) view.findViewById(C6956GA.JGG);
        this.f66107Ld = (TextView) view.findViewById(C6956GA.f67497oa);
        this.Cqy = (TextView) view.findViewById(C6956GA.f67461Uv);
        this.f66103Bh = view.findViewById(C6956GA.f67445JB);
        this.f66111VB = (ImageView) view.findViewById(C6956GA.f67481id);
        this.NjR = view.findViewById(C6956GA.f67500pm);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN, com.bytedance.sdk.component.utils.HandlerC6128bZ.YFl
    public void YFl(Message message) {
        if (message.what != 1) {
            return;
        }
        mo58756eT();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN, com.bytedance.sdk.openadsdk.core.widget.Wwa.YFl
    public void YFl(View view, boolean z2) {
        if (mo58757nc()) {
            String str = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.UZM;
            if (wwa != null && !TextUtils.isEmpty(wwa.Hjb())) {
                YFl(this.UZM.Hjb());
            }
            this.BPI.setText(str);
        } else {
            YFl("");
            this.BPI.setText("");
        }
        if (this.Cfr) {
            return;
        }
        mo58758tN(this.wXo && !this.f66108RX);
        if (rkt()) {
            this.dXO.YFl(this, view, true, this.f66194vc.getVisibility() != 0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    public void YFl(@Nullable ViewGroup viewGroup) {
        if (viewGroup != null && (this.f66193tN.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            this.f66108RX = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f66193tN.getLayoutParams();
            this.Hjb = marginLayoutParams.leftMargin;
            this.f66117ib = marginLayoutParams.topMargin;
            this.f66115dd = marginLayoutParams.width;
            this.f66122lL = marginLayoutParams.height;
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            this.f66193tN.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                int[] rules = layoutParams2.getRules();
                this.f66129zz = rules.length > 0 ? rules[3] : 0;
                layoutParams2.addRule(3, 0);
                viewGroup.setLayoutParams(layoutParams2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                this.Vmj.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                C6957GS.YFl(viewGroup, 0, 0, 0, 0);
            }
            mo58754Sg(true);
            this.f66111VB.setImageDrawable(C6133qO.m57505tN(this.f66182YI, "tt_shrink_video"));
            this.dGX.setThumb(qsH.YFl(this.f66182YI, "tt_seek_thumb_fullscreen_selector"));
            this.dGX.setThumbOffset(0);
            YFl.m55655c(this.f66193tN, false);
            m58752wN(this.f66108RX);
            C6957GS.YFl(this.f66124mB, 8);
            if (!this.wXo) {
                C6957GS.YFl((View) this.f66123lu, 8);
                C6957GS.YFl((View) this.f66105GS, 8);
            } else if ((this.f66183bZ & 1) == 1) {
                C6957GS.YFl((View) this.f66123lu, 8);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    @SuppressLint({"ClickableViewAccessibility"})
    public void YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa, WeakReference<Context> weakReference, boolean z2) {
        String strMo59302dd;
        String strYFl;
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa2;
        if (wwa == null) {
            return;
        }
        YFl(this.f66193tN, C6707lG.YFl());
        YFl(false, this.wXo);
        C6957GS.YFl(this.f66190nc, 0);
        C6957GS.YFl((View) this.f66184eT, 0);
        C6957GS.YFl(this.YoT, 0);
        if (this.f66184eT != null && (wwa2 = this.UZM) != null && wwa2.BPI() != null && this.UZM.BPI().m55743x() != null) {
            C6859tN.YFl().YFl(this.UZM.BPI().m55743x(), this.UZM.BPI().m55710E(), this.UZM.BPI().m55730k(), this.f66184eT, this.UZM);
        }
        if (!TextUtils.isEmpty(wwa.mo59371zG())) {
            strMo59302dd = wwa.mo59371zG();
        } else if (TextUtils.isEmpty(wwa.Hjb())) {
            strMo59302dd = !TextUtils.isEmpty(wwa.mo59302dd()) ? wwa.mo59302dd() : "";
        } else {
            strMo59302dd = wwa.Hjb();
        }
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa3 = this.UZM;
        if (wwa3 != null && wwa3.dGX() != null && this.UZM.dGX().YFl() != null) {
            C6957GS.YFl((View) this.f66177GA, 0);
            C6957GS.YFl((View) this.pDU, 4);
            if (this.f66177GA != null) {
                C6859tN.YFl().YFl(this.UZM.dGX(), this.f66177GA, wwa);
                this.f66177GA.setOnClickListener(this.f66189mn);
                this.f66177GA.setOnTouchListener(this.f66189mn);
            }
        } else if (!TextUtils.isEmpty(strMo59302dd)) {
            C6957GS.YFl((View) this.f66177GA, 4);
            C6957GS.YFl((View) this.pDU, 0);
            TextView textView = this.pDU;
            if (textView != null) {
                textView.setText(strMo59302dd.substring(0, 1));
                this.pDU.setOnClickListener(this.f66189mn);
                this.pDU.setOnTouchListener(this.f66189mn);
            }
        }
        if (this.f66176EH != null && !TextUtils.isEmpty(strMo59302dd)) {
            this.f66176EH.setText(strMo59302dd);
        }
        C6957GS.YFl((View) this.f66176EH, 0);
        C6957GS.YFl((View) this.rkt, 0);
        int iMo59320ko = wwa.mo59320ko();
        if (iMo59320ko != 4) {
            strYFl = iMo59320ko != 5 ? C6133qO.YFl(this.f66182YI, "tt_video_mobile_go_detail") : C6133qO.YFl(this.f66182YI, "tt_video_dial_phone");
        } else {
            strYFl = C6133qO.YFl(this.f66182YI, "tt_video_download_apk");
        }
        TextView textView2 = this.rkt;
        if (textView2 != null) {
            textView2.setText(strYFl);
            this.rkt.setOnClickListener(this.f66189mn);
            this.rkt.setOnTouchListener(this.f66189mn);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN, com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5493Sg
    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ void YFl(Object obj, WeakReference weakReference, boolean z2) {
        YFl((com.bytedance.sdk.openadsdk.core.model.Wwa) obj, (WeakReference<Context>) weakReference, z2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    public void YFl(String str) {
        TextView textView = this.f66109UI;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.f66113ZU;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    public void YFl(boolean z2, boolean z3) {
        C6957GS.YFl(this.f66103Bh, 8);
        C6957GS.YFl(this.f66124mB, 8);
        C6957GS.YFl((View) this.f66195wN, 8);
        if (!this.wXo && !this.f66108RX) {
            C6957GS.YFl((View) this.f66123lu, 8);
            if ((this.f66183bZ & 2) != 2) {
                C6957GS.YFl((View) this.f66105GS, 8);
            }
        } else if ((this.f66183bZ & 1) == 1) {
            C6957GS.YFl((View) this.f66123lu, 8);
        }
        if (z3) {
            C6957GS.YFl((View) this.f66123lu, 8);
            C6957GS.YFl((View) this.f66105GS, 8);
        }
        mo58758tN(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    public void YFl(boolean z2, boolean z3, boolean z4) {
        C6957GS.YFl(this.f66103Bh, 0);
        if (this.f66108RX) {
            C6957GS.YFl(this.f66124mB, 0);
            C6957GS.YFl((View) this.f66113ZU, 0);
        } else if (z4) {
            C6957GS.YFl(this.f66124mB, 8);
        }
        C6957GS.YFl((View) this.f66195wN, (!z2 || this.f66194vc.getVisibility() == 0) ? 8 : 0);
        if (!this.wXo && !this.f66108RX) {
            if ((this.f66183bZ & 1) != 1 && !z4) {
                C6957GS.YFl((View) this.f66123lu, 0);
            }
            C6957GS.YFl((View) this.f66105GS, z4 ? 8 : 0);
        }
        C6957GS.YFl((View) this.f66107Ld, 0);
        C6957GS.YFl((View) this.Cqy, 0);
        C6957GS.YFl((View) this.dGX, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN, com.bytedance.sdk.openadsdk.core.widget.C6841qO.Sg
    /* JADX INFO: renamed from: eT */
    public void mo58756eT() {
        YFl(true, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN, com.bytedance.sdk.openadsdk.core.widget.C6841qO.Sg
    /* JADX INFO: renamed from: nc */
    public boolean mo58757nc() {
        return this.f66108RX;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    public void qsH() {
        C6957GS.m60097wN(this.f66194vc);
        C6957GS.m60097wN(this.f66121ko);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    /* JADX INFO: renamed from: tN */
    public void mo58758tN(boolean z2) {
        TextView textView = this.f66109UI;
        if (textView != null) {
            C6957GS.YFl((View) textView, (!this.wXo && z2) ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    /* JADX INFO: renamed from: vc */
    public void mo58759vc() {
        this.f66106Jc.removeMessages(1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN
    /* JADX INFO: renamed from: wN */
    public void mo58760wN() {
        this.f66106Jc.removeMessages(1);
        this.f66106Jc.sendMessageDelayed(this.f66106Jc.obtainMessage(1), 2000L);
    }
}
