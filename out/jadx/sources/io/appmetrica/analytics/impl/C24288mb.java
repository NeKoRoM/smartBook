package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import io.appmetrica.analytics.coreutils.internal.parsing.ParseUtils;
import java.io.Closeable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.mb */
/* JADX INFO: loaded from: classes5.dex */
public final class C24288mb implements InterfaceC23440Ea, Closeable {

    /* JADX INFO: renamed from: a */
    public final HashMap f165320a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f165321b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final String f165322c = "preferences";

    /* JADX INFO: renamed from: d */
    public final C24262lb f165323d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f165324e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC24595y6 f165325f;

    public C24288mb(InterfaceC24595y6 interfaceC24595y6) {
        this.f165325f = interfaceC24595y6;
        C24262lb c24262lb = new C24262lb(this, String.format(Locale.US, "IAA-DW-%s", Integer.valueOf(ThreadFactoryC24024cd.m144986a())));
        this.f165323d = c24262lb;
        c24262lb.start();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0055  */
    /* JADX INFO: renamed from: a */
    public static void m145460a(C24288mb c24288mb) {
        SQLiteDatabase sQLiteDatabaseMo144509a;
        Object obj;
        c24288mb.getClass();
        Cursor cursor = null;
        try {
            sQLiteDatabaseMo144509a = c24288mb.f165325f.mo144509a();
            if (sQLiteDatabaseMo144509a != null) {
                try {
                    Cursor cursorQuery = sQLiteDatabaseMo144509a.query(c24288mb.f165322c, new String[]{C14170v8.h.f104159W, "value", "type"}, null, null, null, null, null);
                    while (cursorQuery.moveToNext()) {
                        try {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(C14170v8.h.f104159W));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("value"));
                            int i3 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("type"));
                            if (!TextUtils.isEmpty(string)) {
                                if (i3 != 1) {
                                    if (i3 == 2) {
                                        obj = ParseUtils.parseInt(string2);
                                    } else if (i3 != 3) {
                                        obj = string2;
                                        if (i3 != 4) {
                                            if (i3 != 5) {
                                                obj = null;
                                            } else {
                                                obj = ParseUtils.parseFloat(string2);
                                            }
                                        }
                                    } else {
                                        obj = ParseUtils.parseLong(string2);
                                    }
                                } else if (C13781a.f101796g.equals(string2)) {
                                    obj = Boolean.TRUE;
                                } else if ("false".equals(string2)) {
                                    obj = Boolean.FALSE;
                                } else {
                                    obj = null;
                                }
                                if (obj != null) {
                                    c24288mb.f165320a.put(string, obj);
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    cursor = cursorQuery;
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
            sQLiteDatabaseMo144509a = null;
        }
        AbstractC24168hn.m145262a(cursor);
        c24288mb.f165325f.mo144510a(sQLiteDatabaseMo144509a);
    }

    /* JADX INFO: renamed from: a */
    public static void m145461a(C24288mb c24288mb, HashMap map) {
        SQLiteDatabase sQLiteDatabaseMo144509a;
        c24288mb.getClass();
        int size = map.size();
        ContentValues[] contentValuesArr = new ContentValues[size];
        int i3 = 0;
        for (Map.Entry entry : map.entrySet()) {
            ContentValues contentValues = new ContentValues();
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            contentValues.put(C14170v8.h.f104159W, str);
            if (value == c24288mb) {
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
            sQLiteDatabaseMo144509a = c24288mb.f165325f.mo144509a();
            if (sQLiteDatabaseMo144509a != null) {
                try {
                    sQLiteDatabaseMo144509a.beginTransaction();
                    for (int i4 = 0; i4 < size; i4++) {
                        ContentValues contentValues2 = contentValuesArr[i4];
                        if (contentValues2.getAsString("value") == null) {
                            sQLiteDatabaseMo144509a.delete(c24288mb.f165322c, "key = ?", new String[]{contentValues2.getAsString(C14170v8.h.f104159W)});
                        } else {
                            sQLiteDatabaseMo144509a.insertWithOnConflict(c24288mb.f165322c, null, contentValues2, 5);
                        }
                    }
                    sQLiteDatabaseMo144509a.setTransactionSuccessful();
                } catch (Throwable unused) {
                    sQLiteDatabase = sQLiteDatabaseMo144509a;
                    if (sQLiteDatabase != null) {
                        try {
                            sQLiteDatabase.endTransaction();
                        } catch (Throwable unused2) {
                        }
                    }
                    sQLiteDatabaseMo144509a = sQLiteDatabase;
                }
            }
            if (sQLiteDatabaseMo144509a != null) {
                try {
                    sQLiteDatabaseMo144509a.endTransaction();
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable unused4) {
        }
        c24288mb.f165325f.mo144510a(sQLiteDatabaseMo144509a);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23440Ea
    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceC23440Ea mo144092a(int i3, String str) {
        m145462a(str, Integer.valueOf(i3));
        return this;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23440Ea
    /* JADX INFO: renamed from: a */
    public final InterfaceC23440Ea mo144093a(String str, float f3) {
        m145462a(str, Float.valueOf(f3));
        return this;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23440Ea
    /* JADX INFO: renamed from: a */
    public final InterfaceC23440Ea mo144094a(String str, long j3) {
        m145462a(str, Long.valueOf(j3));
        return this;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23440Ea
    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceC23440Ea mo144095a(String str, String str2) {
        m145462a(str, (Object) str2);
        return this;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23440Ea
    /* JADX INFO: renamed from: a */
    public final InterfaceC23440Ea mo144096a(String str, boolean z2) {
        m145462a(str, Boolean.valueOf(z2));
        return this;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23440Ea
    /* JADX INFO: renamed from: a */
    public final Set mo144097a() {
        HashSet hashSet;
        synchronized (this.f165320a) {
            hashSet = new HashSet(this.f165320a.keySet());
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public final void m145462a(String str, Object obj) {
        synchronized (this.f165320a) {
            m145464c();
            this.f165320a.put(str, obj);
        }
        synchronized (this.f165323d) {
            this.f165321b.put(str, obj);
            this.f165323d.notifyAll();
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23440Ea
    /* JADX INFO: renamed from: a */
    public final boolean mo144098a(String str) {
        boolean zContainsKey;
        synchronized (this.f165320a) {
            m145464c();
            zContainsKey = this.f165320a.containsKey(str);
        }
        return zContainsKey;
    }

    /* JADX INFO: renamed from: b */
    public final Object m145463b(String str) {
        Object obj;
        synchronized (this.f165320a) {
            m145464c();
            obj = this.f165320a.get(str);
        }
        return obj;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23440Ea
    /* JADX INFO: renamed from: b */
    public final void mo144099b() {
        synchronized (this.f165323d) {
            this.f165323d.notifyAll();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m145464c() {
        if (this.f165324e) {
            return;
        }
        try {
            this.f165320a.wait();
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f165323d.isRunning()) {
            this.f165323d.stopRunning();
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23440Ea
    public final boolean getBoolean(String str, boolean z2) {
        Object objM145463b = m145463b(str);
        return objM145463b instanceof Boolean ? ((Boolean) objM145463b).booleanValue() : z2;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23440Ea
    public final int getInt(String str, int i3) {
        Object objM145463b = m145463b(str);
        return objM145463b instanceof Integer ? ((Integer) objM145463b).intValue() : i3;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23440Ea
    public final long getLong(String str, long j3) {
        Object objM145463b = m145463b(str);
        return objM145463b instanceof Long ? ((Long) objM145463b).longValue() : j3;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23440Ea
    public final String getString(String str, String str2) {
        Object objM145463b = m145463b(str);
        return objM145463b instanceof String ? (String) objM145463b : str2;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23440Ea
    public final InterfaceC23440Ea remove(String str) {
        synchronized (this.f165320a) {
            m145464c();
            this.f165320a.remove(str);
        }
        synchronized (this.f165323d) {
            this.f165321b.put(str, this);
            this.f165323d.notifyAll();
        }
        return this;
    }
}
