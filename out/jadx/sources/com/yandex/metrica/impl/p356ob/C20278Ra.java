package com.yandex.metrica.impl.p356ob;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import java.io.Closeable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ra */
/* JADX INFO: loaded from: classes5.dex */
class C20278Ra implements InterfaceC21179z8, Closeable {

    /* JADX INFO: renamed from: a */
    private final Map<String, Object> f146073a;

    /* JADX INFO: renamed from: b */
    private final Map<String, Object> f146074b;

    /* JADX INFO: renamed from: c */
    private final String f146075c;

    /* JADX INFO: renamed from: d */
    private final a f146076d;

    /* JADX INFO: renamed from: e */
    private volatile boolean f146077e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC20127L8 f146078f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ra$a */
    private class a extends C21086vn {
        public a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            HashMap map;
            synchronized (C20278Ra.this.f146073a) {
                C20278Ra.m131152b(C20278Ra.this);
                C20278Ra.this.f146077e = true;
                C20278Ra.this.f146073a.notifyAll();
            }
            while (mo132901c()) {
                synchronized (this) {
                    if (C20278Ra.this.f146074b.size() == 0) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                        }
                    }
                    map = new HashMap(C20278Ra.this.f146074b);
                    C20278Ra.this.f146074b.clear();
                }
                if (map.size() > 0) {
                    C20278Ra.m131150a(C20278Ra.this, map);
                    map.clear();
                }
            }
        }
    }

    public C20278Ra(C21098w8 c21098w8, String str) {
        this(str, new C20177N8(c21098w8));
    }

    protected C20278Ra(String str, InterfaceC20127L8 interfaceC20127L8) {
        this.f146073a = new HashMap();
        this.f146074b = new HashMap();
        this.f146078f = interfaceC20127L8;
        this.f146075c = str;
        a aVar = new a(String.format(Locale.US, "YMM-DW-%s", Integer.valueOf(ThreadFactoryC21113wn.m133350c())));
        this.f146076d = aVar;
        aVar.start();
    }

    /* JADX INFO: renamed from: a */
    static void m131150a(C20278Ra c20278Ra, Map map) {
        SQLiteDatabase sQLiteDatabaseMo130687a;
        c20278Ra.getClass();
        int size = map.size();
        ContentValues[] contentValuesArr = new ContentValues[size];
        int i3 = 0;
        for (Map.Entry entry : map.entrySet()) {
            ContentValues contentValues = new ContentValues();
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            contentValues.put(C14170v8.h.f104159W, str);
            if (value == c20278Ra) {
                contentValues.putNull("value");
            } else if (value instanceof String) {
                contentValues.put("value", (String) value);
                contentValues.put("type", (Integer) 4);
            } else if (value instanceof Long) {
                contentValues.put("value", (Long) value);
                contentValues.put("type", (Integer) 3);
            } else if (value instanceof Integer) {
                contentValues.put("value", (Integer) value);
                contentValues.put("type", (Integer) 2);
            } else if (value instanceof Boolean) {
                contentValues.put("value", String.valueOf(((Boolean) value).booleanValue()));
                contentValues.put("type", (Integer) 1);
            } else if (value instanceof Float) {
                contentValues.put("value", (Float) value);
                contentValues.put("type", (Integer) 5);
            }
            contentValuesArr[i3] = contentValues;
            i3++;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabaseMo130687a = c20278Ra.f146078f.mo130687a();
            if (sQLiteDatabaseMo130687a != null) {
                try {
                    sQLiteDatabaseMo130687a.beginTransaction();
                    for (int i4 = 0; i4 < size; i4++) {
                        ContentValues contentValues2 = contentValuesArr[i4];
                        if (contentValues2.getAsString("value") == null) {
                            sQLiteDatabaseMo130687a.delete(c20278Ra.f146075c, "key = ?", new String[]{contentValues2.getAsString(C14170v8.h.f104159W)});
                        } else {
                            sQLiteDatabaseMo130687a.insertWithOnConflict(c20278Ra.f146075c, null, contentValues2, 5);
                        }
                    }
                    sQLiteDatabaseMo130687a.setTransactionSuccessful();
                } catch (Throwable unused) {
                    sQLiteDatabase = sQLiteDatabaseMo130687a;
                    sQLiteDatabaseMo130687a = sQLiteDatabase;
                }
            }
        } catch (Throwable unused2) {
        }
        C20345U2.m131414a(sQLiteDatabaseMo130687a);
        c20278Ra.f146078f.mo130688a(sQLiteDatabaseMo130687a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0089  */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: b */
    static void m131152b(C20278Ra c20278Ra) {
        SQLiteDatabase sQLiteDatabaseMo130687a;
        Object objValueOf;
        c20278Ra.getClass();
        Cursor cursor = null;
        try {
            sQLiteDatabaseMo130687a = c20278Ra.f146078f.mo130687a();
            if (sQLiteDatabaseMo130687a != null) {
                try {
                    Cursor cursorQuery = sQLiteDatabaseMo130687a.query(c20278Ra.f146075c, new String[]{C14170v8.h.f104159W, "value", "type"}, null, null, null, null, null);
                    while (cursorQuery.moveToNext()) {
                        try {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(C14170v8.h.f104159W));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("value"));
                            int i3 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("type"));
                            if (!TextUtils.isEmpty(string)) {
                                if (i3 != 1) {
                                    if (i3 == 2) {
                                        objValueOf = Integer.valueOf(Integer.parseInt(string2));
                                    } else if (i3 != 3) {
                                        objValueOf = string2;
                                        if (i3 != 4) {
                                            if (i3 != 5) {
                                                objValueOf = null;
                                            } else {
                                                try {
                                                    objValueOf = Float.valueOf(Float.parseFloat(string2));
                                                } catch (NumberFormatException unused) {
                                                    objValueOf = null;
                                                }
                                            }
                                        }
                                    } else {
                                        objValueOf = Long.valueOf(Long.parseLong(string2));
                                    }
                                } else if (C13781a.f101796g.equals(string2)) {
                                    objValueOf = Boolean.TRUE;
                                } else if ("false".equals(string2)) {
                                    objValueOf = Boolean.FALSE;
                                } else {
                                    objValueOf = null;
                                }
                                if (objValueOf != null) {
                                    c20278Ra.f146073a.put(string, objValueOf);
                                }
                            }
                        } catch (Throwable unused2) {
                        }
                    }
                    cursor = cursorQuery;
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable unused4) {
            sQLiteDatabaseMo130687a = null;
        }
        C20345U2.m131413a(cursor);
        c20278Ra.f146078f.mo130688a(sQLiteDatabaseMo130687a);
    }

    /* JADX INFO: renamed from: c */
    private Object m131153c(String str) {
        Object obj;
        synchronized (this.f146073a) {
            m131155c();
            obj = this.f146073a.get(str);
        }
        return obj;
    }

    /* JADX INFO: renamed from: c */
    private void m131155c() {
        if (this.f146077e) {
            return;
        }
        try {
            this.f146073a.wait();
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: a */
    public int mo131156a(String str, int i3) {
        Object objM131153c = m131153c(str);
        return objM131153c instanceof Integer ? ((Integer) objM131153c).intValue() : i3;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: a */
    public long mo131157a(String str, long j3) {
        Object objM131153c = m131153c(str);
        return objM131153c instanceof Long ? ((Long) objM131153c).longValue() : j3;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: a */
    public synchronized InterfaceC21179z8 mo131158a(String str, String str2) {
        m131161a(str, (Object) str2);
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: a */
    public InterfaceC21179z8 mo131159a(String str, boolean z2) {
        m131161a(str, Boolean.valueOf(z2));
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    @NonNull
    /* JADX INFO: renamed from: a */
    public Set<String> mo131160a() {
        HashSet hashSet;
        synchronized (this.f146073a) {
            hashSet = new HashSet(this.f146073a.keySet());
        }
        return hashSet;
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    void m131161a(String str, Object obj) {
        synchronized (this.f146073a) {
            m131155c();
            this.f146073a.put(str, obj);
        }
        synchronized (this.f146076d) {
            this.f146074b.put(str, obj);
            this.f146076d.notifyAll();
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: a */
    public boolean mo131162a(@NonNull String str) {
        boolean zContainsKey;
        synchronized (this.f146073a) {
            m131155c();
            zContainsKey = this.f146073a.containsKey(str);
        }
        return zContainsKey;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: b */
    public InterfaceC21179z8 mo131163b(String str) {
        synchronized (this.f146073a) {
            m131155c();
            this.f146073a.remove(str);
        }
        synchronized (this.f146076d) {
            this.f146074b.put(str, this);
            this.f146076d.notifyAll();
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: b */
    public synchronized InterfaceC21179z8 mo131164b(String str, int i3) {
        m131161a(str, Integer.valueOf(i3));
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: b */
    public InterfaceC21179z8 mo131165b(String str, long j3) {
        m131161a(str, Long.valueOf(j3));
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    @Nullable
    /* JADX INFO: renamed from: b */
    public String mo131166b(String str, String str2) {
        Object objM131153c = m131153c(str);
        return objM131153c instanceof String ? (String) objM131153c : str2;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: b */
    public void mo131167b() {
        synchronized (this.f146076d) {
            this.f146076d.notifyAll();
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21179z8
    /* JADX INFO: renamed from: b */
    public boolean mo131168b(String str, boolean z2) {
        Object objM131153c = m131153c(str);
        return objM131153c instanceof Boolean ? ((Boolean) objM131153c).booleanValue() : z2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @VisibleForTesting
    public void close() {
        if (this.f146076d.mo132901c()) {
            this.f146076d.m133296d();
        }
    }
}
