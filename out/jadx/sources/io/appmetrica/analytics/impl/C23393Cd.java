package io.appmetrica.analytics.impl;

import java.lang.reflect.Field;
import kotlin.NoWhenBranchMatchedException;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Cd */
/* JADX INFO: loaded from: classes10.dex */
public final class C23393Cd {
    /* JADX INFO: renamed from: a */
    public static final C24572x9 m144021a(C23393Cd c23393Cd, EnumC23487G9 enumC23487G9, Object obj) {
        int i3;
        c23393Cd.getClass();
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
        C23418Dd.f163111b.getClass();
        JSONObject jSONObject = new JSONObject();
        for (Field field : obj.getClass().getFields()) {
            try {
                jSONObject.put(field.getName(), field.get(obj));
            } catch (Throwable unused) {
            }
        }
        c24572x9.f165957b = jSONObject.toString().getBytes(Charsets.UTF_8);
        return c24572x9;
    }
}
