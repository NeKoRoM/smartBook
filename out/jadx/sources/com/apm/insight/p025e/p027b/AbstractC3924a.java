package com.apm.insight.p025e.p027b;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.C3915c;
import com.apm.insight.p034l.C3981p;
import com.kursx.smartbook.p211db.model.BaseEntity;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.HashMap;

/* JADX INFO: renamed from: com.apm.insight.e.b.a */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC3924a<T> {

    /* JADX INFO: renamed from: a */
    protected final String f52029a = BaseEntity.f107935ID;

    /* JADX INFO: renamed from: b */
    protected final String f52030b;

    protected AbstractC3924a(String str) {
        this.f52030b = str;
    }

    /* JADX INFO: renamed from: a */
    protected abstract ContentValues mo44550a(T t2);

    /* JADX INFO: renamed from: a */
    protected abstract HashMap<String, String> mo44551a();

    /* JADX INFO: renamed from: a */
    public void m44552a(SQLiteDatabase sQLiteDatabase) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("CREATE TABLE ");
            sb.append(this.f52030b);
            sb.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, ");
            HashMap<String, String> mapMo44551a = mo44551a();
            if (mapMo44551a != null) {
                for (String str : mapMo44551a.keySet()) {
                    sb.append(str);
                    sb.append(" ");
                    sb.append(mapMo44551a.get(str));
                    sb.append(StringUtils.COMMA);
                }
                sb.delete(sb.length() - 1, sb.length());
                sb.append(")");
                sQLiteDatabase.execSQL(sb.toString());
            }
        } catch (Throwable th) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo44553a(SQLiteDatabase sQLiteDatabase, T t2) {
        if (sQLiteDatabase == null || t2 == null) {
            return;
        }
        try {
            sQLiteDatabase.insert(this.f52030b, null, mo44550a(t2));
        } catch (Throwable th) {
            C3981p.m45048b(th);
        }
    }
}
