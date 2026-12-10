package io.appmetrica.analytics.impl;

import kotlin.NoWhenBranchMatchedException;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ya */
/* JADX INFO: loaded from: classes7.dex */
public final class C23919Ya {
    /* JADX INFO: renamed from: a */
    public static final C24572x9 m144784a(C23919Ya c23919Ya, EnumC23487G9 enumC23487G9, JSONObject jSONObject) {
        int i3;
        c23919Ya.getClass();
        C24572x9 c24572x9 = new C24572x9();
        switch (enumC23487G9) {
            case UNKNOWN:
                i3 = 0;
                break;
            case APPSFLYER:
                i3 = 1;
                break;
            case ADJUST:
                i3 = 2;
                break;
            case KOCHAVA:
                i3 = 3;
                break;
            case TENJIN:
                i3 = 4;
                break;
            case AIRBRIDGE:
                i3 = 5;
                break;
            case SINGULAR:
                i3 = 6;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        c24572x9.f165956a = i3;
        c24572x9.f165957b = jSONObject.toString().getBytes(Charsets.UTF_8);
        return c24572x9;
    }
}
