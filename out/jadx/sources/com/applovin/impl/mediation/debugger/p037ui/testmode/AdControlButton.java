package com.applovin.impl.mediation.debugger.p037ui.testmode;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.applovin.impl.AbstractC5118t3;
import com.applovin.impl.C4778o;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.C5388R;

/* JADX INFO: loaded from: classes3.dex */
public class AdControlButton extends RelativeLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private final GradientDrawable f56553a;

    /* JADX INFO: renamed from: b */
    private final Button f56554b;

    /* JADX INFO: renamed from: c */
    private final C4778o f56555c;

    /* JADX INFO: renamed from: d */
    private EnumC4670b f56556d;

    /* JADX INFO: renamed from: f */
    private MaxAdFormat f56557f;

    /* JADX INFO: renamed from: g */
    private InterfaceC4669a f56558g;

    /* JADX INFO: renamed from: com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton$a */
    public interface InterfaceC4669a {
        void onClick(AdControlButton adControlButton);
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton$b */
    /* JADX INFO: loaded from: classes8.dex */
    public enum EnumC4670b {
        LOAD,
        LOADING,
        SHOW
    }

    public AdControlButton(Context context) {
        this(context, null, 0);
    }

    public AdControlButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AdControlButton(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f56553a = gradientDrawable;
        Button button = new Button(getContext());
        this.f56554b = button;
        C4778o c4778o = new C4778o(getContext(), 20, R.attr.progressBarStyleSmall);
        this.f56555c = c4778o;
        EnumC4670b enumC4670b = EnumC4670b.LOAD;
        this.f56556d = enumC4670b;
        setBackgroundColor(0);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1, 17));
        button.setOnClickListener(this);
        frameLayout.addView(button, new FrameLayout.LayoutParams(-1, -1, 17));
        gradientDrawable.setCornerRadius(20.0f);
        button.setBackground(gradientDrawable);
        m49952a();
        c4778o.setColor(-1);
        addView(c4778o, new FrameLayout.LayoutParams(-1, -1, 17));
        m49954c(enumC4670b);
    }

    /* JADX INFO: renamed from: a */
    private int m49951a(EnumC4670b enumC4670b) {
        if (EnumC4670b.LOAD != enumC4670b && EnumC4670b.LOADING != enumC4670b) {
            return AbstractC5118t3.m52562a(C5388R.color.applovin_sdk_adControlbutton_brightBlueColor, getContext());
        }
        return AbstractC5118t3.m52562a(C5388R.color.applovin_sdk_brand_color, getContext());
    }

    /* JADX INFO: renamed from: a */
    private void m49952a() {
        this.f56554b.setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[0]}, new int[]{AbstractC5118t3.m52562a(C5388R.color.applovin_sdk_highlightTextColor, getContext()), -1}));
    }

    /* JADX INFO: renamed from: b */
    private String m49953b(EnumC4670b enumC4670b) {
        if (EnumC4670b.LOAD == enumC4670b) {
            return "Load";
        }
        return EnumC4670b.LOADING == enumC4670b ? "" : "Show";
    }

    /* JADX INFO: renamed from: c */
    private void m49954c(EnumC4670b enumC4670b) {
        if (EnumC4670b.LOADING == enumC4670b) {
            setEnabled(false);
            this.f56555c.m50335a();
        } else {
            setEnabled(true);
            this.f56555c.m50336b();
        }
        this.f56554b.setText(m49953b(enumC4670b));
        this.f56553a.setColor(m49951a(enumC4670b));
    }

    public EnumC4670b getControlState() {
        return this.f56556d;
    }

    public MaxAdFormat getFormat() {
        return this.f56557f;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC4669a interfaceC4669a = this.f56558g;
        if (interfaceC4669a != null) {
            interfaceC4669a.onClick(this);
        }
    }

    public void setControlState(EnumC4670b enumC4670b) {
        if (this.f56556d != enumC4670b) {
            m49954c(enumC4670b);
        }
        this.f56556d = enumC4670b;
    }

    public void setFormat(MaxAdFormat maxAdFormat) {
        this.f56557f = maxAdFormat;
    }

    public void setOnClickListener(InterfaceC4669a interfaceC4669a) {
        this.f56558g = interfaceC4669a;
    }
}
