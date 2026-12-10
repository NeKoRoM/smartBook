package com.bytedance.adsdk.YFl.p093Sg.AlY;

import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public enum AlY implements InterfaceC5800wN {
    LEFT_PAREN("("),
    RIGHT_PAREN(")"),
    LEFT_BRACKET(C14170v8.i.f104246d),
    RIGHT_BRACKET(C14170v8.i.f104248e),
    COMMA(StringUtils.COMMA);


    /* JADX INFO: renamed from: vc */
    private static final Map<String, AlY> f63380vc;
    private final String DSW;

    static {
        HashMap map = new HashMap(128);
        f63380vc = map;
        for (AlY alY : map.values()) {
            f63380vc.put(alY.YFl(), alY);
        }
    }

    AlY(String str) {
        this.DSW = str;
    }

    public static boolean YFl(InterfaceC5800wN interfaceC5800wN) {
        return interfaceC5800wN instanceof AlY;
    }

    public String YFl() {
        return this.DSW;
    }
}
