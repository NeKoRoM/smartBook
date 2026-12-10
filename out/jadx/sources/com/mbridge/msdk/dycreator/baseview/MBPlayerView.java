package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.p235a.C16210b;
import com.mbridge.msdk.dycreator.p235a.EnumC16211c;
import com.mbridge.msdk.dycreator.p240e.C16276a;
import com.mbridge.msdk.dycreator.p240e.C16278c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C16468k;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.playercommon.PlayerView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class MBPlayerView extends PlayerView implements InterBase {

    /* JADX INFO: renamed from: a */
    private float f122241a;

    /* JADX INFO: renamed from: b */
    private float f122242b;

    /* JADX INFO: renamed from: c */
    private Map<String, String> f122243c;

    /* JADX INFO: renamed from: d */
    private Map<String, Boolean> f122244d;

    /* JADX INFO: renamed from: e */
    private String f122245e;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.baseview.MBPlayerView$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C162221 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f122246a;

        static {
            int[] iArr = new int[EnumC16211c.values().length];
            f122246a = iArr;
            try {
                iArr[EnumC16211c.layout_width.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f122246a[EnumC16211c.layout_height.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f122246a[EnumC16211c.layout_centerHorizontal.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f122246a[EnumC16211c.layout_centerVertical.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f122246a[EnumC16211c.layout_weight.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f122246a[EnumC16211c.gravity.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f122246a[EnumC16211c.layout_margin.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f122246a[EnumC16211c.layout_marginLeft.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f122246a[EnumC16211c.layout_marginRight.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f122246a[EnumC16211c.layout_marginTop.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f122246a[EnumC16211c.layout_marginBottom.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f122246a[EnumC16211c.layout_gravity.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public MBPlayerView(Context context) {
        super(context);
        this.f122245e = "";
    }

    public MBPlayerView(Context context, AttributeSet attributeSet) {
        super(context);
        this.f122245e = "";
        try {
            this.f122243c = C16278c.m111829a(context, attributeSet);
            C16276a.m111826a(this, attributeSet);
            setLayoutParams(generateLayoutParams(attributeSet));
            C16278c.m111831a(this.f122243c, this);
        } catch (Exception e3) {
            C16489af.m112967b("MBLinearLayout", e3.getMessage());
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        HashMap mapM111728b = C16210b.m111720a().m111728b();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            EnumC16211c enumC16211c = (EnumC16211c) mapM111728b.get(attributeSet.getAttributeName(i3));
            if (enumC16211c != null) {
                switch (C162221.f122246a[enumC16211c.ordinal()]) {
                    case 1:
                        String attributeValue = attributeSet.getAttributeValue(i3);
                        if (attributeValue.startsWith("f") || attributeValue.startsWith("m")) {
                            layoutParams.width = -1;
                        } else if (attributeValue.startsWith("wrap")) {
                            layoutParams.width = -2;
                        } else {
                            layoutParams.width = C16210b.m111720a().m111727b(attributeValue);
                        }
                        break;
                    case 2:
                        String attributeValue2 = attributeSet.getAttributeValue(i3);
                        if (attributeValue2.startsWith("f") || attributeValue2.startsWith("m")) {
                            layoutParams.height = -1;
                        } else if (attributeValue2.startsWith("wrap")) {
                            layoutParams.height = -2;
                        } else {
                            layoutParams.height = C16210b.m111720a().m111727b(attributeValue2);
                        }
                        break;
                    case 3:
                        layoutParams.gravity = 1;
                        break;
                    case 4:
                        layoutParams.gravity = 16;
                        break;
                    case 5:
                        layoutParams.weight = attributeSet.getAttributeFloatValue(i3, 0.0f);
                        break;
                    case 6:
                        setGravity(C16210b.m111720a().m111729c(attributeSet.getAttributeValue(i3)));
                        break;
                    case 7:
                        int iM111727b = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        layoutParams.bottomMargin = iM111727b;
                        layoutParams.leftMargin = iM111727b;
                        layoutParams.rightMargin = iM111727b;
                        layoutParams.topMargin = iM111727b;
                        break;
                    case 8:
                        layoutParams.leftMargin = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        break;
                    case 9:
                        layoutParams.rightMargin = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        break;
                    case 10:
                        layoutParams.topMargin = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        break;
                    case 11:
                        layoutParams.bottomMargin = C16210b.m111720a().m111727b(attributeSet.getAttributeValue(i3));
                        break;
                    case 12:
                        layoutParams.gravity = C16210b.m111720a().m111729c(attributeSet.getAttributeValue(i3));
                        break;
                }
            }
        }
        return layoutParams;
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> map = this.f122243c;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f122243c.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> map = this.f122243c;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f122243c.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> map = this.f122243c;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f122243c.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> map = this.f122243c;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f122243c.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> map = this.f122243c;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f122243c.get("mbridgeStrategy");
    }

    public float getxInScreen() {
        return this.f122241a;
    }

    public float getyInScreen() {
        return this.f122242b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> map = this.f122244d;
        if (map != null && map.containsKey("mbridgeAttached") && this.f122244d.get("mbridgeAttached").booleanValue()) {
            new C16468k.a("mbridgeAttached").m112841a().m112838a(this.f122245e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> map = this.f122244d;
        if (map != null && map.containsKey("mbridgeDetached") && this.f122244d.get("mbridgeDetached").booleanValue()) {
            new C16468k.a("mbridgeDetached").m112841a().m112838a(this.f122245e);
        }
    }

    @Override // com.mbridge.msdk.playercommon.PlayerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f122241a = motionEvent.getRawX();
        this.f122242b = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String str, CampaignEx campaignEx) {
        this.f122244d = C16278c.m111830a(str);
        if (campaignEx != null) {
            this.f122245e = campaignEx.getCampaignUnitId();
        }
    }
}
