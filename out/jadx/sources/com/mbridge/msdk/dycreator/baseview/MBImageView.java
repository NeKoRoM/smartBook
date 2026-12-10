package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.p235a.C16210b;
import com.mbridge.msdk.dycreator.p235a.EnumC16211c;
import com.mbridge.msdk.dycreator.p240e.C16276a;
import com.mbridge.msdk.dycreator.p240e.C16278c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C16468k;
import com.mbridge.msdk.foundation.tools.C16489af;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public class MBImageView extends ImageView implements InterBase {

    /* JADX INFO: renamed from: a */
    private Map<String, Boolean> f122223a;

    /* JADX INFO: renamed from: b */
    private String f122224b;

    /* JADX INFO: renamed from: c */
    private Map<String, String> f122225c;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.baseview.MBImageView$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C162181 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f122226a;

        static {
            int[] iArr = new int[EnumC16211c.values().length];
            f122226a = iArr;
            try {
                iArr[EnumC16211c.layout_width.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f122226a[EnumC16211c.layout_height.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f122226a[EnumC16211c.visibility.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public MBImageView(Context context, AttributeSet attributeSet) {
        super(context);
        this.f122224b = "";
        if (context != null && attributeSet != null) {
            try {
                this.f122225c = C16278c.m111829a(context, attributeSet);
            } catch (Exception e3) {
                C16489af.m112967b("MBImageView", e3.getMessage());
                return;
            }
        }
        C16276a.m111826a(this, attributeSet);
        setLayoutParams(generateLayoutParams(context, attributeSet));
        C16278c.m111831a(this.f122225c, this);
    }

    public ViewGroup.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        HashMap<String, EnumC16211c> mapM111730c = C16210b.m111720a().m111730c();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            EnumC16211c enumC16211c = mapM111730c.get(attributeSet.getAttributeName(i3));
            if (enumC16211c != null) {
                int i4 = C162181.f122226a[enumC16211c.ordinal()];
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
                } else if (i4 == 3) {
                    String attributeValue3 = attributeSet.getAttributeValue(i3);
                    if (!TextUtils.isEmpty(attributeValue3)) {
                        if (attributeValue3.equals("invisible")) {
                            setVisibility(4);
                        } else if (attributeValue3.equalsIgnoreCase("gone")) {
                            setVisibility(8);
                        }
                    }
                }
            }
        }
        return layoutParams;
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> map = this.f122225c;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f122225c.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> map = this.f122225c;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f122225c.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> map = this.f122225c;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f122225c.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> map = this.f122225c;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f122225c.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> map = this.f122225c;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f122225c.get("mbridgeStrategy");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> map = this.f122223a;
        if (map != null && map.containsKey("mbridgeAttached") && this.f122223a.get("mbridgeAttached").booleanValue()) {
            new C16468k.a("mbridgeAttached").m112841a().m112838a(this.f122224b);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> map = this.f122223a;
        if (map != null && map.containsKey("mbridgeDetached") && this.f122223a.get("mbridgeDetached").booleanValue()) {
            new C16468k.a("mbridgeDetached").m112841a().m112838a(this.f122224b);
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String str, CampaignEx campaignEx) {
        this.f122223a = C16278c.m111830a(str);
        if (campaignEx != null) {
            this.f122224b = campaignEx.getCampaignUnitId();
        }
    }
}
