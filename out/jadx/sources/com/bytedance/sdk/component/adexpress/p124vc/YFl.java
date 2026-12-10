package com.bytedance.sdk.component.adexpress.p124vc;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.bytedance.sdk.component.adexpress.dynamic.p122wN.C6070eT;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class YFl extends TextSwitcher implements ViewSwitcher.ViewFactory, HandlerC6128bZ.YFl {
    private final int AlY;
    private int DSW;

    /* JADX INFO: renamed from: GA */
    private int f64483GA;
    private float NjR;

    /* JADX INFO: renamed from: Sg */
    private List<String> f64484Sg;
    Animation.AnimationListener YFl;
    private int YoT;

    /* JADX INFO: renamed from: eT */
    private int f64485eT;

    /* JADX INFO: renamed from: nc */
    private int f64486nc;
    private Handler pDU;
    private int qsH;

    /* JADX INFO: renamed from: tN */
    private int f64487tN;

    /* JADX INFO: renamed from: vc */
    private TextView f64488vc;

    /* JADX INFO: renamed from: wN */
    private Context f64489wN;

    public YFl(Context context, int i3, float f3, int i4, int i5) {
        super(context);
        this.f64484Sg = new ArrayList();
        this.f64487tN = 0;
        this.AlY = 1;
        this.pDU = new HandlerC6128bZ(Looper.getMainLooper(), this);
        this.YFl = new Animation.AnimationListener() { // from class: com.bytedance.sdk.component.adexpress.vc.YFl.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (YFl.this.f64488vc != null) {
                    YFl.this.f64488vc.setText("");
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        };
        this.f64489wN = context;
        this.qsH = i3;
        this.NjR = f3;
        this.f64486nc = i4;
        this.f64483GA = i5;
        m57370tN();
    }

    /* JADX INFO: renamed from: tN */
    private void m57370tN() {
        setFactory(this);
    }

    /* JADX INFO: renamed from: Sg */
    public void m57371Sg() {
        List<String> list = this.f64484Sg;
        if (list == null || list.size() <= 0) {
            return;
        }
        int i3 = this.f64487tN;
        this.f64487tN = i3 + 1;
        this.f64485eT = i3;
        setText(this.f64484Sg.get(i3));
        if (this.f64487tN > this.f64484Sg.size() - 1) {
            this.f64487tN = 0;
        }
    }

    public void YFl() {
        int i3 = this.YoT;
        if (i3 == 1) {
            setInAnimation(getContext(), C6133qO.NjR(this.f64489wN, "tt_text_animation_y_in"));
            setOutAnimation(getContext(), C6133qO.NjR(this.f64489wN, "tt_text_animation_y_out"));
        } else if (i3 == 0) {
            setInAnimation(getContext(), C6133qO.NjR(this.f64489wN, "tt_text_animation_x_in"));
            setOutAnimation(getContext(), C6133qO.NjR(this.f64489wN, "tt_text_animation_x_in"));
            getInAnimation().setInterpolator(new LinearInterpolator());
            getOutAnimation().setInterpolator(new LinearInterpolator());
            getInAnimation().setAnimationListener(this.YFl);
            getOutAnimation().setAnimationListener(this.YFl);
        }
        this.pDU.sendEmptyMessage(1);
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC6128bZ.YFl
    public void YFl(Message message) {
        if (message.what != 1) {
            return;
        }
        m57371Sg();
        this.pDU.sendEmptyMessageDelayed(1, this.DSW);
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        TextView textView = new TextView(getContext());
        this.f64488vc = textView;
        textView.setTextColor(this.qsH);
        this.f64488vc.setTextSize(this.NjR);
        this.f64488vc.setMaxLines(this.f64486nc);
        this.f64488vc.setTextAlignment(this.f64483GA);
        return this.f64488vc;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.pDU.sendEmptyMessageDelayed(1, this.DSW);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.pDU.removeMessages(1);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        try {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(C6070eT.m57344Sg(this.f64484Sg.get(this.f64485eT), this.NjR, false)[0], 1073741824), i3);
        } catch (Exception unused) {
            super.onMeasure(i3, i4);
        }
    }

    public void setAnimationDuration(int i3) {
        this.DSW = i3;
    }

    public void setAnimationText(List<String> list) {
        this.f64484Sg = list;
    }

    public void setAnimationType(int i3) {
        this.YoT = i3;
    }

    public void setMaxLines(int i3) {
        this.f64486nc = i3;
    }

    public void setTextColor(int i3) {
        this.qsH = i3;
    }

    public void setTextSize(float f3) {
        this.NjR = f3;
    }
}
