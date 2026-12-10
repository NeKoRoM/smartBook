package com.json.adqualitysdk.sdk;

import android.text.TextUtils;
import com.json.adqualitysdk.sdk.p209i.C13267kb;
import com.json.adqualitysdk.sdk.p209i.C13270l;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class ISAdQualitySegment {

    /* JADX INFO: renamed from: ﱟ */
    private double f96161;

    /* JADX INFO: renamed from: ﱡ */
    private final Map<String, String> f96162;

    /* JADX INFO: renamed from: ﺙ */
    private final long f96163;

    /* JADX INFO: renamed from: ﻐ */
    private final AtomicBoolean f96164;

    /* JADX INFO: renamed from: ﻛ */
    private final int f96165;

    /* JADX INFO: renamed from: ｋ */
    private final String f96166;

    /* JADX INFO: renamed from: ﾇ */
    private final int f96167;

    /* JADX INFO: renamed from: ﾒ */
    private final String f96168;

    /* JADX INFO: loaded from: classes13.dex */
    public static class Builder {

        /* JADX INFO: renamed from: ﾇ */
        private String f96176;

        /* JADX INFO: renamed from: ﾒ */
        private String f96177;

        /* JADX INFO: renamed from: ﻐ */
        private double f96173 = 999999.99d;

        /* JADX INFO: renamed from: ﻛ */
        private int f96174 = -1;

        /* JADX INFO: renamed from: ｋ */
        private int f96175 = -1;

        /* JADX INFO: renamed from: ﮐ */
        private AtomicBoolean f96169 = null;

        /* JADX INFO: renamed from: ﱡ */
        private long f96170 = 0;

        /* JADX INFO: renamed from: ﻏ */
        private double f96172 = -1.0d;

        /* JADX INFO: renamed from: ﺙ */
        private Map<String, String> f96171 = new HashMap();

        public ISAdQualitySegment build() {
            return new ISAdQualitySegment(this.f96176, this.f96174, this.f96177, this.f96175, this.f96169, this.f96172, this.f96170, new HashMap(this.f96171), (byte) 0);
        }

        public Builder setAge(int i3) {
            if (i3 <= 0 || i3 > 199) {
                StringBuilder sb = new StringBuilder("setAge( ");
                sb.append(i3);
                sb.append(" ) age must be between 1-199");
                C13270l.m93307("ISAdQualitySegment Builder", sb.toString());
            } else {
                this.f96174 = i3;
            }
            return this;
        }

        public Builder setCustomData(String str, String str2) {
            try {
                if (this.f96171.size() >= 5) {
                    StringBuilder sb = new StringBuilder("setCustomData( ");
                    sb.append(str);
                    sb.append(" , ");
                    sb.append(str2);
                    sb.append(" ) limited to 5 custom values. Ignoring custom value.");
                    C13270l.m93307("ISAdQualitySegment Builder", sb.toString());
                } else if (C13267kb.m93243(str) && C13267kb.m93243(str2) && C13267kb.m93247(str, 32) && C13267kb.m93247(str2, 32)) {
                    this.f96171.put("sgct_".concat(String.valueOf(str)), str2);
                } else {
                    StringBuilder sb2 = new StringBuilder("setCustomData( ");
                    sb2.append(str);
                    sb2.append(" , ");
                    sb2.append(str2);
                    sb2.append(" ) key and value must be alphanumeric and 1-32 in length");
                    C13270l.m93307("ISAdQualitySegment Builder", sb2.toString());
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0027  */
        public Builder setGender(String str) {
            if (TextUtils.isEmpty(str)) {
                StringBuilder sb = new StringBuilder("setGender( ");
                sb.append(str);
                sb.append(" ) is invalid");
                C13270l.m93307("ISAdQualitySegment Builder", sb.toString());
            } else {
                Locale locale = Locale.ENGLISH;
                if (str.toLowerCase(locale).equals("male") || str.toLowerCase(locale).equals("female")) {
                    this.f96177 = str.toLowerCase(locale);
                } else {
                    StringBuilder sb2 = new StringBuilder("setGender( ");
                    sb2.append(str);
                    sb2.append(" ) is invalid");
                    C13270l.m93307("ISAdQualitySegment Builder", sb2.toString());
                }
            }
            return this;
        }

        public Builder setInAppPurchasesTotal(double d3) {
            if (d3 <= 0.0d || d3 >= this.f96173) {
                StringBuilder sb = new StringBuilder("setIAPTotal( ");
                sb.append(d3);
                sb.append(" ) iapt must be between 0-");
                sb.append(this.f96173);
                C13270l.m93307("ISAdQualitySegment Builder", sb.toString());
            } else {
                this.f96172 = Math.floor(d3 * 100.0d) / 100.0d;
            }
            return this;
        }

        public Builder setIsPaying(boolean z2) {
            if (this.f96169 == null) {
                this.f96169 = new AtomicBoolean();
            }
            this.f96169.set(z2);
            return this;
        }

        public Builder setLevel(int i3) {
            if (i3 <= 0 || i3 >= 999999) {
                StringBuilder sb = new StringBuilder("setLevel( ");
                sb.append(i3);
                sb.append(" ) level must be between 1-999999");
                C13270l.m93307("ISAdQualitySegment Builder", sb.toString());
            } else {
                this.f96175 = i3;
            }
            return this;
        }

        public Builder setSegmentName(String str) {
            if (C13267kb.m93243(str) && C13267kb.m93247(str, 32)) {
                this.f96176 = str;
            } else {
                StringBuilder sb = new StringBuilder("setSegmentName( ");
                sb.append(str);
                sb.append(" ) segment name must be alphanumeric and 1-32 in length");
                C13270l.m93307("ISAdQualitySegment Builder", sb.toString());
            }
            return this;
        }

        public Builder setUserCreationDate(long j3) {
            if (j3 > 0) {
                this.f96170 = j3;
            } else {
                StringBuilder sb = new StringBuilder("setUserCreationDate( ");
                sb.append(j3);
                sb.append(" ) is an invalid timestamp");
                C13270l.m93307("ISAdQualitySegment Builder", sb.toString());
            }
            return this;
        }
    }

    private ISAdQualitySegment(String str, int i3, String str2, int i4, AtomicBoolean atomicBoolean, double d3, long j3, Map<String, String> map) {
        this.f96168 = str;
        this.f96167 = i3;
        this.f96166 = str2;
        this.f96165 = i4;
        this.f96164 = atomicBoolean;
        this.f96161 = d3;
        this.f96163 = j3;
        this.f96162 = map;
    }

    /* synthetic */ ISAdQualitySegment(String str, int i3, String str2, int i4, AtomicBoolean atomicBoolean, double d3, long j3, Map map, byte b3) {
        this(str, i3, str2, i4, atomicBoolean, d3, j3, map);
    }

    public int getAge() {
        return this.f96167;
    }

    public Map<String, String> getCustomData() {
        return this.f96162;
    }

    public String getGender() {
        return this.f96166;
    }

    public double getInAppPurchasesTotal() {
        return this.f96161;
    }

    public AtomicBoolean getIsPaying() {
        return this.f96164;
    }

    public int getLevel() {
        return this.f96165;
    }

    public String getName() {
        return this.f96168;
    }

    public long getUserCreationDate() {
        return this.f96163;
    }
}
