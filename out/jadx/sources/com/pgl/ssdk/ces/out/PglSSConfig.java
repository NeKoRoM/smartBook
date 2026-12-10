package com.pgl.ssdk.ces.out;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class PglSSConfig {
    public static final int COLLECT_MODE_DEFAULT = 0;
    public static final int COLLECT_MODE_ML_MINIMIZE = 1;
    public static final String CUSTOMINFO_KEY_CHECKCLAZZ = "check_clz";
    public static final int OVREGION_TYPE_CN = 2;
    public static final int OVREGION_TYPE_SG = 0;
    public static final int OVREGION_TYPE_UNKNOWN = -1;
    public static final int OVREGION_TYPE_VA = 1;

    /* JADX INFO: renamed from: a */
    private String f130497a;

    /* JADX INFO: renamed from: b */
    private final int f130498b;

    /* JADX INFO: renamed from: c */
    private final int f130499c;

    /* JADX INFO: renamed from: d */
    private final int f130500d;

    /* JADX INFO: renamed from: e */
    private Map<String, Object> f130501e;

    /* JADX INFO: renamed from: f */
    private String f130502f;

    /* JADX INFO: renamed from: g */
    private String f130503g;

    /* JADX INFO: loaded from: classes10.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private String f130504a;

        /* JADX INFO: renamed from: b */
        private int f130505b = -1;

        /* JADX INFO: renamed from: c */
        private int f130506c = 0;

        /* JADX INFO: renamed from: d */
        private int f130507d;

        public PglSSConfig build() {
            if (TextUtils.isEmpty(this.f130504a)) {
                return null;
            }
            int i3 = this.f130505b;
            if (i3 != 2 && i3 != 1 && i3 != 0) {
                return null;
            }
            int i4 = this.f130506c;
            if (i4 == 0 || i4 == 1) {
                return new PglSSConfig(this.f130504a, i3, i4, this.f130507d);
            }
            return null;
        }

        public Builder setAdsdkVersionCode(int i3) {
            this.f130507d = i3;
            return this;
        }

        public Builder setAppId(String str) {
            this.f130504a = str;
            return this;
        }

        public Builder setCollectMode(int i3) {
            this.f130506c = i3;
            return this;
        }

        public Builder setOVRegionType(int i3) {
            this.f130505b = i3;
            return this;
        }
    }

    private PglSSConfig(String str, int i3, int i4, int i5) {
        this.f130497a = str;
        this.f130498b = i3;
        this.f130499c = i4;
        this.f130500d = i5;
    }

    public static Builder builder() {
        return new Builder();
    }

    public int getAdSdkVersionCode() {
        return this.f130500d;
    }

    public String getAppId() {
        return this.f130497a;
    }

    public String getCnReportUrl() {
        return this.f130502f;
    }

    public String getCnTokenUrl() {
        return this.f130503g;
    }

    public int getCollectMode() {
        return this.f130499c;
    }

    public Map<String, Object> getCustomInfo() {
        return this.f130501e;
    }

    public int getOVRegionType() {
        return this.f130498b;
    }

    public void setCnReportUrl(String str) {
        this.f130502f = str;
    }

    public void setCnTokenUrl(String str) {
        this.f130503g = str;
    }

    public void setCustomInfo(Map<String, Object> map) {
        this.f130501e = map;
    }
}
