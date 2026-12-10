package com.bytedance.adsdk.p085Sg.p088tN.p090tN;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.adsdk.p085Sg.C5725nc;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.aIu;
import com.bytedance.adsdk.p085Sg.p091vc.C5770vc;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.tN.tN */
/* JADX INFO: loaded from: classes2.dex */
public class C5762tN extends AlY {
    private final LinearLayout.LayoutParams NjR;
    private String YoT;

    /* JADX INFO: renamed from: eT */
    private final List<TextView> f63301eT;

    /* JADX INFO: renamed from: nc */
    private final List<String> f63302nc;
    private LinearLayout qsH;

    public C5762tN(NjR njR, C5764wN c5764wN, Context context) {
        List<C5725nc.YFl> listM56260tN;
        super(njR, c5764wN);
        this.NjR = new LinearLayout.LayoutParams(-2, -2);
        this.f63302nc = new ArrayList();
        this.f63301eT = new ArrayList();
        C5725nc c5725nc = ((AlY) this).DSW;
        if (c5725nc == null || (listM56260tN = c5725nc.m56260tN()) == null || listM56260tN.size() <= 0) {
            return;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.qsH = linearLayout;
        int i3 = 0;
        linearLayout.setOrientation(0);
        this.qsH.setGravity(17);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(80);
        this.qsH.addView(linearLayout2);
        List<String> listYoT = YoT();
        while (i3 < listM56260tN.size()) {
            C5725nc.YFl yFl = listM56260tN.get(i3);
            TextView textView = new TextView(context);
            YFl(textView, yFl, (listYoT == null || i3 >= listYoT.size()) ? "" : listYoT.get(i3));
            int i4 = yFl.f63151vc;
            if (i4 != 0) {
                this.NjR.bottomMargin = (int) (i4 * C5770vc.YFl());
                linearLayout2.addView(textView, this.NjR);
            } else {
                linearLayout2.addView(textView);
            }
            i3++;
        }
        float fYFl = C5770vc.YFl();
        YFl(this.qsH, (int) (((AlY) this).DSW.YFl() * fYFl), (int) (((AlY) this).DSW.m56258Sg() * fYFl));
    }

    private static void YFl(View view, int i3, int i4) {
        view.layout(0, 0, i3, i4);
        view.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    private void YFl(TextView textView, C5725nc.YFl yFl, String str) {
        if (TextUtils.isEmpty(str)) {
            textView.setText("");
        } else {
            textView.setText(str);
        }
        if (!TextUtils.isEmpty(yFl.f63150tN)) {
            textView.setTextColor(Color.parseColor(yFl.f63150tN));
        }
        if (!TextUtils.isEmpty(yFl.AlY)) {
            textView.setBackgroundColor(Color.parseColor(yFl.AlY));
        }
        textView.setTextAlignment(4);
        textView.setTextSize(yFl.f63152wN);
    }

    private List<String> YoT() {
        NjR njR;
        aIu aiuM56175Ne;
        List<C5725nc.YFl> listM56260tN;
        if (((AlY) this).DSW == null || (njR = this.f63286Sg) == null || (aiuM56175Ne = njR.m56175Ne()) == null) {
            return null;
        }
        String strAlY = ((AlY) this).DSW.AlY();
        if ((!TextUtils.isEmpty(strAlY) || !TextUtils.isEmpty(this.YoT)) && (listM56260tN = ((AlY) this).DSW.m56260tN()) != null) {
            String strYFl = this.YoT;
            if (TextUtils.isEmpty(strYFl)) {
                strYFl = aiuM56175Ne.YFl(strAlY);
            }
            if (!TextUtils.isEmpty(strYFl)) {
                this.f63302nc.clear();
                for (int i3 = 0; i3 < listM56260tN.size(); i3++) {
                    C5725nc.YFl yFl = listM56260tN.get(i3);
                    int length = yFl.YFl;
                    int i4 = yFl.f63149Sg;
                    if (i4 == 0) {
                        this.f63302nc.add(strYFl);
                    } else {
                        if (length < 0) {
                            length += strYFl.length();
                        }
                        int length2 = i4 < 0 ? strYFl.length() + i4 : length + i4;
                        if (length2 > strYFl.length()) {
                            length2 = strYFl.length();
                        }
                        if (length < 0 || length >= strYFl.length() || length2 <= length) {
                            this.f63302nc.add("");
                        } else {
                            this.f63302nc.add(strYFl.substring(length, length2));
                        }
                    }
                }
                return this.f63302nc;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: tN */
    private void m56366tN(float f3) {
        List<C5725nc.YFl> listM56260tN;
        C5725nc c5725nc = ((AlY) this).DSW;
        if (c5725nc == null || (listM56260tN = c5725nc.m56260tN()) == null || listM56260tN.size() <= 0) {
            return;
        }
        this.qsH.setOrientation(0);
        this.qsH.setGravity(17);
        if (this.qsH.getChildCount() <= 0) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) this.qsH.getChildAt(0);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(80);
        this.qsH.removeAllViews();
        if (linearLayout.getChildCount() != listM56260tN.size()) {
            return;
        }
        List<String> listYoT = YoT();
        this.f63301eT.clear();
        int i3 = 0;
        while (i3 < listM56260tN.size()) {
            C5725nc.YFl yFl = listM56260tN.get(i3);
            TextView textView = (TextView) linearLayout.getChildAt(i3);
            this.f63301eT.add(textView);
            YFl(textView, yFl, (listYoT == null || i3 >= listYoT.size()) ? "" : listYoT.get(i3));
            i3++;
        }
        linearLayout.removeAllViews();
        for (int i4 = 0; i4 < listM56260tN.size(); i4++) {
            C5725nc.YFl yFl2 = listM56260tN.get(i4);
            TextView textView2 = this.f63301eT.get(i4);
            textView2.setAlpha(f3);
            linearLayout.setAlpha(f3);
            int i5 = yFl2.f63151vc;
            if (i5 != 0) {
                this.NjR.bottomMargin = (int) (i5 * C5770vc.YFl());
                linearLayout.addView(textView2, this.NjR);
            } else {
                linearLayout.addView(textView2);
            }
        }
        this.qsH.setAlpha(f3);
        this.qsH.addView(linearLayout);
        float fYFl = C5770vc.YFl();
        YFl(this.qsH, (int) (((AlY) this).DSW.YFl() * fYFl), (int) (((AlY) this).DSW.m56258Sg() * fYFl));
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p090tN.AlY, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo56344Sg(Canvas canvas, Matrix matrix, int i3) {
        if (this.qsH == null) {
            super.mo56344Sg(canvas, matrix, i3);
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        YFl(i3);
        m56366tN(m56364vc());
        this.qsH.draw(canvas);
        canvas.restore();
    }

    public void YFl(String str) {
        this.YoT = str;
    }
}
