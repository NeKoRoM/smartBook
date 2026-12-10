package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.Closeable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w8 */
/* JADX INFO: loaded from: classes7.dex */
public class C21098w8 extends SQLiteOpenHelper implements Closeable {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final String f149123a;

    /* JADX INFO: renamed from: b */
    private final C20066Im f149124b;

    /* JADX INFO: renamed from: c */
    protected final C19952E8 f149125c;

    public C21098w8(Context context, @NonNull String str, C19952E8 c19952e8) {
        this(context, str, c19952e8, AbstractC21193zm.m133544a());
    }

    @VisibleForTesting
    C21098w8(Context context, @NonNull String str, C19952E8 c19952e8, @NonNull C20066Im c20066Im) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, C20202O8.f145803a);
        this.f149125c = c19952e8;
        this.f149123a = str;
        this.f149124b = c20066Im;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    @Nullable
    public SQLiteDatabase getReadableDatabase() {
        try {
            return super.getReadableDatabase();
        } catch (Throwable th) {
            this.f149124b.m133565a(th, "", new Object[0]);
            this.f149124b.m133567b("Could not get readable database %s due to an exception. AppMetrica SDK may behave unexpectedly.", this.f149123a);
            ((C20186Nh) C20211Oh.m130885a()).reportError("db_read_error", th);
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    @Nullable
    public SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (Throwable th) {
            this.f149124b.m133565a(th, "", new Object[0]);
            this.f149124b.m133567b("Could not get writable database %s due to an exception. AppMetrica SDK may behave unexpectedly.", this.f149123a);
            ((C20186Nh) C20211Oh.m130885a()).reportError("db_write_error", th);
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.f149125c.m130207a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        this.f149125c.m130208a(sQLiteDatabase, i3, i4);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
        this.f149125c.m130209b(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        this.f149125c.m130210b(sQLiteDatabase, i3, i4);
    }
}
