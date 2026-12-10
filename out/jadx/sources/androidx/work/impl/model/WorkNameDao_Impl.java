package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.sqlite.p010db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public final class WorkNameDao_Impl implements WorkNameDao {

    /* JADX INFO: renamed from: a */
    private final RoomDatabase f49174a;

    /* JADX INFO: renamed from: b */
    private final EntityInsertionAdapter f49175b;

    public WorkNameDao_Impl(RoomDatabase roomDatabase) {
        this.f49174a = roomDatabase;
        this.f49175b = new EntityInsertionAdapter<WorkName>(roomDatabase) { // from class: androidx.work.impl.model.WorkNameDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public void mo40404i(SupportSQLiteStatement supportSQLiteStatement, WorkName workName) {
                if (workName.getName() == null) {
                    supportSQLiteStatement.mo40382C0(1);
                } else {
                    supportSQLiteStatement.mo40386f(1, workName.getName());
                }
                if (workName.getWorkSpecId() == null) {
                    supportSQLiteStatement.mo40382C0(2);
                } else {
                    supportSQLiteStatement.mo40386f(2, workName.getWorkSpecId());
                }
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public static List m42331c() {
        return Collections.emptyList();
    }

    @Override // androidx.work.impl.model.WorkNameDao
    /* JADX INFO: renamed from: a */
    public void mo42329a(WorkName workName) {
        this.f49174a.m40519d();
        this.f49174a.m40520e();
        try {
            this.f49175b.m40405j(workName);
            this.f49174a.m40517D();
        } finally {
            this.f49174a.m40524i();
        }
    }

    @Override // androidx.work.impl.model.WorkNameDao
    /* JADX INFO: renamed from: b */
    public List mo42330b(String str) {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT name FROM workname WHERE work_spec_id=?", 1);
        if (str == null) {
            roomSQLiteQueryM40586a.mo40382C0(1);
        } else {
            roomSQLiteQueryM40586a.mo40386f(1, str);
        }
        this.f49174a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49174a, roomSQLiteQueryM40586a, false, null);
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
}
