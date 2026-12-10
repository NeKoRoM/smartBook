package com.bytedance.sdk.openadsdk.AlY;

import com.json.C13467f5;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.Sg */
/* JADX INFO: loaded from: classes13.dex */
public class C6228Sg {
    public static final String YFl = com.bytedance.sdk.openadsdk.AlY.p145tN.YFl.InterfaceC28292YFl.YFl;

    /* JADX INFO: renamed from: Sg */
    public static final String f64936Sg = com.bytedance.sdk.openadsdk.AlY.p145tN.YFl.InterfaceC28292YFl.f65145Sg;

    /* JADX INFO: renamed from: tN */
    public static final String f64937tN = com.bytedance.sdk.openadsdk.AlY.p145tN.YFl.InterfaceC28292YFl.f65146tN;
    public static final String AlY = com.bytedance.sdk.openadsdk.AlY.p145tN.YFl.InterfaceC28292YFl.AlY;

    /* JADX INFO: renamed from: wN */
    public static final String f64939wN = com.bytedance.sdk.openadsdk.AlY.p145tN.YFl.InterfaceC28292YFl.f65148wN;

    /* JADX INFO: renamed from: vc */
    public static final String f64938vc = com.bytedance.sdk.openadsdk.AlY.p145tN.YFl.InterfaceC28292YFl.f65147vc;
    public static final Set<String> DSW = new HashSet(Arrays.asList("click", C13467f5.f100134u, "insight_log"));

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.Sg$Sg */
    /* JADX INFO: loaded from: classes6.dex */
    public static class Sg {

        /* JADX INFO: renamed from: Sg */
        public static int f64940Sg = 2;
        public static int YFl = 1;

        /* JADX INFO: renamed from: tN */
        public static int f64941tN = 100;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.Sg$YFl */
    public static class YFl {
        public static String AlY = "saLandingPageLinks";

        /* JADX INFO: renamed from: Sg */
        public static String f64942Sg = "openAdLandPageLinks";
        public static String YFl = "openDetailPage";

        /* JADX INFO: renamed from: tN */
        public static String f64943tN = "direct";
    }

    public static boolean YFl(String str) {
        return "embeded_ad".equals(str) || "banner_ad".equals(str) || "interaction".equals(str) || "slide_banner_ad".equals(str);
    }
}
