package androidx.work.impl.model;

import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.p010db.SupportSQLiteStatement;
import androidx.work.Data;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class WorkProgressDao_Impl implements WorkProgressDao {

    /* JADX INFO: renamed from: a */
    private final RoomDatabase f49179a;

    /* JADX INFO: renamed from: b */
    private final EntityInsertionAdapter f49180b;

    /* JADX INFO: renamed from: c */
    private final SharedSQLiteStatement f49181c;

    /* JADX INFO: renamed from: d */
    private final SharedSQLiteStatement f49182d;

    public WorkProgressDao_Impl(RoomDatabase roomDatabase) {
        this.f49179a = roomDatabase;
        this.f49180b = new EntityInsertionAdapter<WorkProgress>(roomDatabase) { // from class: androidx.work.impl.model.WorkProgressDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public void mo40404i(SupportSQLiteStatement supportSQLiteStatement, WorkProgress workProgress) throws Throwable {
                if (workProgress.getWorkSpecId() == null) {
                    supportSQLiteStatement.mo40382C0(1);
                } else {
                    supportSQLiteStatement.mo40386f(1, workProgress.getWorkSpecId());
                }
                byte[] bArrM41874m = Data.m41874m(workProgress.getProgress());
                if (bArrM41874m == null) {
                    supportSQLiteStatement.mo40382C0(2);
                } else {
                    supportSQLiteStatement.mo40390x0(2, bArrM41874m);
                }
            }
        };
        this.f49181c = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkProgressDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "DELETE from WorkProgress where work_spec_id=?";
            }
        };
        this.f49182d = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkProgressDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "DELETE FROM WorkProgress";
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static List m42338a() {
        return Collections.emptyList();
    }

    @Override // androidx.work.impl.model.WorkProgressDao
    /* JADX INFO: renamed from: b */
    public void mo42335b(String str) {
        this.f49179a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f49181c.m40608b();
        if (str == null) {
            supportSQLiteStatementM40608b.mo40382C0(1);
        } else {
            supportSQLiteStatementM40608b.mo40386f(1, str);
        }
        this.f49179a.m40520e();
        try {
            supportSQLiteStatementM40608b.mo40383O();
            this.f49179a.m40517D();
        } finally {
            this.f49179a.m40524i();
            this.f49181c.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // androidx.work.impl.model.WorkProgressDao
    /* JADX INFO: renamed from: c */
    public void mo42336c() {
        this.f49179a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f49182d.m40608b();
        this.f49179a.m40520e();
        try {
            supportSQLiteStatementM40608b.mo40383O();
            this.f49179a.m40517D();
        } finally {
            this.f49179a.m40524i();
            this.f49182d.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // androidx.work.impl.model.WorkProgressDao
    /* JADX INFO: renamed from: d */
    public void mo42337d(WorkProgress workProgress) {
        this.f49179a.m40519d();
        this.f49179a.m40520e();
        try {
            this.f49180b.m40405j(workProgress);
            this.f49179a.m40517D();
        } finally {
            this.f49179a.m40524i();
        }
    }
}
