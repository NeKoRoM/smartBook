package com.bytedance.sdk.component.adexpress.dynamic.AlY;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.AlY.wN */
/* JADX INFO: loaded from: classes8.dex */
public class C6005wN {
    public static final Map<String, Integer> YFl;
    private C6004vc AlY;

    /* JADX INFO: renamed from: Sg */
    private String f64268Sg;

    /* JADX INFO: renamed from: tN */
    private String f64269tN;

    /* JADX INFO: renamed from: vc */
    private String f64270vc;

    /* JADX INFO: renamed from: wN */
    private C6004vc f64271wN;

    static {
        HashMap map = new HashMap();
        YFl = map;
        map.put("root", 8);
        map.put("footer", 6);
        map.put("empty", 6);
        map.put("title", 0);
        map.put("subtitle", 0);
        map.put("source", 0);
        map.put("score-count", 0);
        map.put("text_star", 0);
        map.put("text", 0);
        map.put("tag-group", 17);
        map.put("app-version", 0);
        map.put("development-name", 0);
        map.put("privacy-detail", 23);
        map.put("image", 1);
        map.put("image-wide", 1);
        map.put("image-square", 1);
        map.put("image-long", 1);
        map.put("image-splash", 1);
        map.put("image-cover", 1);
        map.put("app-icon", 1);
        map.put("icon-download", 1);
        map.put("logoad", 4);
        map.put("logounion", 5);
        map.put("logo-union", 9);
        map.put("dislike", 3);
        map.put(CampaignEx.JSON_NATIVE_VIDEO_CLOSE, 3);
        map.put("close-fill", 3);
        map.put("webview-close", 22);
        map.put("feedback-dislike", 12);
        map.put("button", 2);
        map.put("downloadWithIcon", 2);
        map.put("downloadButton", 2);
        map.put("fillButton", 2);
        map.put("laceButton", 2);
        map.put("cardButton", 2);
        map.put("colourMixtureButton", 2);
        map.put("arrowButton", 1);
        map.put("download-progress-button", 2);
        map.put("vessel", 6);
        map.put("image-group", 6);
        map.put("custom-component-vessel", 6);
        map.put("carousel", 24);
        map.put("carousel-vessel", 26);
        map.put("leisure-interact", 25);
        map.put("video-hd", 7);
        map.put("video", 7);
        map.put("video-vd", 7);
        map.put("video-sq", 7);
        map.put("muted", 10);
        map.put("star", 11);
        map.put("skip-countdowns", 19);
        map.put("skip-with-countdowns-skip-btn", 21);
        map.put("skip-with-countdowns-video-countdown", 13);
        map.put("skip-with-countdowns-skip-countdown", 20);
        map.put("skip-with-time", 14);
        map.put("skip-with-time-countdown", 13);
        map.put("skip-with-time-skip-btn", 15);
        map.put("skip", 27);
        map.put("timedown", 13);
        map.put("icon", 16);
        map.put("scoreCountWithIcon", 6);
        map.put("split-line", 18);
        map.put("creative-playable-bait", 0);
        map.put("score-count-type-2", 0);
        map.put("lottie", 28);
    }

    public String AlY() {
        return this.f64270vc;
    }

    public C6004vc DSW() {
        return this.f64271wN;
    }

    /* JADX INFO: renamed from: Sg */
    public String m57288Sg() {
        return this.f64268Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57289Sg(C6004vc c6004vc) {
        this.f64271wN = c6004vc;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57290Sg(String str) {
        this.f64269tN = str;
    }

    public int YFl() {
        if (TextUtils.isEmpty(this.f64268Sg)) {
            return 0;
        }
        if (this.f64268Sg.equals("logo")) {
            String str = this.f64268Sg + this.f64269tN;
            this.f64268Sg = str;
            if (str.contains("logoad")) {
                return 4;
            }
            if (this.f64268Sg.contains("logounion")) {
                return 5;
            }
        }
        Map<String, Integer> map = YFl;
        if (map.get(this.f64268Sg) != null) {
            return map.get(this.f64268Sg).intValue();
        }
        return -1;
    }

    public void YFl(C6004vc c6004vc) {
        this.AlY = c6004vc;
    }

    public void YFl(String str) {
        this.f64268Sg = str;
    }

    /* JADX INFO: renamed from: tN */
    public String m57291tN() {
        return this.f64269tN;
    }

    /* JADX INFO: renamed from: tN */
    public void m57292tN(String str) {
        this.f64270vc = str;
    }

    public String toString() {
        return "DynamicLayoutBrick{type='" + this.f64268Sg + "', data='" + this.f64269tN + "', value=" + this.AlY + ", themeValue=" + this.f64271wN + ", dataExtraInfo='" + this.f64270vc + "'}";
    }

    /* JADX INFO: renamed from: vc */
    public int m57293vc() {
        return this.AlY.m57259rE();
    }

    /* JADX INFO: renamed from: wN */
    public C6004vc m57294wN() {
        return this.AlY;
    }
}
