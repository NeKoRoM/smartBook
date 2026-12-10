package com.json.adqualitysdk.sdk;

/* JADX INFO: loaded from: classes8.dex */
public class ISAdQualityCustomMediationRevenue {

    /* JADX INFO: renamed from: ﻐ */
    private final ISAdQualityMediationNetwork f96145;

    /* JADX INFO: renamed from: ｋ */
    private final ISAdQualityAdType f96146;

    /* JADX INFO: renamed from: ﾇ */
    private final String f96147;

    /* JADX INFO: renamed from: ﾒ */
    private final double f96148;

    public static class Builder {

        /* JADX INFO: renamed from: ﻛ */
        private String f96150;

        /* JADX INFO: renamed from: ｋ */
        private double f96151;

        /* JADX INFO: renamed from: ﻐ */
        private ISAdQualityMediationNetwork f96149 = ISAdQualityMediationNetwork.UNKNOWN;

        /* JADX INFO: renamed from: ﾇ */
        private ISAdQualityAdType f96152 = ISAdQualityAdType.UNKNOWN;

        public ISAdQualityCustomMediationRevenue build() {
            return new ISAdQualityCustomMediationRevenue(this.f96149, this.f96152, this.f96151, this.f96150, (byte) 0);
        }

        public Builder setAdType(ISAdQualityAdType iSAdQualityAdType) {
            this.f96152 = iSAdQualityAdType;
            return this;
        }

        public Builder setMediationNetwork(ISAdQualityMediationNetwork iSAdQualityMediationNetwork) {
            this.f96149 = iSAdQualityMediationNetwork;
            return this;
        }

        public Builder setPlacement(String str) {
            this.f96150 = str;
            return this;
        }

        public Builder setRevenue(double d3) {
            this.f96151 = d3;
            return this;
        }
    }

    private ISAdQualityCustomMediationRevenue(ISAdQualityMediationNetwork iSAdQualityMediationNetwork, ISAdQualityAdType iSAdQualityAdType, double d3, String str) {
        this.f96145 = iSAdQualityMediationNetwork;
        this.f96146 = iSAdQualityAdType;
        this.f96148 = d3;
        this.f96147 = str;
    }

    /* synthetic */ ISAdQualityCustomMediationRevenue(ISAdQualityMediationNetwork iSAdQualityMediationNetwork, ISAdQualityAdType iSAdQualityAdType, double d3, String str, byte b3) {
        this(iSAdQualityMediationNetwork, iSAdQualityAdType, d3, str);
    }

    public ISAdQualityAdType getAdType() {
        return this.f96146;
    }

    public ISAdQualityMediationNetwork getMediationNetwork() {
        return this.f96145;
    }

    public String getPlacement() {
        return this.f96147;
    }

    public double getRevenue() {
        return this.f96148;
    }
}
