package com.bytedance.adsdk.YFl.p093Sg.AlY;

import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.bytedance.adsdk.YFl.Sg.AlY.tN */
/* JADX INFO: loaded from: classes5.dex */
public enum EnumC5798tN implements InterfaceC5800wN {
    QUESTION("?", 0),
    COLON(StringUtils.PROCESS_POSTFIX_DELIMITER, 0),
    DOUBLE_AMP("&&", 1),
    DOUBLE_BAR("||", 1),
    EQ("==", 2),
    GT(">", 2),
    LT("<", 2),
    LT_EQ("<=", 2),
    GT_EQ(">=", 2),
    NOT_EQ("!=", 2),
    PLUS("+", 3),
    MINUS("-", 3),
    MULTI("*", 4),
    DIVISION(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, 4),
    MOD("%", 4);

    private final String Wwa;

    /* JADX INFO: renamed from: qO */
    private final int f63395qO;
    private static final Map<String, EnumC5798tN> rkt = new HashMap(128);

    /* JADX INFO: renamed from: lG */
    private static final Set<EnumC5798tN> f63390lG = new HashSet();

    static {
        for (EnumC5798tN enumC5798tN : values()) {
            rkt.put(enumC5798tN.YFl(), enumC5798tN);
            f63390lG.add(enumC5798tN);
        }
    }

    EnumC5798tN(String str, int i3) {
        this.Wwa = str;
        this.f63395qO = i3;
    }

    public static EnumC5798tN YFl(String str) {
        return rkt.get(str);
    }

    public static boolean YFl(InterfaceC5800wN interfaceC5800wN) {
        return interfaceC5800wN instanceof EnumC5798tN;
    }

    /* JADX INFO: renamed from: Sg */
    public int m56448Sg() {
        return this.f63395qO;
    }

    public String YFl() {
        return this.Wwa;
    }
}
