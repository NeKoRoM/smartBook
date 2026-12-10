package com.mbridge.msdk.dycreator.bridge;

import com.mbridge.msdk.dycreator.p241f.p242a.InterfaceC16284a;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes14.dex */
public class MBSplashData implements InterfaceC16284a {

    /* JADX INFO: renamed from: a */
    private DyOption f122518a;

    /* JADX INFO: renamed from: b */
    private String f122519b;

    /* JADX INFO: renamed from: c */
    private String f122520c;

    /* JADX INFO: renamed from: d */
    private String f122521d;

    /* JADX INFO: renamed from: e */
    private String f122522e;

    /* JADX INFO: renamed from: f */
    private CampaignEx f122523f;

    /* JADX INFO: renamed from: g */
    private int f122524g;

    /* JADX INFO: renamed from: h */
    private int f122525h;

    /* JADX INFO: renamed from: i */
    private float f122526i;

    /* JADX INFO: renamed from: j */
    private float f122527j;

    /* JADX INFO: renamed from: k */
    private int f122528k = 0;

    public MBSplashData(DyOption dyOption) {
        this.f122518a = dyOption;
        this.f122523f = dyOption.getCampaignEx();
    }

    public String getAdClickText() {
        return this.f122520c;
    }

    public String getAppInfo() {
        return this.f122519b;
    }

    @Override // com.mbridge.msdk.dycreator.p241f.p242a.InterfaceC16284a
    public CampaignEx getBindData() {
        return this.f122523f;
    }

    public int getClickType() {
        return this.f122528k;
    }

    public String getCountDownText() {
        return this.f122521d;
    }

    public DyOption getDyOption() {
        return this.f122518a;
    }

    @Override // com.mbridge.msdk.dycreator.p241f.p242a.InterfaceC16284a
    public DyOption getEffectData() {
        return this.f122518a;
    }

    public int getLogoImage() {
        return this.f122525h;
    }

    public String getLogoText() {
        return this.f122522e;
    }

    public int getNoticeImage() {
        return this.f122524g;
    }

    public float getxInScreen() {
        return this.f122526i;
    }

    public float getyInScreen() {
        return this.f122527j;
    }

    public void setAdClickText(String str) {
        this.f122520c = str;
    }

    public void setAppInfo(String str) {
        this.f122519b = str;
    }

    public void setClickType(int i3) {
        this.f122528k = i3;
    }

    public void setCountDownText(String str) {
        this.f122521d = str;
    }

    public void setLogoImage(int i3) {
        this.f122525h = i3;
    }

    public void setLogoText(String str) {
        this.f122522e = str;
    }

    public void setNoticeImage(int i3) {
        this.f122524g = i3;
    }

    public void setxInScreen(float f3) {
        this.f122526i = f3;
    }

    public void setyInScreen(float f3) {
        this.f122527j = f3;
    }
}
