package com.bytedance.sdk.openadsdk.component.reward.view;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.p138wN.InterfaceC6197eT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.NjR.C6277Sg;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractC6642wN;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.core.widget.rkt;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.Sco;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.ref.WeakReference;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.view.tN */
/* JADX INFO: loaded from: classes7.dex */
public class C6573tN extends C6826wN {
    private TextView AlY;

    /* JADX INFO: renamed from: Sg */
    private TextView f65977Sg;
    private rkt YFl;

    /* JADX INFO: renamed from: tN */
    private C6839lG f65978tN;

    /* JADX INFO: renamed from: vc */
    private com.bytedance.sdk.openadsdk.component.reward.YFl.YFl f65979vc;

    /* JADX INFO: renamed from: wN */
    private boolean f65980wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.view.tN$YFl */
    /* JADX INFO: loaded from: classes10.dex */
    private static class YFl implements com.bytedance.sdk.component.p138wN.rkt<Bitmap> {
        private final WeakReference<ImageView> AlY;

        /* JADX INFO: renamed from: Sg */
        private final String f65983Sg;
        private final Wwa YFl;

        /* JADX INFO: renamed from: tN */
        private final String f65984tN;

        public YFl(ImageView imageView, Wwa wwa, String str, String str2) {
            this.AlY = new WeakReference<>(imageView);
            this.YFl = wwa;
            this.f65983Sg = str;
            this.f65984tN = str2;
        }

        private void YFl(final int i3, final String str, final String str2) {
            C6247tN.YFl(new com.bytedance.sdk.component.qsH.qsH("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.component.reward.view.tN.YFl.1
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("error_code", i3);
                        jSONObject.put("description", i3 + StringUtils.PROCESS_POSTFIX_DELIMITER + str);
                        jSONObject.put("url", str2);
                    } catch (Throwable unused) {
                    }
                    C6247tN.m57909Sg(YFl.this.YFl, YFl.this.f65984tN, "load_vast_icon_fail", jSONObject);
                }
            });
        }

        @Override // com.bytedance.sdk.component.p138wN.rkt
        public void YFl(int i3, String str, @Nullable Throwable th) {
            YFl(i3, str, this.f65983Sg);
        }

        @Override // com.bytedance.sdk.component.p138wN.rkt
        public void YFl(InterfaceC6197eT<Bitmap> interfaceC6197eT) {
            if (interfaceC6197eT == null || interfaceC6197eT.mo57732Sg() == null) {
                return;
            }
            ImageView imageView = this.AlY.get();
            if (imageView != null) {
                imageView.setImageBitmap(interfaceC6197eT.mo57732Sg());
            }
            C6247tN.m57909Sg(this.YFl, this.f65984tN, "load_vast_icon_success", (JSONObject) null);
        }
    }

    public C6573tN(@NonNull Context context) {
        super(context);
        setOrientation(1);
        setVisibility(8);
        setBackgroundColor(-1);
    }

    private void AlY() {
        setOrientation(0);
        setGravity(16);
        Context context = getContext();
        setPadding(C6957GS.m60090tN(context, 16.0f), C6957GS.m60090tN(context, 12.0f), C6957GS.m60090tN(context, 16.0f), C6957GS.m60090tN(context, 12.0f));
        C6839lG c6839lG = new C6839lG(context);
        this.f65978tN = c6839lG;
        c6839lG.setBackgroundColor(0);
        this.f65978tN.setId(C6956GA.f67458Sg);
        addView(this.f65978tN, new LinearLayout.LayoutParams(C6957GS.m60090tN(context, 48.0f), C6957GS.m60090tN(context, 48.0f)));
        C6826wN c6826wN = new C6826wN(context);
        c6826wN.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.leftMargin = C6957GS.m60090tN(context, 12.0f);
        layoutParams.weight = 1.0f;
        addView(c6826wN, layoutParams);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        this.AlY = qsh;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        qsh.setEllipsize(truncateAt);
        this.AlY.setGravity(16);
        this.AlY.setSingleLine(true);
        this.AlY.setTextSize(2, 17.0f);
        this.AlY.setId(C6956GA.f67505tN);
        this.AlY.setTextColor(-16777216);
        c6826wN.addView(this.AlY, new LinearLayout.LayoutParams(-1, -2));
        rkt rktVar = new rkt(context);
        this.YFl = rktVar;
        rktVar.setId(C6956GA.f67508wN);
        c6826wN.addView(this.YFl, new LinearLayout.LayoutParams(-2, C6957GS.m60090tN(context, 14.0f)));
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh2 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        this.f65977Sg = qsh2;
        qsh2.setGravity(17);
        this.f65977Sg.setEllipsize(truncateAt);
        this.f65977Sg.setSingleLine(true);
        this.f65977Sg.setTextColor(-1);
        this.f65977Sg.setTextSize(2, 16.0f);
        this.f65977Sg.setId(520093705);
        this.f65977Sg.setBackground(YFl(context));
        this.f65977Sg.setText(this.f65979vc.f65809Sg.mo59325lL());
        addView(this.f65977Sg, new LinearLayout.LayoutParams(C6957GS.m60090tN(context, 164.0f), C6957GS.m60090tN(context, 36.0f)));
    }

    private static Drawable YFl(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#1A73E8"));
        gradientDrawable.setCornerRadius(C6957GS.m60090tN(context, 18.0f));
        return gradientDrawable;
    }

    private String getCnOrEnBtnText() {
        return this.f65979vc.f65809Sg.mo59320ko() != 4 ? "View" : "Install";
    }

    /* JADX INFO: renamed from: tN */
    private void m58600tN() {
        this.f65980wN = true;
        if (this.f65979vc.Cqy == 1) {
            m58601wN();
        } else {
            AlY();
        }
        if (this.f65977Sg == null) {
            this.f65977Sg = (TextView) this.f65979vc.f65827mB.findViewById(520093705);
        }
        Wwa wwa = this.f65979vc.f65809Sg;
        TextView textView = this.f65977Sg;
        if (textView != null) {
            textView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.tN.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    int width = ((ViewGroup) C6573tN.this.f65977Sg.getParent()).getWidth();
                    if (width > 0) {
                        C6573tN.this.f65977Sg.setMaxWidth((int) (width * 0.45f));
                    }
                }
            });
            if (!wwa.mo59368yn()) {
                this.f65977Sg.setText(wwa.Cfr() == 3 ? getButtonTextForNewStyleBar() : wwa.mo59325lL());
            } else if (wwa.mo59235Af() != null && TextUtils.isEmpty(wwa.mo59235Af().m59017vc())) {
                C6957GS.YFl((View) this.f65977Sg, 8);
            }
        }
        if (this.f65978tN != null && wwa.dGX() != null && !TextUtils.isEmpty(wwa.dGX().YFl())) {
            String strYFl = wwa.dGX().YFl();
            if (wwa.mo59368yn()) {
                com.bytedance.sdk.openadsdk.NjR.AlY.YFl(wwa.dGX()).mo57738tN(2).YFl(new C6277Sg(wwa, wwa.dGX().YFl(), new YFl(this.f65978tN, wwa, strYFl, this.f65979vc.f65835wN)));
                if (wwa.mo59235Af() != null && wwa.mo59235Af().m59010Sg() != null) {
                    wwa.mo59235Af().m59010Sg().m59033Sg(0L);
                }
            } else {
                C6859tN.YFl().YFl(wwa.dGX(), this.f65978tN, wwa);
            }
        }
        TextView textView2 = this.AlY;
        if (textView2 != null) {
            textView2.setText(wwa.Hjb());
        }
        rkt rktVar = this.YFl;
        if (rktVar != null) {
            C6957GS.YFl((TextView) null, rktVar, wwa);
        }
        if (this.f65979vc.Cqy == 2 && wwa.Cfr() == 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f65977Sg.getLayoutParams();
            layoutParams.height = C6957GS.m60090tN(this.f65979vc.BPI, 55.0f);
            layoutParams.topMargin = C6957GS.m60090tN(this.f65979vc.BPI, 20.0f);
            this.f65977Sg.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) getLayoutParams();
            layoutParams2.bottomMargin = C6957GS.m60090tN(this.f65979vc.BPI, 12.0f);
            setLayoutParams(layoutParams2);
        }
        m58602Sg();
    }

    /* JADX INFO: renamed from: wN */
    private void m58601wN() {
        Context context = getContext();
        setPadding(C6957GS.m60090tN(context, 16.0f), C6957GS.m60090tN(context, 16.0f), C6957GS.m60090tN(context, 16.0f), C6957GS.m60090tN(context, 24.0f));
        C6826wN c6826wN = new C6826wN(context);
        c6826wN.setOrientation(0);
        c6826wN.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = C6957GS.m60090tN(context, 12.0f);
        addView(c6826wN, layoutParams);
        C6839lG c6839lG = new C6839lG(context);
        this.f65978tN = c6839lG;
        c6839lG.setBackgroundColor(0);
        this.f65978tN.setId(C6956GA.f67458Sg);
        c6826wN.addView(this.f65978tN, new LinearLayout.LayoutParams(C6957GS.m60090tN(context, 48.0f), C6957GS.m60090tN(context, 48.0f)));
        C6826wN c6826wN2 = new C6826wN(context);
        c6826wN2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = C6957GS.m60090tN(context, 12.0f);
        c6826wN.addView(c6826wN2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        this.AlY = qsh;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        qsh.setEllipsize(truncateAt);
        this.AlY.setGravity(16);
        this.AlY.setSingleLine(true);
        this.AlY.setTextSize(2, 17.0f);
        this.AlY.setId(C6956GA.f67505tN);
        this.AlY.setTextColor(-16777216);
        c6826wN2.addView(this.AlY, new LinearLayout.LayoutParams(-1, -2));
        rkt rktVar = new rkt(context);
        this.YFl = rktVar;
        rktVar.setId(C6956GA.f67508wN);
        c6826wN2.addView(this.YFl, new LinearLayout.LayoutParams(-2, C6957GS.m60090tN(context, 14.0f)));
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh2 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        this.f65977Sg = qsh2;
        qsh2.setGravity(17);
        this.f65977Sg.setEllipsize(truncateAt);
        this.f65977Sg.setSingleLine(true);
        this.f65977Sg.setTextColor(-1);
        this.f65977Sg.setTextSize(2, 16.0f);
        this.f65977Sg.setId(520093705);
        this.f65977Sg.setBackground(YFl(context));
        this.f65977Sg.setText(this.f65979vc.f65809Sg.mo59325lL());
        addView(this.f65977Sg, new LinearLayout.LayoutParams(-1, C6957GS.m60090tN(context, 36.0f)));
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: Sg */
    public void m58602Sg() {
        AbstractC6642wN abstractC6642wNM58468wN = this.f65979vc.dXO.m58468wN();
        final C6639Sg c6639SgAlY = this.f65979vc.dXO.AlY();
        final Wwa wwa = this.f65979vc.f65809Sg;
        if (wwa.mo59308hQ() == null) {
            return;
        }
        if (wwa.Cfr() != 5 && this.f65977Sg != null) {
            if (wwa.mo59308hQ().f66619wN) {
                this.f65977Sg.setOnClickListener(abstractC6642wNM58468wN);
                this.f65977Sg.setOnTouchListener(abstractC6642wNM58468wN);
            } else {
                this.f65977Sg.setOnClickListener(c6639SgAlY);
            }
        }
        if (wwa.Cfr() != 5) {
            this.f65977Sg.setOnClickListener(abstractC6642wNM58468wN);
            this.AlY.setOnClickListener(abstractC6642wNM58468wN);
            this.YFl.setOnClickListener(abstractC6642wNM58468wN);
            this.f65978tN.setOnClickListener(abstractC6642wNM58468wN);
            return;
        }
        String str = "VAST_ICON";
        if (!wwa.mo59308hQ().f66619wN) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.tN.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    View.OnClickListener onClickListener2 = c6639SgAlY;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(view);
                    }
                    if (view == null || !"VAST_ICON".equals(view.getTag(570425345))) {
                        if (wwa.mo59235Af() != null) {
                            wwa.mo59235Af().YFl().DSW(C6573tN.this.f65979vc.VOe.DSW());
                        }
                    } else {
                        if (wwa.mo59235Af() == null || wwa.mo59235Af().m59010Sg() == null) {
                            return;
                        }
                        wwa.mo59235Af().m59010Sg().YFl(C6573tN.this.f65979vc.VOe.DSW());
                    }
                }
            };
            TextView textView = this.f65977Sg;
            if (textView != null) {
                textView.setOnClickListener(onClickListener);
            }
            TextView textView2 = this.AlY;
            if (textView2 != null && !TextUtils.isEmpty(textView2.getText())) {
                this.AlY.setOnClickListener(onClickListener);
            }
            C6839lG c6839lG = this.f65978tN;
            if (c6839lG != null) {
                c6839lG.setTag(570425345, "VAST_ICON");
                this.f65978tN.setOnClickListener(c6639SgAlY);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.p165Sg.DSW dsw = new com.bytedance.sdk.openadsdk.core.p165Sg.DSW("VAST_ACTION_BUTTON", wwa.mo59235Af(), abstractC6642wNM58468wN) { // from class: com.bytedance.sdk.openadsdk.component.reward.view.tN.2
        };
        com.bytedance.sdk.openadsdk.core.p165Sg.DSW dsw2 = new com.bytedance.sdk.openadsdk.core.p165Sg.DSW(str, wwa.mo59235Af(), abstractC6642wNM58468wN) { // from class: com.bytedance.sdk.openadsdk.component.reward.view.tN.3
        };
        TextView textView3 = this.f65977Sg;
        if (textView3 != null) {
            textView3.setOnClickListener(dsw);
            this.f65977Sg.setOnTouchListener(dsw);
        }
        C6839lG c6839lG2 = this.f65978tN;
        if (c6839lG2 != null) {
            c6839lG2.setOnClickListener(dsw2);
            this.f65978tN.setOnTouchListener(dsw2);
        }
        TextView textView4 = this.AlY;
        if (textView4 == null || TextUtils.isEmpty(textView4.getText())) {
            return;
        }
        this.AlY.setOnClickListener(dsw);
        this.AlY.setOnTouchListener(dsw);
    }

    public void YFl() {
        Keyframe keyframeOfFloat = Keyframe.ofFloat(0.0f, 0.0f);
        Keyframe keyframeOfFloat2 = Keyframe.ofFloat(0.65f, 1.0f);
        Keyframe keyframeOfFloat3 = Keyframe.ofFloat(0.765f, 0.9f);
        Keyframe keyframeOfFloat4 = Keyframe.ofFloat(0.88f, 1.0f);
        Keyframe keyframeOfFloat5 = Keyframe.ofFloat(0.95f, 0.95f);
        Keyframe keyframeOfFloat6 = Keyframe.ofFloat(1.0f, 1.0f);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofKeyframe("scaleX", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6), PropertyValuesHolder.ofKeyframe("scaleY", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6));
        objectAnimatorOfPropertyValuesHolder.setDuration(1000L);
        objectAnimatorOfPropertyValuesHolder.start();
    }

    public void YFl(com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl) {
        this.f65979vc = yFl;
        if (yFl.f65809Sg.Cfr() == 1) {
            m58600tN();
        }
    }

    protected String getButtonTextForNewStyleBar() {
        boolean zEquals;
        String strMo59325lL;
        String strDSW = Sco.DSW(this.f65979vc.BPI);
        if (strDSW == null) {
            strDSW = "";
        }
        try {
            zEquals = strDSW.equals(Locale.ENGLISH.getLanguage());
        } catch (Throwable unused) {
            zEquals = false;
        }
        if (TextUtils.isEmpty(this.f65979vc.f65809Sg.mo59325lL())) {
            strMo59325lL = this.f65979vc.f65809Sg.mo59320ko() != 4 ? "View" : "Install";
        } else {
            strMo59325lL = this.f65979vc.f65809Sg.mo59325lL();
            if (strMo59325lL == null || !Sco.m60130vc(strMo59325lL) || strMo59325lL.length() <= 2) {
                if (strMo59325lL != null && !Sco.m60130vc(strMo59325lL) && strMo59325lL.length() > 7 && zEquals) {
                    strMo59325lL = getCnOrEnBtnText();
                }
            } else if (zEquals) {
                strMo59325lL = getCnOrEnBtnText();
            }
        }
        if (zEquals && !Sco.m60130vc(strMo59325lL)) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f65977Sg.getLayoutParams();
            layoutParams.bottomMargin = C6957GS.m60090tN(this.f65979vc.BPI, 4.0f);
            this.f65977Sg.setLayoutParams(layoutParams);
        }
        return strMo59325lL;
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        if (i3 != 0 || this.f65980wN) {
            return;
        }
        m58600tN();
    }
}
