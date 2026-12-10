package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.io.Closeable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Rb */
/* JADX INFO: loaded from: classes5.dex */
public final class C23752Rb implements InterfaceC24595y6 {

    /* JADX INFO: renamed from: a */
    public final Context f163783a;

    /* JADX INFO: renamed from: b */
    public final String f163784b;

    /* JADX INFO: renamed from: c */
    public final C24140gm f163785c;

    /* JADX INFO: renamed from: d */
    public final C23846V9 f163786d;

    /* JADX INFO: renamed from: e */
    public C23915Y6 f163787e;

    @VisibleForTesting
    public C23752Rb(@NonNull Context context, @NonNull String str, @NonNull C23846V9 c23846v9, @NonNull C24140gm c24140gm) {
        this.f163783a = context;
        this.f163784b = str;
        this.f163786d = c23846v9;
        this.f163785c = c24140gm;
    }

    public C23752Rb(Context context, String str, @NonNull C24140gm c24140gm) {
        this(context, str, new C23846V9(str), c24140gm);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24595y6
    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final synchronized SQLiteDatabase mo144509a() {
        C23915Y6 c23915y6;
        try {
            this.f163786d.m144666a();
            c23915y6 = new C23915Y6(this.f163783a, this.f163784b, this.f163785c, PublicLogger.getAnonymousInstance());
            this.f163787e = c23915y6;
        } catch (Throwable unused) {
            return null;
        }
        return c23915y6.getWritableDatabase();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24595y6
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final synchronized void mo144510a(@Nullable SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Throwable unused) {
            }
        }
        AbstractC24168hn.m145263a((Closeable) this.f163787e);
        this.f163786d.m144667b();
        this.f163787e = null;
    }
}
