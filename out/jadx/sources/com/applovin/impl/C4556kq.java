package com.applovin.impl;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.kq */
/* JADX INFO: loaded from: classes13.dex */
public class C4556kq implements InterfaceC4437hh {

    /* JADX INFO: renamed from: a */
    private String f55901a;

    /* JADX INFO: renamed from: b */
    private String f55902b;

    /* JADX INFO: renamed from: c */
    private String f55903c;

    /* JADX INFO: renamed from: d */
    private long f55904d = -1;

    /* JADX INFO: renamed from: f */
    private int f55905f = -1;

    private C4556kq() {
    }

    /* JADX INFO: renamed from: a */
    private static int m49329a(String str, AbstractC4335eq abstractC4335eq) {
        if ("start".equalsIgnoreCase(str)) {
            return 0;
        }
        if ("firstQuartile".equalsIgnoreCase(str)) {
            return 25;
        }
        if (CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT.equalsIgnoreCase(str)) {
            return 50;
        }
        if ("thirdQuartile".equalsIgnoreCase(str)) {
            return 75;
        }
        if (!CampaignEx.JSON_NATIVE_VIDEO_COMPLETE.equalsIgnoreCase(str)) {
            return -1;
        }
        if (abstractC4335eq != null) {
            return abstractC4335eq.m47693g();
        }
        return 95;
    }

    /* JADX INFO: renamed from: a */
    public static C4556kq m49330a(C4337es c4337es, AbstractC4335eq abstractC4335eq, C5018j c5018j) {
        List<String> listExplode;
        int size;
        long seconds;
        if (c4337es == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            String strM47709d = c4337es.m47709d();
            if (!StringUtils.isValidString(strM47709d)) {
                c5018j.m52003I();
                if (!C5030n.m52216a()) {
                    return null;
                }
                c5018j.m52003I().m52230b("VastTracker", "Unable to create tracker. Could not find URL.");
                return null;
            }
            C4556kq c4556kq = new C4556kq();
            c4556kq.f55903c = strM47709d;
            c4556kq.f55901a = (String) c4337es.m47704a().get("id");
            c4556kq.f55902b = (String) c4337es.m47704a().get(NotificationCompat.CATEGORY_EVENT);
            c4556kq.f55905f = m49329a(c4556kq.m49333b(), abstractC4335eq);
            String str = (String) c4337es.m47704a().get("offset");
            if (StringUtils.isValidString(str)) {
                String strTrim = str.trim();
                if (strTrim.contains("%")) {
                    c4556kq.f55905f = StringUtils.parseInt(strTrim.substring(0, strTrim.length() - 1));
                } else if (strTrim.contains(io.appmetrica.analytics.coreutils.internal.StringUtils.PROCESS_POSTFIX_DELIMITER) && (size = (listExplode = CollectionUtils.explode(strTrim, io.appmetrica.analytics.coreutils.internal.StringUtils.PROCESS_POSTFIX_DELIMITER)).size()) > 0) {
                    int i3 = size - 1;
                    long j3 = 0;
                    for (int i4 = i3; i4 >= 0; i4--) {
                        String str2 = listExplode.get(i4);
                        if (StringUtils.isNumeric(str2)) {
                            int i5 = Integer.parseInt(str2);
                            if (i4 == i3) {
                                seconds = i5;
                            } else if (i4 == size - 2) {
                                seconds = TimeUnit.MINUTES.toSeconds(i5);
                            } else if (i4 == size - 3) {
                                seconds = TimeUnit.HOURS.toSeconds(i5);
                            }
                            j3 += seconds;
                        }
                    }
                    c4556kq.f55904d = j3;
                    c4556kq.f55905f = -1;
                }
            }
            return c4556kq;
        } catch (Throwable th) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52228a("VastTracker", "Error occurred while initializing", th);
            }
            c5018j.m51997D().m49519a("VastTracker", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4556kq m49331a(JSONObject jSONObject, C5018j c5018j) {
        if (jSONObject == null) {
            return null;
        }
        C4556kq c4556kq = new C4556kq();
        String string = JsonUtils.getString(jSONObject, "uri_string", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        c4556kq.f55903c = string;
        c4556kq.f55901a = JsonUtils.getString(jSONObject, "identifier", "");
        c4556kq.f55902b = JsonUtils.getString(jSONObject, NotificationCompat.CATEGORY_EVENT, "");
        c4556kq.f55904d = JsonUtils.getLong(jSONObject, "offset_seconds", -1L);
        c4556kq.f55905f = JsonUtils.getInt(jSONObject, "offset_percent", -1);
        return c4556kq;
    }

    @Override // com.applovin.impl.InterfaceC4437hh
    /* JADX INFO: renamed from: a */
    public JSONObject mo46259a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "identifier", this.f55901a);
        JsonUtils.putString(jSONObject, NotificationCompat.CATEGORY_EVENT, this.f55902b);
        JsonUtils.putString(jSONObject, "uri_string", this.f55903c);
        JsonUtils.putLong(jSONObject, "offset_seconds", this.f55904d);
        JsonUtils.putInt(jSONObject, "offset_percent", this.f55905f);
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public boolean m49332a(long j3, int i3) {
        long j4 = this.f55904d;
        boolean z2 = j4 >= 0;
        boolean z3 = j3 >= j4;
        int i4 = this.f55905f;
        return (z2 && z3) || ((i4 >= 0) && (i3 >= i4));
    }

    /* JADX INFO: renamed from: b */
    public String m49333b() {
        return this.f55902b;
    }

    /* JADX INFO: renamed from: c */
    public String m49334c() {
        return this.f55903c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4556kq)) {
            return false;
        }
        C4556kq c4556kq = (C4556kq) obj;
        if (this.f55904d != c4556kq.f55904d || this.f55905f != c4556kq.f55905f) {
            return false;
        }
        String str = this.f55901a;
        if (str == null ? c4556kq.f55901a != null : !str.equals(c4556kq.f55901a)) {
            return false;
        }
        String str2 = this.f55902b;
        if (str2 == null ? c4556kq.f55902b == null : str2.equals(c4556kq.f55902b)) {
            return this.f55903c.equals(c4556kq.f55903c);
        }
        return false;
    }

    public int hashCode() {
        String str = this.f55901a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f55902b;
        int iHashCode2 = (((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f55903c.hashCode()) * 31;
        long j3 = this.f55904d;
        return ((iHashCode2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.f55905f;
    }

    public String toString() {
        return "VastTracker{identifier='" + this.f55901a + "', event='" + this.f55902b + "', uriString='" + this.f55903c + "', offsetSeconds=" + this.f55904d + ", offsetPercent=" + this.f55905f + '}';
    }
}
