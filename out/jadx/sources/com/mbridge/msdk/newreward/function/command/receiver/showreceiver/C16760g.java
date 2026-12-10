package com.mbridge.msdk.newreward.function.command.receiver.showreceiver;

import android.net.Uri;
import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.click.p232a.C16186a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16528z;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b;
import com.mbridge.msdk.newreward.function.p303e.C16774f;
import com.mbridge.msdk.newreward.function.p306h.C16786b;
import com.mbridge.msdk.newreward.p288a.C16674f;
import com.mbridge.msdk.newreward.player.redirect.RedirectModel;
import com.mbridge.msdk.newreward.player.redirect.RedirectType;
import com.mbridge.msdk.video.module.p337c.C17385b;
import com.mbridge.msdk.videocommon.p340b.C17513c;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.showreceiver.g */
/* JADX INFO: loaded from: classes4.dex */
public final class C16760g implements InterfaceC16737b {

    /* JADX INFO: renamed from: a */
    private final String f124804a = "RedirectReceiver";

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.showreceiver.g$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f124805a;

        static {
            int[] iArr = new int[RedirectType.values().length];
            f124805a = iArr;
            try {
                iArr[RedirectType.NOTICE_URL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f124805a[RedirectType.CLICK_URL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f124805a[RedirectType.IMPRESSION_URL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f124805a[RedirectType.ONLY_IMPRESSION_URL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f124805a[RedirectType.PV_URL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f124805a[RedirectType.AD_TRACKING_CLICK_URL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f124805a[RedirectType.AD_TRACKING_EC_SHOW_URL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f124805a[RedirectType.AD_TRACKING_CLOSE_URL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f124805a[RedirectType.AD_TRACKING_MUTE_URL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f124805a[RedirectType.AD_TRACKING_UN_MUTE_URL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f124805a[RedirectType.AD_TRACKING_IMPRESSION_URL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f124805a[RedirectType.AD_TRACKING_ERROR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f124805a[RedirectType.AD_TRACKING_PLAY_PERCENTAGE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f124805a[RedirectType.AD_TRACKING_PAUSE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f124805a[RedirectType.AD_TRACKING_RESUME.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f124805a[RedirectType.AD_URL_LIST.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f124805a[RedirectType.ADV_IMP_LIST.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f124805a[RedirectType.ADD_REWARD.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    /* JADX INFO: renamed from: a */
    private String m114105a(String str, CampaignEx campaignEx, C16774f c16774f) {
        int iM115870y;
        if (c16774f != null) {
            try {
                if (c16774f.m114171b() != null) {
                    iM115870y = c16774f.m114171b().m115870y();
                } else {
                    iM115870y = 1;
                }
            } catch (Exception e3) {
                C16489af.m112967b("RedirectReceiver", e3.getMessage());
                return str;
            }
        } else {
            iM115870y = 1;
        }
        if (campaignEx.getSpareOfferFlag() == 1) {
            return str + "&to=1&cbt=" + campaignEx.getCbt() + "&tmorl=" + iM115870y;
        }
        return str + "&to=0&cbt=" + campaignEx.getCbt() + "&tmorl=" + iM115870y;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m114106a(RedirectModel redirectModel) {
        int i3;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(C16393a.f123084h, redirectModel.getxInScreen());
            jSONObject2.put(C16393a.f123085i, redirectModel.getyInScreen());
            jSONObject2.put(C16393a.f123089m, redirectModel.getClickSenario());
            try {
                i3 = C16315c.m112030m().m111984c().getResources().getConfiguration().orientation;
            } catch (Exception e3) {
                e3.printStackTrace();
                i3 = 1;
            }
            jSONObject2.put(C16393a.f123087k, i3);
            jSONObject2.put(C16393a.f123088l, C16494ak.m113059d(C16315c.m112030m().m111984c()));
            jSONObject.put(C16393a.f123086j, jSONObject2);
        } catch (JSONException e4) {
            e4.printStackTrace();
        }
        return jSONObject;
    }

    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b
    /* JADX INFO: renamed from: a */
    public final void mo114062a(Object obj) {
        List<String> pv_urls;
        String[] strArrM112367l;
        String[] strArrM112379r;
        String[] strArrM112381s;
        String[] strArrM112363j;
        String[] strArrM112365k;
        String[] strArrM112375p;
        String[] strArrM112373o;
        String[] strArrM112369m;
        String[] strArrM112371n;
        String str;
        Map map = (Map) obj;
        RedirectModel redirectModel = (RedirectModel) map.get("campaign_redirect");
        if (redirectModel == null) {
        }
        CampaignEx campaignEx = redirectModel.getCampaignEx();
        C16774f settingModel = redirectModel.getSettingModel();
        switch (AnonymousClass1.f124805a[redirectModel.getRedirectType().ordinal()]) {
            case 1:
                String noticeUrl = campaignEx.getNoticeUrl();
                Object obj2 = map.get("click_scenario");
                int iIntValue = obj2 instanceof Integer ? ((Integer) obj2).intValue() : 1;
                try {
                    if (!TextUtils.isEmpty(noticeUrl)) {
                        noticeUrl = noticeUrl.contains(C16393a.f123089m) ? noticeUrl.replace(C16393a.f123089m + C14170v8.i.f104242b + Uri.parse(noticeUrl).getQueryParameter(C16393a.f123089m), C16393a.f123089m + C14170v8.i.f104242b + iIntValue) : noticeUrl + C14170v8.i.f104244c + C16393a.f123089m + C14170v8.i.f104242b + iIntValue;
                    }
                } catch (Throwable th) {
                    C16489af.m112967b("RedirectReceiver", th.getMessage());
                }
                String str2 = noticeUrl;
                if (!TextUtils.isEmpty(str2)) {
                    C16185a.m111528a(redirectModel.getContext(), campaignEx, redirectModel.getUnitId(), str2, true, false, 3);
                }
                break;
            case 2:
                new C16185a(redirectModel.getContext(), redirectModel.getUnitId()).m111555a(C16786b.m114213a(m114106a(redirectModel).toString(), campaignEx));
                break;
            case 3:
                C16185a.m111528a(C16315c.m112030m().m111984c(), campaignEx, redirectModel.getUnitId(), m114105a(campaignEx.getImpressionURL(), campaignEx, settingModel), false, true, C16186a.f121943g);
                break;
            case 4:
                C16185a.m111528a(C16315c.m112030m().m111984c(), campaignEx, redirectModel.getUnitId(), m114105a(campaignEx.getOnlyImpressionURL(), campaignEx, settingModel), false, true, C16186a.f121944h);
                break;
            case 5:
                if (campaignEx != null && campaignEx.getPv_urls() != null && (pv_urls = campaignEx.getPv_urls()) != null && !pv_urls.isEmpty()) {
                    Iterator<String> it = pv_urls.iterator();
                    while (it.hasNext()) {
                        C16185a.m111527a(C16315c.m112030m().m111984c(), campaignEx, redirectModel.getUnitId(), it.next(), false, true);
                    }
                    break;
                }
                break;
            case 6:
                if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && (strArrM112367l = campaignEx.getNativeVideoTracking().m112367l()) != null && strArrM112367l.length > 0) {
                    C16185a.m111529a(C16315c.m112030m().m111984c(), campaignEx, redirectModel.getUnitId(), strArrM112367l, true, false);
                    break;
                }
                break;
            case 7:
                if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && (strArrM112379r = campaignEx.getNativeVideoTracking().m112379r()) != null && strArrM112379r.length > 0) {
                    try {
                        String[] strArr = new String[strArrM112379r.length];
                        for (int i3 = 0; i3 < strArrM112379r.length; i3++) {
                            String strM114105a = m114105a(strArrM112379r[i3], campaignEx, settingModel);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("endscreen_type", redirectModel.getEndScreenType());
                            String string = jSONObject.toString();
                            if (!TextUtils.isEmpty(string)) {
                                string = C16528z.m113185b(string);
                            }
                            if (!TextUtils.isEmpty(string)) {
                                strM114105a = strM114105a + "&value=" + URLEncoder.encode(string);
                            }
                            strArr[i3] = strM114105a;
                        }
                        C16185a.m111529a(C16315c.m112030m().m111984c(), campaignEx, redirectModel.getUnitId(), strArr, false, true);
                    } catch (Exception e3) {
                        C16489af.m112967b("RedirectReceiver", e3.getMessage());
                        return;
                    }
                    break;
                }
                break;
            case 8:
                if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && (strArrM112381s = campaignEx.getNativeVideoTracking().m112381s()) != null && strArrM112381s.length > 0) {
                    C16185a.m111529a(C16315c.m112030m().m111984c(), campaignEx, redirectModel.getUnitId(), strArrM112381s, false, false);
                    break;
                }
                break;
            case 9:
                if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && (strArrM112363j = campaignEx.getNativeVideoTracking().m112363j()) != null && strArrM112363j.length > 0) {
                    C16185a.m111529a(C16315c.m112030m().m111984c(), campaignEx, redirectModel.getUnitId(), strArrM112363j, false, false);
                    break;
                }
                break;
            case 10:
                if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && (strArrM112365k = campaignEx.getNativeVideoTracking().m112365k()) != null && strArrM112365k.length > 0) {
                    C16185a.m111529a(C16315c.m112030m().m111984c(), campaignEx, redirectModel.getUnitId(), strArrM112365k, false, false);
                    break;
                }
                break;
            case 11:
                if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && (strArrM112375p = campaignEx.getNativeVideoTracking().m112375p()) != null && strArrM112375p.length > 0) {
                    C16185a.m111529a(C16315c.m112030m().m111984c(), campaignEx, redirectModel.getUnitId(), strArrM112375p, false, true);
                    break;
                }
                break;
            case 12:
                if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && (strArrM112373o = campaignEx.getNativeVideoTracking().m112373o()) != null && strArrM112373o.length > 0) {
                    C16185a.m111529a(C16315c.m112030m().m111984c(), campaignEx, redirectModel.getUnitId(), strArrM112373o, false, true);
                    break;
                }
                break;
            case 13:
                try {
                    int percentRate = redirectModel.getPercentRate();
                    if (campaignEx != null && campaignEx.getNativeVideoTracking() != null) {
                        ArrayList arrayList = new ArrayList();
                        List<Map<Integer, String>> listM112360i = campaignEx.getNativeVideoTracking().m112360i();
                        if (!listM112360i.isEmpty()) {
                            Iterator<Map<Integer, String>> it2 = listM112360i.iterator();
                            while (it2.hasNext()) {
                                for (Map.Entry<Integer, String> entry : it2.next().entrySet()) {
                                    if (entry.getKey().intValue() == percentRate) {
                                        arrayList.add(m114105a(entry.getValue(), campaignEx, settingModel));
                                    }
                                }
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
                            if (strArr2.length > 0) {
                                C16185a.m111529a(C16315c.m112030m().m111984c(), campaignEx, redirectModel.getUnitId(), strArr2, false, false);
                            }
                        }
                        break;
                    }
                } catch (Exception e4) {
                    C16489af.m112967b("RedirectReceiver", e4.getMessage());
                    return;
                }
                break;
            case 14:
                if (campaignEx != null) {
                    try {
                        if (campaignEx.getNativeVideoTracking() != null && (strArrM112369m = campaignEx.getNativeVideoTracking().m112369m()) != null && strArrM112369m.length > 0) {
                            C16185a.m111529a(C16315c.m112030m().m111984c(), campaignEx, redirectModel.getUnitId(), strArrM112369m, false, false);
                            break;
                        }
                    } catch (Exception e5) {
                        if (MBridgeConstans.DEBUG) {
                            e5.printStackTrace();
                            return;
                        }
                        return;
                    }
                }
                break;
            case 15:
                if (campaignEx != null) {
                    try {
                        if (campaignEx.getNativeVideoTracking() != null && (strArrM112371n = campaignEx.getNativeVideoTracking().m112371n()) != null && strArrM112371n.length > 0) {
                            C16185a.m111529a(C16315c.m112030m().m111984c(), campaignEx, redirectModel.getUnitId(), strArrM112371n, false, false);
                            break;
                        }
                    } catch (Exception e6) {
                        if (MBridgeConstans.DEBUG) {
                            e6.printStackTrace();
                            return;
                        }
                        return;
                    }
                }
                break;
            case 16:
                if (campaignEx != null) {
                    try {
                        if (campaignEx.getAdUrlList() != null && !campaignEx.getAdUrlList().isEmpty()) {
                            for (String str3 : campaignEx.getAdUrlList()) {
                                if (!TextUtils.isEmpty(str3)) {
                                    C16185a.m111527a(C16315c.m112030m().m111984c(), campaignEx, campaignEx.getCampaignUnitId(), str3, false, false);
                                }
                            }
                            break;
                        }
                    } catch (Exception e7) {
                        e7.printStackTrace();
                        return;
                    }
                }
                break;
            case 17:
                if (campaignEx != null) {
                    try {
                        if (campaignEx.getAdvImpList() != null && !campaignEx.getAdvImpList().isEmpty()) {
                            Iterator<Map.Entry<Integer, String>> it3 = campaignEx.getAdvImpList().entrySet().iterator();
                            while (it3.hasNext()) {
                                Map.Entry<Integer, String> next = it3.next();
                                Integer key = next.getKey();
                                String value = next.getValue();
                                if (redirectModel.getCurrPercentAge() == key.intValue() && !TextUtils.isEmpty(value)) {
                                    C16185a.m111527a(C16315c.m112030m().m111984c(), campaignEx, campaignEx.getCampaignUnitId(), value, false, false);
                                    it3.remove();
                                }
                            }
                            break;
                        }
                    } catch (Exception e8) {
                        e8.printStackTrace();
                        return;
                    }
                }
                break;
            case 18:
                if (campaignEx != null) {
                    try {
                        C17513c reward = redirectModel.getReward();
                        if (reward != null) {
                            C17385b c17385b = new C17385b(C16315c.m112030m().m111984c());
                            C16436e c16436e = new C16436e();
                            C16674f devExtraData = redirectModel.getDevExtraData();
                            if (devExtraData == null) {
                                c16436e.m112603a("user_id", C16528z.m113185b(""));
                            } else {
                                if (!TextUtils.isEmpty(devExtraData.m113769b())) {
                                    c16436e.m112603a("extra", devExtraData.m113769b());
                                }
                                c16436e.m112603a("user_id", C16528z.m113185b(devExtraData.m113767a()));
                            }
                            c16436e.m112603a("cb_type", "1");
                            c16436e.m112603a(CampaignEx.JSON_KEY_REWARD_NAME, reward.m115751a());
                            c16436e.m112603a(CampaignEx.JSON_KEY_REWARD_AMOUNT, reward.m115754b() + "");
                            c16436e.m112603a(MBridgeConstans.PROPERTIES_UNIT_ID, redirectModel.getUnitId());
                            c16436e.m112603a("click_id", campaignEx.getRequestIdNotice());
                            c17385b.addExtraParams("", c16436e);
                            String string2 = campaignEx.getHost() + "/addReward?";
                            String strTrim = c16436e.m112604b().trim();
                            if (TextUtils.isEmpty(strTrim)) {
                                str = "";
                            } else {
                                if (!string2.endsWith("?") && !string2.endsWith(C14170v8.i.f104244c)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(string2);
                                    sb.append(string2.contains("?") ? C14170v8.i.f104244c : "?");
                                    string2 = sb.toString();
                                }
                                str = string2 + strTrim;
                            }
                            C16185a.m111527a(C16315c.m112030m().m111984c(), campaignEx, campaignEx.getCampaignUnitId(), str, false, false);
                        }
                    } catch (Throwable th2) {
                        C16489af.m112967b("RedirectReceiver", th2.getMessage());
                        return;
                    }
                    break;
                }
                break;
        }
    }
}
