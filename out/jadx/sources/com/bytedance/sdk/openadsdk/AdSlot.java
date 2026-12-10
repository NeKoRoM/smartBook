package com.bytedance.sdk.openadsdk;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.DSW.C5495Sg;
import com.bytedance.sdk.component.utils.YoT;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class AdSlot {
    public static final int TYPE_BANNER = 1;
    public static final int TYPE_CACHED_SPLASH = 4;
    public static final int TYPE_FEED = 5;
    public static final int TYPE_FULL_SCREEN_VIDEO = 8;
    public static final int TYPE_INTERACTION_AD = 2;
    public static final int TYPE_OPEN_AD = 3;
    public static final int TYPE_REWARD_VIDEO = 7;
    private float AlY;
    private boolean DSW;

    /* JADX INFO: renamed from: EH */
    private String f64908EH;

    /* JADX INFO: renamed from: GA */
    private boolean f64909GA;

    /* JADX INFO: renamed from: Ga */
    private Map<String, Object> f64910Ga;

    /* JADX INFO: renamed from: Ne */
    private int f64911Ne;
    private int NjR;

    /* JADX INFO: renamed from: Sg */
    private int f64912Sg;
    private Bundle UZM;
    private int VOe;
    private String Wwa;
    private String YFl;

    /* JADX INFO: renamed from: YI */
    private String f64913YI;
    private int YoT;
    private int aIu;

    /* JADX INFO: renamed from: bZ */
    private JSONArray f64914bZ;

    /* JADX INFO: renamed from: eT */
    private String f64915eT;

    /* JADX INFO: renamed from: lG */
    private String f64916lG;

    /* JADX INFO: renamed from: nc */
    private String f64917nc;
    private boolean pDU;

    /* JADX INFO: renamed from: qO */
    private String f64918qO;
    private String qsH;
    private String rkt;

    /* JADX INFO: renamed from: tN */
    private int f64919tN;

    /* JADX INFO: renamed from: vc */
    private int f64920vc;

    /* JADX INFO: renamed from: wN */
    private float f64921wN;
    private int wXo;

    /* JADX INFO: loaded from: classes11.dex */
    public static class Builder {

        /* JADX INFO: renamed from: EH */
        private String f64922EH;

        /* JADX INFO: renamed from: GA */
        private boolean f64923GA;

        /* JADX INFO: renamed from: Ne */
        private String f64924Ne;
        private int VOe;
        private String Wwa;
        private String YFl;
        private float YoT;

        /* JADX INFO: renamed from: eT */
        private float f64926eT;

        /* JADX INFO: renamed from: lG */
        private String f64927lG;

        /* JADX INFO: renamed from: nc */
        private int f64928nc;
        private String pDU;
        private String qsH;
        private String rkt;
        private Bundle wXo;

        /* JADX INFO: renamed from: Sg */
        private int f64925Sg = 640;

        /* JADX INFO: renamed from: tN */
        private int f64930tN = 320;
        private final boolean AlY = true;

        /* JADX INFO: renamed from: wN */
        private int f64932wN = 1;

        /* JADX INFO: renamed from: vc */
        private final String f64931vc = "";
        private final int DSW = 0;
        private String NjR = "defaultUser";

        /* JADX INFO: renamed from: qO */
        private boolean f64929qO = true;
        private Map<String, Object> aIu = null;

        public AdSlot build() {
            AdSlot adSlot = new AdSlot();
            adSlot.YFl = this.YFl;
            adSlot.f64920vc = this.f64932wN;
            adSlot.DSW = true;
            adSlot.f64912Sg = this.f64925Sg;
            adSlot.f64919tN = this.f64930tN;
            float f3 = this.f64926eT;
            if (f3 <= 0.0f) {
                adSlot.AlY = this.f64925Sg;
                adSlot.f64921wN = this.f64930tN;
            } else {
                adSlot.AlY = f3;
                adSlot.f64921wN = this.YoT;
            }
            adSlot.qsH = "";
            adSlot.NjR = 0;
            adSlot.f64917nc = this.qsH;
            adSlot.f64915eT = this.NjR;
            adSlot.YoT = this.f64928nc;
            adSlot.f64909GA = this.f64929qO;
            adSlot.pDU = this.f64923GA;
            adSlot.f64908EH = this.pDU;
            adSlot.rkt = this.f64922EH;
            adSlot.f64916lG = this.rkt;
            adSlot.Wwa = this.f64927lG;
            adSlot.f64918qO = this.Wwa;
            adSlot.f64910Ga = this.aIu;
            adSlot.f64913YI = this.f64924Ne;
            adSlot.VOe = this.VOe;
            return adSlot;
        }

        public Builder isExpressAd(boolean z2) {
            this.f64923GA = z2;
            return this;
        }

        public Builder setAdCount(int i3) {
            if (i3 <= 0) {
                i3 = 1;
            }
            if (i3 > 20) {
                i3 = 20;
            }
            this.f64932wN = i3;
            return this;
        }

        public Builder setAdId(String str) {
            this.f64922EH = str;
            return this;
        }

        public Builder setCodeId(String str) {
            this.YFl = str;
            return this;
        }

        public Builder setCreativeId(String str) {
            this.rkt = str;
            return this;
        }

        public Builder setDurationSlotType(int i3) {
            this.VOe = i3;
            return this;
        }

        public Builder setExpressViewAcceptedSize(float f3, float f4) {
            this.f64926eT = f3;
            this.YoT = f4;
            return this;
        }

        public Builder setExt(String str) {
            this.f64927lG = str;
            return this;
        }

        public Builder setImageAcceptedSize(int i3, int i4) {
            this.f64925Sg = i3;
            this.f64930tN = i4;
            return this;
        }

        public Builder setIsAutoPlay(boolean z2) {
            this.f64929qO = z2;
            return this;
        }

        public Builder setLinkId(String str) {
            this.f64924Ne = str;
            return this;
        }

        public Builder setMediaExtra(String str) {
            this.qsH = str;
            return this;
        }

        public Builder setNativeAdType(int i3) {
            this.f64928nc = i3;
            return this;
        }

        public Builder setNetworkExtrasBundle(Bundle bundle) {
            this.wXo = bundle;
            return this;
        }

        public Builder setRequestExtraMap(Map<String, Object> map) {
            this.aIu = map;
            return this;
        }

        @Deprecated
        public Builder setRewardAmount(int i3) {
            return this;
        }

        @Deprecated
        public Builder setRewardName(String str) {
            return this;
        }

        @Deprecated
        public Builder setSupportDeepLink(boolean z2) {
            return this;
        }

        public Builder setUserData(String str) {
            this.Wwa = str;
            return this;
        }

        public Builder setUserID(String str) {
            this.NjR = str;
            return this;
        }

        public Builder withBid(String str) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            if (YoT.AlY()) {
                C5495Sg.m55679a(str);
            }
            this.pDU = str;
            return this;
        }
    }

    private AdSlot() {
        this.f64909GA = true;
        this.pDU = false;
        this.aIu = 0;
        this.wXo = 0;
        this.f64911Ne = 0;
    }

    public static int getPosition(int i3) {
        if (i3 == 1) {
            return 2;
        }
        if (i3 != 2) {
            return (i3 == 3 || i3 == 4 || i3 == 7 || i3 == 8) ? 5 : 3;
        }
        return 4;
    }

    public static AdSlot getSlot(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Builder builder = new Builder();
        try {
            int iOptInt = jSONObject.optInt("mImgAcceptedWidth", 640);
            int iOptInt2 = jSONObject.optInt("mImgAcceptedHeight", 320);
            double dOptDouble = jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
            double dOptDouble2 = jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
            builder.setCodeId(jSONObject.optString("mCodeId", null));
            builder.setAdCount(jSONObject.optInt("mAdCount", 1));
            builder.setIsAutoPlay(jSONObject.optBoolean("mIsAutoPlay"));
            builder.setImageAcceptedSize(iOptInt, iOptInt2);
            builder.setExpressViewAcceptedSize(Double.valueOf(dOptDouble).floatValue(), Double.valueOf(dOptDouble2).floatValue());
            builder.setSupportDeepLink(jSONObject.optBoolean("mSupportDeepLink", false));
            builder.setRewardName(jSONObject.optString("mRewardName", null));
            builder.setRewardAmount(jSONObject.optInt("mRewardAmount"));
            builder.setMediaExtra(jSONObject.optString("mMediaExtra", null));
            builder.setUserID(jSONObject.optString("mUserID", null));
            builder.setNativeAdType(jSONObject.optInt("mNativeAdType"));
            builder.isExpressAd(jSONObject.optBoolean("mIsExpressAd"));
            builder.withBid(jSONObject.optString("mBidAdm"));
            builder.setAdId(jSONObject.optString("mAdId"));
            builder.setCreativeId(jSONObject.optString("mCreativeId"));
            builder.setExt(jSONObject.optString("mExt"));
            builder.setMediaExtra(jSONObject.optString("mMediaExtra"));
        } catch (Exception unused) {
        }
        AdSlot adSlotBuild = builder.build();
        adSlotBuild.setDurationSlotType(jSONObject.optInt("mDurationSlotType"));
        return adSlotBuild;
    }

    public int getAdCount() {
        return this.f64920vc;
    }

    public String getAdId() {
        return this.rkt;
    }

    public String getBidAdm() {
        return this.f64908EH;
    }

    public JSONArray getBiddingTokens() {
        return this.f64914bZ;
    }

    public String getCodeId() {
        return this.YFl;
    }

    public String getCreativeId() {
        return this.f64916lG;
    }

    public int getDurationSlotType() {
        return this.VOe;
    }

    public float getExpressViewAcceptedHeight() {
        return this.f64921wN;
    }

    public float getExpressViewAcceptedWidth() {
        return this.AlY;
    }

    public String getExt() {
        return this.Wwa;
    }

    public int getImgAcceptedHeight() {
        return this.f64919tN;
    }

    public int getImgAcceptedWidth() {
        return this.f64912Sg;
    }

    public int getIsRotateBanner() {
        return this.aIu;
    }

    public String getLinkId() {
        return this.f64913YI;
    }

    public String getMediaExtra() {
        return this.f64917nc;
    }

    public int getNativeAdType() {
        return this.YoT;
    }

    public Bundle getNetworkExtrasBundle() {
        return this.UZM;
    }

    @Nullable
    public Map<String, Object> getRequestExtraMap() {
        return this.f64910Ga;
    }

    @Deprecated
    public int getRewardAmount() {
        return this.NjR;
    }

    @Deprecated
    public String getRewardName() {
        return this.qsH;
    }

    public int getRotateOrder() {
        return this.f64911Ne;
    }

    public int getRotateTime() {
        return this.wXo;
    }

    public String getUserData() {
        return this.f64918qO;
    }

    public String getUserID() {
        return this.f64915eT;
    }

    public boolean isAutoPlay() {
        return this.f64909GA;
    }

    public boolean isExpressAd() {
        return this.pDU;
    }

    public boolean isSupportDeepLink() {
        return this.DSW;
    }

    public void setAdCount(int i3) {
        this.f64920vc = i3;
    }

    public void setBiddingTokens(JSONArray jSONArray) {
        this.f64914bZ = jSONArray;
    }

    public void setDurationSlotType(int i3) {
        this.VOe = i3;
    }

    public void setIsRotateBanner(int i3) {
        this.aIu = i3;
    }

    public void setNativeAdType(int i3) {
        this.YoT = i3;
    }

    public void setRotateOrder(int i3) {
        this.f64911Ne = i3;
    }

    public void setRotateTime(int i3) {
        this.wXo = i3;
    }

    public void setUserData(String str) {
        this.f64918qO = str;
    }

    public JSONObject toJsonObj() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mCodeId", this.YFl);
            jSONObject.put("mAdCount", this.f64920vc);
            jSONObject.put("mIsAutoPlay", this.f64909GA);
            jSONObject.put("mImgAcceptedWidth", this.f64912Sg);
            jSONObject.put("mImgAcceptedHeight", this.f64919tN);
            jSONObject.put("mExpressViewAcceptedWidth", this.AlY);
            jSONObject.put("mExpressViewAcceptedHeight", this.f64921wN);
            jSONObject.put("mSupportDeepLink", this.DSW);
            jSONObject.put("mRewardName", this.qsH);
            jSONObject.put("mRewardAmount", this.NjR);
            jSONObject.put("mMediaExtra", this.f64917nc);
            jSONObject.put("mUserID", this.f64915eT);
            jSONObject.put("mNativeAdType", this.YoT);
            jSONObject.put("mIsExpressAd", this.pDU);
            jSONObject.put("mAdId", this.rkt);
            jSONObject.put("mCreativeId", this.f64916lG);
            jSONObject.put("mExt", this.Wwa);
            jSONObject.put("mBidAdm", this.f64908EH);
            jSONObject.put("mUserData", this.f64918qO);
            jSONObject.put("mDurationSlotType", this.VOe);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String toString() {
        return super.toString();
    }
}
