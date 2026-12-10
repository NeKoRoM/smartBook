package com.json;

import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;

/* JADX INFO: renamed from: com.ironsource.rb */
/* JADX INFO: loaded from: classes.dex */
class C13980rb {

    /* JADX INFO: renamed from: a */
    static final String f102842a = "ironbeast";

    /* JADX INFO: renamed from: b */
    static final String f102843b = "outcome";

    /* JADX INFO: renamed from: c */
    static final int f102844c = 3;

    /* JADX INFO: renamed from: d */
    static final int f102845d = 2;

    /* JADX INFO: renamed from: e */
    static final int f102846e = 0;

    C13980rb() {
    }

    /* JADX INFO: renamed from: a */
    static AbstractC13417e m97711a(String str, int i3) {
        if (f102842a.equals(str)) {
            return new C13518gj(i3);
        }
        if (f102843b.equals(str)) {
            return new C13844nn(i3);
        }
        if (i3 == 2) {
            return new C13518gj(i3);
        }
        if (i3 == 3) {
            return new C13844nn(i3);
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.NATIVE, "EventsFormatterFactory failed to instantiate a formatter (type: " + str + ", adUnit: " + i3 + ")", 2);
        return null;
    }
}
