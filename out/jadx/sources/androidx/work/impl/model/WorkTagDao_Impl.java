package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.DBUtil;
import androidx.sqlite.p010db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class WorkTagDao_Impl implements WorkTagDao {

    /* JADX INFO: renamed from: a */
    private final RoomDatabase f49294a;

    /* JADX INFO: renamed from: b */
    private final EntityInsertionAdapter f49295b;

    /* JADX INFO: renamed from: c */
    private final SharedSQLiteStatement f49296c;

    public WorkTagDao_Impl(RoomDatabase roomDatabase) {
        this.f49294a = roomDatabase;
        this.f49295b = new EntityInsertionAdapter<WorkTag>(roomDatabase) { // from class: androidx.work.impl.model.WorkTagDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public void mo40404i(SupportSQLiteStatement supportSQLiteStatement, WorkTag workTag) {
                if (workTag.getTag() == null) {
                    supportSQLiteStatement.mo40382C0(1);
                } else {
                    supportSQLiteStatement.mo40386f(1, workTag.getTag());
                }
                if (workTag.getWorkSpecId() == null) {
                    supportSQLiteStatement.mo40382C0(2);
                } else {
                    supportSQLiteStatement.mo40386f(2, workTag.getWorkSpecId());
                }
            }
        };
        this.f49296c = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkTagDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "DELETE FROM worktag WHERE work_spec_id=?";
            }
        };
    }

    /* JADX INFO: renamed from: d */
    public static List m42415d() {
        return Collections.emptyList();
    }

    @Override // androidx.work.impl.model.WorkTagDao
    /* JADX INFO: renamed from: a */
    public void mo42411a(String str, Set set) {
        WorkTagDao.DefaultImpls.m42414a(this, str, set);
    }

    @Override // androidx.work.impl.model.WorkTagDao
    /* JADX INFO: renamed from: b */
    public List mo42412b(String str) {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            roomSQLiteQueryM40586a.mo40382C0(1);
        } else {
            roomSQLiteQueryM40586a.mo40386f(1, str);
        }
        this.f49294a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49294a, roomSQLiteQueryM40586a, false, null);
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

    @Override // androidx.work.impl.model.WorkTagDao
    /* JADX INFO: renamed from: c */
    public void mo42413c(WorkTag workTag) {
        this.f49294a.m40519d();
        this.f49294a.m40520e();
        try {
            this.f49295b.m40405j(workTag);
            this.f49294a.m40517D();
        } finally {
            this.f49294a.m40524i();
        }
    }
}
