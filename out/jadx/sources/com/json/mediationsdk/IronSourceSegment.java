package com.json.mediationsdk;

import android.text.TextUtils;
import android.util.Pair;
import com.json.C13582i9;
import com.json.environment.StringUtils;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class IronSourceSegment {
    public static final String AGE = "age";
    public static final String GENDER = "gen";
    public static final String IAPT = "iapt";
    public static final String LEVEL = "lvl";
    public static final String PAYING = "pay";
    public static final String USER_CREATION_DATE = "ucd";

    /* JADX INFO: renamed from: m */
    private static final String f101365m = "segName";

    /* JADX INFO: renamed from: a */
    private String f101366a;

    /* JADX INFO: renamed from: g */
    private String f101372g;

    /* JADX INFO: renamed from: b */
    private int f101367b = 999999;

    /* JADX INFO: renamed from: c */
    private double f101368c = 999999.99d;

    /* JADX INFO: renamed from: d */
    private final String f101369d = "custom";

    /* JADX INFO: renamed from: e */
    private final int f101370e = 5;

    /* JADX INFO: renamed from: f */
    private int f101371f = -1;

    /* JADX INFO: renamed from: h */
    private int f101373h = -1;

    /* JADX INFO: renamed from: i */
    private AtomicBoolean f101374i = null;

    /* JADX INFO: renamed from: j */
    private double f101375j = -1.0d;

    /* JADX INFO: renamed from: k */
    private long f101376k = 0;

    /* JADX INFO: renamed from: l */
    private ArrayList<Pair<String, String>> f101377l = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    private boolean m96174a(String str) {
        if (str == null) {
            return false;
        }
        return str.matches("^[a-zA-Z0-9]*$");
    }

    /* JADX INFO: renamed from: a */
    private boolean m96175a(String str, int i3, int i4) {
        return str != null && str.length() >= i3 && str.length() <= i4;
    }

    public int getAge() {
        return this.f101371f;
    }

    public String getGender() {
        return this.f101372g;
    }

    public double getIapt() {
        return this.f101375j;
    }

    public AtomicBoolean getIsPaying() {
        return this.f101374i;
    }

    public int getLevel() {
        return this.f101373h;
    }

    public ArrayList<Pair<String, String>> getSegmentData() {
        ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
        if (this.f101371f != -1) {
            arrayList.add(new Pair<>(AGE, this.f101371f + ""));
        }
        if (!TextUtils.isEmpty(this.f101372g)) {
            arrayList.add(new Pair<>(GENDER, this.f101372g));
        }
        if (this.f101373h != -1) {
            arrayList.add(new Pair<>(LEVEL, this.f101373h + ""));
        }
        if (this.f101374i != null) {
            arrayList.add(new Pair<>(PAYING, this.f101374i + ""));
        }
        if (this.f101375j != -1.0d) {
            arrayList.add(new Pair<>(IAPT, this.f101375j + ""));
        }
        if (this.f101376k != 0) {
            arrayList.add(new Pair<>(USER_CREATION_DATE, this.f101376k + ""));
        }
        if (!TextUtils.isEmpty(this.f101366a)) {
            arrayList.add(new Pair<>(f101365m, this.f101366a));
        }
        arrayList.addAll(this.f101377l);
        return arrayList;
    }

    public String getSegmentName() {
        return this.f101366a;
    }

    public long getUcd() {
        return this.f101376k;
    }

    public void setAge(int i3) {
        if (i3 > 0 && i3 <= 199) {
            this.f101371f = i3;
            return;
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setAge( " + i3 + " ) age must be between 1-199", 2);
    }

    public void setCustom(String str, String str2) {
        try {
            if (m96174a(str) && m96174a(str2) && m96175a(str, 1, 32) && m96175a(str2, 1, 32)) {
                String str3 = "custom_" + str;
                if (this.f101377l.size() >= 5) {
                    this.f101377l.remove(0);
                }
                this.f101377l.add(new Pair<>(str3, str2));
                return;
            }
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setCustom( " + str + " , " + str2 + " ) key and value must be alphanumeric and 1-32 in length", 2);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    public void setGender(String str) {
        if (!TextUtils.isEmpty(str) && (StringUtils.toLowerCase(str).equals("male") || StringUtils.toLowerCase(str).equals("female"))) {
            this.f101372g = str;
            return;
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setGender( " + str + " ) is invalid", 2);
    }

    public void setIAPTotal(double d3) {
        if (d3 > 0.0d && d3 < this.f101368c) {
            this.f101375j = Math.floor(d3 * 100.0d) / 100.0d;
            return;
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setIAPTotal( " + d3 + " ) iapt must be between 0-" + this.f101368c, 2);
    }

    public void setIsPaying(boolean z2) {
        if (this.f101374i == null) {
            this.f101374i = new AtomicBoolean();
        }
        this.f101374i.set(z2);
    }

    public void setLevel(int i3) {
        if (i3 > 0 && i3 < this.f101367b) {
            this.f101373h = i3;
            return;
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setLevel( " + i3 + " ) level must be between 1-" + this.f101367b, 2);
    }

    public void setSegmentName(String str) {
        if (m96174a(str) && m96175a(str, 1, 32)) {
            this.f101366a = str;
            return;
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setSegmentName( " + str + " ) segment name must be alphanumeric and 1-32 in length", 2);
    }

    public void setUserCreationDate(long j3) {
        if (j3 > 0) {
            this.f101376k = j3;
            return;
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setUserCreationDate( " + j3 + " ) is an invalid timestamp", 2);
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        for (Pair<String, String> pair : getSegmentData()) {
            try {
                jSONObject.put((String) pair.first, pair.second);
            } catch (JSONException e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error("exception " + e3.getMessage());
            }
        }
        return jSONObject;
    }
}
