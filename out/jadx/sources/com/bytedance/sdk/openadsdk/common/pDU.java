package com.bytedance.sdk.openadsdk.common;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.p188tN.C6945nc;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes2.dex */
public class pDU extends C6824tN implements C6945nc.Sg {
    private Context AlY;
    private final C6945nc DSW;

    /* JADX INFO: renamed from: Sg */
    private Wwa f65624Sg;
    private View YFl;

    /* JADX INFO: renamed from: tN */
    private YFl f65625tN;

    /* JADX INFO: renamed from: vc */
    private boolean f65626vc;

    /* JADX INFO: renamed from: wN */
    private String f65627wN;

    /* JADX INFO: loaded from: classes14.dex */
    public interface YFl {
        /* JADX INFO: renamed from: Sg */
        void mo58110Sg(View view);

        void YFl(View view);

        void YFl(FilterWord filterWord);
    }

    public pDU(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public pDU(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public pDU(@NonNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f65626vc = false;
        this.DSW = new C6945nc();
        YFl(context, attributeSet);
    }

    public pDU(@NonNull Context context, @NonNull Wwa wwa) {
        this(context.getApplicationContext());
        this.f65624Sg = wwa;
        this.AlY = context;
        AlY();
        m58271wN();
    }

    private void AlY() {
        this.DSW.YFl(this.f65624Sg.uGS());
        this.DSW.YFl(this);
    }

    private void YFl(Context context, AttributeSet attributeSet) {
        setClickable(true);
        setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.pDU.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (pDU.this.DSW != null) {
                    pDU.this.DSW.m60035wN();
                } else {
                    pDU.this.m58272Sg();
                }
            }
        });
        setBackgroundColor(Color.parseColor("#80000000"));
        this.YFl = new com.bytedance.sdk.openadsdk.p188tN.NjR(context, this.DSW);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        layoutParams.leftMargin = C6957GS.m60090tN(getContext(), 20.0f);
        layoutParams.rightMargin = C6957GS.m60090tN(getContext(), 20.0f);
        this.YFl.setLayoutParams(layoutParams);
        this.YFl.setClickable(true);
        m58271wN();
    }

    /* JADX INFO: renamed from: vc */
    private com.bytedance.sdk.openadsdk.tN.YoT.YFl m58270vc() {
        return new com.bytedance.sdk.openadsdk.tN.YoT.YFl() { // from class: com.bytedance.sdk.openadsdk.common.pDU.2
            @Override // com.bytedance.sdk.openadsdk.tN.YoT.YFl
            /* JADX INFO: renamed from: Sg */
            public void mo58274Sg() {
                pDU.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.tN.YoT.YFl
            public void YFl() {
                pDU.this.setVisibility(8);
            }

            @Override // com.bytedance.sdk.openadsdk.tN.YoT.YFl
            public void YFl(int i3, FilterWord filterWord, String str) {
                pDU.this.DSW.m60032tN(str);
                pDU.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.tN.YoT.YFl
            /* JADX INFO: renamed from: tN */
            public void mo58275tN() {
                pDU.this.setVisibility(0);
            }
        };
    }

    /* JADX INFO: renamed from: wN */
    private void m58271wN() {
        C6945nc c6945nc;
        Wwa wwa = this.f65624Sg;
        if (wwa == null || (c6945nc = this.DSW) == null) {
            return;
        }
        c6945nc.YFl(wwa.mo59282UT());
    }

    /* JADX INFO: renamed from: Sg */
    public void m58272Sg() {
        setVisibility(8);
        this.f65626vc = false;
        YFl yFl = this.f65625tN;
        if (yFl != null) {
            yFl.mo58110Sg(this);
        }
    }

    public void YFl() {
        if (this.YFl.getParent() == null) {
            addView(this.YFl);
        }
        setVisibility(0);
        this.f65626vc = true;
        YFl yFl = this.f65625tN;
        if (yFl != null) {
            yFl.YFl(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.p188tN.C6945nc.Sg
    public void YFl(int i3) {
        if (C6945nc.f67405Sg != i3) {
            if (C6945nc.f67406tN == i3) {
                m58272Sg();
                return;
            } else {
                if (C6945nc.f67407wN == i3) {
                    m58273tN();
                    return;
                }
                return;
            }
        }
        FilterWord filterWordM60030Sg = this.DSW.m60030Sg();
        if (filterWordM60030Sg == null || C6945nc.YFl.equals(filterWordM60030Sg)) {
            return;
        }
        YFl yFl = this.f65625tN;
        if (yFl != null) {
            try {
                yFl.YFl(filterWordM60030Sg);
            } catch (Throwable unused) {
            }
        }
        m58272Sg();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C6945nc c6945nc = this.DSW;
        if (c6945nc != null) {
            c6945nc.YFl();
        }
    }

    public void setCallback(YFl yFl) {
        this.f65625tN = yFl;
    }

    public void setDislikeSource(String str) {
        this.f65627wN = str;
        this.DSW.m60031Sg(str);
    }

    /* JADX INFO: renamed from: tN */
    public void m58273tN() {
        Context context = this.AlY;
        if (context instanceof Activity) {
            boolean zIsFinishing = ((Activity) context).isFinishing();
            com.bytedance.sdk.openadsdk.p188tN.YoT yoT = new com.bytedance.sdk.openadsdk.p188tN.YoT(this.AlY, this.DSW);
            yoT.YFl(m58270vc());
            yoT.YFl(this.f65624Sg.uGS(), this.f65624Sg.mo59336ni().toString());
            yoT.YFl(this.f65627wN);
            if (zIsFinishing || yoT.isShowing()) {
                return;
            }
            yoT.show();
        }
    }
}
