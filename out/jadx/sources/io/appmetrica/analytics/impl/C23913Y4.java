package io.appmetrica.analytics.impl;

import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.p386db.DatabaseScript;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Y4 */
/* JADX INFO: loaded from: classes7.dex */
public final class C23913Y4 extends DatabaseScript {

    /* JADX INFO: renamed from: a */
    public final C23889X4 f164188a = new C23889X4();

    /* JADX INFO: renamed from: b */
    public final C23865W4 f164189b = new C23865W4();

    @Override // io.appmetrica.analytics.coreapi.internal.p386db.DatabaseScript
    public final void runScript(@NotNull SQLiteDatabase sQLiteDatabase) {
        this.f164188a.runScript(sQLiteDatabase);
        this.f164189b.runScript(sQLiteDatabase);
    }
}
