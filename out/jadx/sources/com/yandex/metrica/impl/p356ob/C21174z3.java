package com.yandex.metrica.impl.p356ob;

import com.yandex.metrica.billing_interface.EnumC19803b;
import java.lang.reflect.Field;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z3 */
/* JADX INFO: loaded from: classes2.dex */
public final class C21174z3 {
    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final EnumC19803b m133520a() {
        String str;
        Field field;
        try {
            Class clsM130087b = C19871B2.m130087b("com.android.billingclient.BuildConfig");
            str = (String) ((clsM130087b == null || (field = clsM130087b.getField("VERSION_NAME")) == null) ? null : field.get(null));
        } catch (Throwable unused) {
            str = null;
        }
        if (str == null) {
            return EnumC19803b.NONE;
        }
        if (!StringsKt.m157971R(str, "2.", false, 2, null) && !StringsKt.m157971R(str, "3.", false, 2, null)) {
            return StringsKt.m157971R(str, "4.", false, 2, null) ? EnumC19803b.LIBRARY_V4 : EnumC19803b.LIBRARY_V4;
        }
        return EnumC19803b.LIBRARY_V3;
    }
}
