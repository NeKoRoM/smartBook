package com.bytedance.sdk.component.adexpress.dynamic.p122wN;

import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.AlY;
import com.bytedance.sdk.component.adexpress.AlY.DSW;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6004vc;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.YoT;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.wN.eT */
/* JADX INFO: loaded from: classes2.dex */
public class C6070eT {

    /* JADX INFO: renamed from: Sg */
    private static String f64429Sg;
    private static final Set<String> YFl = Collections.unmodifiableSet(new HashSet(Arrays.asList("dislike", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "close-fill", "webview-close")));

    /* JADX INFO: renamed from: Sg */
    public static double m57342Sg(String str) {
        try {
            return Double.parseDouble(new JSONObject(str).optString(TtmlNode.ATTR_TTS_FONT_SIZE));
        } catch (Throwable unused) {
            return 0.0d;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static boolean m57343Sg() {
        return !TextUtils.isEmpty(f64429Sg);
    }

    /* JADX INFO: renamed from: Sg */
    public static int[] m57344Sg(String str, float f3, boolean z2) {
        try {
            TextView textView = new TextView(AlY.YFl());
            textView.setTextSize(f3);
            textView.setText(str);
            textView.setIncludeFontPadding(false);
            if (z2) {
                textView.setSingleLine();
            }
            textView.measure(-2, -2);
            return new int[]{textView.getMeasuredWidth() + 2, textView.getMeasuredHeight() + 2};
        } catch (Exception unused) {
            return new int[]{0, 0};
        }
    }

    private static C6069Sg.tN YFl(C6069Sg.tN tNVar, String str, String str2, String str3) {
        if (str.contains("union")) {
            tNVar.YFl = 0.0f;
            tNVar.f64428Sg = 0.0f;
        } else {
            if (TextUtils.isEmpty(str3)) {
                str3 = YFl(str);
            }
            if (!TextUtils.isEmpty(str3)) {
                return YFl(str3, str2);
            }
            tNVar.YFl = 0.0f;
            tNVar.f64428Sg = 0.0f;
        }
        return tNVar;
    }

    public static C6069Sg.tN YFl(String str, String str2) {
        return YFl(str, str2, false);
    }

    /* JADX WARN: Code duplicated, block: B:217:0x0476  */
    /* JADX WARN: Code duplicated, block: B:220:0x0485 A[Catch: Exception -> 0x0497, TryCatch #1 {Exception -> 0x0497, blocks: (B:218:0x047a, B:220:0x0485, B:225:0x048f), top: B:273:0x047a }] */
    /* JADX WARN: Code duplicated, block: B:222:0x048b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:224:0x048e  */
    public static C6069Sg.tN YFl(String str, String str2, String str3, boolean z2, boolean z3, int i3, qsH qsh, double d3, int i4, double d4, String str4, C5982GA c5982ga) {
        int i5;
        int i6;
        int i7;
        float f3;
        float f4;
        C6069Sg.tN tNVarYFl;
        int i8;
        C6004vc c6004vcM57294wN;
        String strOptString = str;
        String strAlY = c5982ga.AlY();
        int iDSW = c5982ga.DSW();
        if (AlY.m56889Sg() && i4 != 4 && (TextUtils.equals(str2, "text_star") || TextUtils.equals(str2, "score-count") || TextUtils.equals(str2, "score-count-type-1") || TextUtils.equals(str2, "score-count-type-2"))) {
            return new C6069Sg.tN(0.0f, 0.0f);
        }
        C6069Sg.tN tNVar = new C6069Sg.tN();
        if (strOptString.startsWith("<svg") || YFl.contains(str2)) {
            try {
                if (!CampaignEx.JSON_NATIVE_VIDEO_CLOSE.equals(str2)) {
                    if (AlY.m56889Sg() && "close-fill".equals(str2)) {
                    }
                    tNVar.YFl = 10.0f;
                    tNVar.f64428Sg = 10.0f;
                    return tNVar;
                }
                float fOptDouble = (float) new JSONObject(str3).optDouble(TtmlNode.ATTR_TTS_FONT_SIZE);
                tNVar.YFl = fOptDouble;
                tNVar.f64428Sg = fOptDouble;
                return tNVar;
            } catch (Exception unused) {
            }
        } else {
            if ("logo".equals(str2)) {
                if (!AlY.m56889Sg() && ((!TextUtils.isEmpty(str) && strOptString.contains("adx:")) || m57343Sg())) {
                    return m57343Sg() ? YFl(tNVar, strOptString, str3, f64429Sg) : YFl(tNVar, strOptString, str3, "");
                }
                tNVar.YFl = "union".equals(strOptString) ? 10.0f : 20.0f;
                tNVar.f64428Sg = 10.0f;
                if (AlY.m56889Sg()) {
                    String str5 = str2 + strOptString;
                    float fM57342Sg = (float) m57342Sg(str3);
                    if (str5.contains("logoad")) {
                        return YFl(C6133qO.YFl(AlY.YFl(), "tt_logo_en"), str3);
                    }
                    tNVar.f64428Sg = fM57342Sg;
                }
                return tNVar;
            }
            if ("development-name".equals(str2)) {
                strOptString = C6133qO.YFl(AlY.YFl(), "tt_text_privacy_development") + strOptString;
            }
            if ("app-version".equals(str2)) {
                strOptString = C6133qO.YFl(AlY.YFl(), "tt_text_privacy_app_version") + strOptString;
            }
            if ("score-count".equals(str2)) {
                try {
                    i5 = Integer.parseInt(strOptString);
                } catch (NumberFormatException unused2) {
                    i5 = 0;
                }
                if (AlY.m56889Sg() && i5 < 0) {
                    return new C6069Sg.tN(0.0f, 0.0f);
                }
                return YFl("(" + String.format(C6133qO.YFl(AlY.YFl(), "tt_comment_num"), Integer.valueOf(i5)) + ")", str3);
            }
            if ("score-count-type-2".equals(str2)) {
                try {
                    i6 = Integer.parseInt(strOptString);
                } catch (NumberFormatException unused3) {
                    i6 = 0;
                }
                if (AlY.m56889Sg() && i6 < 0) {
                    return new C6069Sg.tN(0.0f, 0.0f);
                }
                return YFl("(" + String.format(new DecimalFormat("###,###,###").format(i6), Integer.valueOf(i6)) + ")", str3);
            }
            if ("feedback-dislike".equals(str2)) {
                if (!AlY.m56889Sg()) {
                    return YFl(C6133qO.YFl(AlY.YFl(), "tt_reward_feedback"), str3);
                }
                C6069Sg.tN tNVar2 = new C6069Sg.tN();
                float fM57342Sg2 = (float) m57342Sg(str3);
                tNVar2.YFl = fM57342Sg2;
                tNVar2.f64428Sg = fM57342Sg2;
                return tNVar2;
            }
            if ("skip-with-time-countdown".equals(str2) || TextUtils.equals("skip-with-countdowns-video-countdown", str2)) {
                if (!c5982ga.YFl() || !DSW.m56892Sg(strAlY)) {
                    return d3 < 10.0d ? YFl("0S", str3) : YFl("00S", str3);
                }
                if (((int) (d3 + 0.5d)) - iDSW < 10) {
                    return AlY.m56889Sg() ? YFl("0s", str3) : YFl(String.format(C6133qO.YFl(AlY.YFl(), "tt_reward_full_skip"), "0"), str3);
                }
                return AlY.m56889Sg() ? YFl("00s", str3) : YFl(String.format(C6133qO.YFl(AlY.YFl(), "tt_reward_full_skip"), "00"), str3);
            }
            if (TextUtils.equals("skip-with-countdowns-skip-btn", str2)) {
                return YFl("| " + C6133qO.YFl(AlY.YFl(), "tt_reward_screen_skip_tx"), str3);
            }
            if (TextUtils.equals("skip-with-countdowns-skip-countdown", str2)) {
                return YFl("| ".concat(String.format(C6133qO.YFl(AlY.YFl(), "tt_reward_full_skip_count_down"), "00")), str3);
            }
            if ("skip-with-time-skip-btn".equals(str2)) {
                C6069Sg.tN tNVarYFl2 = YFl("| " + C6133qO.YFl(AlY.YFl(), "tt_reward_screen_skip_tx"), str3);
                if (AlY.m56889Sg()) {
                    try {
                        tNVarYFl2.f64428Sg = (float) ((((double) tNVarYFl2.f64428Sg) * new JSONObject(str3).optDouble("lineHeight")) / 1.2d);
                    } catch (Throwable unused4) {
                    }
                    tNVarYFl2.YFl = tNVarYFl2.f64428Sg;
                }
                return tNVarYFl2;
            }
            if ("skip".equals(str2)) {
                return YFl(C6133qO.YFl(AlY.YFl(), "tt_reward_screen_skip_tx"), str3);
            }
            if ("timedown".equals(str2)) {
                return YFl("0.0", str3);
            }
            if ("text_star".equals(str2)) {
                return (!AlY.m56889Sg() || (d4 >= 0.0d && d4 <= 5.0d)) ? YFl("0.0", str3) : new C6069Sg.tN(0.0f, 0.0f);
            }
            if (TextUtils.equals("privacy-detail", str2)) {
                return YFl("Permission list | Privacy policy", str3);
            }
            if ("arrowButton".equals(str2)) {
                return YFl("Download", str3);
            }
            if ("text".equals(str2) && AlY.m56889Sg() && TextUtils.isEmpty(strOptString) && (c6004vcM57294wN = qsh.m57167nc().m57294wN()) != null) {
                strOptString = c6004vcM57294wN.m57234in() != null ? qsh.m57167nc().m57294wN().m57234in().optString(com.bytedance.sdk.component.adexpress.AlY.qsH.m56897tN(AlY.YFl())) : "";
            }
            if ("fillButton".equals(str2) || "text".equals(str2) || "button".equals(str2) || "downloadWithIcon".equals(str2) || "downloadButton".equals(str2) || "laceButton".equals(str2) || "cardButton".equals(str2) || "colourMixtureButton".equals(str2) || "arrowButton".equals(str2) || (("source".equals(str2) && !(AlY.m56889Sg() && "open_ad".equals(strAlY))) || TextUtils.equals("app-version", str2) || TextUtils.equals("development-name", str2))) {
                return YFl(strOptString, str3);
            }
            try {
                JSONObject jSONObject = new JSONObject(str3);
                int length = strOptString.length();
                float fOptDouble2 = (float) jSONObject.optDouble(TtmlNode.ATTR_TTS_FONT_SIZE);
                float fOptDouble3 = (float) jSONObject.optDouble("letterSpacing");
                float fOptDouble4 = (float) jSONObject.optDouble("lineHeight");
                float fOptDouble5 = (float) jSONObject.optDouble("maxWidth");
                float f5 = (length * (fOptDouble2 + fOptDouble3)) - fOptDouble3;
                YoT.YFl("DynamicBaseWidget", "getDomSizeFromNative letterSpacing==" + fOptDouble3 + ",lineHeight==" + fOptDouble4 + ",maxWidth ==" + fOptDouble5 + ",totalStrLength" + f5);
                if ("muted".equals(str2)) {
                    tNVar.YFl = fOptDouble2;
                    tNVar.f64428Sg = fOptDouble2;
                    return tNVar;
                }
                if ("star".equals(str2)) {
                    if (AlY.m56889Sg() && (d4 < 0.0d || d4 > 5.0d || i4 != 4)) {
                        return new C6069Sg.tN(0.0f, 0.0f);
                    }
                    C6069Sg.tN tNVarYFl3 = YFl("str", str3);
                    tNVarYFl3.YFl = fOptDouble2 * 5.0f;
                    return tNVarYFl3;
                }
                if ("icon".equals(str2)) {
                    tNVar.YFl = fOptDouble2;
                    tNVar.f64428Sg = fOptDouble2;
                    return tNVar;
                }
                if (!z2) {
                    i7 = i3;
                    f3 = (float) (((double) (fOptDouble4 * fOptDouble2)) * 1.2d);
                    if (f5 <= fOptDouble5) {
                        f4 = f5;
                    }
                    if ("title".equals(str2) || (AlY.m56889Sg() && "open_ad".equals(strAlY) && "source".equals(str2))) {
                        try {
                            tNVarYFl = YFl(strOptString.replace('\n', ' '), str3, false);
                            if (z2) {
                                i8 = ((int) (f5 / fOptDouble5)) + 1;
                                if (z3 || i8 < i7) {
                                    i7 = i8;
                                }
                                tNVarYFl.f64428Sg *= i7;
                            }
                            return tNVarYFl;
                        } catch (Exception unused5) {
                        }
                    }
                    tNVar.YFl = f4;
                    tNVar.f64428Sg = f3;
                    return tNVar;
                }
                int i9 = ((int) (f5 / fOptDouble5)) + 1;
                i7 = i3;
                if (z3 && i9 >= i7) {
                    i9 = i7;
                }
                f3 = (float) (((double) (fOptDouble4 * fOptDouble2 * i9)) * 1.2d);
                f4 = fOptDouble5;
                if ("title".equals(str2)) {
                    tNVarYFl = YFl(strOptString.replace('\n', ' '), str3, false);
                    if (z2) {
                        i8 = ((int) (f5 / fOptDouble5)) + 1;
                        if (z3) {
                            i7 = i8;
                        } else {
                            i7 = i8;
                        }
                        tNVarYFl.f64428Sg *= i7;
                    }
                    return tNVarYFl;
                }
                tNVarYFl = YFl(strOptString.replace('\n', ' '), str3, false);
                if (z2) {
                    i8 = ((int) (f5 / fOptDouble5)) + 1;
                    if (z3) {
                        i7 = i8;
                    } else {
                        i7 = i8;
                    }
                    tNVarYFl.f64428Sg *= i7;
                }
                return tNVarYFl;
                return tNVar;
            } catch (JSONException unused6) {
            }
        }
    }

    public static C6069Sg.tN YFl(String str, String str2, boolean z2) {
        C6069Sg.tN tNVar = new C6069Sg.tN();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int[] iArrYFl = YFl(str, (float) m57342Sg(str2), z2);
            tNVar.YFl = iArrYFl[0];
            tNVar.f64428Sg = iArrYFl[1];
            if (jSONObject.optDouble("lineHeight", 1.0d) == 0.0d) {
                tNVar.f64428Sg = 0.0f;
            }
        } catch (Exception unused) {
        }
        return tNVar;
    }

    public static String YFl() {
        return f64429Sg;
    }

    public static String YFl(String str) {
        String[] strArrSplit;
        return (TextUtils.isEmpty(str) || (strArrSplit = str.split("adx:")) == null || strArrSplit.length < 2) ? "" : strArrSplit[1];
    }

    public static int[] YFl(String str, float f3, boolean z2) {
        int[] iArrM57344Sg = m57344Sg(str, f3, z2);
        return new int[]{com.bytedance.sdk.component.adexpress.AlY.qsH.m56895Sg(AlY.YFl(), iArrM57344Sg[0]), com.bytedance.sdk.component.adexpress.AlY.qsH.m56895Sg(AlY.YFl(), iArrM57344Sg[1])};
    }
}
