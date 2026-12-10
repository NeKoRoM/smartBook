package com.mbridge.msdk.foundation.p252db;

import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C16489af;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.db.a */
/* JADX INFO: loaded from: classes11.dex */
public class C16321a<T> {
    protected AbstractC16328f mHelper;

    public C16321a(AbstractC16328f abstractC16328f) {
        this.mHelper = abstractC16328f;
    }

    protected synchronized SQLiteDatabase getReadableDatabase() {
        try {
        } catch (Exception unused) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            C16489af.m112964a("BaseDao", "getReadableDatabase error");
            return null;
        }
        return this.mHelper.m112187c();
    }

    protected synchronized SQLiteDatabase getWritableDatabase() {
        try {
        } catch (Exception unused) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            C16489af.m112964a("BaseDao", "getWritableDatabase error");
            return null;
        }
        return this.mHelper.m112188d();
    }
}
