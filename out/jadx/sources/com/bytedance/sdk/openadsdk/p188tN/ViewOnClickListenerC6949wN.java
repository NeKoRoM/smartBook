package com.bytedance.sdk.openadsdk.p188tN;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.p176wN.qsH;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.tN.wN */
/* JADX INFO: loaded from: classes.dex */
public class ViewOnClickListenerC6949wN extends C6826wN implements View.OnClickListener, C6945nc.tN {
    private StateListDrawable DSW;
    private final int qsH;

    /* JADX INFO: renamed from: vc */
    private FilterWord f67424vc;

    /* JADX INFO: renamed from: wN */
    private final C6945nc f67425wN;
    public static FilterWord YFl = new FilterWord("100:1", "GOOD");

    /* JADX INFO: renamed from: Sg */
    public static FilterWord f67422Sg = new FilterWord("100:2", "NOT_BAD");

    /* JADX INFO: renamed from: tN */
    public static FilterWord f67423tN = new FilterWord("100:3", "BAD");
    public static List<ViewOnClickListenerC6949wN> AlY = new ArrayList(3);

    public ViewOnClickListenerC6949wN(@NonNull Context context, int i3, C6945nc c6945nc) {
        super(context);
        this.qsH = i3;
        this.f67425wN = c6945nc;
        if (c6945nc != null) {
            c6945nc.YFl(this);
        }
        YFl(i3);
        YFl();
        m60043Sg();
        AlY.add(this);
    }

    /* JADX INFO: renamed from: Sg */
    private void m60043Sg() {
        qsH qsh = new qsH(getContext());
        qsh.setTextSize(this.f67425wN.NjR() ? 40 : 30);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.setMargins(0, C6957GS.m60090tN(getContext(), 12.0f), 0, C6957GS.m60090tN(getContext(), this.f67425wN.NjR() ? 8.0f : 4.0f));
        addView(qsh, layoutParams);
        YFl yFl = new YFl(getContext());
        yFl.setTextSize(this.f67425wN.NjR() ? 17 : 12);
        yFl.setTextColor(-16777216);
        yFl.setMaxLines(1);
        yFl.setSingleLine();
        yFl.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.setMargins(0, 0, 0, C6957GS.m60090tN(getContext(), 12.0f));
        addView(yFl, layoutParams2);
        int i3 = this.qsH;
        if (i3 == 1) {
            qsh.setText("😍");
            yFl.setText(C6133qO.YFl(getContext(), "tt_good"));
        } else if (i3 == 2) {
            yFl.setText(C6133qO.YFl(getContext(), "tt_not_bad"));
            qsh.setText("😐");
        } else {
            if (i3 != 3) {
                return;
            }
            yFl.setText(C6133qO.YFl(getContext(), "tt_bad"));
            qsh.setText("😡");
        }
    }

    private void YFl() {
        if (this.DSW == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(C6957GS.m60090tN(getContext(), 12.0f));
            gradientDrawable.setColor(Color.parseColor("#F8F8F8"));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setStroke(C6957GS.m60090tN(getContext(), 2.0f), Color.parseColor("#FE2C55"));
            gradientDrawable2.setCornerRadius(C6957GS.m60090tN(getContext(), 12.0f));
            gradientDrawable2.setColor(Color.parseColor("#12FE2C55"));
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.DSW = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_selected}, gradientDrawable2);
            this.DSW.addState(new int[0], gradientDrawable);
        }
        setBackground(this.DSW);
        setSelected(false);
        setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        setLayoutParams(layoutParams);
        setOnClickListener(this);
    }

    private void YFl(int i3) {
        if (i3 == 1) {
            this.f67424vc = YFl;
        } else if (i3 == 2) {
            this.f67424vc = f67422Sg;
        } else {
            if (i3 != 3) {
                return;
            }
            this.f67424vc = f67423tN;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.p188tN.C6945nc.tN
    public void YFl(FilterWord filterWord) {
        FilterWord filterWord2;
        if (filterWord == null || (filterWord2 = this.f67424vc) == null) {
            return;
        }
        setSelected(filterWord.equals(filterWord2));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (isSelected()) {
            this.f67425wN.YFl(C6945nc.YFl);
        } else {
            this.f67425wN.YFl(this.f67424vc);
        }
    }
}
