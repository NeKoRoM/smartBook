package com.mbridge.msdk.video.dynview.p332j;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16487ad;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16517o;
import com.mbridge.msdk.video.dynview.C17252c;
import com.mbridge.msdk.video.dynview.p328i.C17269a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.j.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C17276c {
    /* JADX INFO: renamed from: a */
    public final C17252c m115270a(Context context, CampaignEx campaignEx, int i3, String str) throws Throwable {
        String string;
        String str2;
        StringBuilder sb;
        if (campaignEx == null) {
            return null;
        }
        try {
            long ecTemplateId = campaignEx.getEcTemplateId();
            int iM112927s = C16485ab.m112927s(context);
            int iM113021a = C16494ak.m113021a(campaignEx.getendcard_url(), "n_logo", 1);
            if (ecTemplateId == 1302) {
                if (iM112927s == 1) {
                    sb = new StringBuilder();
                    sb.append("mbridge_reward_end_card_layout_portrait_");
                    sb.append(ecTemplateId);
                } else {
                    sb = new StringBuilder();
                    sb.append("mbridge_reward_end_card_layout_landscape_");
                    sb.append(ecTemplateId);
                }
                string = sb.toString();
                str2 = "template_" + str + iM112927s + "_" + ecTemplateId;
            } else {
                string = iM112927s == 1 ? "mbridge_reward_end_card_layout_portrait" : "mbridge_reward_end_card_layout_landscape";
                str2 = "template_" + str + iM112927s;
            }
            List<String> arrayList = new ArrayList<>();
            if (!TextUtils.isEmpty(campaignEx.getendcard_url())) {
                arrayList = C16487ad.m112945a(C16517o.m113144a(2, i3 + "", campaignEx.getendcard_url()), str2);
            }
            return new C17252c.a().mo115153a(string).mo115150a(4).mo115151a(context).mo115158b(C16485ab.m112927s(context)).mo115160b(arrayList).mo115164e(campaignEx.getDynamicTempCode()).mo115163d(i3).mo115159b(str).mo115166g(iM113021a).mo115156a();
        } catch (Exception e3) {
            C16489af.m112967b("ViewOptionWrapper", e3.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C17252c m115271a(Context context, List<CampaignEx> list) throws Throwable {
        String mof_template_url;
        int iM112251b;
        int mof_tplid;
        int dynamicTempCode;
        if (list == null) {
            return null;
        }
        try {
            float fM113066f = C16494ak.m113066f(C16315c.m112030m().m111984c());
            float fM113064e = C16494ak.m113064e(C16315c.m112030m().m111984c());
            List<String> arrayList = new ArrayList<>();
            if (list.size() <= 0 || list.get(0) == null) {
                mof_template_url = "";
                iM112251b = 1;
                mof_tplid = 0;
                dynamicTempCode = 0;
            } else {
                CampaignEx campaignEx = list.get(0);
                iM112251b = (campaignEx == null || campaignEx.getRewardTemplateMode() == null) ? 1 : campaignEx.getRewardTemplateMode().m112251b();
                mof_tplid = list.get(0).getMof_tplid();
                mof_template_url = list.get(0).getMof_template_url();
                dynamicTempCode = list.get(0).getDynamicTempCode();
            }
            if (mof_tplid != 0 && !TextUtils.isEmpty(mof_template_url)) {
                arrayList = C16487ad.m112945a(C16517o.m113144a(0, mof_tplid + "", mof_template_url), "template_" + mof_tplid + "_" + iM112251b);
            }
            String str = "mbridge_same_choice_one_layout_portrait";
            if (iM112251b != 1) {
                if (iM112251b == 2) {
                    str = "mbridge_same_choice_one_layout_landscape";
                } else if (context.getResources().getConfiguration().orientation == 2) {
                    str = "mbridge_same_choice_one_layout_landscape";
                    iM112251b = 2;
                } else {
                    iM112251b = 1;
                }
            }
            return new C17252c.a().mo115151a(context).mo115153a(str).mo115150a(1).mo115149a(fM113064e).mo115157b(fM113066f).mo115154a(list).mo115158b(iM112251b).mo115160b(arrayList).mo115164e(dynamicTempCode).mo115163d(mof_tplid).mo115156a();
        } catch (Exception e3) {
            C16489af.m112967b("ViewOptionWrapper", e3.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C17252c m115272a(View view, CampaignEx campaignEx) {
        String strM112255e;
        int iM112256f;
        String str;
        if (campaignEx == null) {
            return null;
        }
        try {
            List<String> arrayList = new ArrayList<>();
            String campaignUnitId = campaignEx.getCampaignUnitId();
            if (campaignEx.getRewardTemplateMode() != null) {
                iM112256f = campaignEx.getRewardTemplateMode().m112256f();
                strM112255e = campaignEx.getRewardTemplateMode().m112255e();
            } else {
                strM112255e = "";
                iM112256f = 0;
            }
            int iM113021a = C16494ak.m113021a(strM112255e, "ia_tp", -5);
            if (iM112256f == 0 || iM112256f == 102 || iM112256f == 202) {
                str = "mbridge_reward_layer_floor";
            } else {
                str = "mbridge_reward_layer_floor_" + iM112256f;
            }
            if (!TextUtils.isEmpty(strM112255e)) {
                arrayList = C16487ad.m112945a(C16517o.m113144a(1, iM112256f + "", strM112255e), "template_" + iM112256f);
            }
            boolean zM115220a = C17269a.m115220a(strM112255e);
            String strM115219a = C17269a.m115219a(strM112255e, "whs_chn");
            C17519c c17519cM115786a = C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), campaignUnitId, false);
            int iM115834g = c17519cM115786a != null ? c17519cM115786a.m115834g() : 0;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(campaignEx);
            return new C17252c.a().mo115153a(str).mo115150a(2).mo115154a(arrayList2).mo115151a(view.getContext()).mo115152a(view).mo115161c(iM115834g).mo115165f(iM113021a).mo115158b(C16485ab.m112927s(view.getContext())).mo115163d(iM112256f).mo115155a(zM115220a).mo115162c(strM115219a).mo115160b(arrayList).mo115164e(campaignEx.getDynamicTempCode()).mo115156a();
        } catch (Exception e3) {
            C16489af.m112967b("ViewOptionWrapper", e3.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C17252c m115273a(View view, CampaignEx campaignEx, boolean z2) throws Throwable {
        String strM112255e;
        int iM112256f;
        String str;
        if (campaignEx == null) {
            return null;
        }
        try {
            List<String> arrayList = new ArrayList<>();
            String campaignUnitId = campaignEx.getCampaignUnitId();
            if (campaignEx.getRewardTemplateMode() != null) {
                iM112256f = campaignEx.getRewardTemplateMode().m112256f();
                strM112255e = campaignEx.getRewardTemplateMode().m112255e();
            } else {
                strM112255e = "";
                iM112256f = 0;
            }
            int iM113021a = C16494ak.m113021a(strM112255e, "ia_tp", -5);
            if (!z2) {
                str = "mbridge_reward_videoview_item";
            } else if (iM112256f == 0 || iM112256f == 102 || iM112256f == 202) {
                str = "mbridge_reward_layer_floor";
            } else {
                str = "mbridge_reward_layer_floor_" + iM112256f;
            }
            if (!TextUtils.isEmpty(strM112255e)) {
                arrayList = C16487ad.m112945a(C16517o.m113144a(1, iM112256f + "", strM112255e), "template_" + iM112256f);
            }
            boolean zM115220a = C17269a.m115220a(strM112255e);
            String strM115219a = C17269a.m115219a(strM112255e, "whs_chn");
            C17519c c17519cM115786a = C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), campaignUnitId, false);
            int iM115834g = c17519cM115786a != null ? c17519cM115786a.m115834g() : 0;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(campaignEx);
            return new C17252c.a().mo115153a(str).mo115150a(2).mo115154a(arrayList2).mo115151a(view.getContext()).mo115152a(view).mo115161c(iM115834g).mo115165f(iM113021a).mo115158b(C16485ab.m112927s(view.getContext())).mo115163d(iM112256f).mo115155a(zM115220a).mo115162c(strM115219a).mo115160b(arrayList).mo115164e(campaignEx.getDynamicTempCode()).mo115156a();
        } catch (Exception e3) {
            C16489af.m112967b("ViewOptionWrapper", e3.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C17252c m115274b(Context context, CampaignEx campaignEx, int i3, String str) throws Throwable {
        if (campaignEx == null) {
            return null;
        }
        try {
            long ecTemplateId = campaignEx.getEcTemplateId();
            int iM112927s = C16485ab.m112927s(context);
            int iM113021a = C16494ak.m113021a(campaignEx.getendcard_url(), "n_logo", 1);
            String str2 = iM112927s == 1 ? "mbridge_reward_endcard_native_half_portrait" : "mbridge_reward_endcard_native_half_landscape";
            String str3 = "template_" + str + iM112927s + "_" + ecTemplateId + "_half";
            List<String> arrayList = new ArrayList<>();
            if (!TextUtils.isEmpty(campaignEx.getendcard_url())) {
                arrayList = C16487ad.m112945a(C16517o.m113144a(2, i3 + "", campaignEx.getendcard_url()), str3);
            }
            return new C17252c.a().mo115153a(str2).mo115150a(4).mo115151a(context).mo115158b(C16485ab.m112927s(context)).mo115160b(arrayList).mo115164e(campaignEx.getDynamicTempCode()).mo115163d(i3).mo115159b(str).mo115166g(iM113021a).mo115156a();
        } catch (Exception e3) {
            C16489af.m112967b("ViewOptionWrapper", e3.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C17252c m115275b(Context context, List<CampaignEx> list) throws Throwable {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    float fM113066f = C16494ak.m113066f(C16315c.m112030m().m111984c());
                    float fM113064e = C16494ak.m113064e(C16315c.m112030m().m111984c());
                    List<String> arrayList = new ArrayList<>();
                    int dynamicTempCode = list.get(0).getDynamicTempCode();
                    int mof_tplid = list.get(0).getMof_tplid();
                    String mof_template_url = list.get(0).getMof_template_url();
                    int iM112927s = C16485ab.m112927s(context);
                    if (mof_tplid != 0 && !TextUtils.isEmpty(mof_template_url)) {
                        arrayList = C16487ad.m112945a(C16517o.m113144a(0, mof_tplid + "", mof_template_url), "template_" + mof_tplid + "_" + iM112927s);
                    }
                    return new C17252c.a().mo115153a(iM112927s == 1 ? "mbridge_order_layout_list_portrait" : "mbridge_order_layout_list_landscape").mo115150a(5).mo115151a(context).mo115149a(fM113064e).mo115157b(fM113066f).mo115154a(list).mo115158b(iM112927s).mo115160b(arrayList).mo115164e(dynamicTempCode).mo115163d(mof_tplid).mo115156a();
                }
            } catch (Exception e3) {
                C16489af.m112967b("ViewOptionWrapper", e3.getMessage());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final C17252c m115276b(View view, CampaignEx campaignEx) {
        if (campaignEx == null) {
            return null;
        }
        try {
            C17519c c17519cM115786a = C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), campaignEx.getCampaignUnitId(), false);
            int iM115834g = c17519cM115786a != null ? c17519cM115786a.m115834g() : 0;
            ArrayList arrayList = new ArrayList();
            arrayList.add(campaignEx);
            return new C17252c.a().mo115153a("mbridge_reward_layer_floor_bottom").mo115150a(3).mo115154a(arrayList).mo115151a(view.getContext()).mo115152a(view).mo115161c(iM115834g).mo115158b(C16485ab.m112927s(view.getContext())).mo115156a();
        } catch (Exception e3) {
            C16489af.m112967b("ViewOptionWrapper", e3.getMessage());
            return null;
        }
    }
}
