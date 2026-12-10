package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.dl */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC24059dl {

    /* JADX INFO: renamed from: a */
    public static final Set f164606a = SetsKt.m151246i("appmetrica_clids", "appmetrica_device_id_hash", StartupParamsCallback.APPMETRICA_DEVICE_ID, "appmetrica_get_ad_url", "appmetrica_report_ad_url", StartupParamsCallback.APPMETRICA_UUID);

    /* JADX INFO: renamed from: b */
    public static final SystemTimeProvider f164607b = new SystemTimeProvider();

    /* JADX INFO: renamed from: c */
    public static final C23792T3 f164608c = new C23792T3();

    /* JADX WARN: Code duplicated, block: B:40:0x0091  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0017 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0017 A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public static final boolean m145043a(C24139gl c24139gl, Collection collection, Map map, Function0 function0) {
        boolean zM145044a;
        if (collection == null || collection.isEmpty() || collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            switch (str.hashCode()) {
                case -1367801046:
                    if (!str.equals(StartupParamsCallback.APPMETRICA_UUID)) {
                        if (!c24139gl.f164919w) {
                            if (f164607b.currentTimeSeconds() <= c24139gl.f164911o + ((long) c24139gl.f164894A.f163208a)) {
                                break;
                            }
                        }
                        return false;
                    }
                    zM145044a = m145044a(c24139gl.f164900d);
                    if (!zM145044a) {
                        return false;
                    }
                    break;
                    break;
                case 155670667:
                    if (!str.equals("appmetrica_get_ad_url")) {
                        if (!c24139gl.f164919w) {
                            if (f164607b.currentTimeSeconds() <= c24139gl.f164911o + ((long) c24139gl.f164894A.f163208a)) {
                                break;
                            }
                        }
                        return false;
                    }
                    zM145044a = m145044a(c24139gl.f164905i);
                    if (!zM145044a) {
                        return false;
                    }
                    break;
                    break;
                case 299713912:
                    if (!str.equals("appmetrica_device_id_hash")) {
                        if (!c24139gl.f164919w) {
                            if (f164607b.currentTimeSeconds() <= c24139gl.f164911o + ((long) c24139gl.f164894A.f163208a)) {
                                break;
                            }
                        }
                        return false;
                    }
                    zM145044a = m145044a(c24139gl.f164898b);
                    if (!zM145044a) {
                        return false;
                    }
                    break;
                    break;
                case 530949152:
                    if (!str.equals("appmetrica_clids")) {
                        if (!c24139gl.f164919w) {
                            if (f164607b.currentTimeSeconds() <= c24139gl.f164911o + ((long) c24139gl.f164894A.f163208a)) {
                                break;
                            }
                        }
                        return false;
                    }
                    C23792T3 c23792t3 = f164608c;
                    C23721Q3 c23721q3 = (C23721Q3) function0.invoke();
                    c23792t3.getClass();
                    zM145044a = C23792T3.m144581a(map, c24139gl, c23721q3);
                    if (!zM145044a) {
                        return false;
                    }
                    break;
                    break;
                case 703740463:
                    if (!str.equals("appmetrica_report_ad_url")) {
                        if (!c24139gl.f164919w) {
                            if (f164607b.currentTimeSeconds() <= c24139gl.f164911o + ((long) c24139gl.f164894A.f163208a)) {
                                break;
                            }
                        }
                        return false;
                    }
                    zM145044a = m145044a(c24139gl.f164906j);
                    if (!zM145044a) {
                        return false;
                    }
                    break;
                    break;
                case 1117383061:
                    if (!str.equals(StartupParamsCallback.APPMETRICA_DEVICE_ID)) {
                        if (!c24139gl.f164919w) {
                            if (f164607b.currentTimeSeconds() <= c24139gl.f164911o + ((long) c24139gl.f164894A.f163208a)) {
                                break;
                            }
                        }
                        return false;
                    }
                    zM145044a = m145044a(c24139gl.f164897a);
                    if (!zM145044a) {
                        return false;
                    }
                    break;
                    break;
                default:
                    if (!c24139gl.f164919w) {
                        if (f164607b.currentTimeSeconds() <= c24139gl.f164911o + ((long) c24139gl.f164894A.f163208a)) {
                            break;
                        }
                    }
                    return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m145044a(String str) {
        return !(str == null || str.length() == 0);
    }
}
