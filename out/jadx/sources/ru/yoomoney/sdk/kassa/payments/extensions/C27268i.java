package ru.yoomoney.sdk.kassa.payments.extensions;

import android.content.SharedPreferences;
import com.json.C14170v8;
import java.util.Set;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.extensions.i */
/* JADX INFO: loaded from: classes9.dex */
@JvmName
@SourceDebugExtension
public final class C27268i {
    /* JADX INFO: renamed from: a */
    public static final void m167005a(SharedPreferences sharedPreferences) {
        Intrinsics.m151744j(sharedPreferences, "<this>");
        Intrinsics.m151744j("cipherIv", C14170v8.h.f104159W);
        SharedPreferences.Editor edit$lambda$0 = sharedPreferences.edit();
        Intrinsics.m151743i(edit$lambda$0, "edit$lambda$0");
        edit$lambda$0.remove("cipherIv");
        edit$lambda$0.apply();
    }

    /* JADX INFO: renamed from: b */
    public static final void m167006b(SharedPreferences sharedPreferences, String key, Object obj) {
        Intrinsics.m151744j(sharedPreferences, "<this>");
        Intrinsics.m151744j(key, "key");
        SharedPreferences.Editor edit$lambda$0 = sharedPreferences.edit();
        Intrinsics.m151743i(edit$lambda$0, "edit$lambda$0");
        if (obj instanceof Boolean) {
            edit$lambda$0.putBoolean(key, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Float) {
            edit$lambda$0.putFloat(key, ((Number) obj).floatValue());
        } else if (obj instanceof Integer) {
            edit$lambda$0.putInt(key, ((Number) obj).intValue());
        } else if (obj instanceof Long) {
            edit$lambda$0.putLong(key, ((Number) obj).longValue());
        } else if (obj instanceof Set) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            edit$lambda$0.putStringSet(key, (Set) obj);
        } else if (obj instanceof String) {
            edit$lambda$0.putString(key, (String) obj);
        } else if (obj == null) {
            edit$lambda$0.remove(key);
        }
        edit$lambda$0.apply();
    }
}
