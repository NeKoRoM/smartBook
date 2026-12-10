package com.yandex.metrica.impl.p356ob;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.json.C14170v8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.t8 */
/* JADX INFO: loaded from: classes5.dex */
public class C21017t8 {

    /* JADX INFO: renamed from: o */
    private static final HashSet<Integer> f148757o;

    /* JADX INFO: renamed from: a */
    private final ReentrantReadWriteLock f148758a;

    /* JADX INFO: renamed from: b */
    private final Lock f148759b;

    /* JADX INFO: renamed from: c */
    private final Lock f148760c;

    /* JADX INFO: renamed from: d */
    private final C21098w8 f148761d;

    /* JADX INFO: renamed from: e */
    private final a f148762e;

    /* JADX INFO: renamed from: f */
    private final Object f148763f;

    /* JADX INFO: renamed from: g */
    private final List<ContentValues> f148764g;

    /* JADX INFO: renamed from: h */
    private final Context f148765h;

    /* JADX INFO: renamed from: i */
    private final C20635f4 f148766i;

    /* JADX INFO: renamed from: j */
    private final AtomicLong f148767j;

    /* JADX INFO: renamed from: k */
    @NonNull
    private final List<InterfaceC20354Ub> f148768k;

    /* JADX INFO: renamed from: l */
    @NonNull
    private final C20990s8 f148769l;

    /* JADX INFO: renamed from: m */
    private volatile C20517ao<C20386Vi.b, Object> f148770m;

    /* JADX INFO: renamed from: n */
    private final C20545bo<C20386Vi.b, Object> f148771n;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.t8$a */
    private class a extends C21086vn {

        /* JADX INFO: renamed from: b */
        @NonNull
        private final C20635f4 f148772b;

        a(C20635f4 c20635f4) {
            this.f148772b = c20635f4;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList;
            while (mo132901c()) {
                try {
                    synchronized (this) {
                        try {
                            if (C21017t8.m133016a(C21017t8.this)) {
                                wait();
                            }
                            synchronized (C21017t8.this.f148763f) {
                                arrayList = new ArrayList(C21017t8.this.f148764g);
                                C21017t8.this.f148764g.clear();
                            }
                            C21017t8.this.m133031a(arrayList);
                            synchronized (this) {
                                try {
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        arrayList2.add(Integer.valueOf(C21017t8.this.m133009a((ContentValues) it.next())));
                                    }
                                    Iterator it2 = C21017t8.this.f148768k.iterator();
                                    while (it2.hasNext()) {
                                        ((InterfaceC20354Ub) it2.next()).mo131287a(arrayList2);
                                    }
                                    this.f148772b.m132095l().m131479c();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } catch (Throwable unused) {
                    m133296d();
                }
            }
        }
    }

    static {
        HashSet<Integer> hashSet = new HashSet<>();
        f148757o = hashSet;
        hashSet.add(Integer.valueOf(EnumC20767k1.EVENT_TYPE_INIT.m132437b()));
        hashSet.add(Integer.valueOf(EnumC20767k1.EVENT_TYPE_START.m132437b()));
    }

    public C21017t8(@NonNull C20635f4 c20635f4, C21098w8 c21098w8, @NonNull C20990s8 c20990s8) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f148758a = reentrantReadWriteLock;
        this.f148759b = reentrantReadWriteLock.readLock();
        this.f148760c = reentrantReadWriteLock.writeLock();
        this.f148763f = new Object();
        this.f148764g = new ArrayList(3);
        AtomicLong atomicLong = new AtomicLong();
        this.f148767j = atomicLong;
        this.f148768k = new ArrayList();
        this.f148771n = new C20545bo<>();
        this.f148761d = c21098w8;
        this.f148765h = c20635f4.m132090g();
        this.f148766i = c20635f4;
        this.f148769l = c20990s8;
        atomicLong.set(m133020d());
        a aVar = new a(c20635f4);
        this.f148762e = aVar;
        aVar.setName(m133012a(c20635f4));
        m133015a(c20635f4.m132104v());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m133009a(ContentValues contentValues) {
        return contentValues.getAsInteger("type").intValue();
    }

    /* JADX INFO: renamed from: a */
    private int m133010a(SQLiteDatabase sQLiteDatabase) {
        try {
            return this.f148769l.m132913a(sQLiteDatabase, "reports", String.format("%1$s IN (SELECT %1$s FROM %2$s ORDER BY CASE WHEN %3$s IN (%4$s) THEN 2 WHEN %3$s IN (%5$s) THEN 1 ELSE 0 END, %6$s LIMIT (SELECT count() FROM %2$s) / %7$s)", "id", "reports", "type", TextUtils.join(", ", C20069J0.f145440i), TextUtils.join(", ", C20069J0.f145441j), "id", 10), C20990s8.b.DB_OVERFLOW, this.f148766i.m132088e().m131878a(), true).f148616b;
        } catch (Throwable th) {
            ((C20186Nh) C20211Oh.m130885a()).reportError("deleteExcessiveReports exception", th);
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m133012a(InterfaceC20743j4 interfaceC20743j4) {
        return "DatabaseWorker [" + ((C20635f4) interfaceC20743j4).m132088e().mo131880c() + C14170v8.i.f104248e;
    }

    /* JADX INFO: renamed from: a */
    private static String m133013a(String str, Map<String, String> map) {
        StringBuilder sb = new StringBuilder(str);
        for (String str2 : map.keySet()) {
            sb.append(sb.length() > 0 ? " AND " : "");
            sb.append(str2 + " = ? ");
        }
        if (TextUtils.isEmpty(sb.toString())) {
            return null;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private void m133014a(ContentValues contentValues, String str) {
        Integer asInteger = contentValues.getAsInteger("type");
        if (C20069J0.m130579c(asInteger != null ? asInteger.intValue() : -1)) {
            StringBuilder sb = new StringBuilder(str);
            sb.append(": ");
            String asString = contentValues.getAsString("name");
            int i3 = C20196O2.f145794a;
            if (asString == null) {
                asString = "";
            }
            sb.append(asString);
            String asString2 = contentValues.getAsString("value");
            String str2 = asString2 != null ? asString2 : "";
            if (C20069J0.m130581e(m133009a(contentValues)) && !TextUtils.isEmpty(str2)) {
                sb.append(" with value ");
                sb.append(str2);
            }
            this.f148766i.m132100q().m133566b(sb.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m133015a(@NonNull C20262Qi c20262Qi) {
        C20386Vi.a aVar = null;
        C20386Vi.a aVar2 = (!c20262Qi.m131054f().f148681p || c20262Qi.m131042Q() == null) ? null : c20262Qi.m131042Q().f146580b;
        if (c20262Qi.m131054f().f148681p && c20262Qi.m131042Q() != null) {
            aVar = c20262Qi.m131042Q().f146579a;
        }
        EnumMap enumMap = new EnumMap(C20386Vi.b.class);
        enumMap.put(C20386Vi.b.WIFI, aVar2 == null ? new C20573co() : new C20736io(new C20709ho(new C20817lo(), new C20844mo()), new C20191Nm(), aVar2.f146581a, aVar2.f146582b));
        enumMap.put(C20386Vi.b.CELL, aVar == null ? new C20573co() : new C20736io(new C20709ho(new C20466Yn.a(), new C20491Zn()), new C20191Nm(), aVar.f146581a, aVar.f146582b));
        this.f148770m = new C20517ao<>(enumMap);
    }

    /* JADX INFO: renamed from: a */
    static boolean m133016a(C21017t8 c21017t8) {
        boolean zIsEmpty;
        synchronized (c21017t8.f148763f) {
            zIsEmpty = c21017t8.f148764g.isEmpty();
        }
        return zIsEmpty;
    }

    /* JADX INFO: renamed from: a */
    private static String[] m133017a(String[] strArr, Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(strArr));
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX INFO: renamed from: d */
    private long m133020d() {
        long jM132245a;
        this.f148759b.lock();
        try {
            SQLiteDatabase readableDatabase = this.f148761d.getReadableDatabase();
            jM132245a = readableDatabase != null ? C20711i.m132245a(readableDatabase, "reports") : 0L;
        } catch (Throwable unused) {
        }
        this.f148759b.unlock();
        return jM132245a;
    }

    /* JADX INFO: renamed from: a */
    public int m133022a(long j3) {
        int iDelete;
        this.f148760c.lock();
        try {
            int i3 = C20202O8.f145803a;
            SQLiteDatabase writableDatabase = this.f148761d.getWritableDatabase();
            iDelete = writableDatabase != null ? writableDatabase.delete("sessions", C20202O8.e.f145819d, new String[]{String.valueOf(j3)}) : 0;
        } catch (Throwable unused) {
        }
        this.f148760c.unlock();
        return iDelete;
    }

    /* JADX INFO: renamed from: a */
    public long m133023a(@NonNull Set<Integer> set) {
        this.f148759b.lock();
        Cursor cursorRawQuery = null;
        long j3 = 0;
        try {
            SQLiteDatabase readableDatabase = this.f148761d.getReadableDatabase();
            if (readableDatabase != null) {
                StringBuilder sb = new StringBuilder("SELECT count() FROM reports");
                if (!set.isEmpty()) {
                    sb.append(" WHERE ");
                }
                int i3 = 0;
                for (Integer num : set) {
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
        C20345U2.m131413a(cursorRawQuery);
        this.f148759b.unlock();
        return j3;
    }

    /* JADX INFO: renamed from: a */
    public ContentValues m133024a(long j3, EnumC21177z6 enumC21177z6) {
        ContentValues contentValues = new ContentValues();
        this.f148759b.lock();
        Cursor cursorRawQuery = null;
        try {
            SQLiteDatabase readableDatabase = this.f148761d.getReadableDatabase();
            if (readableDatabase != null) {
                cursorRawQuery = readableDatabase.rawQuery(String.format(Locale.US, "SELECT report_request_parameters FROM sessions WHERE id = %s AND type = %s ORDER BY id DESC LIMIT 1", Long.valueOf(j3), Integer.valueOf(enumC21177z6.m133524a())), null);
                if (cursorRawQuery.moveToNext()) {
                    ContentValues contentValues2 = new ContentValues();
                    DatabaseUtils.cursorRowToContentValues(cursorRawQuery, contentValues2);
                    contentValues = contentValues2;
                }
            }
            C20345U2.m131413a(cursorRawQuery);
            this.f148759b.unlock();
        } catch (Throwable unused) {
            C20345U2.m131413a(cursorRawQuery);
            this.f148759b.unlock();
        }
        return contentValues;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public Cursor m133025a(Map<String, String> map) {
        Cursor cursorQuery;
        this.f148759b.lock();
        try {
            SQLiteDatabase readableDatabase = this.f148761d.getReadableDatabase();
            cursorQuery = readableDatabase != null ? readableDatabase.query("sessions", null, m133013a("id >= ?", map), m133017a(new String[]{Long.toString(0L)}, map), null, null, "id ASC", null) : null;
        } catch (Throwable unused) {
        }
        this.f148759b.unlock();
        return cursorQuery;
    }

    /* JADX INFO: renamed from: a */
    public void m133026a() {
        SQLiteDatabase writableDatabase;
        try {
            this.f148760c.lock();
            if (this.f148767j.get() > this.f148766i.m132096m().m132323K() && (writableDatabase = this.f148761d.getWritableDatabase()) != null) {
                this.f148767j.addAndGet(-m133010a(writableDatabase));
            }
        } catch (Throwable unused) {
        }
        this.f148760c.unlock();
    }

    /* JADX INFO: renamed from: a */
    public void m133027a(long j3, int i3, int i4, boolean z2) throws SQLiteException {
        List<ContentValues> list;
        if (i4 <= 0) {
            return;
        }
        this.f148760c.lock();
        try {
            String str = String.format(Locale.US, "%1$s = %2$s AND %3$s = %4$s AND %5$s <= (SELECT %5$s FROM %6$s WHERE %1$s = %2$s AND %3$s = %4$s ORDER BY %5$s ASC LIMIT %7$s, 1)", "session_id", Long.toString(j3), "session_type", Integer.toString(i3), "id", "reports", Integer.toString(i4 - 1));
            SQLiteDatabase writableDatabase = this.f148761d.getWritableDatabase();
            if (writableDatabase != null) {
                C20990s8.a aVarM132913a = this.f148769l.m132913a(writableDatabase, "reports", str, C20990s8.b.BAD_REQUEST, this.f148766i.m132088e().m131878a(), z2);
                if (aVarM132913a.f148615a != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<ContentValues> it = aVarM132913a.f148615a.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(m133009a(it.next())));
                    }
                    Iterator<InterfaceC20354Ub> it2 = this.f148768k.iterator();
                    while (it2.hasNext()) {
                        it2.next().mo131289b(arrayList);
                    }
                }
                if (this.f148766i.m132100q().m133570c() && (list = aVarM132913a.f148615a) != null) {
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        m133014a(list.get(i5), "Event removed from db");
                    }
                }
                this.f148767j.addAndGet(-aVarM132913a.f148616b);
            }
        } catch (Throwable unused) {
        }
        this.f148760c.unlock();
    }

    /* JADX INFO: renamed from: a */
    public void m133028a(long j3, EnumC21177z6 enumC21177z6, long j4) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Long.valueOf(j3));
        contentValues.put("start_time", Long.valueOf(j4));
        contentValues.put("server_time_offset", Long.valueOf(C20141Lm.m130726c().mo130527a()));
        contentValues.put("obtained_before_first_sync", Boolean.valueOf(C20141Lm.m130726c().m130730e()));
        contentValues.put("type", Integer.valueOf(enumC21177z6.m133524a()));
        new C20928q0(this.f148765h).m132788a(this.f148766i.m132096m()).m132787a(contentValues).m132789a();
        this.f148760c.lock();
        try {
            SQLiteDatabase writableDatabase = this.f148761d.getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.insertOrThrow("sessions", null, contentValues);
            }
        } catch (Throwable unused) {
        }
        this.f148760c.unlock();
    }

    /* JADX INFO: renamed from: a */
    public void m133029a(@NonNull InterfaceC20354Ub interfaceC20354Ub) {
        this.f148768k.add(interfaceC20354Ub);
    }

    /* JADX INFO: renamed from: a */
    public void m133030a(@NonNull C20762jn c20762jn, int i3, @NonNull C21096w6 c21096w6, @NonNull C19843A.a aVar, @NonNull C20716i4 c20716i4) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("number", Long.valueOf(c21096w6.m133315a()));
        contentValues.put("global_number", Integer.valueOf(C20069J0.m130580d(i3) ? c20716i4.m132265a() : 0));
        contentValues.put("number_of_type", Integer.valueOf(c20716i4.m132266a(i3)));
        contentValues.put("time", Long.valueOf(c21096w6.m133318b()));
        contentValues.put("session_id", Long.valueOf(c21096w6.m133320c()));
        contentValues.put("session_type", Integer.valueOf(c21096w6.m133322d().m133524a()));
        new C20928q0(this.f148765h).m132788a(this.f148766i.m132096m()).m132787a(contentValues).m132790a(c20762jn, aVar, f148757o.contains(Integer.valueOf(i3)) ? this.f148771n : this.f148770m);
        synchronized (this.f148763f) {
            this.f148764g.add(contentValues);
        }
        synchronized (this.f148762e) {
            this.f148762e.notifyAll();
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    void m133031a(List<ContentValues> list) {
        SQLiteDatabase writableDatabase;
        if (list.isEmpty()) {
            return;
        }
        this.f148760c.lock();
        SQLiteDatabase sQLiteDatabase = null;
        try {
            writableDatabase = this.f148761d.getWritableDatabase();
            if (writableDatabase != null) {
                try {
                    writableDatabase.beginTransaction();
                    for (ContentValues contentValues : list) {
                        writableDatabase.insertOrThrow("reports", null, contentValues);
                        this.f148767j.incrementAndGet();
                        m133014a(contentValues, "Event saved to db");
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f148767j.get();
                } catch (Throwable unused) {
                    sQLiteDatabase = writableDatabase;
                    writableDatabase = sQLiteDatabase;
                }
            }
        } catch (Throwable unused2) {
        }
        C20345U2.m131414a(writableDatabase);
        this.f148760c.unlock();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public Cursor m133032b(long j3, @NonNull EnumC21177z6 enumC21177z6) throws SQLiteException {
        Cursor cursorQuery;
        this.f148759b.lock();
        try {
            SQLiteDatabase readableDatabase = this.f148761d.getReadableDatabase();
            cursorQuery = readableDatabase != null ? readableDatabase.query("reports", null, "session_id = ? AND session_type = ?", new String[]{Long.toString(j3), Integer.toString(enumC21177z6.m133524a())}, null, null, "number ASC", null) : null;
        } catch (Throwable unused) {
        }
        this.f148759b.unlock();
        return cursorQuery;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public List<ContentValues> m133033b() {
        ArrayList arrayList = new ArrayList();
        this.f148759b.lock();
        Cursor cursorRawQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f148761d.getReadableDatabase();
                if (readableDatabase != null) {
                    cursorRawQuery = readableDatabase.rawQuery(C20202O8.e.f145818c, null);
                    while (cursorRawQuery.moveToNext()) {
                        ContentValues contentValues = new ContentValues();
                        DatabaseUtils.cursorRowToContentValues(cursorRawQuery, contentValues);
                        arrayList.add(contentValues);
                    }
                }
                C20345U2.m131413a(cursorRawQuery);
                this.f148759b.unlock();
            } finally {
                C20345U2.m131413a(cursorRawQuery);
                this.f148759b.unlock();
            }
        } catch (Throwable unused) {
            arrayList = new ArrayList();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public void m133034b(@NonNull C20262Qi c20262Qi) {
        m133015a(c20262Qi);
    }

    /* JADX INFO: renamed from: c */
    public long m133035c() {
        this.f148759b.lock();
        try {
            return this.f148767j.get();
        } finally {
            this.f148759b.unlock();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m133036e() {
        this.f148762e.start();
    }
}
