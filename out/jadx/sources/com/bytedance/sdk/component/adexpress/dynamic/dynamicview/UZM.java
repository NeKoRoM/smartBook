package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.p122wN.C6070eT;
import com.bytedance.sdk.component.utils.C6133qO;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.text.DecimalFormat;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class UZM extends C6043vc {
    public UZM(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        this.qsH += 6;
        if (this.YoT.m57114mB()) {
            com.bytedance.sdk.component.adexpress.p124vc.YFl yFl = new com.bytedance.sdk.component.adexpress.p124vc.YFl(context, this.YoT.DSW(), this.YoT.m57123wN(), 1, this.YoT.qsH());
            this.f64346EH = yFl;
            yFl.setMaxLines(1);
        } else {
            TextView textView = new TextView(context);
            this.f64346EH = textView;
            textView.setIncludeFontPadding(false);
        }
        this.f64346EH.setTag(Integer.valueOf(getClickArea()));
        addView(this.f64346EH, getWidgetLayoutParams());
    }

    private boolean YFl() {
        DynamicRootView dynamicRootView = this.pDU;
        return (dynamicRootView == null || dynamicRootView.getRenderRequest() == null || this.pDU.getRenderRequest().m56948nc() == 4) ? false : true;
    }

    /* JADX INFO: renamed from: eT */
    private void m57310eT() {
        if (this.f64346EH instanceof com.bytedance.sdk.component.adexpress.p124vc.YFl) {
            String text = getText();
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(text);
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    arrayList.add(jSONArray.optString(i3));
                }
            } catch (JSONException unused) {
                arrayList.add(text);
            }
            ((com.bytedance.sdk.component.adexpress.p124vc.YFl) this.f64346EH).setMaxLines(1);
            ((com.bytedance.sdk.component.adexpress.p124vc.YFl) this.f64346EH).setTextColor(this.YoT.DSW());
            ((com.bytedance.sdk.component.adexpress.p124vc.YFl) this.f64346EH).setTextSize(this.YoT.m57123wN());
            ((com.bytedance.sdk.component.adexpress.p124vc.YFl) this.f64346EH).setAnimationText(arrayList);
            ((com.bytedance.sdk.component.adexpress.p124vc.YFl) this.f64346EH).setAnimationType(this.YoT.m57102ZU());
            ((com.bytedance.sdk.component.adexpress.p124vc.YFl) this.f64346EH).setAnimationDuration(this.YoT.m57097UI() * 1000);
            ((com.bytedance.sdk.component.adexpress.p124vc.YFl) this.f64346EH).YFl();
        }
    }

    /* JADX INFO: renamed from: nc */
    private void m57311nc() {
        int iYFl;
        if (TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "source") || TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "title") || TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "text_star")) {
            int[] iArrM57344Sg = C6070eT.m57344Sg(this.YoT.m57122vc(), this.YoT.m57123wN(), true);
            int iYFl2 = (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(getContext(), this.YoT.m57096Sg());
            int iYFl3 = (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(getContext(), this.YoT.m57120tN());
            int iYFl4 = (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(getContext(), this.YoT.AlY());
            int iYFl5 = (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(getContext(), this.YoT.YFl());
            int iMin = Math.min(iYFl2, iYFl5);
            if (TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "source") && (iYFl = ((this.qsH - ((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(getContext(), this.YoT.m57123wN()))) - iYFl2) - iYFl5) > 1 && iYFl <= iMin * 2) {
                int i3 = iYFl / 2;
                this.f64346EH.setPadding(iYFl3, iYFl2 - i3, iYFl4, iYFl5 - (iYFl - i3));
                return;
            }
            int i4 = (((iArrM57344Sg[1] + iYFl2) + iYFl5) - this.qsH) - 2;
            if (i4 <= 1) {
                return;
            }
            if (i4 <= iMin * 2) {
                int i5 = i4 / 2;
                this.f64346EH.setPadding(iYFl3, iYFl2 - i5, iYFl4, iYFl5 - (i4 - i5));
            } else if (i4 > iYFl2 + iYFl5) {
                final int i6 = (i4 - iYFl2) - iYFl5;
                this.f64346EH.setPadding(iYFl3, 0, iYFl4, 0);
                if (i6 <= ((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(getContext(), 1.0f)) + 1) {
                    ((TextView) this.f64346EH).setTextSize(this.YoT.m57123wN() - 1.0f);
                } else if (i6 <= (((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(getContext(), 1.0f)) + 1) * 2) {
                    ((TextView) this.f64346EH).setTextSize(this.YoT.m57123wN() - 2.0f);
                } else {
                    post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.UZM.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ViewGroup.LayoutParams layoutParams = UZM.this.f64346EH.getLayoutParams();
                                UZM uzm = UZM.this;
                                layoutParams.height = uzm.qsH + i6;
                                uzm.f64346EH.setLayoutParams(layoutParams);
                                UZM.this.f64346EH.setTranslationY(-i6);
                                ((ViewGroup) UZM.this.f64346EH.getParent()).setClipChildren(false);
                                ((ViewGroup) UZM.this.f64346EH.getParent().getParent()).setClipChildren(false);
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            } else if (iYFl2 > iYFl5) {
                this.f64346EH.setPadding(iYFl3, iYFl2 - (i4 - iMin), iYFl4, iYFl5 - iMin);
            } else {
                this.f64346EH.setPadding(iYFl3, iYFl2 - iMin, iYFl4, iYFl5 - (i4 - iMin));
            }
        }
        if (TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "fillButton")) {
            this.f64346EH.setTextAlignment(2);
            ((TextView) this.f64346EH).setGravity(17);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sco
    public boolean NjR() {
        int i3;
        double d3;
        super.NjR();
        if (TextUtils.isEmpty(getText())) {
            this.f64346EH.setVisibility(4);
            return true;
        }
        if (this.YoT.m57114mB()) {
            m57310eT();
            return true;
        }
        ((TextView) this.f64346EH).setText(this.YoT.m57122vc());
        ((TextView) this.f64346EH).setTextDirection(5);
        this.f64346EH.setTextAlignment(this.YoT.qsH());
        ((TextView) this.f64346EH).setTextColor(this.YoT.DSW());
        ((TextView) this.f64346EH).setTextSize(this.YoT.m57123wN());
        if (this.YoT.m57094Ne()) {
            int iVOe = this.YoT.VOe();
            if (iVOe > 0) {
                ((TextView) this.f64346EH).setLines(iVOe);
                ((TextView) this.f64346EH).setEllipsize(TextUtils.TruncateAt.END);
            }
        } else {
            ((TextView) this.f64346EH).setMaxLines(1);
            ((TextView) this.f64346EH).setGravity(17);
            ((TextView) this.f64346EH).setEllipsize(TextUtils.TruncateAt.END);
        }
        com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh = this.f64347GA;
        if (qsh != null && qsh.m57167nc() != null) {
            if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg() && YFl() && (TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "text_star") || TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "score-count") || TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "score-count-type-1") || TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "score-count-type-2"))) {
                setVisibility(8);
                return true;
            }
            if (TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "score-count") || TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "score-count-type-2")) {
                try {
                    try {
                        i3 = Integer.parseInt(getText());
                    } catch (NumberFormatException unused) {
                        i3 = -1;
                    }
                    if (i3 < 0) {
                        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
                            setVisibility(8);
                            return true;
                        }
                        this.f64346EH.setVisibility(0);
                    }
                    if (TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "score-count-type-2")) {
                        ((TextView) this.f64346EH).setText(String.format(new DecimalFormat("(###,###,###)").format(i3), Integer.valueOf(i3)));
                        ((TextView) this.f64346EH).setGravity(17);
                        return true;
                    }
                    YFl((TextView) this.f64346EH, i3, getContext(), "tt_comment_num");
                } catch (Exception unused2) {
                }
            } else if (TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "text_star")) {
                try {
                    d3 = Double.parseDouble(getText());
                } catch (Exception e3) {
                    com.bytedance.sdk.component.utils.YoT.YFl("DynamicStarView applyNativeStyle", e3.toString());
                    d3 = -1.0d;
                }
                if (d3 < 0.0d || d3 > 5.0d) {
                    if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
                        setVisibility(8);
                        return true;
                    }
                    this.f64346EH.setVisibility(0);
                }
                ((TextView) this.f64346EH).setIncludeFontPadding(false);
                ((TextView) this.f64346EH).setText(String.format("%.1f", Double.valueOf(d3)));
            } else if (TextUtils.equals("privacy-detail", this.f64347GA.m57167nc().m57288Sg())) {
                ((TextView) this.f64346EH).setText("Permission list | Privacy policy");
            } else if (TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "development-name")) {
                ((TextView) this.f64346EH).setText(C6133qO.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), "tt_text_privacy_development") + getText());
            } else if (TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "app-version")) {
                ((TextView) this.f64346EH).setText(C6133qO.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), "tt_text_privacy_app_version") + getText());
            } else {
                ((TextView) this.f64346EH).setText(getText());
            }
            this.f64346EH.setTextAlignment(this.YoT.qsH());
            ((TextView) this.f64346EH).setGravity(this.YoT.NjR());
            if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
                m57311nc();
            }
        }
        return true;
    }

    public void YFl(TextView textView, int i3, Context context, String str) {
        textView.setText("(" + String.format(C6133qO.YFl(context, str), Integer.valueOf(i3)) + ")");
        if (i3 == -1) {
            textView.setVisibility(8);
        }
    }

    public String getText() {
        String strM57122vc = this.YoT.m57122vc();
        if (TextUtils.isEmpty(strM57122vc)) {
            if (!com.bytedance.sdk.component.adexpress.AlY.m56889Sg() && TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "text_star")) {
                strM57122vc = CampaignEx.CLICKMODE_ON;
            }
            if (!com.bytedance.sdk.component.adexpress.AlY.m56889Sg() && TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "score-count")) {
                strM57122vc = "6870";
            }
        }
        return (TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "title") || TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "subtitle")) ? strM57122vc.replace("\n", "") : strM57122vc;
    }
}
