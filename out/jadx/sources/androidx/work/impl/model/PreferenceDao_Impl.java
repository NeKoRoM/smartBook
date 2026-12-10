package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.sqlite.p010db.SupportSQLiteStatement;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class PreferenceDao_Impl implements PreferenceDao {

    /* JADX INFO: renamed from: a */
    private final RoomDatabase f49150a;

    /* JADX INFO: renamed from: b */
    private final EntityInsertionAdapter f49151b;

    /* JADX INFO: renamed from: androidx.work.impl.model.PreferenceDao_Impl$2 */
    /* JADX INFO: loaded from: classes4.dex */
    class CallableC36502 implements Callable<Long> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RoomSQLiteQuery f49153b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ PreferenceDao_Impl f49154c;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() {
            Long lValueOf = null;
            Cursor cursorM40627b = DBUtil.m40627b(this.f49154c.f49150a, this.f49153b, false, null);
            try {
                if (cursorM40627b.moveToFirst() && !cursorM40627b.isNull(0)) {
                    lValueOf = Long.valueOf(cursorM40627b.getLong(0));
                }
                return lValueOf;
            } finally {
                cursorM40627b.close();
            }
        }

        protected void finalize() {
            this.f49153b.release();
        }
    }

    public PreferenceDao_Impl(RoomDatabase roomDatabase) {
        this.f49150a = roomDatabase;
        this.f49151b = new EntityInsertionAdapter<Preference>(roomDatabase) { // from class: androidx.work.impl.model.PreferenceDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public void mo40404i(SupportSQLiteStatement supportSQLiteStatement, Preference preference) {
                if (preference.getKey() == null) {
                    supportSQLiteStatement.mo40382C0(1);
                } else {
                    supportSQLiteStatement.mo40386f(1, preference.getKey());
                }
                if (preference.getValue() == null) {
                    supportSQLiteStatement.mo40382C0(2);
                } else {
                    supportSQLiteStatement.mo40388u0(2, preference.getValue().longValue());
                }
            }
        };
    }

    /* JADX INFO: renamed from: d */
    public static List m42300d() {
        return Collections.emptyList();
    }

    @Override // androidx.work.impl.model.PreferenceDao
    /* JADX INFO: renamed from: a */
    public void mo42297a(Preference preference) {
        this.f49150a.m40519d();
        this.f49150a.m40520e();
        try {
            this.f49151b.m40405j(preference);
            this.f49150a.m40517D();
        } finally {
            this.f49150a.m40524i();
        }
    }

    @Override // androidx.work.impl.model.PreferenceDao
    /* JADX INFO: renamed from: b */
    public Long mo42298b(String str) {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            roomSQLiteQueryM40586a.mo40382C0(1);
        } else {
            roomSQLiteQueryM40586a.mo40386f(1, str);
        }
        this.f49150a.m40519d();
        Long lValueOf = null;
        Cursor cursorM40627b = DBUtil.m40627b(this.f49150a, roomSQLiteQueryM40586a, false, null);
        try {
            if (cursorM40627b.moveToFirst() && !cursorM40627b.isNull(0)) {
                lValueOf = Long.valueOf(cursorM40627b.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
        }
    }
}
