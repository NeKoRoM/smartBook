package com.mbridge.msdk.video.module.p336b;

import android.content.Context;
import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16528z;
import com.mbridge.msdk.video.module.p337c.C17385b;
import com.mbridge.msdk.videocommon.p340b.C17513c;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.video.module.b.b */
/* JADX INFO: loaded from: classes8.dex */
public final class C17383b {

    /* JADX INFO: renamed from: a */
    public static HashMap<String, ArrayList<String>> f126684a = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public static void m115502a(Context context, CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().m112375p() == null) {
            return;
        }
        C16457d.m112733a().m112741a("2000141", campaignEx);
        C16185a.m111529a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m112375p(), false, false);
    }

    /* JADX INFO: renamed from: a */
    public static void m115503a(Context context, CampaignEx campaignEx, int i3, int i4) {
        try {
            String[] strArrM112379r = campaignEx.getNativeVideoTracking().m112379r();
            if (campaignEx.getNativeVideoTracking() == null || strArrM112379r == null) {
                return;
            }
            String[] strArr = new String[strArrM112379r.length];
            for (int i5 = 0; i5 < strArrM112379r.length; i5++) {
                String str = strArrM112379r[i5];
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("endscreen_type", i3);
                String string = jSONObject.toString();
                if (!TextUtils.isEmpty(string)) {
                    string = C16528z.m113185b(string);
                }
                if (!TextUtils.isEmpty(string)) {
                    str = str + "&value=" + URLEncoder.encode(string);
                }
                strArr[i5] = campaignEx.getSpareOfferFlag() == 1 ? str + "&to=1&cbt=" + campaignEx.getCbt() + "&tmorl=" + i4 : str + "&to=0&cbt=" + campaignEx.getCbt() + "&tmorl=" + i4;
            }
            try {
                C16458e c16458e = new C16458e();
                c16458e.m112758a("type", Integer.valueOf(i3));
                C16457d.m112733a().m112742a("2000144", campaignEx, c16458e);
                C16457d.m112733a().m112742a("2000147", campaignEx, c16458e);
            } catch (Exception unused) {
            }
            C16185a.m111529a(context, campaignEx, campaignEx.getCampaignUnitId(), strArr, false, true);
        } catch (Throwable unused2) {
            C16489af.m112967b("VideoViewReport", "reportEndcardshowData error");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m115504a(Context context, CampaignEx campaignEx, int i3, int i4, int i5) {
        String str;
        if (i4 == 0 || context == null || campaignEx == null) {
            return;
        }
        try {
            List<Map<Integer, String>> listM112360i = campaignEx.getNativeVideoTracking().m112360i();
            int i6 = ((i3 + 1) * 100) / i4;
            if (listM112360i != null) {
                int i7 = 0;
                int i8 = 0;
                while (i7 < listM112360i.size()) {
                    Map<Integer, String> map = listM112360i.get(i7);
                    if (map != null && map.size() > 0) {
                        Iterator<Map.Entry<Integer, String>> it = map.entrySet().iterator();
                        int i9 = i7;
                        while (it.hasNext()) {
                            Map.Entry<Integer, String> next = it.next();
                            Integer key = next.getKey();
                            int iIntValue = key.intValue();
                            String value = next.getValue();
                            if (campaignEx.getSpareOfferFlag() == 1) {
                                str = value + "&to=1&cbt=" + campaignEx.getCbt() + "&tmorl=" + i5;
                            } else {
                                str = value + "&to=0&cbt=" + campaignEx.getCbt() + "&tmorl=" + i5;
                            }
                            if (iIntValue <= i6 && !TextUtils.isEmpty(str)) {
                                String[] strArr = {str};
                                if (i8 < 1) {
                                    i8++;
                                    try {
                                        C16458e c16458e = new C16458e();
                                        c16458e.m112758a("percent", key);
                                        C16457d.m112733a().m112742a("2000140", campaignEx, c16458e);
                                    } catch (Exception unused) {
                                    }
                                }
                                int i10 = i8;
                                C16185a.m111529a(context, campaignEx, campaignEx.getCampaignUnitId(), strArr, false, true);
                                it.remove();
                                listM112360i.remove(i9);
                                i9--;
                                i8 = i10;
                            }
                        }
                        i7 = i9;
                    }
                    i7++;
                }
            }
        } catch (Throwable unused2) {
            C16489af.m112967b("VideoViewReport", "reportPlayPercentageData error");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m115505a(CampaignEx campaignEx, C17513c c17513c, String str, String str2, String str3) {
        String str4 = C14170v8.i.f104244c;
        String str5 = "";
        if (campaignEx == null || c17513c == null) {
            return;
        }
        try {
            C17385b c17385b = new C17385b(C16315c.m112030m().m111984c());
            C16436e c16436e = new C16436e();
            c16436e.m112603a("user_id", C16528z.m113185b(str2));
            c16436e.m112603a("cb_type", "1");
            c16436e.m112603a(CampaignEx.JSON_KEY_REWARD_NAME, c17513c.m115751a());
            c16436e.m112603a(CampaignEx.JSON_KEY_REWARD_AMOUNT, c17513c.m115754b() + "");
            c16436e.m112603a(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            c16436e.m112603a("click_id", campaignEx.getRequestIdNotice());
            if (!TextUtils.isEmpty(str3)) {
                c16436e.m112603a("extra", str3);
            }
            c17385b.addExtraParams("", c16436e);
            String string = campaignEx.getHost() + "/addReward?";
            String strTrim = c16436e.m112604b().trim();
            if (!TextUtils.isEmpty(strTrim)) {
                if (!string.endsWith("?") && !string.endsWith(C14170v8.i.f104244c)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(string);
                    if (!string.contains("?")) {
                        str4 = "?";
                    }
                    sb.append(str4);
                    string = sb.toString();
                }
                str5 = string + strTrim;
            }
            String str6 = str5;
            C16489af.m112967b("VideoViewReport", "rewardUrl:" + str6);
            C16185a.m111527a(C16315c.m112030m().m111984c(), campaignEx, campaignEx.getCampaignUnitId(), str6, false, false);
        } catch (Throwable th) {
            C16489af.m112968b("VideoViewReport", th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m115506a(CampaignEx campaignEx, String str) {
        if (campaignEx != null) {
            try {
                if (campaignEx.getAdUrlList() == null || campaignEx.getAdUrlList().size() <= 0) {
                    return;
                }
                for (String str2 : campaignEx.getAdUrlList()) {
                    if (!TextUtils.isEmpty(str2)) {
                        C16185a.m111527a(C16315c.m112030m().m111984c(), campaignEx, str, str2, false, false);
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m115507a(CampaignEx campaignEx, Map<Integer, String> map, String str, int i3) {
        if (campaignEx == null || map == null) {
            return;
        }
        try {
            if (map.size() > 0) {
                Iterator<Map.Entry<Integer, String>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<Integer, String> next = it.next();
                    Integer key = next.getKey();
                    String value = next.getValue();
                    if (i3 == key.intValue() && !TextUtils.isEmpty(value)) {
                        C16185a.m111527a(C16315c.m112030m().m111984c(), campaignEx, str, value, false, false);
                        it.remove();
                    }
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m115508a(String str) {
        f126684a.remove(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m115509b(Context context, CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().m112363j() == null) {
            return;
        }
        C16185a.m111529a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m112363j(), false, false);
    }

    /* JADX INFO: renamed from: c */
    public static void m115510c(Context context, CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().m112365k() == null) {
            return;
        }
        C16185a.m111529a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m112365k(), false, false);
    }

    /* JADX INFO: renamed from: d */
    public static void m115511d(Context context, CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().m112367l() == null) {
            return;
        }
        String campaignUnitId = campaignEx.getCampaignUnitId();
        ArrayList<String> arrayList = f126684a.get(campaignUnitId);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            f126684a.put(campaignUnitId, arrayList);
        }
        if (arrayList.contains(campaignEx.getId())) {
            return;
        }
        try {
            C16457d.m112733a().m112741a("2000142", campaignEx);
        } catch (Exception unused) {
        }
        C16185a.m111529a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m112367l(), false, false);
        arrayList.add(campaignEx.getId());
    }

    /* JADX INFO: renamed from: e */
    public static void m115512e(Context context, CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().m112381s() == null) {
            return;
        }
        C16457d.m112733a().m112741a("2000143", campaignEx);
        C16185a.m111529a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m112381s(), false, false);
    }

    /* JADX INFO: renamed from: f */
    public static void m115513f(Context context, CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().m112369m() == null) {
            return;
        }
        C16185a.m111529a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m112369m(), false, false);
    }
}
