package com.yandex.metrica;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.p356ob.C20634f3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.FutureTask;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.p */
/* JADX INFO: loaded from: classes12.dex */
public final class C21201p {

    /* JADX INFO: renamed from: a */
    private static final List f149457a = Arrays.asList("yandex_mobile_metrica_uuid", "yandex_mobile_metrica_device_id", "appmetrica_device_id_hash", "yandex_mobile_metrica_get_ad_url", "yandex_mobile_metrica_report_ad_url");

    /* JADX INFO: renamed from: com.yandex.metrica.p$Ucc */
    /* JADX INFO: loaded from: classes10.dex */
    public interface Ucc {
        void onError(@NonNull String str);

        void onResult(@NonNull JSONObject jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static void m133630a(Context context, IIdentifierCallback iIdentifierCallback) {
        m133631a(context, iIdentifierCallback, (List<String>) f149457a);
    }

    /* JADX INFO: renamed from: a */
    public static void m133631a(Context context, IIdentifierCallback iIdentifierCallback, @NonNull List<String> list) {
        C20634f3.m132063a(context, iIdentifierCallback, new ArrayList(list));
    }

    /* JADX INFO: renamed from: a */
    public static void m133632a(Context context, IIdentifierCallback iIdentifierCallback, @NonNull String... strArr) {
        m133631a(context, iIdentifierCallback, (List<String>) Arrays.asList(strArr));
    }

    @NonNull
    @Deprecated
    public static YandexMetricaConfig cpcwh(YandexMetricaConfig yandexMetricaConfig, String str) {
        return C20634f3.m132057a(yandexMetricaConfig, str);
    }

    @NonNull
    public static String gcni(@NonNull Context context) {
        return C20634f3.m132060a(context);
    }

    @Nullable
    public static String gdid(@NonNull Context context) {
        return C20634f3.m132068b(context);
    }

    @NonNull
    public static String gmsvn(int i3) {
        return C20634f3.m132059a(i3);
    }

    public static void guc(@NonNull Ucc ucc, boolean z2) {
        C20634f3.m132066a(ucc, z2);
    }

    @Nullable
    public static String guid(@NonNull Context context) {
        return C20634f3.m132072d(context);
    }

    public static boolean iifa() {
        return C20634f3.m132067a();
    }

    @NonNull
    public static String mpn(Context context) {
        return C20634f3.m132070c(context);
    }

    @Nullable
    public static String pgai() {
        try {
            return (String) ((FutureTask) C20634f3.m132069b()).get();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static Boolean plat() {
        try {
            return (Boolean) ((FutureTask) C20634f3.m132071c()).get();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void rce(int i3, String str, String str2, Map<String, String> map) {
        C20634f3.m132062a(i3, str, str2, map);
    }

    public static void rlse(@NonNull Context context, @Nullable Map<String, Object> map) {
        C20634f3.m132064a(context, map);
    }

    public static void seb() {
        C20634f3.m132073d();
    }

    public static void slte(Context context, boolean z2) {
        C20634f3.m132065a(context, z2);
    }

    @NonNull
    /* JADX INFO: renamed from: u */
    public static String m133633u(@NonNull String str) {
        return C20634f3.m132061a(str);
    }
}
