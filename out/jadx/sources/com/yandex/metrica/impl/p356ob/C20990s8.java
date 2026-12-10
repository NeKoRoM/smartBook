package com.yandex.metrica.impl.p356ob;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.CounterConfiguration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import ru.yoomoney.sdk.yooprofiler.YooProfilerImpl;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s8 */
/* JADX INFO: loaded from: classes5.dex */
public class C20990s8 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final CounterConfiguration.EnumC19767b f148613a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final C19921D2 f148614b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s8$a */
    /* JADX INFO: loaded from: classes4.dex */
    static class a {

        /* JADX INFO: renamed from: a */
        @Nullable
        public final List<ContentValues> f148615a;

        /* JADX INFO: renamed from: b */
        public final int f148616b;

        a(@Nullable List<ContentValues> list, int i3) {
            this.f148615a = list;
            this.f148616b = i3;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s8$b */
    /* JADX INFO: loaded from: classes4.dex */
    public enum b {
        BAD_REQUEST("bad_request"),
        DB_OVERFLOW("db_overflow");


        /* JADX INFO: renamed from: a */
        private final String f148620a;

        b(String str) {
            this.f148620a = str;
        }
    }

    public C20990s8(@NonNull CounterConfiguration.EnumC19767b enumC19767b) {
        this(enumC19767b, C20219P0.m130902i().m130921r());
    }

    @VisibleForTesting
    C20990s8(@NonNull CounterConfiguration.EnumC19767b enumC19767b, @Nullable C19921D2 c19921d2) {
        this.f148613a = enumC19767b;
        this.f148614b = c19921d2;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0054  */
    @NonNull
    /* JADX INFO: renamed from: a */
    public a m132913a(@NonNull SQLiteDatabase sQLiteDatabase, @NonNull String str, @NonNull String str2, @NonNull b bVar, @Nullable String str3, boolean z2) {
        Cursor cursorRawQuery;
        ArrayList<ContentValues> arrayList;
        C19921D2 c19921d2;
        int iDelete = 0;
        C20292S c20292s = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery(String.format("SELECT %s, %s, %s FROM %s WHERE %s", "global_number", "type", "number_of_type", "reports", str2), null);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.getCount() > 0) {
                        arrayList = new ArrayList(cursorRawQuery.getCount());
                        while (cursorRawQuery.moveToNext()) {
                            ContentValues contentValues = new ContentValues();
                            DatabaseUtils.cursorRowToContentValues(cursorRawQuery, contentValues);
                            arrayList.add(contentValues);
                        }
                    } else {
                        arrayList = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        ((C20186Nh) C20211Oh.m130885a()).reportError("select_rows_to_delete_exception", th);
                        C20345U2.m131413a(cursorRawQuery);
                        arrayList = null;
                    } catch (Throwable th2) {
                        C20345U2.m131413a(cursorRawQuery);
                        throw th2;
                    }
                }
            } else {
                arrayList = null;
            }
            C20345U2.m131413a(cursorRawQuery);
        } catch (Throwable th3) {
            th = th3;
            cursorRawQuery = null;
        }
        if (C20345U2.m131423b(arrayList)) {
            HashMap map = new HashMap();
            map.put("table_name", str);
            map.put("api_key", String.valueOf(str3));
            ((C20186Nh) C20211Oh.m130885a()).reportEvent("select_rows_to_delete_failed", map);
        } else {
            try {
                iDelete = sQLiteDatabase.delete(str, str2, null);
            } catch (Throwable unused) {
            }
            if (z2 && str3 != null && (c19921d2 = this.f148614b) != null) {
                C19896C2 c19896c2M130153a = c19921d2.m130153a(str3, this.f148613a);
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    JSONArray jSONArray2 = new JSONArray();
                    JSONArray jSONArray3 = new JSONArray();
                    for (ContentValues contentValues2 : arrayList) {
                        Integer asInteger = contentValues2.getAsInteger("global_number");
                        Integer asInteger2 = contentValues2.getAsInteger("type");
                        Integer asInteger3 = contentValues2.getAsInteger("number_of_type");
                        if (asInteger != null && asInteger2 != null && asInteger3 != null) {
                            jSONArray.put(asInteger);
                            jSONArray2.put(C20579d2.m131912b(EnumC20767k1.m132435a(asInteger2.intValue())));
                            jSONArray3.put(asInteger3);
                        }
                    }
                    jSONObject.put("global_number", jSONArray).put(YooProfilerImpl.EVENT_TYPE_ATTRIBUTE_NAME, jSONArray2).put("number_of_type", jSONArray3);
                    JSONObject jSONObjectPut = new JSONObject().put("details", new JSONObject().put("reason", bVar.f148620a).put("cleared", jSONObject).put("actual_deleted_number", iDelete));
                    C20066Im c20066ImM133546b = AbstractC21193zm.m133546b(str3);
                    String string = jSONObjectPut.toString();
                    List<Integer> list = C20069J0.f145440i;
                    c20292s = new C20292S(string, "", EnumC20767k1.EVENT_TYPE_CLEANUP.m132437b(), 0, c20066ImM133546b);
                } catch (Throwable unused2) {
                }
                if (c20292s != null) {
                    c19896c2M130153a.m130122a(c20292s);
                }
            }
            arrayList.size();
        }
        return new a(arrayList, iDelete);
    }
}
