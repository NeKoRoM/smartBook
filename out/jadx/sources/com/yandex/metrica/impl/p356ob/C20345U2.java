package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.Closeable;
import java.math.BigDecimal;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.U2 */
/* JADX INFO: loaded from: classes7.dex */
public final class C20345U2 {

    /* JADX INFO: renamed from: a */
    private static final C20416Wn f146392a = new C20416Wn();

    /* JADX INFO: renamed from: a */
    public static double m131401a(double d3, double d4) {
        return (Double.isNaN(d3) || Double.isInfinite(d3)) ? d4 : d3;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static <T, S> S m131402a(@NonNull InterfaceC20415Wm<T, S> interfaceC20415Wm, @NonNull Context context, @NonNull String str, @NonNull String str2, @NonNull String str3) {
        try {
            return (S) m131403a((InterfaceC20415Wm) interfaceC20415Wm, context.getSystemService(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static Object m131403a(@NonNull InterfaceC20415Wm interfaceC20415Wm, @Nullable Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return interfaceC20415Wm.mo130323a(obj);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m131404a(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (Throwable unused) {
            packageInfo = null;
        }
        return packageInfo == null ? "0.0" : packageInfo.versionName;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static String m131405a(@Nullable String str) {
        if (TextUtils.isEmpty(str) || str.length() != 36) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.replace(8, str.length() - 4, "-xxxx-xxxx-xxxx-xxxxxxxx");
        return sb.toString();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m131406a(@Nullable String str, int i3) {
        if (str == null) {
            return null;
        }
        return str.length() > i3 ? str.substring(0, i3) : str;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static BigDecimal m131407a(long j3) {
        return new BigDecimal(j3).divide(new BigDecimal(1000000), 6, 6);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static <T> List<T> m131408a(@Nullable Collection<T> collection) {
        if (collection == null) {
            return null;
        }
        return new ArrayList(collection);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static <K, V> List<Map.Entry<K, V>> m131409a(@Nullable Map<K, V> map) {
        if (map == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(new AbstractMap.SimpleEntry(it.next()));
        }
        return arrayList;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static List<String> m131410a(@NonNull String... strArr) {
        TreeSet treeSet = new TreeSet();
        Collections.addAll(treeSet, strArr);
        return Collections.unmodifiableList(new ArrayList(treeSet));
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static <K, V> Map<K, V> m131411a(@Nullable List<Map.Entry<K, V>> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null) {
            for (Map.Entry<K, V> entry : list) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static Set<Integer> m131412a(@NonNull int[] iArr) {
        HashSet hashSet = new HashSet();
        for (int i3 : iArr) {
            hashSet.add(Integer.valueOf(i3));
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public static void m131413a(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    /* JADX INFO: renamed from: a */
    public static void m131414a(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.endTransaction();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m131415a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m131416a(HttpsURLConnection httpsURLConnection) {
        if (httpsURLConnection != null) {
            try {
                httpsURLConnection.disconnect();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m131417a(int i3) {
        return Build.VERSION.SDK_INT >= i3;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m131418a(Object obj) {
        return obj != null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m131419a(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m131420a(@Nullable byte[] bArr) {
        return bArr == null || bArr.length == 0;
    }

    /* JADX INFO: renamed from: a */
    public static <T> boolean m131421a(@Nullable T[] tArr) {
        return tArr == null || tArr.length == 0;
    }

    /* JADX INFO: renamed from: b */
    public static int m131422b(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (Throwable unused) {
            packageInfo = null;
        }
        if (packageInfo == null) {
            return 0;
        }
        return packageInfo.versionCode;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m131423b(Collection collection) {
        return collection == null || collection.size() == 0;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m131424b(Map map) {
        return map == null || map.size() == 0;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static <K, V> Map<K, V> m131425c(@Nullable Map<K, V> map) {
        if (map == null) {
            return null;
        }
        return new HashMap(map);
    }
}
