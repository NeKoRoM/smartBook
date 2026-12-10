package com.mbridge.msdk.foundation.same.report.p270d;

import android.text.TextUtils;
import com.bytedance.sdk.component.embedapplog.BuildConfig;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.AbstractC16310a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C16396b;
import com.mbridge.msdk.foundation.same.report.p270d.p271a.InterfaceC16454a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import com.mbridge.msdk.p229c.C16184k;
import com.mbridge.msdk.tracker.C17130e;
import com.mbridge.msdk.tracker.C17138m;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.d.f */
/* JADX INFO: loaded from: classes4.dex */
public final class C16459f {
    /* JADX INFO: renamed from: a */
    private C17130e m112763a(String str, Map<String, String> map) {
        if (map == null || TextUtils.isEmpty(str)) {
            return null;
        }
        C17130e c17130e = new C17130e(str);
        try {
            JSONObject jSONObject = new JSONObject(map);
            Boolean boolM112489b = C16396b.m112487a().m112489b();
            if (boolM112489b != null) {
                jSONObject.put("r_v_r", boolM112489b.booleanValue() ? 1 : 0);
            }
            c17130e.m114572a(jSONObject);
            c17130e.m114568a(0);
            c17130e.m114575b(0);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
        return c17130e;
    }

    /* JADX INFO: renamed from: a */
    private List<CampaignEx> m112764a(C16456c c16456c, String str) {
        ArrayList arrayList = new ArrayList();
        if (c16456c != null) {
            try {
                String str2 = c16456c.m112707f() + str;
                Map<String, Map<String, String>> mapM112728p = c16456c.m112728p();
                int iIntValue = -1;
                if (mapM112728p != null && mapM112728p.containsKey(str2)) {
                    try {
                        Object obj = mapM112728p.get(str2).get("resource_type");
                        if (obj instanceof String) {
                            iIntValue = Integer.parseInt((String) obj);
                        } else if (obj instanceof Integer) {
                            iIntValue = ((Integer) obj).intValue();
                        }
                    } catch (NumberFormatException e3) {
                        if (MBridgeConstans.DEBUG) {
                            e3.printStackTrace();
                        }
                    }
                }
                if (iIntValue == 1) {
                    List<CampaignEx> listM112713h = c16456c.m112713h() != null ? c16456c.m112713h() : c16456c.m112704e();
                    if (listM112713h != null && listM112713h.size() > 0) {
                        arrayList.addAll(listM112713h);
                    }
                } else if (c16456c.m112710g() != null) {
                    arrayList.add(c16456c.m112710g());
                } else {
                    List<CampaignEx> listM112713h2 = c16456c.m112713h() != null ? c16456c.m112713h() : c16456c.m112704e();
                    if (listM112713h2 != null && listM112713h2.size() > 0) {
                        arrayList.addAll(listM112713h2);
                    }
                }
            } catch (Exception e4) {
                if (MBridgeConstans.DEBUG) {
                    e4.printStackTrace();
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private Map<String, String> m112765a(String str, C16456c c16456c) {
        return (c16456c == null || TextUtils.isEmpty(str)) ? new HashMap() : c16456c.m112718j(str);
    }

    /* JADX INFO: renamed from: a */
    private Map<String, String> m112766a(String str, String str2, C17138m c17138m) {
        C16458e c16458e = new C16458e();
        try {
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b == null) {
                C16181h.m111482a();
                c16180gM111490b = C16182i.m111503a();
            }
            if (!TextUtils.isEmpty(c16180gM111490b.m111317an())) {
                c16458e.m112758a("as_rid", c16180gM111490b.m111317an());
            }
            String strM111276P = c16180gM111490b.m111276P();
            JSONArray jSONArrayM111275O = c16180gM111490b.m111275O();
            if (jSONArrayM111275O != null) {
                for (int i3 = 0; i3 < jSONArrayM111275O.length(); i3++) {
                    if (str.equals(jSONArrayM111275O.getString(i3))) {
                        strM111276P = BuildConfig.VERSION_NAME;
                        break;
                    }
                }
            }
            if (TextUtils.isEmpty(strM111276P)) {
                c16458e.m112758a("log_rate", -1);
            } else {
                c16458e.m112758a("log_rate", strM111276P);
            }
            if (!TextUtils.isEmpty(str2)) {
                C16184k c16184kM111492c = C16181h.m111482a().m111492c(C16315c.m112030m().m111997k(), str2);
                if (c16184kM111492c != null && !TextUtils.isEmpty(c16184kM111492c.m111459s())) {
                    c16458e.m112758a("us_rid", c16184kM111492c.m111459s());
                }
                if (c16184kM111492c != null && !TextUtils.isEmpty(c16184kM111492c.m111420a())) {
                    c16458e.m112758a("u_stid", c16184kM111492c.m111420a());
                }
                C16458e c16458eM112738a = C16457d.m112733a().m112738a(str2);
                if (c16458eM112738a != null) {
                    if (c17138m != null && c17138m.m114647g() != null) {
                        try {
                            c17138m.m114647g().put("r_stid", c16458eM112738a.m112761b("r_stid"));
                            c16458eM112738a.m112762c("r_stid");
                        } catch (JSONException unused) {
                        }
                    }
                    c16458e.m112757a(c16458eM112738a);
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
        return c16458e.m112756a();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:258:0x0659  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab A[Catch: Exception -> 0x002a, TryCatch #2 {Exception -> 0x002a, blocks: (B:3:0x0019, B:5:0x0025, B:10:0x002f, B:12:0x003b, B:40:0x00a5, B:42:0x00ab, B:49:0x00c7, B:51:0x00cd, B:53:0x00d2, B:54:0x00d6, B:56:0x00dc, B:59:0x00e5, B:62:0x00f1, B:64:0x0104, B:65:0x010d, B:67:0x011c, B:69:0x012b, B:70:0x0138, B:73:0x0140, B:75:0x0146, B:77:0x014c, B:80:0x017c, B:82:0x0186, B:84:0x018c, B:85:0x01aa, B:86:0x01b5, B:88:0x01bd, B:90:0x01c3, B:91:0x01e1, B:92:0x01ec, B:94:0x01f4, B:96:0x01fa, B:97:0x0218, B:98:0x0223, B:100:0x022b, B:102:0x0231, B:103:0x024f, B:104:0x025a, B:107:0x0271, B:110:0x027d, B:111:0x0281, B:112:0x0284, B:115:0x0290, B:117:0x029e, B:120:0x02b0, B:122:0x02b6, B:129:0x02fc, B:131:0x0306, B:134:0x0312, B:136:0x0318, B:137:0x032f, B:138:0x0333, B:140:0x0339, B:141:0x0350, B:142:0x0353, B:144:0x035d, B:146:0x036c, B:147:0x038c, B:148:0x0395, B:151:0x039e, B:153:0x03a4, B:159:0x03df, B:163:0x03ea, B:165:0x0400, B:167:0x0425, B:169:0x042b, B:171:0x0450, B:173:0x0454, B:175:0x0464, B:176:0x0469, B:178:0x0473, B:179:0x047c, B:181:0x0482, B:182:0x048f, B:184:0x04ad, B:186:0x04b4, B:187:0x04c1, B:189:0x04cb, B:190:0x04d4, B:192:0x04dc, B:194:0x04e3, B:195:0x04f0, B:197:0x04fa, B:198:0x0503, B:199:0x0510, B:201:0x0518, B:203:0x0520, B:206:0x052e, B:208:0x0554, B:210:0x055a, B:212:0x055f, B:211:0x055d, B:213:0x0566, B:215:0x056e, B:217:0x0574, B:219:0x0579, B:218:0x0577, B:220:0x0580, B:222:0x058c, B:228:0x059c, B:230:0x05a8, B:232:0x05b2, B:238:0x05c9, B:240:0x05dc, B:242:0x05e2, B:244:0x05e7, B:243:0x05e5, B:239:0x05d3, B:233:0x05bb, B:235:0x05c1, B:254:0x0622, B:245:0x05ef, B:247:0x05fd, B:249:0x0610, B:251:0x0616, B:253:0x061b, B:252:0x0619, B:248:0x0607, B:170:0x0449, B:166:0x041e, B:154:0x03bb, B:155:0x03bf, B:157:0x03c5, B:158:0x03dc, B:123:0x02cf, B:124:0x02d5, B:126:0x02dd, B:127:0x02f4, B:78:0x016c, B:66:0x0115, B:43:0x00b3, B:45:0x00b9, B:48:0x00c4, B:46:0x00be, B:21:0x005f, B:25:0x0073, B:28:0x007e, B:30:0x0084, B:33:0x008f, B:35:0x0095, B:31:0x0089, B:37:0x009b, B:20:0x0056, B:13:0x0040, B:15:0x0046), top: B:265:0x0019, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3 A[Catch: Exception -> 0x002a, TryCatch #2 {Exception -> 0x002a, blocks: (B:3:0x0019, B:5:0x0025, B:10:0x002f, B:12:0x003b, B:40:0x00a5, B:42:0x00ab, B:49:0x00c7, B:51:0x00cd, B:53:0x00d2, B:54:0x00d6, B:56:0x00dc, B:59:0x00e5, B:62:0x00f1, B:64:0x0104, B:65:0x010d, B:67:0x011c, B:69:0x012b, B:70:0x0138, B:73:0x0140, B:75:0x0146, B:77:0x014c, B:80:0x017c, B:82:0x0186, B:84:0x018c, B:85:0x01aa, B:86:0x01b5, B:88:0x01bd, B:90:0x01c3, B:91:0x01e1, B:92:0x01ec, B:94:0x01f4, B:96:0x01fa, B:97:0x0218, B:98:0x0223, B:100:0x022b, B:102:0x0231, B:103:0x024f, B:104:0x025a, B:107:0x0271, B:110:0x027d, B:111:0x0281, B:112:0x0284, B:115:0x0290, B:117:0x029e, B:120:0x02b0, B:122:0x02b6, B:129:0x02fc, B:131:0x0306, B:134:0x0312, B:136:0x0318, B:137:0x032f, B:138:0x0333, B:140:0x0339, B:141:0x0350, B:142:0x0353, B:144:0x035d, B:146:0x036c, B:147:0x038c, B:148:0x0395, B:151:0x039e, B:153:0x03a4, B:159:0x03df, B:163:0x03ea, B:165:0x0400, B:167:0x0425, B:169:0x042b, B:171:0x0450, B:173:0x0454, B:175:0x0464, B:176:0x0469, B:178:0x0473, B:179:0x047c, B:181:0x0482, B:182:0x048f, B:184:0x04ad, B:186:0x04b4, B:187:0x04c1, B:189:0x04cb, B:190:0x04d4, B:192:0x04dc, B:194:0x04e3, B:195:0x04f0, B:197:0x04fa, B:198:0x0503, B:199:0x0510, B:201:0x0518, B:203:0x0520, B:206:0x052e, B:208:0x0554, B:210:0x055a, B:212:0x055f, B:211:0x055d, B:213:0x0566, B:215:0x056e, B:217:0x0574, B:219:0x0579, B:218:0x0577, B:220:0x0580, B:222:0x058c, B:228:0x059c, B:230:0x05a8, B:232:0x05b2, B:238:0x05c9, B:240:0x05dc, B:242:0x05e2, B:244:0x05e7, B:243:0x05e5, B:239:0x05d3, B:233:0x05bb, B:235:0x05c1, B:254:0x0622, B:245:0x05ef, B:247:0x05fd, B:249:0x0610, B:251:0x0616, B:253:0x061b, B:252:0x0619, B:248:0x0607, B:170:0x0449, B:166:0x041e, B:154:0x03bb, B:155:0x03bf, B:157:0x03c5, B:158:0x03dc, B:123:0x02cf, B:124:0x02d5, B:126:0x02dd, B:127:0x02f4, B:78:0x016c, B:66:0x0115, B:43:0x00b3, B:45:0x00b9, B:48:0x00c4, B:46:0x00be, B:21:0x005f, B:25:0x0073, B:28:0x007e, B:30:0x0084, B:33:0x008f, B:35:0x0095, B:31:0x0089, B:37:0x009b, B:20:0x0056, B:13:0x0040, B:15:0x0046), top: B:265:0x0019, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b9 A[Catch: Exception -> 0x002a, TryCatch #2 {Exception -> 0x002a, blocks: (B:3:0x0019, B:5:0x0025, B:10:0x002f, B:12:0x003b, B:40:0x00a5, B:42:0x00ab, B:49:0x00c7, B:51:0x00cd, B:53:0x00d2, B:54:0x00d6, B:56:0x00dc, B:59:0x00e5, B:62:0x00f1, B:64:0x0104, B:65:0x010d, B:67:0x011c, B:69:0x012b, B:70:0x0138, B:73:0x0140, B:75:0x0146, B:77:0x014c, B:80:0x017c, B:82:0x0186, B:84:0x018c, B:85:0x01aa, B:86:0x01b5, B:88:0x01bd, B:90:0x01c3, B:91:0x01e1, B:92:0x01ec, B:94:0x01f4, B:96:0x01fa, B:97:0x0218, B:98:0x0223, B:100:0x022b, B:102:0x0231, B:103:0x024f, B:104:0x025a, B:107:0x0271, B:110:0x027d, B:111:0x0281, B:112:0x0284, B:115:0x0290, B:117:0x029e, B:120:0x02b0, B:122:0x02b6, B:129:0x02fc, B:131:0x0306, B:134:0x0312, B:136:0x0318, B:137:0x032f, B:138:0x0333, B:140:0x0339, B:141:0x0350, B:142:0x0353, B:144:0x035d, B:146:0x036c, B:147:0x038c, B:148:0x0395, B:151:0x039e, B:153:0x03a4, B:159:0x03df, B:163:0x03ea, B:165:0x0400, B:167:0x0425, B:169:0x042b, B:171:0x0450, B:173:0x0454, B:175:0x0464, B:176:0x0469, B:178:0x0473, B:179:0x047c, B:181:0x0482, B:182:0x048f, B:184:0x04ad, B:186:0x04b4, B:187:0x04c1, B:189:0x04cb, B:190:0x04d4, B:192:0x04dc, B:194:0x04e3, B:195:0x04f0, B:197:0x04fa, B:198:0x0503, B:199:0x0510, B:201:0x0518, B:203:0x0520, B:206:0x052e, B:208:0x0554, B:210:0x055a, B:212:0x055f, B:211:0x055d, B:213:0x0566, B:215:0x056e, B:217:0x0574, B:219:0x0579, B:218:0x0577, B:220:0x0580, B:222:0x058c, B:228:0x059c, B:230:0x05a8, B:232:0x05b2, B:238:0x05c9, B:240:0x05dc, B:242:0x05e2, B:244:0x05e7, B:243:0x05e5, B:239:0x05d3, B:233:0x05bb, B:235:0x05c1, B:254:0x0622, B:245:0x05ef, B:247:0x05fd, B:249:0x0610, B:251:0x0616, B:253:0x061b, B:252:0x0619, B:248:0x0607, B:170:0x0449, B:166:0x041e, B:154:0x03bb, B:155:0x03bf, B:157:0x03c5, B:158:0x03dc, B:123:0x02cf, B:124:0x02d5, B:126:0x02dd, B:127:0x02f4, B:78:0x016c, B:66:0x0115, B:43:0x00b3, B:45:0x00b9, B:48:0x00c4, B:46:0x00be, B:21:0x005f, B:25:0x0073, B:28:0x007e, B:30:0x0084, B:33:0x008f, B:35:0x0095, B:31:0x0089, B:37:0x009b, B:20:0x0056, B:13:0x0040, B:15:0x0046), top: B:265:0x0019, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00be A[Catch: Exception -> 0x002a, TryCatch #2 {Exception -> 0x002a, blocks: (B:3:0x0019, B:5:0x0025, B:10:0x002f, B:12:0x003b, B:40:0x00a5, B:42:0x00ab, B:49:0x00c7, B:51:0x00cd, B:53:0x00d2, B:54:0x00d6, B:56:0x00dc, B:59:0x00e5, B:62:0x00f1, B:64:0x0104, B:65:0x010d, B:67:0x011c, B:69:0x012b, B:70:0x0138, B:73:0x0140, B:75:0x0146, B:77:0x014c, B:80:0x017c, B:82:0x0186, B:84:0x018c, B:85:0x01aa, B:86:0x01b5, B:88:0x01bd, B:90:0x01c3, B:91:0x01e1, B:92:0x01ec, B:94:0x01f4, B:96:0x01fa, B:97:0x0218, B:98:0x0223, B:100:0x022b, B:102:0x0231, B:103:0x024f, B:104:0x025a, B:107:0x0271, B:110:0x027d, B:111:0x0281, B:112:0x0284, B:115:0x0290, B:117:0x029e, B:120:0x02b0, B:122:0x02b6, B:129:0x02fc, B:131:0x0306, B:134:0x0312, B:136:0x0318, B:137:0x032f, B:138:0x0333, B:140:0x0339, B:141:0x0350, B:142:0x0353, B:144:0x035d, B:146:0x036c, B:147:0x038c, B:148:0x0395, B:151:0x039e, B:153:0x03a4, B:159:0x03df, B:163:0x03ea, B:165:0x0400, B:167:0x0425, B:169:0x042b, B:171:0x0450, B:173:0x0454, B:175:0x0464, B:176:0x0469, B:178:0x0473, B:179:0x047c, B:181:0x0482, B:182:0x048f, B:184:0x04ad, B:186:0x04b4, B:187:0x04c1, B:189:0x04cb, B:190:0x04d4, B:192:0x04dc, B:194:0x04e3, B:195:0x04f0, B:197:0x04fa, B:198:0x0503, B:199:0x0510, B:201:0x0518, B:203:0x0520, B:206:0x052e, B:208:0x0554, B:210:0x055a, B:212:0x055f, B:211:0x055d, B:213:0x0566, B:215:0x056e, B:217:0x0574, B:219:0x0579, B:218:0x0577, B:220:0x0580, B:222:0x058c, B:228:0x059c, B:230:0x05a8, B:232:0x05b2, B:238:0x05c9, B:240:0x05dc, B:242:0x05e2, B:244:0x05e7, B:243:0x05e5, B:239:0x05d3, B:233:0x05bb, B:235:0x05c1, B:254:0x0622, B:245:0x05ef, B:247:0x05fd, B:249:0x0610, B:251:0x0616, B:253:0x061b, B:252:0x0619, B:248:0x0607, B:170:0x0449, B:166:0x041e, B:154:0x03bb, B:155:0x03bf, B:157:0x03c5, B:158:0x03dc, B:123:0x02cf, B:124:0x02d5, B:126:0x02dd, B:127:0x02f4, B:78:0x016c, B:66:0x0115, B:43:0x00b3, B:45:0x00b9, B:48:0x00c4, B:46:0x00be, B:21:0x005f, B:25:0x0073, B:28:0x007e, B:30:0x0084, B:33:0x008f, B:35:0x0095, B:31:0x0089, B:37:0x009b, B:20:0x0056, B:13:0x0040, B:15:0x0046), top: B:265:0x0019, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c4 A[Catch: Exception -> 0x002a, TryCatch #2 {Exception -> 0x002a, blocks: (B:3:0x0019, B:5:0x0025, B:10:0x002f, B:12:0x003b, B:40:0x00a5, B:42:0x00ab, B:49:0x00c7, B:51:0x00cd, B:53:0x00d2, B:54:0x00d6, B:56:0x00dc, B:59:0x00e5, B:62:0x00f1, B:64:0x0104, B:65:0x010d, B:67:0x011c, B:69:0x012b, B:70:0x0138, B:73:0x0140, B:75:0x0146, B:77:0x014c, B:80:0x017c, B:82:0x0186, B:84:0x018c, B:85:0x01aa, B:86:0x01b5, B:88:0x01bd, B:90:0x01c3, B:91:0x01e1, B:92:0x01ec, B:94:0x01f4, B:96:0x01fa, B:97:0x0218, B:98:0x0223, B:100:0x022b, B:102:0x0231, B:103:0x024f, B:104:0x025a, B:107:0x0271, B:110:0x027d, B:111:0x0281, B:112:0x0284, B:115:0x0290, B:117:0x029e, B:120:0x02b0, B:122:0x02b6, B:129:0x02fc, B:131:0x0306, B:134:0x0312, B:136:0x0318, B:137:0x032f, B:138:0x0333, B:140:0x0339, B:141:0x0350, B:142:0x0353, B:144:0x035d, B:146:0x036c, B:147:0x038c, B:148:0x0395, B:151:0x039e, B:153:0x03a4, B:159:0x03df, B:163:0x03ea, B:165:0x0400, B:167:0x0425, B:169:0x042b, B:171:0x0450, B:173:0x0454, B:175:0x0464, B:176:0x0469, B:178:0x0473, B:179:0x047c, B:181:0x0482, B:182:0x048f, B:184:0x04ad, B:186:0x04b4, B:187:0x04c1, B:189:0x04cb, B:190:0x04d4, B:192:0x04dc, B:194:0x04e3, B:195:0x04f0, B:197:0x04fa, B:198:0x0503, B:199:0x0510, B:201:0x0518, B:203:0x0520, B:206:0x052e, B:208:0x0554, B:210:0x055a, B:212:0x055f, B:211:0x055d, B:213:0x0566, B:215:0x056e, B:217:0x0574, B:219:0x0579, B:218:0x0577, B:220:0x0580, B:222:0x058c, B:228:0x059c, B:230:0x05a8, B:232:0x05b2, B:238:0x05c9, B:240:0x05dc, B:242:0x05e2, B:244:0x05e7, B:243:0x05e5, B:239:0x05d3, B:233:0x05bb, B:235:0x05c1, B:254:0x0622, B:245:0x05ef, B:247:0x05fd, B:249:0x0610, B:251:0x0616, B:253:0x061b, B:252:0x0619, B:248:0x0607, B:170:0x0449, B:166:0x041e, B:154:0x03bb, B:155:0x03bf, B:157:0x03c5, B:158:0x03dc, B:123:0x02cf, B:124:0x02d5, B:126:0x02dd, B:127:0x02f4, B:78:0x016c, B:66:0x0115, B:43:0x00b3, B:45:0x00b9, B:48:0x00c4, B:46:0x00be, B:21:0x005f, B:25:0x0073, B:28:0x007e, B:30:0x0084, B:33:0x008f, B:35:0x0095, B:31:0x0089, B:37:0x009b, B:20:0x0056, B:13:0x0040, B:15:0x0046), top: B:265:0x0019, inners: #1 }] */
    /* JADX INFO: renamed from: b */
    private Map<String, String> m112767b(String str, C16456c c16456c) {
        String str2;
        String str3;
        boolean zContains;
        List<CampaignEx> listM112704e;
        String str4 = CampaignEx.JSON_KEY_EC_TEMP_ID;
        String str5 = "endcard_crid";
        String str6 = "video_crid";
        C16458e c16458e = new C16458e();
        try {
            if (Arrays.asList(C16455b.f123367g).contains(str)) {
                return c16458e.m112756a();
            }
            if (c16456c == null) {
                c16458e.m112758a("metrics_data_reason", "metrics 上报时意外为空");
                return c16458e.m112756a();
            }
            List arrayList = new ArrayList();
            try {
                if (c16456c.m112710g() == null || c16456c.m112710g().getAdType() != 295) {
                    if (Arrays.asList(C16455b.f123366f).contains(str)) {
                        try {
                            if ("m_download_start".equals(str) || "m_download_end".equals(str)) {
                                arrayList = m112764a(c16456c, str);
                            } else {
                                List<CampaignEx> listM112713h = c16456c.m112713h() != null ? c16456c.m112713h() : c16456c.m112704e();
                                if (listM112713h != null && listM112713h.size() > 0) {
                                    arrayList.addAll(listM112713h);
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            if (MBridgeConstans.DEBUG) {
                                e.printStackTrace();
                            }
                        }
                    } else if (c16456c.m112710g() != null) {
                        arrayList.add(c16456c.m112710g());
                    } else {
                        if (c16456c.m112713h() != null) {
                            listM112704e = c16456c.m112713h();
                        } else {
                            listM112704e = c16456c.m112704e();
                        }
                        if (listM112704e != null) {
                            arrayList.addAll(listM112704e);
                        }
                    }
                } else if (c16456c.m112710g() != null) {
                    arrayList.add(c16456c.m112710g());
                } else {
                    if (c16456c.m112713h() != null) {
                        listM112704e = c16456c.m112713h();
                    } else {
                        listM112704e = c16456c.m112704e();
                    }
                    if (listM112704e != null) {
                        arrayList.addAll(listM112704e);
                    }
                }
            } catch (Throwable th) {
                C16489af.m112967b("SameMetricsReport", th.getMessage());
            }
            if (arrayList.isEmpty()) {
                return c16458e.m112756a();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                CampaignEx campaignEx = (CampaignEx) it.next();
                if (campaignEx != null) {
                    if (TextUtils.isEmpty(campaignEx.getNLRid())) {
                        c16458e.m112758a("lrid", campaignEx.getLocalRequestId());
                    } else {
                        c16458e.m112758a("n_lrid", campaignEx.getNLRid());
                        if (!TextUtils.isEmpty(campaignEx.getNRid())) {
                            c16458e.m112758a("n_rid", campaignEx.getNRid());
                        }
                        c16458e.m112758a("lrid", campaignEx.getLocalRequestId());
                    }
                    c16458e.m112758a("rid", campaignEx.getRequestId());
                    if (campaignEx.getMof_tplid() != 0) {
                        c16458e.m112758a("stid", Integer.valueOf(campaignEx.getMof_tplid()));
                    }
                    CampaignEx.C16376c rewardTemplateMode = campaignEx.getRewardTemplateMode();
                    if (rewardTemplateMode != null && rewardTemplateMode.m112256f() != 0) {
                        if (c16458e.m112760a("vtid")) {
                            c16458e.m112758a("vtid", c16458e.m112761b("vtid") + StringUtils.COMMA + rewardTemplateMode.m112256f());
                        } else {
                            c16458e.m112758a("vtid", Integer.valueOf(rewardTemplateMode.m112256f()));
                        }
                    }
                    if (campaignEx.getCreativeId() != 0) {
                        if (c16458e.m112760a("crid")) {
                            c16458e.m112758a("crid", c16458e.m112761b("crid") + StringUtils.COMMA + campaignEx.getCreativeId());
                        } else {
                            c16458e.m112758a("crid", Long.valueOf(campaignEx.getCreativeId()));
                        }
                    }
                    if (campaignEx.getVidCrtvId() != 0) {
                        if (c16458e.m112760a(str6)) {
                            c16458e.m112758a(str6, c16458e.m112761b(str6) + StringUtils.COMMA + campaignEx.getVidCrtvId());
                        } else {
                            c16458e.m112758a(str6, Long.valueOf(campaignEx.getVidCrtvId()));
                        }
                    }
                    if (campaignEx.getEcCrtvId() != 0) {
                        if (c16458e.m112760a(str5)) {
                            c16458e.m112758a(str5, c16458e.m112761b(str5) + StringUtils.COMMA + campaignEx.getEcCrtvId());
                        } else {
                            c16458e.m112758a(str5, Long.valueOf(campaignEx.getEcCrtvId()));
                        }
                    }
                    if (campaignEx.getEcTemplateId() != 0) {
                        if (c16458e.m112760a(str4)) {
                            c16458e.m112758a(str4, c16458e.m112761b(str4) + StringUtils.COMMA + campaignEx.getEcTemplateId());
                        } else {
                            c16458e.m112758a(str4, Long.valueOf(campaignEx.getEcTemplateId()));
                        }
                    }
                    c16458e.m112758a("bid_tk", campaignEx.getBidToken());
                    Object obj = "1";
                    if (!TextUtils.isEmpty(campaignEx.getMof_template_url())) {
                        if (C16494ak.m113077i(campaignEx.getMof_template_url())) {
                            c16458e.m112758a("sdyv", "1");
                        } else {
                            c16458e.m112758a("sdyv", "2");
                        }
                    }
                    String str7 = str4;
                    if (campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty(campaignEx.getRewardTemplateMode().m112255e())) {
                        str2 = str5;
                        str3 = str6;
                    } else {
                        str2 = str5;
                        if (!C16494ak.m113077i(campaignEx.getRewardTemplateMode().m112255e())) {
                            str3 = str6;
                            if (c16458e.m112760a("vdyv")) {
                                c16458e.m112758a("vdyv", c16458e.m112761b("vdyv") + ",2");
                            } else {
                                c16458e.m112758a("vdyv", "2");
                            }
                        } else if (c16458e.m112760a("vdyv")) {
                            StringBuilder sb = new StringBuilder();
                            str3 = str6;
                            sb.append(c16458e.m112761b("vdyv"));
                            sb.append(",1");
                            c16458e.m112758a("vdyv", sb.toString());
                        } else {
                            str3 = str6;
                            c16458e.m112758a("vdyv", "1");
                        }
                    }
                    if (!TextUtils.isEmpty(campaignEx.getendcard_url())) {
                        if (C16494ak.m113077i(campaignEx.getendcard_url())) {
                            if (c16458e.m112760a("edyv")) {
                                c16458e.m112758a("edyv", c16458e.m112761b("edyv") + ",1");
                            } else {
                                c16458e.m112758a("edyv", "1");
                            }
                        } else if (c16458e.m112760a("edyv")) {
                            c16458e.m112758a("edyv", c16458e.m112761b("edyv") + ",2");
                        } else {
                            c16458e.m112758a("edyv", "2");
                        }
                    }
                    if (!TextUtils.isEmpty(campaignEx.getExt_data())) {
                        JSONObject jSONObject = new JSONObject(campaignEx.getExt_data());
                        if (c16458e.m112760a("dspid")) {
                            c16458e.m112758a("dspid", c16458e.m112761b("dspid") + StringUtils.COMMA + jSONObject.optString("par_dspid"));
                        } else {
                            c16458e.m112758a("dspid", jSONObject.optString("par_dspid"));
                        }
                    }
                    if (campaignEx.getPlayable_ads_without_video() == 2) {
                        if (c16458e.m112760a("only_ec")) {
                            c16458e.m112758a("only_ec", c16458e.m112761b("only_ec") + ",2");
                        } else {
                            c16458e.m112758a("only_ec", "2");
                        }
                    } else if (c16458e.m112760a("only_ec")) {
                        c16458e.m112758a("only_ec", c16458e.m112761b("only_ec") + ",1");
                    } else {
                        c16458e.m112758a("only_ec", "1");
                    }
                    if (!campaignEx.isBidCampaign()) {
                        obj = "0";
                    }
                    c16458e.m112758a(CampaignEx.JSON_KEY_HB, obj);
                    c16458e.m112758a(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, Integer.valueOf(campaignEx.getAdSpaceT()));
                    if (c16458e.m112760a(BidResponsedEx.KEY_CID)) {
                        c16458e.m112758a(BidResponsedEx.KEY_CID, c16458e.m112761b(BidResponsedEx.KEY_CID) + StringUtils.COMMA + campaignEx.getId());
                    } else {
                        c16458e.m112758a(BidResponsedEx.KEY_CID, campaignEx.getId());
                    }
                    if (c16458e.m112760a("rid_n")) {
                        c16458e.m112758a("rid_n", c16458e.m112761b("rid_n") + StringUtils.COMMA + campaignEx.getRequestIdNotice());
                    } else {
                        c16458e.m112758a("rid_n", campaignEx.getRequestIdNotice());
                    }
                    HashMap<String, String> map = AbstractC16310a.f122711b;
                    if (map != null) {
                        String str8 = map.get(campaignEx.getCampaignUnitId());
                        if (!TextUtils.isEmpty(str8)) {
                            c16458e.m112758a("u_stid", str8);
                        }
                    }
                    if (!TextUtils.isEmpty(campaignEx.getCampaignUnitId())) {
                        c16458e.m112758a(MBridgeConstans.PROPERTIES_UNIT_ID, campaignEx.getCampaignUnitId());
                    }
                    if (campaignEx.getAdType() != 0) {
                        c16458e.m112758a("adtp", Integer.valueOf(campaignEx.getAdType()));
                    }
                    c16458e.m112758a(CampaignEx.JSON_KEY_HB, Integer.valueOf(campaignEx.isBidCampaign() ? 1 : 0));
                    c16458e.m112758a(CampaignEx.URL_KEY_EXP_IDS, campaignEx.getExpIds());
                    if ("2000047".contains(str)) {
                        if (campaignEx.getTyped() != -1) {
                            c16458e.m112758a("type_d", Integer.valueOf(campaignEx.getTyped()));
                        }
                        if (!TextUtils.isEmpty(campaignEx.getReasond())) {
                            c16458e.m112758a("reason_d", campaignEx.getReasond());
                        }
                    }
                    if ("2000048".contains(str)) {
                        if (campaignEx.getTyped() != -1) {
                            c16458e.m112758a("type", Integer.valueOf(campaignEx.getTyped()));
                        }
                        if (!TextUtils.isEmpty(campaignEx.getReasond())) {
                            c16458e.m112758a("reason", campaignEx.getReasond());
                        }
                        c16458e.m112758a(CampaignEx.JSON_KEY_RETARGET_TYPE, Integer.valueOf(campaignEx.getRtinsType()));
                    }
                    if (campaignEx.getAdType() == 94 || campaignEx.getAdType() == 287) {
                        if (Arrays.asList(C16455b.f123370j).contains(str)) {
                            c16458e.m112758a(CampaignEx.KEY_SHOW_INDEX, Integer.valueOf(campaignEx.getShowIndex()));
                            c16458e.m112758a("trigger_show_type", Integer.valueOf(campaignEx.getShowType()));
                            if (Arrays.asList(C16455b.f123372l).contains(str)) {
                                c16458e.m112758a("temp_display_type", Integer.valueOf(campaignEx.isTemplateRenderSucc() ? C16453a.f123350e : C16453a.f123351f));
                            }
                            if (str.equals("2000147")) {
                                c16458e.m112758a("temp_display_type", Integer.valueOf(campaignEx.isECTemplateRenderSucc() ? C16453a.f123350e : C16453a.f123351f));
                            }
                        }
                        if (Arrays.asList(C16455b.f123371k).contains(str)) {
                            int clickTempSource = campaignEx.getClickTempSource();
                            if (clickTempSource == 1) {
                                if (campaignEx.getRewardTemplateMode().m112255e().contains("alecfc=1")) {
                                    c16458e.m112758a("full_screen_click", Integer.valueOf(C16453a.f123356k));
                                } else {
                                    c16458e.m112758a("full_screen_click", Integer.valueOf(C16453a.f123357l));
                                }
                                c16458e.m112758a("temp_display_type", Integer.valueOf(campaignEx.isTemplateRenderSucc() ? C16453a.f123350e : C16453a.f123351f));
                            } else if (clickTempSource == 2) {
                                String str9 = campaignEx.getendcard_url();
                                if (campaignEx.getMof_tplid() != 501 || TextUtils.isEmpty(campaignEx.getMof_template_url())) {
                                    zContains = !TextUtils.isEmpty(str9) ? str9.contains("alecfc=1") : false;
                                } else {
                                    zContains = campaignEx.getMof_template_url().contains("alecfc=1");
                                }
                                if (zContains) {
                                    c16458e.m112758a("full_screen_click", Integer.valueOf(C16453a.f123356k));
                                } else {
                                    c16458e.m112758a("full_screen_click", Integer.valueOf(C16453a.f123357l));
                                }
                                c16458e.m112758a("temp_display_type", Integer.valueOf(campaignEx.isECTemplateRenderSucc() ? C16453a.f123350e : C16453a.f123351f));
                            }
                            c16458e.m112758a(CampaignEx.KEY_CLICK_TEMP_SOURCE, Integer.valueOf(campaignEx.getClickTempSource()));
                            c16458e.m112758a("trigger_click_type", Integer.valueOf(campaignEx.getClickType()));
                            c16458e.m112758a(CampaignEx.KEY_TRIGGER_CLICK_SOURCE, Integer.valueOf(campaignEx.getTriggerClickSource()));
                        }
                    }
                    it = it;
                    str4 = str7;
                    str5 = str2;
                    str6 = str3;
                }
            }
            return c16458e.m112756a();
        } catch (Exception e4) {
            e = e4;
        }
        if (MBridgeConstans.DEBUG) {
            e.printStackTrace();
        }
        return c16458e.m112756a();
    }

    /* JADX INFO: renamed from: c */
    private Map<String, String> m112768c(String str, C16456c c16456c) {
        C16458e c16458e = new C16458e();
        try {
            if (str.equals("2000125")) {
                c16458e.m112758a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(c16456c.m112721l("2000123")));
            } else if (str.equals("2000126")) {
                c16458e.m112758a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(c16456c.m112721l("2000125")));
            } else if (str.equals("2000127")) {
                c16458e.m112758a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(c16456c.m112721l("2000123")));
            } else if (str.equals("2000154")) {
                c16458e.m112758a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(c16456c.m112721l("2000126")));
            } else if (str.equals("2000047") || str.equals("2000048")) {
                c16458e.m112758a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(c16456c.m112721l("2000123")));
            } else if (str.equals("2000155")) {
                c16458e.m112758a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(c16456c.m112721l("2000154")));
            } else if (str.equals("2000146")) {
                c16458e.m112758a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(c16456c.m112721l("2000130")));
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
        return c16458e.m112756a();
    }

    /* JADX INFO: renamed from: d */
    private Map<String, String> m112769d(String str, C16456c c16456c) {
        HashMap map = new HashMap();
        try {
            if (Arrays.asList(C16455b.f123365e).contains(str)) {
                map.put("auto_load", c16456c != null ? c16456c.m112700d() : "");
            }
            if (c16456c != null) {
                Map<String, Map<String, String>> mapM112728p = c16456c.m112728p();
                String str2 = c16456c.m112707f() + str;
                if (mapM112728p.containsKey(str2) && mapM112728p.get(str2) != null) {
                    map.putAll(mapM112728p.get(str2));
                }
                try {
                    Map<String, Map<String, String>> mapM112729q = c16456c.m112729q();
                    String str3 = c16456c.m112707f() + "_" + c16456c.m112691b() + "_" + str;
                    if (mapM112729q.containsKey(str3) && mapM112729q.get(str3) != null) {
                        map.putAll(mapM112729q.get(str3));
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        } catch (Exception e4) {
            if (MBridgeConstans.DEBUG) {
                e4.printStackTrace();
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public final void m112770a(String str, C17138m c17138m, C16456c c16456c, InterfaceC16454a interfaceC16454a) {
        Map<String, String> mapM112768c;
        HashMap map = new HashMap();
        if (c16456c == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            c16456c.m112685a(str);
            Map<String, String> mapM112767b = m112767b(str, c16456c);
            if (mapM112767b != null) {
                map.putAll(mapM112767b);
            }
            Map<String, String> mapM112766a = m112766a(str, c16456c.m112715i(), c17138m);
            if (mapM112766a != null) {
                map.putAll(mapM112766a);
            }
            if (Arrays.asList(C16455b.f123364d).contains(str) && (mapM112768c = m112768c(str, c16456c)) != null) {
                map.putAll(mapM112768c);
            }
            Map<String, String> mapM112769d = m112769d(str, c16456c);
            if (mapM112769d != null) {
                map.putAll(mapM112769d);
            }
            if (!map.containsKey("lrid") || TextUtils.isEmpty(map.get("lrid"))) {
                map.put("lrid", c16456c.m112707f());
            }
            Map<String, String> mapM112765a = m112765a(str, c16456c);
            if (mapM112765a != null) {
                map.putAll(mapM112765a);
            }
            if (c16456c.m112700d() == null || !c16456c.m112700d().equals("1") || !Arrays.asList(C16455b.f123362b).contains(str) || c16456c.m112717j() == 296) {
                C17130e c17130eM112763a = m112763a(str, map);
                if (c17138m != null && c17130eM112763a != null) {
                    c17138m.m114640a(c17130eM112763a);
                }
                if (interfaceC16454a != null) {
                    interfaceC16454a.m112681a();
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m112771b(String str, C17138m c17138m, C16456c c16456c, InterfaceC16454a interfaceC16454a) {
        if (c16456c == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            c16456c.m112685a(str);
            Map<String, String> mapM112766a = m112766a(str, c16456c.m112715i(), c17138m);
            if (mapM112766a != null) {
                map.putAll(mapM112766a);
            }
            Map<String, String> mapM112769d = m112769d(str, c16456c);
            if (mapM112769d != null) {
                map.putAll(mapM112769d);
            }
            Map<String, String> mapM112765a = m112765a(str, c16456c);
            if (mapM112765a != null) {
                map.putAll(mapM112765a);
            }
            C17130e c17130eM112763a = m112763a(str, map);
            if (c17138m != null && c17130eM112763a != null) {
                c17138m.m114640a(c17130eM112763a);
            }
            if (interfaceC16454a != null) {
                interfaceC16454a.m112681a();
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }
}
