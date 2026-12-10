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

/* JADX INFO: loaded from: classes7.dex */
public final class DependencyDao_Impl implements DependencyDao {

    /* JADX INFO: renamed from: a */
    private final RoomDatabase f49145a;

    /* JADX INFO: renamed from: b */
    private final EntityInsertionAdapter f49146b;

    public DependencyDao_Impl(RoomDatabase roomDatabase) {
        this.f49145a = roomDatabase;
        this.f49146b = new EntityInsertionAdapter<Dependency>(roomDatabase) { // from class: androidx.work.impl.model.DependencyDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public void mo40404i(SupportSQLiteStatement supportSQLiteStatement, Dependency dependency) {
                if (dependency.getWorkSpecId() == null) {
                    supportSQLiteStatement.mo40382C0(1);
                } else {
                    supportSQLiteStatement.mo40386f(1, dependency.getWorkSpecId());
                }
                if (dependency.getPrerequisiteId() == null) {
                    supportSQLiteStatement.mo40382C0(2);
                } else {
                    supportSQLiteStatement.mo40386f(2, dependency.getPrerequisiteId());
                }
            }
        };
    }

    /* JADX INFO: renamed from: e */
    public static List m42293e() {
        return Collections.emptyList();
    }

    @Override // androidx.work.impl.model.DependencyDao
    /* JADX INFO: renamed from: a */
    public void mo42289a(Dependency dependency) {
        this.f49145a.m40519d();
        this.f49145a.m40520e();
        try {
            this.f49146b.m40405j(dependency);
            this.f49145a.m40517D();
        } finally {
            this.f49145a.m40524i();
        }
    }

    @Override // androidx.work.impl.model.DependencyDao
    /* JADX INFO: renamed from: b */
    public List mo42290b(String str) {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            roomSQLiteQueryM40586a.mo40382C0(1);
        } else {
            roomSQLiteQueryM40586a.mo40386f(1, str);
        }
        this.f49145a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49145a, roomSQLiteQueryM40586a, false, null);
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

    @Override // androidx.work.impl.model.DependencyDao
    /* JADX INFO: renamed from: c */
    public boolean mo42291c(String str) {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            roomSQLiteQueryM40586a.mo40382C0(1);
        } else {
            roomSQLiteQueryM40586a.mo40386f(1, str);
        }
        this.f49145a.m40519d();
        boolean z2 = false;
        Cursor cursorM40627b = DBUtil.m40627b(this.f49145a, roomSQLiteQueryM40586a, false, null);
        try {
            if (cursorM40627b.moveToFirst()) {
                z2 = cursorM40627b.getInt(0) != 0;
            }
            return z2;
        } finally {
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
        }
    }

    @Override // androidx.work.impl.model.DependencyDao
    /* JADX INFO: renamed from: d */
    public boolean mo42292d(String str) {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            roomSQLiteQueryM40586a.mo40382C0(1);
        } else {
            roomSQLiteQueryM40586a.mo40386f(1, str);
        }
        this.f49145a.m40519d();
        boolean z2 = false;
        Cursor cursorM40627b = DBUtil.m40627b(this.f49145a, roomSQLiteQueryM40586a, false, null);
        try {
            if (cursorM40627b.moveToFirst()) {
                z2 = cursorM40627b.getInt(0) != 0;
            }
            return z2;
        } finally {
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
        }
    }
}
