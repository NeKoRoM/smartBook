package com.json.adqualitysdk.sdk;

import com.json.adqualitysdk.sdk.p209i.C13267kb;
import com.json.adqualitysdk.sdk.p209i.C13270l;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ISAdQualityConfig {

    /* JADX INFO: renamed from: ﮐ */
    private boolean f96127;

    /* JADX INFO: renamed from: ﱟ */
    private String f96128;

    /* JADX INFO: renamed from: ﱡ */
    private ISAdQualityDeviceIdType f96129;

    /* JADX INFO: renamed from: ﺙ */
    private final Map<String, String> f96130;

    /* JADX INFO: renamed from: ﻐ */
    private ISAdQualityInitListener f96131;

    /* JADX INFO: renamed from: ﻛ */
    private boolean f96132;

    /* JADX INFO: renamed from: ｋ */
    private boolean f96133;

    /* JADX INFO: renamed from: ﾇ */
    private ISAdQualityLogLevel f96134;

    /* JADX INFO: renamed from: ﾒ */
    private String f96135;

    /* JADX INFO: loaded from: classes.dex */
    public static class Builder {

        /* JADX INFO: renamed from: ｋ */
        private ISAdQualityInitListener f96142;

        /* JADX INFO: renamed from: ﻐ */
        private String f96140 = null;

        /* JADX INFO: renamed from: ﾇ */
        private boolean f96143 = false;

        /* JADX INFO: renamed from: ﻛ */
        private boolean f96141 = false;

        /* JADX INFO: renamed from: ﾒ */
        private ISAdQualityLogLevel f96144 = ISAdQualityLogLevel.INFO;

        /* JADX INFO: renamed from: ﻏ */
        private String f96139 = null;

        /* JADX INFO: renamed from: ﱟ */
        private boolean f96137 = false;

        /* JADX INFO: renamed from: ﱡ */
        private ISAdQualityDeviceIdType f96138 = ISAdQualityDeviceIdType.NONE;

        /* JADX INFO: renamed from: ﮐ */
        private final Map<String, String> f96136 = new HashMap();

        public ISAdQualityConfig build() {
            return new ISAdQualityConfig(this.f96140, this.f96143, this.f96141, this.f96144, this.f96142, this.f96139, this.f96137, this.f96138, this.f96136, (byte) 0);
        }

        public Builder setAdQualityInitListener(ISAdQualityInitListener iSAdQualityInitListener) {
            this.f96142 = iSAdQualityInitListener;
            return this;
        }

        public Builder setCoppa(boolean z2) {
            this.f96137 = z2;
            return this;
        }

        public Builder setDeviceIdType(ISAdQualityDeviceIdType iSAdQualityDeviceIdType) {
            this.f96138 = iSAdQualityDeviceIdType;
            return this;
        }

        public Builder setInitializationSource(String str) {
            if (C13267kb.m93247(str, 20)) {
                this.f96139 = str;
            } else {
                StringBuilder sb = new StringBuilder("setInitializationSource( ");
                sb.append(str);
                sb.append(" ) init source must have length of 1-20");
                C13270l.m93307("ISAdQualityConfig", sb.toString());
            }
            return this;
        }

        public Builder setLogLevel(ISAdQualityLogLevel iSAdQualityLogLevel) {
            this.f96144 = iSAdQualityLogLevel;
            return this;
        }

        public Builder setMetaData(String str, String str2) {
            try {
                if (this.f96136.size() >= 5) {
                    StringBuilder sb = new StringBuilder("setMetaData( ");
                    sb.append(str);
                    sb.append(" , ");
                    sb.append(str2);
                    sb.append(" ) limited to 5 meta data values. Ignoring meta data value.");
                    C13270l.m93307("ISAdQualityConfig", sb.toString());
                } else if (C13267kb.m93247(str, 64) && C13267kb.m93247(str2, 64)) {
                    this.f96136.put(str, str2);
                } else {
                    StringBuilder sb2 = new StringBuilder("setMetaData( ");
                    sb2.append(str);
                    sb2.append(" , ");
                    sb2.append(str2);
                    sb2.append(" ) the length of both the key and the value should be between 1 and 64 characters.");
                    C13270l.m93307("ISAdQualityConfig", sb2.toString());
                }
            } catch (Exception unused) {
            }
            return this;
        }

        public Builder setMetaData(JSONObject jSONObject) {
            if (jSONObject != null) {
                for (int i3 = 0; i3 < jSONObject.names().length(); i3++) {
                    try {
                        String string = jSONObject.names().getString(i3);
                        Object objOpt = jSONObject.opt(string);
                        if (objOpt instanceof String) {
                            setMetaData(string, (String) objOpt);
                        } else {
                            StringBuilder sb = new StringBuilder("setMetaData( ");
                            sb.append(string);
                            sb.append(" , ");
                            sb.append(objOpt);
                            sb.append(" ) value must be a string");
                            C13270l.m93307("ISAdQualityConfig", sb.toString());
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            return this;
        }

        public Builder setTestMode(boolean z2) {
            this.f96141 = z2;
            return this;
        }

        public Builder setUserId(String str) {
            this.f96140 = str;
            this.f96143 = true;
            return this;
        }
    }

    private ISAdQualityConfig(String str, boolean z2, boolean z3, ISAdQualityLogLevel iSAdQualityLogLevel, ISAdQualityInitListener iSAdQualityInitListener, String str2, boolean z4, ISAdQualityDeviceIdType iSAdQualityDeviceIdType, Map<String, String> map) {
        this.f96135 = str;
        this.f96133 = z2;
        this.f96132 = z3;
        this.f96134 = iSAdQualityLogLevel;
        this.f96131 = iSAdQualityInitListener;
        this.f96128 = str2;
        this.f96127 = z4;
        this.f96129 = iSAdQualityDeviceIdType;
        this.f96130 = map;
    }

    /* synthetic */ ISAdQualityConfig(String str, boolean z2, boolean z3, ISAdQualityLogLevel iSAdQualityLogLevel, ISAdQualityInitListener iSAdQualityInitListener, String str2, boolean z4, ISAdQualityDeviceIdType iSAdQualityDeviceIdType, Map map, byte b3) {
        this(str, z2, z3, iSAdQualityLogLevel, iSAdQualityInitListener, str2, z4, iSAdQualityDeviceIdType, map);
    }

    public ISAdQualityInitListener getAdQualityInitListener() {
        return this.f96131;
    }

    public boolean getCoppa() {
        return this.f96127;
    }

    public ISAdQualityDeviceIdType getDeviceIdType() {
        return this.f96129;
    }

    public String getInitializationSource() {
        return this.f96128;
    }

    public ISAdQualityLogLevel getLogLevel() {
        return this.f96134;
    }

    public Map<String, String> getMetaData() {
        return this.f96130;
    }

    public String getUserId() {
        return this.f96135;
    }

    public boolean isTestMode() {
        return this.f96132;
    }

    public boolean isUserIdSet() {
        return this.f96133;
    }
}
