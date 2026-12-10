package com.mbridge.msdk.dycreator.baseview;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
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

/* JADX INFO: loaded from: classes9.dex */
public class MBTextView extends TextView implements InterBase, InterEffect {

    /* JADX INFO: renamed from: a */
    private boolean f122296a;
    public AttributeSet attrs;

    /* JADX INFO: renamed from: b */
    private Animator f122297b;

    /* JADX INFO: renamed from: c */
    private Map<String, String> f122298c;

    /* JADX INFO: renamed from: d */
    private Map<String, Boolean> f122299d;

    /* JADX INFO: renamed from: e */
    private String f122300e;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.baseview.MBTextView$1 */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class C162291 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f122301a;

        static {
            int[] iArr = new int[EnumC16211c.values().length];
            f122301a = iArr;
            try {
                iArr[EnumC16211c.layout_width.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f122301a[EnumC16211c.layout_height.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public MBTextView(Context context) {
        super(context);
        this.f122296a = false;
        this.f122300e = "";
    }

    public MBTextView(Context context, AttributeSet attributeSet) {
        super(context);
        this.f122296a = false;
        this.f122300e = "";
        this.attrs = attributeSet;
        try {
            this.f122298c = C16278c.m111829a(context, attributeSet);
            C16276a.m111826a(this, attributeSet);
            setLayoutParams(generateLayoutParams(attributeSet));
            C16278c.m111831a(this.f122298c, this);
        } catch (Exception e3) {
            C16489af.m112967b("TextView", e3.getMessage());
        }
    }

    public MBTextView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f122296a = false;
        this.f122300e = "";
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        HashMap mapM111728b = C16210b.m111720a().m111728b();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            EnumC16211c enumC16211c = (EnumC16211c) mapM111728b.get(attributeSet.getAttributeName(i3));
            if (enumC16211c != null) {
                int i4 = C162291.f122301a[enumC16211c.ordinal()];
                if (i4 == 1) {
                    String attributeValue = attributeSet.getAttributeValue(i3);
                    if (attributeValue.startsWith("f") || attributeValue.startsWith("m")) {
                        layoutParams.width = -1;
                    } else if (attributeValue.startsWith("wrap")) {
                        layoutParams.width = -2;
                    } else {
                        layoutParams.width = C16210b.m111720a().m111727b(attributeValue);
                    }
                } else if (i4 == 2) {
                    String attributeValue2 = attributeSet.getAttributeValue(i3);
                    if (attributeValue2.startsWith("f") || attributeValue2.startsWith("m")) {
                        layoutParams.height = -1;
                    } else if (attributeValue2.startsWith("wrap")) {
                        layoutParams.height = -2;
                    } else {
                        layoutParams.height = C16210b.m111720a().m111727b(attributeValue2);
                    }
                }
            }
        }
        return layoutParams;
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> map = this.f122298c;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f122298c.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> map = this.f122298c;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f122298c.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> map = this.f122298c;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f122298c.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> map = this.f122298c;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f122298c.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> map = this.f122298c;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f122298c.get("mbridgeStrategy");
    }

    @Override // android.view.View
    public boolean isFocused() {
        if (this.f122296a) {
            return true;
        }
        return super.isFocused();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Animator animator = this.f122297b;
        if (animator != null) {
            try {
                animator.start();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        Map<String, Boolean> map = this.f122299d;
        if (map != null && map.containsKey("mbridgeAttached") && this.f122299d.get("mbridgeAttached").booleanValue()) {
            new C16468k.a("mbridgeAttached").m112841a().m112838a(this.f122300e);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.f122297b;
        if (animator != null) {
            try {
                animator.cancel();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        Map<String, Boolean> map = this.f122299d;
        if (map != null && map.containsKey("mbridgeDetached") && this.f122299d.get("mbridgeDetached").booleanValue()) {
            new C16468k.a("mbridgeDetached").m112841a().m112838a(this.f122300e);
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterEffect
    public void setAnimator(Animator animator) {
        this.f122297b = animator;
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String str, CampaignEx campaignEx) {
        this.f122299d = C16278c.m111830a(str);
        if (campaignEx != null) {
            this.f122300e = campaignEx.getCampaignUnitId();
        }
    }
}
