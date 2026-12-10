package io.appmetrica.analytics.impl;

import android.database.Cursor;
import java.io.Closeable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.hn */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC24168hn {
    /* JADX INFO: renamed from: a */
    public static double m145260a(double d3) {
        if (Double.isNaN(d3) || Double.isInfinite(d3)) {
            return 0.0d;
        }
        return d3;
    }

    /* JADX INFO: renamed from: a */
    public static BigDecimal m145261a(long j3) {
        return new BigDecimal(j3).divide(new BigDecimal(1000000), 6, 6);
    }

    /* JADX INFO: renamed from: a */
    public static void m145262a(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    /* JADX INFO: renamed from: a */
    public static void m145263a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m145264a(Object obj) {
        return obj != null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m145265a(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m145266a(Collection collection) {
        return collection == null || collection.size() == 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m145267a(Map map) {
        return map == null || map.size() == 0;
    }
}
