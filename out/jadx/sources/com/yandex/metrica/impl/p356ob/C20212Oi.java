package com.yandex.metrica.impl.p356ob;

import com.yandex.metrica.IParamsCallback;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Oi */
/* JADX INFO: loaded from: classes10.dex */
public final class C20212Oi {

    /* JADX INFO: renamed from: a */
    private static final Set<String> f145840a = SetsKt.m151246i(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS, "appmetrica_device_id_hash", "yandex_mobile_metrica_device_id", "yandex_mobile_metrica_get_ad_url", "yandex_mobile_metrica_report_ad_url", "yandex_mobile_metrica_uuid");

    /* JADX INFO: renamed from: b */
    @NotNull
    private static InterfaceC20216Om f145841b = new C20191Nm();

    /* JADX INFO: renamed from: c */
    @NotNull
    private static C20973ri f145842c = new C20973ri();

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Collection<String> m130887a(@NotNull Collection<String> collection) {
        return CollectionsKt.m151087A0(collection, f145840a);
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final boolean m130888a(long j3) {
        return f145841b.mo130850b() > j3;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final boolean m130889a(@NotNull C20262Qi c20262Qi) {
        return m130891a(c20262Qi.m131047V()) && m130891a(c20262Qi.m131057i()) && m130891a(c20262Qi.m131059k());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x0099  */
    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final boolean m130890a(@NotNull C20262Qi c20262Qi, @Nullable Collection<String> collection, @Nullable Map<String, String> map, @NotNull Function0<C20243Q> function0) {
        boolean zM130891a;
        if (collection == null || collection.isEmpty()) {
            return true;
        }
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            switch ((String) it.next()) {
                case "yandex_mobile_metrica_device_id":
                    zM130891a = m130891a(c20262Qi.m131057i());
                    break;
                case "appmetrica_device_id_hash":
                    zM130891a = m130891a(c20262Qi.m131059k());
                    break;
                case "yandex_mobile_metrica_report_ad_url":
                    zM130891a = m130891a(c20262Qi.m131032G());
                    break;
                case "yandex_mobile_metrica_clids":
                    zM130891a = f145842c.m132890a(map, c20262Qi, (C20243Q) function0.invoke());
                    break;
                case "yandex_mobile_metrica_uuid":
                    zM130891a = m130891a(c20262Qi.m131047V());
                    break;
                case "yandex_mobile_metrica_get_ad_url":
                    zM130891a = m130891a(c20262Qi.m131065q());
                    break;
                default:
                    zM130891a = !m130892b(c20262Qi);
                    break;
            }
            if (!zM130891a) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final boolean m130891a(@Nullable String str) {
        return !(str == null || str.length() == 0);
    }

    @JvmStatic
    /* JADX INFO: renamed from: b */
    public static final boolean m130892b(@NotNull C20262Qi c20262Qi) {
        if (!c20262Qi.m131029D()) {
            if (f145841b.mo130850b() <= c20262Qi.m131028C() + ((long) c20262Qi.m131040O().m131372a())) {
                return false;
            }
        }
        return true;
    }
}
