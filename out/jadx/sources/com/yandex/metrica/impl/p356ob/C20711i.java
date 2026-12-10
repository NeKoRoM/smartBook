package com.yandex.metrica.impl.p356ob;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.C21198k;
import com.yandex.metrica.billing_interface.EnumC19806e;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i */
/* JADX INFO: loaded from: classes6.dex */
public class C20711i {
    /* JADX INFO: renamed from: a */
    public static int m132243a(long j3) {
        return ((GregorianCalendar) Calendar.getInstance()).getTimeZone().getOffset(j3 * 1000) / 1000;
    }

    /* JADX INFO: renamed from: a */
    public static long m132244a() {
        return C20141Lm.m130726c().mo130527a();
    }

    /* JADX INFO: renamed from: a */
    public static long m132245a(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("SELECT count() FROM " + str, null);
            return cursorRawQuery.moveToFirst() ? cursorRawQuery.getLong(0) : 0L;
        } finally {
            C20345U2.m131413a(cursorRawQuery);
        }
    }

    /* JADX INFO: renamed from: a */
    public static SharedPreferences m132246a(Context context, String str) {
        return context.getSharedPreferences(context.getPackageName() + str, 0);
    }

    /* JADX INFO: renamed from: a */
    public static C21198k m132247a(String str) {
        C21198k c21198k = new C21198k();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                c21198k.m133584e(jSONObject.optString("UserInfo.UserId", null));
                c21198k.m133581b(jSONObject.optString("UserInfo.Type", null));
                c21198k.m133582c(C21166ym.m133486b(jSONObject.optJSONObject("UserInfo.Options")));
            } catch (Throwable unused) {
            }
        }
        return c21198k;
    }

    /* JADX INFO: renamed from: a */
    public static String m132248a(@NonNull Context context) {
        return context.getPackageName() + "-crashpad_new_crash_socket";
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static List<Integer> m132249a(@NonNull int[] iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i3 : iArr) {
            arrayList.add(Integer.valueOf(i3));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static void m132250a(SharedPreferences sharedPreferences, String str, int i3) {
        if (sharedPreferences == null || !sharedPreferences.contains(str)) {
            return;
        }
        try {
            sharedPreferences.edit().remove(str).putLong(str, sharedPreferences.getInt(str, i3)).apply();
        } catch (ClassCastException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m132251a(Cursor cursor, ContentValues contentValues) {
        String[] columnNames = cursor.getColumnNames();
        int length = columnNames.length;
        for (int i3 = 0; i3 < length; i3++) {
            int type = cursor.getType(i3);
            if (type == 0) {
                contentValues.put(columnNames[i3], cursor.getString(i3));
            } else if (type == 1) {
                contentValues.put(columnNames[i3], Long.valueOf(cursor.getLong(i3)));
            } else if (type == 2) {
                contentValues.put(columnNames[i3], Double.valueOf(cursor.getDouble(i3)));
            } else if (type == 3) {
                contentValues.put(columnNames[i3], cursor.getString(i3));
            } else if (type != 4) {
                contentValues.put(columnNames[i3], cursor.getString(i3));
            } else {
                contentValues.put(columnNames[i3], cursor.getBlob(i3));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m132252a(@Nullable Boolean bool) {
        return Boolean.TRUE.equals(bool);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m132253a(@Nullable String str, @Nullable String str2) {
        boolean zEquals;
        int i3 = C20196O2.f145794a;
        if (str == null && str2 == null) {
            zEquals = true;
        } else {
            zEquals = (str == null || str2 == null) ? false : str.equals(str2);
        }
        return !zEquals;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m132254a(@Nullable Collection<?> collection, @Nullable Collection<?> collection2) {
        HashSet hashSet;
        if (collection == null && collection2 == null) {
            return true;
        }
        if (collection == null || collection2 == null || collection.size() != collection2.size()) {
            return false;
        }
        if (collection instanceof HashSet) {
            hashSet = (HashSet) collection;
            collection = collection2;
        } else if (collection2 instanceof HashSet) {
            hashSet = (HashSet) collection2;
        } else {
            HashSet hashSet2 = new HashSet(collection);
            collection = collection2;
            hashSet = hashSet2;
        }
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static int[] m132255a(@NonNull List<Integer> list) {
        int[] iArr = new int[list.size()];
        Iterator<Integer> it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            iArr[i3] = it.next().intValue();
            i3++;
        }
        return iArr;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static Integer m132256b(@Nullable String str) {
        if (str == null) {
            return null;
        }
        try {
            return Integer.valueOf(str);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static EnumC19806e m132257c(@NonNull String str) {
        if ("inapp".equals(str)) {
            return EnumC19806e.INAPP;
        }
        return "subs".equals(str) ? EnumC19806e.SUBS : EnumC19806e.UNKNOWN;
    }
}
