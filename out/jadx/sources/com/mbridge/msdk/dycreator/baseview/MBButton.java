package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.p240e.C16276a;
import com.mbridge.msdk.dycreator.p240e.C16278c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C16468k;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MBButton extends Button implements InterBase {

    /* JADX INFO: renamed from: a */
    private Map<String, String> f122202a;

    /* JADX INFO: renamed from: b */
    private Map<String, Boolean> f122203b;

    /* JADX INFO: renamed from: c */
    private String f122204c;

    public MBButton(Context context) {
        super(context);
        this.f122204c = "";
    }

    public MBButton(Context context, AttributeSet attributeSet) {
        super(context);
        this.f122204c = "";
        this.f122202a = C16278c.m111829a(context, attributeSet);
        C16276a.m111826a(this, attributeSet);
        C16278c.m111831a(this.f122202a, this);
    }

    public MBButton(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f122204c = "";
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> map = this.f122202a;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f122202a.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> map = this.f122202a;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f122202a.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> map = this.f122202a;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f122202a.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> map = this.f122202a;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f122202a.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> map = this.f122202a;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f122202a.get("mbridgeStrategy");
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> map = this.f122203b;
        if (map != null && map.containsKey("mbridgeAttached") && this.f122203b.get("mbridgeAttached").booleanValue()) {
            new C16468k.a("mbridgeAttached").m112841a().m112838a(this.f122204c);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> map = this.f122203b;
        if (map != null && map.containsKey("mbridgeDetached") && this.f122203b.get("mbridgeDetached").booleanValue()) {
            new C16468k.a("mbridgeDetached").m112841a().m112838a(this.f122204c);
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String str, CampaignEx campaignEx) {
        this.f122203b = C16278c.m111830a(str);
        if (campaignEx != null) {
            this.f122204c = campaignEx.getCampaignUnitId();
        }
    }
}
