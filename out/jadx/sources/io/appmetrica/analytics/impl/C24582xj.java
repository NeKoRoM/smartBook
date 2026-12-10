package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import io.appmetrica.analytics.coreutils.internal.p389io.CloseableUtilsKt;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.xj */
/* JADX INFO: loaded from: classes7.dex */
public final class C24582xj implements InterfaceC24471tc {

    /* JADX INFO: renamed from: a */
    public final C24456sn f165967a;

    /* JADX INFO: renamed from: b */
    public final String f165968b = "startup_state";

    /* JADX INFO: renamed from: c */
    public final AESEncrypter f165969c;

    public C24582xj(@NotNull C24456sn c24456sn) {
        this.f165967a = c24456sn;
        C23956a c23956a = new C23956a(C24235ka.m145367h().m145374e());
        this.f165969c = new AESEncrypter(AESEncrypter.DEFAULT_ALGORITHM, c23956a.m144848b(), c23956a.m144847a());
    }

    /* JADX INFO: renamed from: a */
    public static void m145962a(C24456sn c24456sn, C24220jl c24220jl, C24496ub c24496ub) {
        String strOptStringOrNull;
        synchronized (c24456sn) {
            strOptStringOrNull = JsonUtils.optStringOrNull(c24456sn.f165723a.m145906a(), "device_id");
        }
        if (TextUtils.isEmpty(strOptStringOrNull)) {
            if (!TextUtils.isEmpty(c24496ub.f165825d)) {
                c24456sn.m145814a(c24496ub.f165825d);
            }
            if (!TextUtils.isEmpty(c24496ub.f165826e)) {
                c24456sn.m145816b(c24496ub.f165826e);
            }
            if (TextUtils.isEmpty(c24496ub.f165822a)) {
                return;
            }
            c24220jl.f165121a = c24496ub.f165822a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0047 A[Catch: all -> 0x004c, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x004c, blocks: (B:5:0x001b, B:7:0x0022, B:9:0x0028, B:13:0x0047), top: B:21:0x001b }] */
    /* JADX INFO: renamed from: a */
    public final C24496ub m145963a(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery;
        try {
            cursorQuery = sQLiteDatabase.query("binary_data", new String[]{"value"}, "data_key = ?", new String[]{this.f165968b}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() == 1 && cursorQuery.moveToFirst()) {
                        C24496ub c24496ub = (C24496ub) MessageNano.mergeFrom(new C24496ub(), this.f165969c.decrypt(cursorQuery.getBlob(cursorQuery.getColumnIndexOrThrow("value"))));
                        CloseableUtilsKt.closeSafely(cursorQuery);
                        return c24496ub;
                    }
                    if (cursorQuery != null) {
                        cursorQuery.getCount();
                    }
                } catch (Throwable unused) {
                }
            } else if (cursorQuery != null) {
                cursorQuery.getCount();
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        CloseableUtilsKt.closeSafely(cursorQuery);
        return null;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24471tc
    /* JADX INFO: renamed from: a */
    public final void mo145833a(@NotNull Context context) {
        SQLiteDatabase readableDatabase = C23939Z6.m144815a(context).m144826h().getReadableDatabase();
        if (readableDatabase != null) {
            try {
                C24496ub c24496ubM145963a = m145963a(readableDatabase);
                C24220jl c24220jl = new C24220jl(new C24619z4(new C24567x4()));
                if (c24496ubM145963a != null) {
                    m145962a(this.f165967a, c24220jl, c24496ubM145963a);
                    c24220jl.f165136p = c24496ubM145963a.f165824c;
                    c24220jl.f165138r = c24496ubM145963a.f165823b;
                }
                C24246kl c24246kl = new C24246kl(c24220jl);
                AbstractC23786Sl abstractC23786SlM144537a = C23762Rl.m144537a(C24246kl.class);
                abstractC23786SlM144537a.mo144352a(context, abstractC23786SlM144537a.mo144354d(context)).save(c24246kl);
            } catch (Throwable unused) {
            }
        }
    }
}
