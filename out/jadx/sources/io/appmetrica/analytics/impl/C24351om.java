package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.om */
/* JADX INFO: loaded from: classes5.dex */
public final class C24351om implements TempCacheStorage {

    /* JADX INFO: renamed from: a */
    public final InterfaceC24595y6 f165494a;

    /* JADX INFO: renamed from: b */
    public final String f165495b;

    /* JADX INFO: renamed from: c */
    public final SystemTimeProvider f165496c = new SystemTimeProvider();

    public C24351om(@NotNull InterfaceC24595y6 interfaceC24595y6, @NotNull String str) {
        this.f165494a = interfaceC24595y6;
        this.f165495b = str;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<TempCacheStorage.Entry> get(@NotNull String str, int i3) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseMo144509a;
        C24403qm c24403qm;
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase sQLiteDatabase = null;
        Cursor cursor = null;
        try {
            sQLiteDatabaseMo144509a = this.f165494a.mo144509a();
            if (sQLiteDatabaseMo144509a != null) {
                try {
                    cursorQuery = sQLiteDatabaseMo144509a.query(false, this.f165495b, null, "scope=?", new String[]{str}, null, null, "id", String.valueOf(i3));
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            try {
                                try {
                                    c24403qm = new C24403qm(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("id")), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("scope")), cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("timestamp")), cursorQuery.getBlob(cursorQuery.getColumnIndexOrThrow("data")));
                                } catch (Throwable unused) {
                                    c24403qm = null;
                                }
                                if (c24403qm != null) {
                                    arrayList.add(c24403qm);
                                }
                            } catch (Throwable unused2) {
                                sQLiteDatabase = sQLiteDatabaseMo144509a;
                                sQLiteDatabaseMo144509a = sQLiteDatabase;
                            }
                        }
                    }
                } catch (Throwable unused3) {
                    cursorQuery = null;
                }
                cursor = cursorQuery;
            }
        } catch (Throwable unused4) {
            cursorQuery = null;
        }
        AbstractC24168hn.m145262a(cursor);
        this.f165494a.mo144510a(sQLiteDatabaseMo144509a);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m145643a(String str, String[] strArr) {
        SQLiteDatabase sQLiteDatabaseMo144509a;
        try {
            sQLiteDatabaseMo144509a = this.f165494a.mo144509a();
            if (sQLiteDatabaseMo144509a != null) {
                try {
                    sQLiteDatabaseMo144509a.delete(this.f165495b, str, strArr);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
            sQLiteDatabaseMo144509a = null;
        }
        this.f165494a.mo144510a(sQLiteDatabaseMo144509a);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage
    @Nullable
    public final TempCacheStorage.Entry get(@NotNull String str) {
        return (TempCacheStorage.Entry) CollectionsKt.m151152w0(get(str, 1));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage
    public final long put(@NotNull String str, long j3, @NotNull byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseMo144509a;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabaseMo144509a = this.f165494a.mo144509a();
            if (sQLiteDatabaseMo144509a != null) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("scope", str);
                    contentValues.put("timestamp", Long.valueOf(j3));
                    contentValues.put("data", bArr);
                    long jInsertOrThrow = sQLiteDatabaseMo144509a.insertOrThrow(this.f165495b, null, contentValues);
                    this.f165494a.mo144510a(sQLiteDatabaseMo144509a);
                    return jInsertOrThrow;
                } catch (Throwable unused) {
                    sQLiteDatabase = sQLiteDatabaseMo144509a;
                    sQLiteDatabaseMo144509a = sQLiteDatabase;
                    this.f165494a.mo144510a(sQLiteDatabaseMo144509a);
                    return -1L;
                }
            }
        } catch (Throwable unused2) {
        }
        this.f165494a.mo144510a(sQLiteDatabaseMo144509a);
        return -1L;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage
    public final void remove(long j3) {
        m145643a("id=?", new String[]{String.valueOf(j3)});
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage
    public final void removeOlderThan(@NotNull String str, long j3) {
        m145643a("scope=? AND timestamp<?", new String[]{str, String.valueOf(this.f165496c.currentTimeMillis() - j3)});
    }
}
