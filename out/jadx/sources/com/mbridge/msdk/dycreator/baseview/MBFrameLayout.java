package com.mbridge.msdk.dycreator.baseview;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.baseview.inter.InterEffect;
import com.mbridge.msdk.dycreator.p235a.C16210b;
import com.mbridge.msdk.dycreator.p235a.EnumC16211c;
import com.mbridge.msdk.dycreator.p240e.C16276a;
import com.mbridge.msdk.dycreator.p240e.C16278c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C16468k;
import com.mbridge.msdk.foundation.tools.C16489af;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MBFrameLayout extends FrameLayout implements InterBase, InterEffect {

    /* JADX INFO: renamed from: a */
    private Animator f122210a;

    /* JADX INFO: renamed from: b */
    private Map<String, String> f122211b;

    /* JADX INFO: renamed from: c */
    private Map<String, Boolean> f122212c;

    /* JADX INFO: renamed from: d */
    private String f122213d;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.baseview.MBFrameLayout$1 */
    /* JADX INFO: loaded from: classes11.dex */
    static /* synthetic */ class C162151 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f122214a;

        static {
            int[] iArr = new int[EnumC16211c.values().length];
            f122214a = iArr;
            try {
                iArr[EnumC16211c.layout_width.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f122214a[EnumC16211c.layout_height.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f122214a[EnumC16211c.layout_gravity.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f122214a[EnumC16211c.layout_marginLeft.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f122214a[EnumC16211c.layout_margin.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public MBFrameLayout(Context context, AttributeSet attributeSet) {
        super(context);
        this.f122213d = "";
        try {
            this.f122211b = C16278c.m111829a(context, attributeSet);
            C16276a.m111826a(this, attributeSet);
            setLayoutParams(generateLayoutParams(attributeSet));
            C16278c.m111831a(this.f122211b, this);
        } catch (Exception e3) {
            C16489af.m112967b("MBFrameLayout", e3.getMessage());
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, 0);
        HashMap mapM111728b = C16210b.m111720a().m111728b();
        layoutParams.width = -2;
        layoutParams.height = -2;
        int attributeCount = attributeSet.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            EnumC16211c enumC16211c = (EnumC16211c) mapM111728b.get(attributeSet.getAttributeName(i3));
            if (enumC16211c != null) {
                int i4 = C162151.f122214a[enumC16211c.ordinal()];
                if (i4 == 1) {
                    String attributeValue = attributeSet.getAttributeValue(i3);
                    if (attributeValue.startsWith("f") || attributeValue.startsWith("m")) {
                        layoutParams.width = -1;
                    } else if (attributeValue.startsWith("w")) {
                        layoutParams.width = -2;
                    } else {
                        layoutParams.width = C16210b.m111720a().m111727b(attributeValue);
                    }
                } else if (i4 == 2) {
                    String attributeValue2 = attributeSet.getAttributeValue(i3);
                    if (attributeValue2.startsWith("f") || attributeValue2.startsWith("m")) {
                        layoutParams.width = -1;
                    } else if (attributeValue2.startsWith("w")) {
                        layoutParams.width = -2;
                    } else {
                        layoutParams.height = C16210b.m111720a().m111727b(attributeValue2);
                    }
                } else if (i4 == 3) {
                    layoutParams.gravity = C16210b.m111720a().m111729c(attributeSet.getAttributeValue(i3));
                } else if (i4 == 4) {
                    layoutParams.leftMargin = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                } else if (i4 == 5) {
                    int iM111727b = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                    layoutParams.setMargins(iM111727b, iM111727b, iM111727b, iM111727b);
                }
            }
        }
        return layoutParams;
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> map = this.f122211b;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f122211b.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> map = this.f122211b;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f122211b.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> map = this.f122211b;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f122211b.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> map = this.f122211b;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f122211b.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> map = this.f122211b;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f122211b.get("mbridgeStrategy");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            Animator animator = this.f122210a;
            if (animator != null) {
                animator.start();
            }
        } catch (Exception e3) {
            C16489af.m112967b("MBFrameLayout", e3.getMessage());
        }
        Map<String, Boolean> map = this.f122212c;
        if (map != null && map.containsKey("mbridgeAttached") && this.f122212c.get("mbridgeAttached").booleanValue()) {
            new C16468k.a("mbridgeAttached").m112841a().m112838a(this.f122213d);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            Animator animator = this.f122210a;
            if (animator != null) {
                animator.cancel();
            }
        } catch (Exception e3) {
            C16489af.m112967b("MBFrameLayout", e3.getMessage());
        }
        Map<String, Boolean> map = this.f122212c;
        if (map != null && map.containsKey("mbridgeDetached") && this.f122212c.get("mbridgeDetached").booleanValue()) {
            new C16468k.a("mbridgeDetached").m112841a().m112838a(this.f122213d);
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterEffect
    public void setAnimator(Animator animator) {
        this.f122210a = animator;
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String str, CampaignEx campaignEx) {
        this.f122212c = C16278c.m111830a(str);
        if (campaignEx != null) {
            this.f122213d = campaignEx.getCampaignUnitId();
        }
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
    }
}
