package com.bytedance.adsdk.ugeno.p107vc.YFl;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.adsdk.ugeno.DSW.qsH;
import com.bytedance.adsdk.ugeno.p107vc.AlY;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class YFl extends LinearLayout {
    private Context AlY;
    private int DSW;
    private int NjR;

    /* JADX INFO: renamed from: Sg */
    private int f63740Sg;
    private List<View> YFl;
    private boolean qsH;

    /* JADX INFO: renamed from: tN */
    private int f63741tN;

    /* JADX INFO: renamed from: vc */
    private int f63742vc;

    /* JADX INFO: renamed from: wN */
    private int f63743wN;

    public YFl(Context context) {
        super(context);
        this.f63740Sg = -65536;
        this.f63741tN = -16776961;
        this.f63743wN = 5;
        this.f63742vc = 20;
        this.DSW = 20;
        this.AlY = context;
        this.YFl = new ArrayList();
        YFl();
    }

    /* JADX INFO: renamed from: Sg */
    private GradientDrawable m56638Sg(int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i3);
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: Sg */
    public void m56639Sg() {
        View view = new View(getContext());
        view.setClickable(false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f63742vc, this.DSW);
        int i3 = this.f63743wN;
        layoutParams.leftMargin = i3;
        layoutParams.rightMargin = i3;
        addView(view, layoutParams);
        view.setBackground(m56638Sg(this.f63741tN));
        this.YFl.add(view);
    }

    public void YFl() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        setGravity(17);
        setOrientation(0);
        layoutParams.bottomMargin = (int) qsH.YFl(this.AlY, 10.0f);
        setLayoutParams(layoutParams);
    }

    public void YFl(int i3) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f63742vc, this.DSW);
        int i4 = this.f63743wN;
        layoutParams.leftMargin = i4;
        layoutParams.rightMargin = i4;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.f63742vc, this.DSW);
        int i5 = this.f63743wN;
        layoutParams2.leftMargin = i5;
        layoutParams2.rightMargin = i5;
        int iYFl = AlY.YFl(this.qsH, this.NjR, this.YFl.size());
        int iYFl2 = AlY.YFl(this.qsH, i3, this.YFl.size());
        if (this.YFl.size() == 0) {
            iYFl2 = 0;
        }
        if (!this.YFl.isEmpty() && AlY.YFl(iYFl, this.YFl) && AlY.YFl(iYFl2, this.YFl)) {
            this.YFl.get(iYFl).setBackground(m56638Sg(this.f63741tN));
            this.YFl.get(iYFl).setLayoutParams(layoutParams2);
            this.YFl.get(iYFl2).setBackground(m56638Sg(this.f63740Sg));
            this.YFl.get(iYFl2).setLayoutParams(layoutParams);
            this.NjR = i3;
        }
    }

    public void YFl(int i3, int i4) {
        Iterator<View> it = this.YFl.iterator();
        while (it.hasNext()) {
            it.next().setBackground(m56638Sg(this.f63741tN));
        }
        if (i3 < 0 || i3 >= this.YFl.size()) {
            i3 = 0;
        }
        if (this.YFl.size() > 0) {
            this.YFl.get(i3).setBackground(m56638Sg(this.f63740Sg));
            this.NjR = i4;
        }
    }

    public int getSize() {
        return this.YFl.size();
    }

    public void setLoop(boolean z2) {
        this.qsH = z2;
    }

    public void setSelectedColor(int i3) {
        this.f63740Sg = i3;
    }

    public void setUnSelectedColor(int i3) {
        this.f63741tN = i3;
    }
}
