package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p010db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class SystemIdInfoDao_Impl implements SystemIdInfoDao {

    /* JADX INFO: renamed from: a */
    private final RoomDatabase f49163a;

    /* JADX INFO: renamed from: b */
    private final EntityInsertionAdapter f49164b;

    /* JADX INFO: renamed from: c */
    private final SharedSQLiteStatement f49165c;

    /* JADX INFO: renamed from: d */
    private final SharedSQLiteStatement f49166d;

    public SystemIdInfoDao_Impl(RoomDatabase roomDatabase) {
        this.f49163a = roomDatabase;
        this.f49164b = new EntityInsertionAdapter<SystemIdInfo>(roomDatabase) { // from class: androidx.work.impl.model.SystemIdInfoDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public void mo40404i(SupportSQLiteStatement supportSQLiteStatement, SystemIdInfo systemIdInfo) {
                String str = systemIdInfo.workSpecId;
                if (str == null) {
                    supportSQLiteStatement.mo40382C0(1);
                } else {
                    supportSQLiteStatement.mo40386f(1, str);
                }
                supportSQLiteStatement.mo40388u0(2, systemIdInfo.getGeneration());
                supportSQLiteStatement.mo40388u0(3, systemIdInfo.systemId);
            }
        };
        this.f49165c = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.SystemIdInfoDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
            }
        };
        this.f49166d = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.SystemIdInfoDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "DELETE FROM SystemIdInfo where work_spec_id=?";
            }
        };
    }

    /* JADX INFO: renamed from: h */
    public static List m42322h() {
        return Collections.emptyList();
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    /* JADX INFO: renamed from: a */
    public SystemIdInfo mo42313a(String str, int i3) {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", 2);
        if (str == null) {
            roomSQLiteQueryM40586a.mo40382C0(1);
        } else {
            roomSQLiteQueryM40586a.mo40386f(1, str);
        }
        roomSQLiteQueryM40586a.mo40388u0(2, i3);
        this.f49163a.m40519d();
        SystemIdInfo systemIdInfo = null;
        String string = null;
        Cursor cursorM40627b = DBUtil.m40627b(this.f49163a, roomSQLiteQueryM40586a, false, null);
        try {
            int iM40625e = CursorUtil.m40625e(cursorM40627b, "work_spec_id");
            int iM40625e2 = CursorUtil.m40625e(cursorM40627b, "generation");
            int iM40625e3 = CursorUtil.m40625e(cursorM40627b, "system_id");
            if (cursorM40627b.moveToFirst()) {
                if (!cursorM40627b.isNull(iM40625e)) {
                    string = cursorM40627b.getString(iM40625e);
                }
                systemIdInfo = new SystemIdInfo(string, cursorM40627b.getInt(iM40625e2), cursorM40627b.getInt(iM40625e3));
            }
            return systemIdInfo;
        } finally {
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
        }
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    /* JADX INFO: renamed from: b */
    public void mo42314b(WorkGenerationalId workGenerationalId) {
        SystemIdInfoDao.DefaultImpls.m42321b(this, workGenerationalId);
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    /* JADX INFO: renamed from: c */
    public void mo42315c(SystemIdInfo systemIdInfo) {
        this.f49163a.m40519d();
        this.f49163a.m40520e();
        try {
            this.f49164b.m40405j(systemIdInfo);
            this.f49163a.m40517D();
        } finally {
            this.f49163a.m40524i();
        }
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    /* JADX INFO: renamed from: d */
    public SystemIdInfo mo42316d(WorkGenerationalId workGenerationalId) {
        return SystemIdInfoDao.DefaultImpls.m42320a(this, workGenerationalId);
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    /* JADX INFO: renamed from: e */
    public List mo42317e() {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f49163a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49163a, roomSQLiteQueryM40586a, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
            while (cursorM40627b.moveToNext()) {
                arrayList.add(cursorM40627b.isNull(0) ? null : cursorM40627b.getString(0));
            }
            return arrayList;
        } finally {
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
        }
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    /* JADX INFO: renamed from: f */
    public void mo42318f(String str, int i3) {
        this.f49163a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f49165c.m40608b();
        if (str == null) {
            supportSQLiteStatementM40608b.mo40382C0(1);
        } else {
            supportSQLiteStatementM40608b.mo40386f(1, str);
        }
        supportSQLiteStatementM40608b.mo40388u0(2, i3);
        this.f49163a.m40520e();
        try {
            supportSQLiteStatementM40608b.mo40383O();
            this.f49163a.m40517D();
        } finally {
            this.f49163a.m40524i();
            this.f49165c.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    /* JADX INFO: renamed from: g */
    public void mo42319g(String str) {
        this.f49163a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f49166d.m40608b();
        if (str == null) {
            supportSQLiteStatementM40608b.mo40382C0(1);
        } else {
            supportSQLiteStatementM40608b.mo40386f(1, str);
        }
        this.f49163a.m40520e();
        try {
            supportSQLiteStatementM40608b.mo40383O();
            this.f49163a.m40517D();
        } finally {
            this.f49163a.m40524i();
            this.f49166d.m40611h(supportSQLiteStatementM40608b);
        }
    }
}
