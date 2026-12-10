package com.apm.insight.p025e.p027b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.apm.insight.p025e.p026a.C3922a;
import com.apm.insight.p034l.C3981p;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;

/* JADX INFO: renamed from: com.apm.insight.e.b.b */
/* JADX INFO: loaded from: classes4.dex */
public class C3925b extends AbstractC3924a<C3922a> {
    public C3925b() {
        super("duplicatelog");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.apm.insight.p025e.p027b.AbstractC3924a
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public ContentValues mo44550a(C3922a c3922a) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("path", c3922a.f52027a);
        contentValues.put("insert_time", Long.valueOf(c3922a.f52028b));
        return contentValues;
    }

    @Override // com.apm.insight.p025e.p027b.AbstractC3924a
    /* JADX INFO: renamed from: a */
    protected HashMap<String, String> mo44551a() {
        HashMap<String, String> map = new HashMap<>();
        map.put("path", "TEXT");
        map.put("insert_time", "INTEGER");
        map.put(IronSourceConstants.EVENTS_EXT1, "TEXT");
        map.put("ext2", "TEXT");
        return map;
    }

    @Override // com.apm.insight.p025e.p027b.AbstractC3924a
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo44553a(SQLiteDatabase sQLiteDatabase, C3922a c3922a) {
        if (c3922a == null || m44554a(sQLiteDatabase, c3922a.f52027a)) {
            return;
        }
        super.mo44553a(sQLiteDatabase, c3922a);
        try {
            sQLiteDatabase.execSQL("delete from " + this.f52030b + " where " + BaseEntity.f107935ID + " in (select " + BaseEntity.f107935ID + " from " + this.f52030b + " order by insert_time desc limit 1000 offset " + UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE + ")");
        } catch (Exception e3) {
            C3981p.m45048b((Throwable) e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m44554a(SQLiteDatabase sQLiteDatabase, String str) {
        int count;
        if (sQLiteDatabase == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Cursor cursorQuery = sQLiteDatabase.query(this.f52030b, null, "path=?", new String[]{str}, null, null, null);
            count = cursorQuery.getCount();
            try {
                cursorQuery.close();
            } catch (Throwable th) {
                th = th;
                C3981p.m45048b(th);
            }
        } catch (Throwable th2) {
            th = th2;
            count = 0;
        }
        return count > 0;
    }
}
