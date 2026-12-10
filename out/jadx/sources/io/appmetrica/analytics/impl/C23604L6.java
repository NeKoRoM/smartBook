package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.json.C12918ad;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.p388db.DBUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.L6 */
/* JADX INFO: loaded from: classes2.dex */
public final class C23604L6 {

    /* JADX INFO: renamed from: a */
    public final ReentrantReadWriteLock.ReadLock f163528a;

    /* JADX INFO: renamed from: b */
    public final ReentrantReadWriteLock.WriteLock f163529b;

    /* JADX INFO: renamed from: c */
    public final C23915Y6 f163530c;

    /* JADX INFO: renamed from: d */
    public final C23580K6 f163531d;

    /* JADX INFO: renamed from: e */
    public final Object f163532e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f163533f;

    /* JADX INFO: renamed from: g */
    public final Context f163534g;

    /* JADX INFO: renamed from: h */
    public final C24123g5 f163535h;

    /* JADX INFO: renamed from: i */
    public final AtomicLong f163536i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f163537j;

    /* JADX INFO: renamed from: k */
    public final C23508H6 f163538k;

    /* JADX INFO: renamed from: l */
    public final C24125g7 f163539l;

    static {
        HashSet hashSet = new HashSet();
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        hashSet.add(0);
        hashSet.add(6400);
    }

    public C23604L6(C24123g5 c24123g5, C23915Y6 c23915y6, C23508H6 c23508h6, C24125g7 c24125g7) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f163528a = reentrantReadWriteLock.readLock();
        this.f163529b = reentrantReadWriteLock.writeLock();
        this.f163532e = new Object();
        this.f163533f = new ArrayList(3);
        AtomicLong atomicLong = new AtomicLong();
        this.f163536i = atomicLong;
        this.f163537j = new ArrayList();
        this.f163530c = c23915y6;
        this.f163534g = c24123g5.getContext();
        this.f163535h = c24123g5;
        this.f163538k = c23508h6;
        this.f163539l = c24125g7;
        atomicLong.set(m144341b());
        C23580K6 c23580k6 = new C23580K6(this, c24123g5);
        this.f163531d = c23580k6;
        c23580k6.setName(m144328a(c24123g5));
    }

    /* JADX INFO: renamed from: a */
    public static String m144328a(InterfaceC23365Ba interfaceC23365Ba) {
        return "DatabaseWorker [" + interfaceC23365Ba.mo143979b().mo144809e() + C14170v8.i.f104248e;
    }

    /* JADX INFO: renamed from: a */
    public static String m144329a(LinkedHashMap linkedHashMap) {
        StringBuilder sb = new StringBuilder("id >= ?");
        for (String str : linkedHashMap.keySet()) {
            sb.append(sb.length() > 0 ? " AND " : "");
            sb.append(str + " = ? ");
        }
        if (TextUtils.isEmpty(sb.toString())) {
            return null;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m144330a(C23604L6 c23604l6) {
        boolean zIsEmpty;
        synchronized (c23604l6.f163532e) {
            zIsEmpty = c23604l6.f163533f.isEmpty();
        }
        return zIsEmpty;
    }

    /* JADX INFO: renamed from: a */
    public static String[] m144331a(String[] strArr, LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(strArr));
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getValue());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX INFO: renamed from: a */
    public final int m144332a(SQLiteDatabase sQLiteDatabase) {
        try {
            return this.f163538k.m144209a(sQLiteDatabase, String.format("id IN (SELECT id FROM events ORDER BY CASE WHEN type IN (%1$s) THEN 2 WHEN type IN (%2$s) THEN 1 ELSE 0 END, id LIMIT (SELECT count() FROM events) / %3$s)", TextUtils.join(", ", AbstractC24442s9.f165698i), TextUtils.join(", ", AbstractC24442s9.f165699j), 10), 2, this.f163535h.f164838b.f164242b, true).f163221b;
        } catch (Throwable th) {
            C24110fj c24110fj = AbstractC23472Fi.f163245a;
            c24110fj.getClass();
            c24110fj.m145146a(new C24083ej("deleteExcessiveReports exception", th));
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m144333a() {
        this.f163528a.lock();
        try {
            return this.f163536i.get();
        } finally {
            this.f163528a.unlock();
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m144334a(Set set) {
        this.f163528a.lock();
        Cursor cursorRawQuery = null;
        long j3 = 0;
        try {
            SQLiteDatabase readableDatabase = this.f163530c.getReadableDatabase();
            if (readableDatabase != null) {
                StringBuilder sb = new StringBuilder("SELECT count() FROM events");
                if (!set.isEmpty()) {
                    sb.append(" WHERE ");
                }
                Iterator it = set.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    if (i3 > 0) {
                        sb.append(" OR ");
                    }
                    sb.append("type == " + num);
                    i3++;
                }
                cursorRawQuery = readableDatabase.rawQuery(sb.toString(), null);
                if (cursorRawQuery.moveToFirst()) {
                    j3 = cursorRawQuery.getLong(0);
                }
            }
        } catch (Throwable unused) {
        }
        AbstractC24168hn.m145262a(cursorRawQuery);
        this.f163528a.unlock();
        return j3;
    }

    /* JADX INFO: renamed from: a */
    public final ContentValues m144335a(long j3, EnumC23928Yj enumC23928Yj) {
        ContentValues contentValues = new ContentValues();
        this.f163528a.lock();
        Cursor cursorRawQuery = null;
        try {
            SQLiteDatabase readableDatabase = this.f163530c.getReadableDatabase();
            if (readableDatabase != null) {
                cursorRawQuery = readableDatabase.rawQuery(String.format(Locale.US, "SELECT report_request_parameters FROM sessions WHERE id = %s AND type = %s ORDER BY id DESC LIMIT 1", Long.valueOf(j3), Integer.valueOf(enumC23928Yj.f164227a)), null);
                if (cursorRawQuery.moveToNext()) {
                    ContentValues contentValues2 = new ContentValues();
                    DatabaseUtils.cursorRowToContentValues(cursorRawQuery, contentValues2);
                    contentValues = contentValues2;
                }
            }
        } catch (Throwable unused) {
        }
        AbstractC24168hn.m145262a(cursorRawQuery);
        this.f163528a.unlock();
        return contentValues;
    }

    /* JADX INFO: renamed from: a */
    public final void m144336a(long j3, int i3, int i4, boolean z2) {
        if (i4 <= 0) {
            return;
        }
        this.f163529b.lock();
        try {
            String str = String.format(Locale.US, "%1$s = %2$s AND %3$s = %4$s AND %5$s <= (SELECT %5$s FROM %6$s WHERE %1$s = %2$s AND %3$s = %4$s ORDER BY %5$s ASC LIMIT %7$s, 1)", "session_id", Long.toString(j3), "session_type", Integer.toString(i3), "id", "events", Integer.toString(i4 - 1));
            SQLiteDatabase writableDatabase = this.f163530c.getWritableDatabase();
            if (writableDatabase != null) {
                C23460F6 c23460f6M144209a = this.f163538k.m144209a(writableDatabase, str, 1, this.f163535h.f164838b.f164242b, z2);
                if (c23460f6M144209a.f163220a != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = c23460f6M144209a.f163220a.iterator();
                    while (it.hasNext()) {
                        Integer asInteger = ((ContentValues) it.next()).getAsInteger("type");
                        asInteger.intValue();
                        arrayList.add(asInteger);
                    }
                    Iterator it2 = this.f163537j.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC23678O8) it2.next()).mo144059b(arrayList);
                    }
                }
                List list = c23460f6M144209a.f163220a;
                if (list != null) {
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        m144339a((ContentValues) list.get(i5), "Event removed from db");
                    }
                }
                this.f163536i.addAndGet(-c23460f6M144209a.f163221b);
            }
        } catch (Throwable unused) {
        }
        this.f163529b.unlock();
    }

    /* JADX INFO: renamed from: a */
    public final void m144337a(long j3, EnumC23928Yj enumC23928Yj, long j4) {
        JSONObject jSONObject;
        boolean zM145717a;
        C24492u7 c24492u7 = new C24492u7(null, 1, null);
        C23446Eg c23446Eg = (C23446Eg) this.f163535h.f164848l.m145868a();
        Long lValueOf = Long.valueOf(j3);
        Long lValueOf2 = Long.valueOf(j4);
        try {
            jSONObject = new JSONObject().put("dId", c23446Eg.getDeviceId()).put("uId", c23446Eg.getUuid()).put("appVer", c23446Eg.getAppVersion()).put("appBuild", c23446Eg.getAppBuildNumber()).put("kitBuildType", c23446Eg.getAnalyticsSdkBuildType()).put("osVer", c23446Eg.getOsVersion()).put("osApiLev", c23446Eg.getOsApiLevel()).put(C12918ad.f95477p, c23446Eg.getLocale()).put("root", c23446Eg.getDeviceRootStatus()).put("app_debuggable", ((C23746R5) c23446Eg).f163773a).put(CommonUrlParts.APP_FRAMEWORK, c23446Eg.getAppFramework()).put("attribution_id", c23446Eg.f163192s).put("analyticsSdkVersionName", c23446Eg.getAnalyticsSdkVersionName()).put("kitBuildNumber", c23446Eg.getAnalyticsSdkBuildNumber());
        } catch (Throwable unused) {
            jSONObject = new JSONObject();
        }
        String string = jSONObject.toString();
        Long lValueOf3 = Long.valueOf(AbstractC23452Em.m144147a());
        C24244kj c24244kj = AbstractC24218jj.f165113a;
        synchronized (c24244kj) {
            zM145717a = c24244kj.f165207b.m145717a(true);
        }
        ContentValues contentValuesFromModel = c24492u7.fromModel(new C24466t7(lValueOf, enumC23928Yj, string, new C24440s7(lValueOf2, lValueOf3, Boolean.valueOf(zM145717a))));
        if (contentValuesFromModel == null) {
            return;
        }
        this.f163529b.lock();
        try {
            SQLiteDatabase writableDatabase = this.f163530c.getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.insertOrThrow("sessions", null, contentValuesFromModel);
            }
        } catch (Throwable unused2) {
        }
        this.f163529b.unlock();
    }

    /* JADX INFO: renamed from: a */
    public final void m144338a(ContentValues contentValues) {
        synchronized (this.f163532e) {
            this.f163533f.add(contentValues);
        }
        synchronized (this.f163531d) {
            this.f163531d.notifyAll();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m144339a(ContentValues contentValues, String str) {
        Integer asInteger = contentValues.getAsInteger("type");
        if (AbstractC24442s9.f165693d.contains(EnumC23871Wa.m144697a(asInteger != null ? asInteger.intValue() : -1))) {
            C24098f7 model = new C24125g7(null, 1, null).toModel(contentValues);
            PublicLogger publicLogger = this.f163535h.f164850n;
            EnumC23871Wa enumC23871Wa = model.f164777d;
            C24071e7 c24071e7 = model.f164780g;
            publicLogger.info(AbstractC24106ff.m145141a(str, enumC23871Wa, c24071e7.f164651b, c24071e7.f164652c), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m144340a(InterfaceC23678O8 interfaceC23678O8) {
        this.f163537j.add(interfaceC23678O8);
    }

    /* JADX INFO: renamed from: b */
    public final long m144341b() {
        long jQueryRowsCount;
        this.f163528a.lock();
        try {
            SQLiteDatabase readableDatabase = this.f163530c.getReadableDatabase();
            jQueryRowsCount = readableDatabase != null ? DBUtils.queryRowsCount(readableDatabase, "events") : 0L;
        } catch (Throwable unused) {
        }
        this.f163528a.unlock();
        return jQueryRowsCount;
    }

    /* JADX INFO: renamed from: c */
    public final void m144342c() {
        Cursor cursor;
        Cursor cursorRawQuery;
        this.f163528a.lock();
        Cursor cursorRawQuery2 = null;
        try {
            SQLiteDatabase readableDatabase = this.f163530c.getReadableDatabase();
            if (readableDatabase != null) {
                cursorRawQuery = readableDatabase.rawQuery(" SELECT DISTINCT id From sessions order by id asc ", new String[0]);
                try {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("All sessions in db: ");
                    while (cursorRawQuery.moveToNext()) {
                        stringBuffer.append(cursorRawQuery.getString(0));
                        stringBuffer.append(", ");
                    }
                    cursorRawQuery2 = readableDatabase.rawQuery(" SELECT DISTINCT session_id From events order by session_id asc ", new String[0]);
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("All sessions in reports db: ");
                    while (cursorRawQuery2.moveToNext()) {
                        stringBuffer2.append(cursorRawQuery2.getString(0));
                        stringBuffer2.append(", ");
                    }
                } catch (Throwable unused) {
                    cursor = cursorRawQuery2;
                    cursorRawQuery2 = cursorRawQuery;
                    cursorRawQuery = cursorRawQuery2;
                    cursorRawQuery2 = cursor;
                }
            } else {
                cursorRawQuery = null;
            }
        } catch (Throwable unused2) {
            cursor = null;
        }
        this.f163528a.unlock();
        AbstractC24168hn.m145262a(cursorRawQuery);
        AbstractC24168hn.m145262a(cursorRawQuery2);
    }

    /* JADX INFO: renamed from: d */
    public final void m144343d() {
        this.f163531d.start();
    }
}
