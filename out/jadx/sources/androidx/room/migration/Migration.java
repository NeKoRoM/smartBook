package androidx.room.migration;

import androidx.sqlite.p010db.SupportSQLiteDatabase;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Migration {

    /* JADX INFO: renamed from: a */
    public final int f47318a;

    /* JADX INFO: renamed from: b */
    public final int f47319b;

    public Migration(int i3, int i4) {
        this.f47318a = i3;
        this.f47319b = i4;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo40620a(SupportSQLiteDatabase supportSQLiteDatabase);
}
