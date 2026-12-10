package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.os.ResultReceiver;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import ru.yoomoney.sdk.yooprofiler.YooProfilerImpl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.H6 */
/* JADX INFO: loaded from: classes14.dex */
public final class C23508H6 {

    /* JADX INFO: renamed from: a */
    public final CounterConfigurationReporterType f163337a;

    /* JADX INFO: renamed from: b */
    public final C23423Di f163338b;

    public C23508H6(CounterConfigurationReporterType counterConfigurationReporterType) {
        this(counterConfigurationReporterType, C24235ka.m145367h().m145388t());
    }

    public C23508H6(CounterConfigurationReporterType counterConfigurationReporterType, C23423Di c23423Di) {
        this.f163337a = counterConfigurationReporterType;
        this.f163338b = c23423Di;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0053  */
    /* JADX INFO: renamed from: a */
    public final C23460F6 m144209a(SQLiteDatabase sQLiteDatabase, String str, int i3, String str2, boolean z2) {
        Cursor cursorRawQuery;
        ArrayList<ContentValues> arrayList;
        C23423Di c23423Di;
        C23373Bi c23373Bi;
        C23988b4 c23988b4;
        Integer num;
        int iDelete = 0;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery(String.format("SELECT %s, %s, %s FROM %s WHERE %s", "global_number", "type", "event_description", "events", str), null);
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
                        C24110fj c24110fj = AbstractC23472Fi.f163245a;
                        c24110fj.getClass();
                        c24110fj.m145146a(new C24083ej("select_rows_to_delete_exception", th));
                        AbstractC24168hn.m145262a(cursorRawQuery);
                        arrayList = null;
                    } catch (Throwable th2) {
                        AbstractC24168hn.m145262a(cursorRawQuery);
                        throw th2;
                    }
                }
            } else {
                arrayList = null;
            }
            AbstractC24168hn.m145262a(cursorRawQuery);
        } catch (Throwable th3) {
            th = th3;
            cursorRawQuery = null;
        }
        try {
            iDelete = sQLiteDatabase.delete("events", str, null);
        } catch (Throwable unused) {
        }
        if (arrayList != null && arrayList.size() != 0 && iDelete == arrayList.size() && z2 && str2 != null && (c23423Di = this.f163338b) != null) {
            CounterConfigurationReporterType counterConfigurationReporterType = this.f163337a;
            synchronized (c23423Di) {
                c23373Bi = (C23373Bi) c23423Di.f163124c.get(str2);
                if (c23373Bi == null) {
                    c23373Bi = new C23373Bi(str2, c23423Di.f163123b, counterConfigurationReporterType, c23423Di.f163122a);
                    c23423Di.f163124c.put(str2, c23373Bi);
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                JSONArray jSONArray2 = new JSONArray();
                for (ContentValues contentValues2 : arrayList) {
                    Integer asInteger = contentValues2.getAsInteger("global_number");
                    Integer asInteger2 = contentValues2.getAsInteger("type");
                    if (asInteger != null && asInteger2 != null) {
                        jSONArray.put(asInteger);
                        EnumC23871Wa enumC23871WaM144697a = EnumC23871Wa.m144697a(asInteger2.intValue());
                        if (enumC23871WaM144697a == null) {
                            Map map = AbstractC24079ef.f164711a;
                            num = null;
                        } else {
                            num = (Integer) AbstractC24079ef.f164713c.get(enumC23871WaM144697a);
                        }
                        jSONArray2.put(num);
                    }
                }
                jSONObject.put("global_number", jSONArray).put(YooProfilerImpl.EVENT_TYPE_ATTRIBUTE_NAME, jSONArray2);
                JSONObject jSONObjectPut = new JSONObject().put("details", new JSONObject().put("reason", AbstractC23484G6.m144181a(i3)).put("cleared", jSONObject).put("actual_deleted_number", iDelete));
                PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(str2);
                String string = jSONObjectPut.toString();
                Set set = AbstractC24442s9.f165690a;
                EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
                c23988b4 = new C23988b4(string, "", 12290, 0, orCreatePublicLogger);
            } catch (Throwable unused2) {
                c23988b4 = null;
            }
            if (c23988b4 != null && c23373Bi.f163007c != null) {
                try {
                    CounterConfiguration counterConfiguration = new CounterConfiguration(c23373Bi.f163005a);
                    counterConfiguration.setReporterType(c23373Bi.f163007c);
                    c23373Bi.f163008d.f163200a.reportData(1, c23988b4.m144610d(new C23925Yg(new C23755Re(c23373Bi.f163006b, (ResultReceiver) null), counterConfiguration, null).m144789c()));
                } catch (Throwable unused3) {
                }
            }
        }
        return new C23460F6(arrayList, iDelete);
    }
}
