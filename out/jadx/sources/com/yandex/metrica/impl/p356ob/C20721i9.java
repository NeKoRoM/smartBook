package com.yandex.metrica.impl.p356ob;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import com.kursx.smartbook.p211db.model.Word;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i9 */
/* JADX INFO: loaded from: classes5.dex */
public class C20721i9 extends AbstractC20227P8 {
    @Override // com.yandex.metrica.impl.p356ob.AbstractC20227P8
    /* JADX INFO: renamed from: a */
    public void mo130028a(SQLiteDatabase sQLiteDatabase) throws Throwable {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS sessions_BACKUP (id INTEGER" + StringUtils.COMMA + "start_time INTEGER" + StringUtils.COMMA + "connection_type INTEGER" + StringUtils.COMMA + "network_type TEXT" + StringUtils.COMMA + "country_code INTEGER" + StringUtils.COMMA + "operator_id INTEGER" + StringUtils.COMMA + "lac INTEGER" + StringUtils.COMMA + "report_request_parameters TEXT );");
        StringBuilder sb = new StringBuilder();
        sb.append("id");
        sb.append(StringUtils.COMMA);
        sb.append("start_time");
        sb.append(StringUtils.COMMA);
        sb.append("connection_type");
        sb.append(StringUtils.COMMA);
        sb.append("network_type");
        sb.append(StringUtils.COMMA);
        sb.append("country_code");
        sb.append(StringUtils.COMMA);
        sb.append("operator_id");
        sb.append(StringUtils.COMMA);
        sb.append("lac");
        sb.append(StringUtils.COMMA);
        sb.append("report_request_parameters");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("INSERT INTO ");
        sb2.append("sessions_BACKUP");
        sb2.append(" SELECT ");
        sb2.append((CharSequence) sb);
        sb2.append(" FROM ");
        sb2.append("sessions");
        sb2.append(Word.TAGS_SPLITTER);
        sQLiteDatabase.execSQL(sb2.toString());
        sQLiteDatabase.execSQL("DROP TABLE sessions;");
        sQLiteDatabase.execSQL(C20202O8.e.f145817b);
        Cursor cursor = null;
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM sessions_BACKUP", null);
            while (cursorRawQuery.moveToNext()) {
                try {
                    ContentValues contentValues = new ContentValues();
                    DatabaseUtils.cursorRowToContentValues(cursorRawQuery, contentValues);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("id");
                    arrayList.add("start_time");
                    arrayList.add("report_request_parameters");
                    ContentValues contentValues2 = new ContentValues(contentValues);
                    for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                        if (!arrayList.contains(entry.getKey())) {
                            contentValues2.remove(entry.getKey());
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        contentValues.remove((String) it.next());
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("conn_type", contentValues.getAsInteger("connection_type"));
                    jSONObject.putOpt("net_type", contentValues.get("network_type"));
                    jSONObject.putOpt("operator_id", contentValues.get("operator_id"));
                    jSONObject.putOpt("lac", contentValues.get("lac"));
                    jSONObject.putOpt("country_code", contentValues.get("country_code"));
                    contentValues2.put("network_info", jSONObject.toString());
                    sQLiteDatabase.insertOrThrow("sessions", null, contentValues2);
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorRawQuery;
                    C20345U2.m131413a(cursor);
                    throw th;
                }
            }
            C20345U2.m131413a(cursorRawQuery);
            sQLiteDatabase.execSQL("DROP TABLE sessions_BACKUP;");
            sQLiteDatabase.execSQL("ALTER TABLE reports ADD COLUMN wifi_network_info TEXT DEFAULT ''");
            sQLiteDatabase.execSQL("ALTER TABLE reports ADD COLUMN cell_info TEXT DEFAULT ''");
            sQLiteDatabase.execSQL("ALTER TABLE reports ADD COLUMN location_info TEXT DEFAULT ''");
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
