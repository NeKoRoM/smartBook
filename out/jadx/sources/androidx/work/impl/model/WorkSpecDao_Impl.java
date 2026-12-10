package androidx.work.impl.model;

import android.database.Cursor;
import androidx.p504lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.p010db.SupportSQLiteStatement;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class WorkSpecDao_Impl implements WorkSpecDao {

    /* JADX INFO: renamed from: a */
    private final RoomDatabase f49241a;

    /* JADX INFO: renamed from: b */
    private final EntityInsertionAdapter f49242b;

    /* JADX INFO: renamed from: c */
    private final EntityDeletionOrUpdateAdapter f49243c;

    /* JADX INFO: renamed from: d */
    private final SharedSQLiteStatement f49244d;

    /* JADX INFO: renamed from: e */
    private final SharedSQLiteStatement f49245e;

    /* JADX INFO: renamed from: f */
    private final SharedSQLiteStatement f49246f;

    /* JADX INFO: renamed from: g */
    private final SharedSQLiteStatement f49247g;

    /* JADX INFO: renamed from: h */
    private final SharedSQLiteStatement f49248h;

    /* JADX INFO: renamed from: i */
    private final SharedSQLiteStatement f49249i;

    /* JADX INFO: renamed from: j */
    private final SharedSQLiteStatement f49250j;

    /* JADX INFO: renamed from: k */
    private final SharedSQLiteStatement f49251k;

    /* JADX INFO: renamed from: l */
    private final SharedSQLiteStatement f49252l;

    /* JADX INFO: renamed from: m */
    private final SharedSQLiteStatement f49253m;

    /* JADX INFO: renamed from: n */
    private final SharedSQLiteStatement f49254n;

    /* JADX INFO: renamed from: o */
    private final SharedSQLiteStatement f49255o;

    /* JADX INFO: renamed from: p */
    private final SharedSQLiteStatement f49256p;

    /* JADX INFO: renamed from: q */
    private final SharedSQLiteStatement f49257q;

    /* JADX INFO: renamed from: r */
    private final SharedSQLiteStatement f49258r;

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$18 */
    /* JADX INFO: loaded from: classes14.dex */
    class CallableC367118 implements Callable<List<String>> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RoomSQLiteQuery f49268b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ WorkSpecDao_Impl f49269c;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List call() {
            this.f49269c.f49241a.m40520e();
            try {
                Cursor cursorM40627b = DBUtil.m40627b(this.f49269c.f49241a, this.f49268b, false, null);
                try {
                    ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                    while (cursorM40627b.moveToNext()) {
                        arrayList.add(cursorM40627b.isNull(0) ? null : cursorM40627b.getString(0));
                    }
                    this.f49269c.f49241a.m40517D();
                    cursorM40627b.close();
                    this.f49269c.f49241a.m40524i();
                    return arrayList;
                } catch (Throwable th) {
                    cursorM40627b.close();
                    throw th;
                }
            } catch (Throwable th2) {
                this.f49269c.f49241a.m40524i();
                throw th2;
            }
        }

        protected void finalize() {
            this.f49268b.release();
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$20 */
    /* JADX INFO: loaded from: classes14.dex */
    class CallableC367420 implements Callable<List<WorkSpec.WorkInfoPojo>> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RoomSQLiteQuery f49273b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ WorkSpecDao_Impl f49274c;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List call() {
            this.f49274c.f49241a.m40520e();
            try {
                Cursor cursorM40627b = DBUtil.m40627b(this.f49274c.f49241a, this.f49273b, true, null);
                try {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    while (cursorM40627b.moveToNext()) {
                        String string = cursorM40627b.getString(0);
                        if (((ArrayList) map.get(string)) == null) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorM40627b.getString(0);
                        if (((ArrayList) map2.get(string2)) == null) {
                            map2.put(string2, new ArrayList());
                        }
                    }
                    cursorM40627b.moveToPosition(-1);
                    this.f49274c.m42394J(map);
                    this.f49274c.m42393I(map2);
                    ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                    while (cursorM40627b.moveToNext()) {
                        String string3 = cursorM40627b.isNull(0) ? null : cursorM40627b.getString(0);
                        WorkInfo.State stateM42422f = WorkTypeConverters.m42422f(cursorM40627b.getInt(1));
                        Data dataM41873g = Data.m41873g(cursorM40627b.isNull(2) ? null : cursorM40627b.getBlob(2));
                        int i3 = cursorM40627b.getInt(3);
                        int i4 = cursorM40627b.getInt(4);
                        long j3 = cursorM40627b.getLong(13);
                        long j4 = cursorM40627b.getLong(14);
                        long j5 = cursorM40627b.getLong(15);
                        BackoffPolicy backoffPolicyM42419c = WorkTypeConverters.m42419c(cursorM40627b.getInt(16));
                        long j6 = cursorM40627b.getLong(17);
                        long j7 = cursorM40627b.getLong(18);
                        int i5 = cursorM40627b.getInt(19);
                        long j8 = cursorM40627b.getLong(20);
                        int i6 = cursorM40627b.getInt(21);
                        Constraints constraints = new Constraints(WorkTypeConverters.m42420d(cursorM40627b.getInt(5)), cursorM40627b.getInt(6) != 0, cursorM40627b.getInt(7) != 0, cursorM40627b.getInt(8) != 0, cursorM40627b.getInt(9) != 0, cursorM40627b.getLong(10), cursorM40627b.getLong(11), WorkTypeConverters.m42418b(cursorM40627b.isNull(12) ? null : cursorM40627b.getBlob(12)));
                        ArrayList arrayList2 = (ArrayList) map.get(cursorM40627b.getString(0));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = arrayList2;
                        ArrayList arrayList4 = (ArrayList) map2.get(cursorM40627b.getString(0));
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateM42422f, dataM41873g, j3, j4, j5, constraints, i3, backoffPolicyM42419c, j6, j7, i5, i4, j8, i6, arrayList3, arrayList4));
                    }
                    this.f49274c.f49241a.m40517D();
                    cursorM40627b.close();
                    this.f49274c.f49241a.m40524i();
                    return arrayList;
                } catch (Throwable th) {
                    cursorM40627b.close();
                    throw th;
                }
            } catch (Throwable th2) {
                this.f49274c.f49241a.m40524i();
                throw th2;
            }
        }

        protected void finalize() {
            this.f49273b.release();
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$21 */
    /* JADX INFO: loaded from: classes14.dex */
    class CallableC367521 implements Callable<List<WorkSpec.WorkInfoPojo>> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RoomSQLiteQuery f49275b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ WorkSpecDao_Impl f49276c;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List call() {
            this.f49276c.f49241a.m40520e();
            try {
                Cursor cursorM40627b = DBUtil.m40627b(this.f49276c.f49241a, this.f49275b, true, null);
                try {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    while (cursorM40627b.moveToNext()) {
                        String string = cursorM40627b.getString(0);
                        if (((ArrayList) map.get(string)) == null) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorM40627b.getString(0);
                        if (((ArrayList) map2.get(string2)) == null) {
                            map2.put(string2, new ArrayList());
                        }
                    }
                    cursorM40627b.moveToPosition(-1);
                    this.f49276c.m42394J(map);
                    this.f49276c.m42393I(map2);
                    ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                    while (cursorM40627b.moveToNext()) {
                        String string3 = cursorM40627b.isNull(0) ? null : cursorM40627b.getString(0);
                        WorkInfo.State stateM42422f = WorkTypeConverters.m42422f(cursorM40627b.getInt(1));
                        Data dataM41873g = Data.m41873g(cursorM40627b.isNull(2) ? null : cursorM40627b.getBlob(2));
                        int i3 = cursorM40627b.getInt(3);
                        int i4 = cursorM40627b.getInt(4);
                        long j3 = cursorM40627b.getLong(13);
                        long j4 = cursorM40627b.getLong(14);
                        long j5 = cursorM40627b.getLong(15);
                        BackoffPolicy backoffPolicyM42419c = WorkTypeConverters.m42419c(cursorM40627b.getInt(16));
                        long j6 = cursorM40627b.getLong(17);
                        long j7 = cursorM40627b.getLong(18);
                        int i5 = cursorM40627b.getInt(19);
                        long j8 = cursorM40627b.getLong(20);
                        int i6 = cursorM40627b.getInt(21);
                        Constraints constraints = new Constraints(WorkTypeConverters.m42420d(cursorM40627b.getInt(5)), cursorM40627b.getInt(6) != 0, cursorM40627b.getInt(7) != 0, cursorM40627b.getInt(8) != 0, cursorM40627b.getInt(9) != 0, cursorM40627b.getLong(10), cursorM40627b.getLong(11), WorkTypeConverters.m42418b(cursorM40627b.isNull(12) ? null : cursorM40627b.getBlob(12)));
                        ArrayList arrayList2 = (ArrayList) map.get(cursorM40627b.getString(0));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = arrayList2;
                        ArrayList arrayList4 = (ArrayList) map2.get(cursorM40627b.getString(0));
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateM42422f, dataM41873g, j3, j4, j5, constraints, i3, backoffPolicyM42419c, j6, j7, i5, i4, j8, i6, arrayList3, arrayList4));
                    }
                    this.f49276c.f49241a.m40517D();
                    cursorM40627b.close();
                    this.f49276c.f49241a.m40524i();
                    return arrayList;
                } catch (Throwable th) {
                    cursorM40627b.close();
                    throw th;
                }
            } catch (Throwable th2) {
                this.f49276c.f49241a.m40524i();
                throw th2;
            }
        }

        protected void finalize() {
            this.f49275b.release();
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$22 */
    class CallableC367622 implements Callable<List<WorkSpec.WorkInfoPojo>> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RoomSQLiteQuery f49277b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ WorkSpecDao_Impl f49278c;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List call() {
            this.f49278c.f49241a.m40520e();
            try {
                Cursor cursorM40627b = DBUtil.m40627b(this.f49278c.f49241a, this.f49277b, true, null);
                try {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    while (cursorM40627b.moveToNext()) {
                        String string = cursorM40627b.getString(0);
                        if (((ArrayList) map.get(string)) == null) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorM40627b.getString(0);
                        if (((ArrayList) map2.get(string2)) == null) {
                            map2.put(string2, new ArrayList());
                        }
                    }
                    cursorM40627b.moveToPosition(-1);
                    this.f49278c.m42394J(map);
                    this.f49278c.m42393I(map2);
                    ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                    while (cursorM40627b.moveToNext()) {
                        String string3 = cursorM40627b.isNull(0) ? null : cursorM40627b.getString(0);
                        WorkInfo.State stateM42422f = WorkTypeConverters.m42422f(cursorM40627b.getInt(1));
                        Data dataM41873g = Data.m41873g(cursorM40627b.isNull(2) ? null : cursorM40627b.getBlob(2));
                        int i3 = cursorM40627b.getInt(3);
                        int i4 = cursorM40627b.getInt(4);
                        long j3 = cursorM40627b.getLong(13);
                        long j4 = cursorM40627b.getLong(14);
                        long j5 = cursorM40627b.getLong(15);
                        BackoffPolicy backoffPolicyM42419c = WorkTypeConverters.m42419c(cursorM40627b.getInt(16));
                        long j6 = cursorM40627b.getLong(17);
                        long j7 = cursorM40627b.getLong(18);
                        int i5 = cursorM40627b.getInt(19);
                        long j8 = cursorM40627b.getLong(20);
                        int i6 = cursorM40627b.getInt(21);
                        Constraints constraints = new Constraints(WorkTypeConverters.m42420d(cursorM40627b.getInt(5)), cursorM40627b.getInt(6) != 0, cursorM40627b.getInt(7) != 0, cursorM40627b.getInt(8) != 0, cursorM40627b.getInt(9) != 0, cursorM40627b.getLong(10), cursorM40627b.getLong(11), WorkTypeConverters.m42418b(cursorM40627b.isNull(12) ? null : cursorM40627b.getBlob(12)));
                        ArrayList arrayList2 = (ArrayList) map.get(cursorM40627b.getString(0));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = arrayList2;
                        ArrayList arrayList4 = (ArrayList) map2.get(cursorM40627b.getString(0));
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateM42422f, dataM41873g, j3, j4, j5, constraints, i3, backoffPolicyM42419c, j6, j7, i5, i4, j8, i6, arrayList3, arrayList4));
                    }
                    this.f49278c.f49241a.m40517D();
                    cursorM40627b.close();
                    this.f49278c.f49241a.m40524i();
                    return arrayList;
                } catch (Throwable th) {
                    cursorM40627b.close();
                    throw th;
                }
            } catch (Throwable th2) {
                this.f49278c.f49241a.m40524i();
                throw th2;
            }
        }

        protected void finalize() {
            this.f49277b.release();
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$23 */
    /* JADX INFO: loaded from: classes6.dex */
    class CallableC367723 implements Callable<List<WorkSpec.WorkInfoPojo>> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RoomSQLiteQuery f49279b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ WorkSpecDao_Impl f49280c;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List call() {
            this.f49280c.f49241a.m40520e();
            try {
                Cursor cursorM40627b = DBUtil.m40627b(this.f49280c.f49241a, this.f49279b, true, null);
                try {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    while (cursorM40627b.moveToNext()) {
                        String string = cursorM40627b.getString(0);
                        if (((ArrayList) map.get(string)) == null) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorM40627b.getString(0);
                        if (((ArrayList) map2.get(string2)) == null) {
                            map2.put(string2, new ArrayList());
                        }
                    }
                    cursorM40627b.moveToPosition(-1);
                    this.f49280c.m42394J(map);
                    this.f49280c.m42393I(map2);
                    ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                    while (cursorM40627b.moveToNext()) {
                        String string3 = cursorM40627b.isNull(0) ? null : cursorM40627b.getString(0);
                        WorkInfo.State stateM42422f = WorkTypeConverters.m42422f(cursorM40627b.getInt(1));
                        Data dataM41873g = Data.m41873g(cursorM40627b.isNull(2) ? null : cursorM40627b.getBlob(2));
                        int i3 = cursorM40627b.getInt(3);
                        int i4 = cursorM40627b.getInt(4);
                        long j3 = cursorM40627b.getLong(13);
                        long j4 = cursorM40627b.getLong(14);
                        long j5 = cursorM40627b.getLong(15);
                        BackoffPolicy backoffPolicyM42419c = WorkTypeConverters.m42419c(cursorM40627b.getInt(16));
                        long j6 = cursorM40627b.getLong(17);
                        long j7 = cursorM40627b.getLong(18);
                        int i5 = cursorM40627b.getInt(19);
                        long j8 = cursorM40627b.getLong(20);
                        int i6 = cursorM40627b.getInt(21);
                        Constraints constraints = new Constraints(WorkTypeConverters.m42420d(cursorM40627b.getInt(5)), cursorM40627b.getInt(6) != 0, cursorM40627b.getInt(7) != 0, cursorM40627b.getInt(8) != 0, cursorM40627b.getInt(9) != 0, cursorM40627b.getLong(10), cursorM40627b.getLong(11), WorkTypeConverters.m42418b(cursorM40627b.isNull(12) ? null : cursorM40627b.getBlob(12)));
                        ArrayList arrayList2 = (ArrayList) map.get(cursorM40627b.getString(0));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = arrayList2;
                        ArrayList arrayList4 = (ArrayList) map2.get(cursorM40627b.getString(0));
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateM42422f, dataM41873g, j3, j4, j5, constraints, i3, backoffPolicyM42419c, j6, j7, i5, i4, j8, i6, arrayList3, arrayList4));
                    }
                    this.f49280c.f49241a.m40517D();
                    cursorM40627b.close();
                    this.f49280c.f49241a.m40524i();
                    return arrayList;
                } catch (Throwable th) {
                    cursorM40627b.close();
                    throw th;
                }
            } catch (Throwable th2) {
                this.f49280c.f49241a.m40524i();
                throw th2;
            }
        }

        protected void finalize() {
            this.f49279b.release();
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$24 */
    /* JADX INFO: loaded from: classes14.dex */
    class CallableC367824 implements Callable<List<WorkSpec.WorkInfoPojo>> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RoomSQLiteQuery f49281b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ WorkSpecDao_Impl f49282c;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List call() {
            this.f49282c.f49241a.m40520e();
            try {
                Cursor cursorM40627b = DBUtil.m40627b(this.f49282c.f49241a, this.f49281b, true, null);
                try {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    while (cursorM40627b.moveToNext()) {
                        String string = cursorM40627b.getString(0);
                        if (((ArrayList) map.get(string)) == null) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorM40627b.getString(0);
                        if (((ArrayList) map2.get(string2)) == null) {
                            map2.put(string2, new ArrayList());
                        }
                    }
                    cursorM40627b.moveToPosition(-1);
                    this.f49282c.m42394J(map);
                    this.f49282c.m42393I(map2);
                    ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                    while (cursorM40627b.moveToNext()) {
                        String string3 = cursorM40627b.isNull(0) ? null : cursorM40627b.getString(0);
                        WorkInfo.State stateM42422f = WorkTypeConverters.m42422f(cursorM40627b.getInt(1));
                        Data dataM41873g = Data.m41873g(cursorM40627b.isNull(2) ? null : cursorM40627b.getBlob(2));
                        int i3 = cursorM40627b.getInt(3);
                        int i4 = cursorM40627b.getInt(4);
                        long j3 = cursorM40627b.getLong(13);
                        long j4 = cursorM40627b.getLong(14);
                        long j5 = cursorM40627b.getLong(15);
                        BackoffPolicy backoffPolicyM42419c = WorkTypeConverters.m42419c(cursorM40627b.getInt(16));
                        long j6 = cursorM40627b.getLong(17);
                        long j7 = cursorM40627b.getLong(18);
                        int i5 = cursorM40627b.getInt(19);
                        long j8 = cursorM40627b.getLong(20);
                        int i6 = cursorM40627b.getInt(21);
                        Constraints constraints = new Constraints(WorkTypeConverters.m42420d(cursorM40627b.getInt(5)), cursorM40627b.getInt(6) != 0, cursorM40627b.getInt(7) != 0, cursorM40627b.getInt(8) != 0, cursorM40627b.getInt(9) != 0, cursorM40627b.getLong(10), cursorM40627b.getLong(11), WorkTypeConverters.m42418b(cursorM40627b.isNull(12) ? null : cursorM40627b.getBlob(12)));
                        ArrayList arrayList2 = (ArrayList) map.get(cursorM40627b.getString(0));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = arrayList2;
                        ArrayList arrayList4 = (ArrayList) map2.get(cursorM40627b.getString(0));
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateM42422f, dataM41873g, j3, j4, j5, constraints, i3, backoffPolicyM42419c, j6, j7, i5, i4, j8, i6, arrayList3, arrayList4));
                    }
                    this.f49282c.f49241a.m40517D();
                    cursorM40627b.close();
                    this.f49282c.f49241a.m40524i();
                    return arrayList;
                } catch (Throwable th) {
                    cursorM40627b.close();
                    throw th;
                }
            } catch (Throwable th2) {
                this.f49282c.f49241a.m40524i();
                throw th2;
            }
        }

        protected void finalize() {
            this.f49281b.release();
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$25 */
    /* JADX INFO: loaded from: classes4.dex */
    class CallableC367925 implements Callable<Long> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RoomSQLiteQuery f49283b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ WorkSpecDao_Impl f49284c;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() {
            Cursor cursorM40627b = DBUtil.m40627b(this.f49284c.f49241a, this.f49283b, false, null);
            try {
                return Long.valueOf(cursorM40627b.moveToFirst() ? cursorM40627b.getLong(0) : 0L);
            } finally {
                cursorM40627b.close();
            }
        }

        protected void finalize() {
            this.f49283b.release();
        }
    }

    public WorkSpecDao_Impl(RoomDatabase roomDatabase) {
        this.f49241a = roomDatabase;
        this.f49242b = new EntityInsertionAdapter<WorkSpec>(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public void mo40404i(SupportSQLiteStatement supportSQLiteStatement, WorkSpec workSpec) throws Throwable {
                String str = workSpec.id;
                if (str == null) {
                    supportSQLiteStatement.mo40382C0(1);
                } else {
                    supportSQLiteStatement.mo40386f(1, str);
                }
                WorkTypeConverters workTypeConverters = WorkTypeConverters.f49299a;
                supportSQLiteStatement.mo40388u0(2, WorkTypeConverters.m42426j(workSpec.state));
                String str2 = workSpec.workerClassName;
                if (str2 == null) {
                    supportSQLiteStatement.mo40382C0(3);
                } else {
                    supportSQLiteStatement.mo40386f(3, str2);
                }
                String str3 = workSpec.inputMergerClassName;
                if (str3 == null) {
                    supportSQLiteStatement.mo40382C0(4);
                } else {
                    supportSQLiteStatement.mo40386f(4, str3);
                }
                byte[] bArrM41874m = Data.m41874m(workSpec.input);
                if (bArrM41874m == null) {
                    supportSQLiteStatement.mo40382C0(5);
                } else {
                    supportSQLiteStatement.mo40390x0(5, bArrM41874m);
                }
                byte[] bArrM41874m2 = Data.m41874m(workSpec.output);
                if (bArrM41874m2 == null) {
                    supportSQLiteStatement.mo40382C0(6);
                } else {
                    supportSQLiteStatement.mo40390x0(6, bArrM41874m2);
                }
                supportSQLiteStatement.mo40388u0(7, workSpec.initialDelay);
                supportSQLiteStatement.mo40388u0(8, workSpec.intervalDuration);
                supportSQLiteStatement.mo40388u0(9, workSpec.flexDuration);
                supportSQLiteStatement.mo40388u0(10, workSpec.runAttemptCount);
                supportSQLiteStatement.mo40388u0(11, WorkTypeConverters.m42417a(workSpec.backoffPolicy));
                supportSQLiteStatement.mo40388u0(12, workSpec.backoffDelayDuration);
                supportSQLiteStatement.mo40388u0(13, workSpec.lastEnqueueTime);
                supportSQLiteStatement.mo40388u0(14, workSpec.minimumRetentionDuration);
                supportSQLiteStatement.mo40388u0(15, workSpec.scheduleRequestedAt);
                supportSQLiteStatement.mo40388u0(16, workSpec.expedited ? 1L : 0L);
                supportSQLiteStatement.mo40388u0(17, WorkTypeConverters.m42424h(workSpec.outOfQuotaPolicy));
                supportSQLiteStatement.mo40388u0(18, workSpec.getPeriodCount());
                supportSQLiteStatement.mo40388u0(19, workSpec.getGeneration());
                supportSQLiteStatement.mo40388u0(20, workSpec.getNextScheduleTimeOverride());
                supportSQLiteStatement.mo40388u0(21, workSpec.getNextScheduleTimeOverrideGeneration());
                supportSQLiteStatement.mo40388u0(22, workSpec.getStopReason());
                Constraints constraints = workSpec.constraints;
                if (constraints == null) {
                    supportSQLiteStatement.mo40382C0(23);
                    supportSQLiteStatement.mo40382C0(24);
                    supportSQLiteStatement.mo40382C0(25);
                    supportSQLiteStatement.mo40382C0(26);
                    supportSQLiteStatement.mo40382C0(27);
                    supportSQLiteStatement.mo40382C0(28);
                    supportSQLiteStatement.mo40382C0(29);
                    supportSQLiteStatement.mo40382C0(30);
                    return;
                }
                supportSQLiteStatement.mo40388u0(23, WorkTypeConverters.m42423g(constraints.getRequiredNetworkType()));
                supportSQLiteStatement.mo40388u0(24, constraints.getRequiresCharging() ? 1L : 0L);
                supportSQLiteStatement.mo40388u0(25, constraints.getRequiresDeviceIdle() ? 1L : 0L);
                supportSQLiteStatement.mo40388u0(26, constraints.getRequiresBatteryNotLow() ? 1L : 0L);
                supportSQLiteStatement.mo40388u0(27, constraints.getRequiresStorageNotLow() ? 1L : 0L);
                supportSQLiteStatement.mo40388u0(28, constraints.getContentTriggerUpdateDelayMillis());
                supportSQLiteStatement.mo40388u0(29, constraints.getContentTriggerMaxDelayMillis());
                byte[] bArrM42425i = WorkTypeConverters.m42425i(constraints.getContentUriTriggers());
                if (bArrM42425i == null) {
                    supportSQLiteStatement.mo40382C0(30);
                } else {
                    supportSQLiteStatement.mo40390x0(30, bArrM42425i);
                }
            }
        };
        this.f49243c = new EntityDeletionOrUpdateAdapter<WorkSpec>(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`required_network_type` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
            }
        };
        this.f49244d = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "DELETE FROM workspec WHERE id=?";
            }
        };
        this.f49245e = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "UPDATE workspec SET state=? WHERE id=?";
            }
        };
        this.f49246f = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
            }
        };
        this.f49247g = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
            }
        };
        this.f49248h = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.7
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "UPDATE workspec SET output=? WHERE id=?";
            }
        };
        this.f49249i = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.8
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
            }
        };
        this.f49250j = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.9
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
            }
        };
        this.f49251k = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.10
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
            }
        };
        this.f49252l = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.11
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "UPDATE workspec SET next_schedule_time_override=? WHERE id=?";
            }
        };
        this.f49253m = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.12
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
            }
        };
        this.f49254n = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.13
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
            }
        };
        this.f49255o = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.14
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
            }
        };
        this.f49256p = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.15
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
            }
        };
        this.f49257q = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.16
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "UPDATE workspec SET generation=generation+1 WHERE id=?";
            }
        };
        this.f49258r = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.17
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "UPDATE workspec SET stop_reason=? WHERE id=?";
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public void m42393I(HashMap map) {
        int i3;
        Set<String> setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            HashMap map2 = new HashMap(999);
            Iterator it = setKeySet.iterator();
            loop0: while (true) {
                i3 = 0;
                do {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    String str = (String) it.next();
                    map2.put(str, (ArrayList) map.get(str));
                    i3++;
                } while (i3 != 999);
                m42393I(map2);
                map2 = new HashMap(999);
            }
            if (i3 > 0) {
                m42393I(map2);
                return;
            }
            return;
        }
        StringBuilder sbM40631b = StringUtil.m40631b();
        sbM40631b.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        StringUtil.m40630a(sbM40631b, size);
        sbM40631b.append(")");
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a(sbM40631b.toString(), size);
        int i4 = 1;
        for (String str2 : setKeySet) {
            if (str2 == null) {
                roomSQLiteQueryM40586a.mo40382C0(i4);
            } else {
                roomSQLiteQueryM40586a.mo40386f(i4, str2);
            }
            i4++;
        }
        Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, false, null);
        try {
            int iM40624d = CursorUtil.m40624d(cursorM40627b, "work_spec_id");
            if (iM40624d == -1) {
                return;
            }
            while (cursorM40627b.moveToNext()) {
                ArrayList arrayList = (ArrayList) map.get(cursorM40627b.getString(iM40624d));
                if (arrayList != null) {
                    arrayList.add(Data.m41873g(cursorM40627b.isNull(0) ? null : cursorM40627b.getBlob(0)));
                }
            }
        } finally {
            cursorM40627b.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public void m42394J(HashMap map) {
        int i3;
        Set<String> setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            HashMap map2 = new HashMap(999);
            Iterator it = setKeySet.iterator();
            loop0: while (true) {
                i3 = 0;
                do {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    String str = (String) it.next();
                    map2.put(str, (ArrayList) map.get(str));
                    i3++;
                } while (i3 != 999);
                m42394J(map2);
                map2 = new HashMap(999);
            }
            if (i3 > 0) {
                m42394J(map2);
                return;
            }
            return;
        }
        StringBuilder sbM40631b = StringUtil.m40631b();
        sbM40631b.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        StringUtil.m40630a(sbM40631b, size);
        sbM40631b.append(")");
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a(sbM40631b.toString(), size);
        int i4 = 1;
        for (String str2 : setKeySet) {
            if (str2 == null) {
                roomSQLiteQueryM40586a.mo40382C0(i4);
            } else {
                roomSQLiteQueryM40586a.mo40386f(i4, str2);
            }
            i4++;
        }
        Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, false, null);
        try {
            int iM40624d = CursorUtil.m40624d(cursorM40627b, "work_spec_id");
            if (iM40624d == -1) {
                return;
            }
            while (cursorM40627b.moveToNext()) {
                ArrayList arrayList = (ArrayList) map.get(cursorM40627b.getString(iM40624d));
                if (arrayList != null) {
                    arrayList.add(cursorM40627b.isNull(0) ? null : cursorM40627b.getString(0));
                }
            }
        } finally {
            cursorM40627b.close();
        }
    }

    /* JADX INFO: renamed from: N */
    public static List m42398N() {
        return Collections.emptyList();
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: A */
    public int mo42359A(String str, long j3) {
        this.f49241a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f49254n.m40608b();
        supportSQLiteStatementM40608b.mo40388u0(1, j3);
        if (str == null) {
            supportSQLiteStatementM40608b.mo40382C0(2);
        } else {
            supportSQLiteStatementM40608b.mo40386f(2, str);
        }
        this.f49241a.m40520e();
        try {
            int iMo40383O = supportSQLiteStatementM40608b.mo40383O();
            this.f49241a.m40517D();
            return iMo40383O;
        } finally {
            this.f49241a.m40524i();
            this.f49254n.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: B */
    public List mo42360B(String str) {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            roomSQLiteQueryM40586a.mo40382C0(1);
        } else {
            roomSQLiteQueryM40586a.mo40386f(1, str);
        }
        this.f49241a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
            while (cursorM40627b.moveToNext()) {
                arrayList.add(new WorkSpec.IdAndState(cursorM40627b.isNull(0) ? null : cursorM40627b.getString(0), WorkTypeConverters.m42422f(cursorM40627b.getInt(1))));
            }
            return arrayList;
        } finally {
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: C */
    public List mo42361C(int i3) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))", 1);
        roomSQLiteQueryM40586a.mo40388u0(1, i3);
        this.f49241a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, false, null);
        try {
            int iM40625e = CursorUtil.m40625e(cursorM40627b, "id");
            int iM40625e2 = CursorUtil.m40625e(cursorM40627b, "state");
            int iM40625e3 = CursorUtil.m40625e(cursorM40627b, "worker_class_name");
            int iM40625e4 = CursorUtil.m40625e(cursorM40627b, "input_merger_class_name");
            int iM40625e5 = CursorUtil.m40625e(cursorM40627b, "input");
            int iM40625e6 = CursorUtil.m40625e(cursorM40627b, "output");
            int iM40625e7 = CursorUtil.m40625e(cursorM40627b, "initial_delay");
            int iM40625e8 = CursorUtil.m40625e(cursorM40627b, "interval_duration");
            int iM40625e9 = CursorUtil.m40625e(cursorM40627b, "flex_duration");
            int iM40625e10 = CursorUtil.m40625e(cursorM40627b, "run_attempt_count");
            int iM40625e11 = CursorUtil.m40625e(cursorM40627b, "backoff_policy");
            int iM40625e12 = CursorUtil.m40625e(cursorM40627b, "backoff_delay_duration");
            int iM40625e13 = CursorUtil.m40625e(cursorM40627b, "last_enqueue_time");
            int iM40625e14 = CursorUtil.m40625e(cursorM40627b, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryM40586a;
            try {
                int iM40625e15 = CursorUtil.m40625e(cursorM40627b, "schedule_requested_at");
                int iM40625e16 = CursorUtil.m40625e(cursorM40627b, "run_in_foreground");
                int iM40625e17 = CursorUtil.m40625e(cursorM40627b, "out_of_quota_policy");
                int iM40625e18 = CursorUtil.m40625e(cursorM40627b, "period_count");
                int iM40625e19 = CursorUtil.m40625e(cursorM40627b, "generation");
                int iM40625e20 = CursorUtil.m40625e(cursorM40627b, "next_schedule_time_override");
                int iM40625e21 = CursorUtil.m40625e(cursorM40627b, "next_schedule_time_override_generation");
                int iM40625e22 = CursorUtil.m40625e(cursorM40627b, "stop_reason");
                int iM40625e23 = CursorUtil.m40625e(cursorM40627b, "required_network_type");
                int iM40625e24 = CursorUtil.m40625e(cursorM40627b, "requires_charging");
                int iM40625e25 = CursorUtil.m40625e(cursorM40627b, "requires_device_idle");
                int iM40625e26 = CursorUtil.m40625e(cursorM40627b, "requires_battery_not_low");
                int iM40625e27 = CursorUtil.m40625e(cursorM40627b, "requires_storage_not_low");
                int iM40625e28 = CursorUtil.m40625e(cursorM40627b, "trigger_content_update_delay");
                int iM40625e29 = CursorUtil.m40625e(cursorM40627b, "trigger_max_content_delay");
                int iM40625e30 = CursorUtil.m40625e(cursorM40627b, "content_uri_triggers");
                int i4 = iM40625e14;
                ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                while (cursorM40627b.moveToNext()) {
                    String string = cursorM40627b.isNull(iM40625e) ? null : cursorM40627b.getString(iM40625e);
                    WorkInfo.State stateM42422f = WorkTypeConverters.m42422f(cursorM40627b.getInt(iM40625e2));
                    String string2 = cursorM40627b.isNull(iM40625e3) ? null : cursorM40627b.getString(iM40625e3);
                    String string3 = cursorM40627b.isNull(iM40625e4) ? null : cursorM40627b.getString(iM40625e4);
                    Data dataM41873g = Data.m41873g(cursorM40627b.isNull(iM40625e5) ? null : cursorM40627b.getBlob(iM40625e5));
                    Data dataM41873g2 = Data.m41873g(cursorM40627b.isNull(iM40625e6) ? null : cursorM40627b.getBlob(iM40625e6));
                    long j3 = cursorM40627b.getLong(iM40625e7);
                    long j4 = cursorM40627b.getLong(iM40625e8);
                    long j5 = cursorM40627b.getLong(iM40625e9);
                    int i5 = cursorM40627b.getInt(iM40625e10);
                    BackoffPolicy backoffPolicyM42419c = WorkTypeConverters.m42419c(cursorM40627b.getInt(iM40625e11));
                    long j6 = cursorM40627b.getLong(iM40625e12);
                    long j7 = cursorM40627b.getLong(iM40625e13);
                    int i6 = i4;
                    long j8 = cursorM40627b.getLong(i6);
                    int i7 = iM40625e;
                    int i8 = iM40625e15;
                    long j9 = cursorM40627b.getLong(i8);
                    iM40625e15 = i8;
                    iM40625e16 = iM40625e16;
                    boolean z2 = cursorM40627b.getInt(iM40625e16) != 0;
                    OutOfQuotaPolicy outOfQuotaPolicyM42421e = WorkTypeConverters.m42421e(cursorM40627b.getInt(iM40625e17));
                    iM40625e17 = iM40625e17;
                    int i9 = iM40625e18;
                    int i10 = cursorM40627b.getInt(i9);
                    iM40625e18 = i9;
                    int i11 = iM40625e19;
                    int i12 = cursorM40627b.getInt(i11);
                    iM40625e19 = i11;
                    int i13 = iM40625e20;
                    long j10 = cursorM40627b.getLong(i13);
                    iM40625e20 = i13;
                    int i14 = iM40625e21;
                    int i15 = cursorM40627b.getInt(i14);
                    iM40625e21 = i14;
                    int i16 = iM40625e22;
                    int i17 = cursorM40627b.getInt(i16);
                    iM40625e22 = i16;
                    int i18 = iM40625e23;
                    NetworkType networkTypeM42420d = WorkTypeConverters.m42420d(cursorM40627b.getInt(i18));
                    iM40625e23 = i18;
                    iM40625e24 = iM40625e24;
                    boolean z3 = cursorM40627b.getInt(iM40625e24) != 0;
                    boolean z4 = cursorM40627b.getInt(iM40625e25) != 0;
                    boolean z5 = cursorM40627b.getInt(iM40625e26) != 0;
                    boolean z6 = cursorM40627b.getInt(iM40625e27) != 0;
                    long j11 = cursorM40627b.getLong(iM40625e28);
                    iM40625e28 = iM40625e28;
                    int i19 = iM40625e29;
                    long j12 = cursorM40627b.getLong(i19);
                    iM40625e29 = i19;
                    int i20 = iM40625e30;
                    iM40625e30 = i20;
                    arrayList.add(new WorkSpec(string, stateM42422f, string2, string3, dataM41873g, dataM41873g2, j3, j4, j5, new Constraints(networkTypeM42420d, z3, z4, z5, z6, j11, j12, WorkTypeConverters.m42418b(cursorM40627b.isNull(i20) ? null : cursorM40627b.getBlob(i20))), i5, backoffPolicyM42419c, j6, j7, j8, j9, z2, outOfQuotaPolicyM42421e, i10, i12, j10, i15, i17));
                    iM40625e = i7;
                    i4 = i6;
                }
                cursorM40627b.close();
                roomSQLiteQuery.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorM40627b.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryM40586a;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: D */
    public void mo42362D(String str, Data data) throws Throwable {
        this.f49241a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f49248h.m40608b();
        byte[] bArrM41874m = Data.m41874m(data);
        if (bArrM41874m == null) {
            supportSQLiteStatementM40608b.mo40382C0(1);
        } else {
            supportSQLiteStatementM40608b.mo40390x0(1, bArrM41874m);
        }
        if (str == null) {
            supportSQLiteStatementM40608b.mo40382C0(2);
        } else {
            supportSQLiteStatementM40608b.mo40386f(2, str);
        }
        this.f49241a.m40520e();
        try {
            supportSQLiteStatementM40608b.mo40383O();
            this.f49241a.m40517D();
        } finally {
            this.f49241a.m40524i();
            this.f49248h.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: E */
    public List mo42363E() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT * FROM workspec WHERE state=1", 0);
        this.f49241a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, false, null);
        try {
            int iM40625e = CursorUtil.m40625e(cursorM40627b, "id");
            int iM40625e2 = CursorUtil.m40625e(cursorM40627b, "state");
            int iM40625e3 = CursorUtil.m40625e(cursorM40627b, "worker_class_name");
            int iM40625e4 = CursorUtil.m40625e(cursorM40627b, "input_merger_class_name");
            int iM40625e5 = CursorUtil.m40625e(cursorM40627b, "input");
            int iM40625e6 = CursorUtil.m40625e(cursorM40627b, "output");
            int iM40625e7 = CursorUtil.m40625e(cursorM40627b, "initial_delay");
            int iM40625e8 = CursorUtil.m40625e(cursorM40627b, "interval_duration");
            int iM40625e9 = CursorUtil.m40625e(cursorM40627b, "flex_duration");
            int iM40625e10 = CursorUtil.m40625e(cursorM40627b, "run_attempt_count");
            int iM40625e11 = CursorUtil.m40625e(cursorM40627b, "backoff_policy");
            int iM40625e12 = CursorUtil.m40625e(cursorM40627b, "backoff_delay_duration");
            int iM40625e13 = CursorUtil.m40625e(cursorM40627b, "last_enqueue_time");
            int iM40625e14 = CursorUtil.m40625e(cursorM40627b, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryM40586a;
            try {
                int iM40625e15 = CursorUtil.m40625e(cursorM40627b, "schedule_requested_at");
                int iM40625e16 = CursorUtil.m40625e(cursorM40627b, "run_in_foreground");
                int iM40625e17 = CursorUtil.m40625e(cursorM40627b, "out_of_quota_policy");
                int iM40625e18 = CursorUtil.m40625e(cursorM40627b, "period_count");
                int iM40625e19 = CursorUtil.m40625e(cursorM40627b, "generation");
                int iM40625e20 = CursorUtil.m40625e(cursorM40627b, "next_schedule_time_override");
                int iM40625e21 = CursorUtil.m40625e(cursorM40627b, "next_schedule_time_override_generation");
                int iM40625e22 = CursorUtil.m40625e(cursorM40627b, "stop_reason");
                int iM40625e23 = CursorUtil.m40625e(cursorM40627b, "required_network_type");
                int iM40625e24 = CursorUtil.m40625e(cursorM40627b, "requires_charging");
                int iM40625e25 = CursorUtil.m40625e(cursorM40627b, "requires_device_idle");
                int iM40625e26 = CursorUtil.m40625e(cursorM40627b, "requires_battery_not_low");
                int iM40625e27 = CursorUtil.m40625e(cursorM40627b, "requires_storage_not_low");
                int iM40625e28 = CursorUtil.m40625e(cursorM40627b, "trigger_content_update_delay");
                int iM40625e29 = CursorUtil.m40625e(cursorM40627b, "trigger_max_content_delay");
                int iM40625e30 = CursorUtil.m40625e(cursorM40627b, "content_uri_triggers");
                int i3 = iM40625e14;
                ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                while (cursorM40627b.moveToNext()) {
                    String string = cursorM40627b.isNull(iM40625e) ? null : cursorM40627b.getString(iM40625e);
                    WorkInfo.State stateM42422f = WorkTypeConverters.m42422f(cursorM40627b.getInt(iM40625e2));
                    String string2 = cursorM40627b.isNull(iM40625e3) ? null : cursorM40627b.getString(iM40625e3);
                    String string3 = cursorM40627b.isNull(iM40625e4) ? null : cursorM40627b.getString(iM40625e4);
                    Data dataM41873g = Data.m41873g(cursorM40627b.isNull(iM40625e5) ? null : cursorM40627b.getBlob(iM40625e5));
                    Data dataM41873g2 = Data.m41873g(cursorM40627b.isNull(iM40625e6) ? null : cursorM40627b.getBlob(iM40625e6));
                    long j3 = cursorM40627b.getLong(iM40625e7);
                    long j4 = cursorM40627b.getLong(iM40625e8);
                    long j5 = cursorM40627b.getLong(iM40625e9);
                    int i4 = cursorM40627b.getInt(iM40625e10);
                    BackoffPolicy backoffPolicyM42419c = WorkTypeConverters.m42419c(cursorM40627b.getInt(iM40625e11));
                    long j6 = cursorM40627b.getLong(iM40625e12);
                    long j7 = cursorM40627b.getLong(iM40625e13);
                    int i5 = i3;
                    long j8 = cursorM40627b.getLong(i5);
                    int i6 = iM40625e;
                    int i7 = iM40625e15;
                    long j9 = cursorM40627b.getLong(i7);
                    iM40625e15 = i7;
                    iM40625e16 = iM40625e16;
                    boolean z2 = cursorM40627b.getInt(iM40625e16) != 0;
                    OutOfQuotaPolicy outOfQuotaPolicyM42421e = WorkTypeConverters.m42421e(cursorM40627b.getInt(iM40625e17));
                    iM40625e17 = iM40625e17;
                    int i8 = iM40625e18;
                    int i9 = cursorM40627b.getInt(i8);
                    iM40625e18 = i8;
                    int i10 = iM40625e19;
                    int i11 = cursorM40627b.getInt(i10);
                    iM40625e19 = i10;
                    int i12 = iM40625e20;
                    long j10 = cursorM40627b.getLong(i12);
                    iM40625e20 = i12;
                    int i13 = iM40625e21;
                    int i14 = cursorM40627b.getInt(i13);
                    iM40625e21 = i13;
                    int i15 = iM40625e22;
                    int i16 = cursorM40627b.getInt(i15);
                    iM40625e22 = i15;
                    int i17 = iM40625e23;
                    NetworkType networkTypeM42420d = WorkTypeConverters.m42420d(cursorM40627b.getInt(i17));
                    iM40625e23 = i17;
                    iM40625e24 = iM40625e24;
                    boolean z3 = cursorM40627b.getInt(iM40625e24) != 0;
                    boolean z4 = cursorM40627b.getInt(iM40625e25) != 0;
                    boolean z5 = cursorM40627b.getInt(iM40625e26) != 0;
                    boolean z6 = cursorM40627b.getInt(iM40625e27) != 0;
                    long j11 = cursorM40627b.getLong(iM40625e28);
                    iM40625e28 = iM40625e28;
                    int i18 = iM40625e29;
                    long j12 = cursorM40627b.getLong(i18);
                    iM40625e29 = i18;
                    int i19 = iM40625e30;
                    iM40625e30 = i19;
                    arrayList.add(new WorkSpec(string, stateM42422f, string2, string3, dataM41873g, dataM41873g2, j3, j4, j5, new Constraints(networkTypeM42420d, z3, z4, z5, z6, j11, j12, WorkTypeConverters.m42418b(cursorM40627b.isNull(i19) ? null : cursorM40627b.getBlob(i19))), i4, backoffPolicyM42419c, j6, j7, j8, j9, z2, outOfQuotaPolicyM42421e, i9, i11, j10, i14, i16));
                    iM40625e = i6;
                    i3 = i5;
                }
                cursorM40627b.close();
                roomSQLiteQuery.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorM40627b.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryM40586a;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: F */
    public List mo42364F(String str) {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            roomSQLiteQueryM40586a.mo40382C0(1);
        } else {
            roomSQLiteQueryM40586a.mo40386f(1, str);
        }
        this.f49241a.m40519d();
        this.f49241a.m40520e();
        try {
            Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, true, null);
            try {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                while (cursorM40627b.moveToNext()) {
                    String string = cursorM40627b.getString(0);
                    if (((ArrayList) map.get(string)) == null) {
                        map.put(string, new ArrayList());
                    }
                    String string2 = cursorM40627b.getString(0);
                    if (((ArrayList) map2.get(string2)) == null) {
                        map2.put(string2, new ArrayList());
                    }
                }
                cursorM40627b.moveToPosition(-1);
                m42394J(map);
                m42393I(map2);
                ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                while (cursorM40627b.moveToNext()) {
                    String string3 = cursorM40627b.isNull(0) ? null : cursorM40627b.getString(0);
                    WorkInfo.State stateM42422f = WorkTypeConverters.m42422f(cursorM40627b.getInt(1));
                    Data dataM41873g = Data.m41873g(cursorM40627b.isNull(2) ? null : cursorM40627b.getBlob(2));
                    int i3 = cursorM40627b.getInt(3);
                    int i4 = cursorM40627b.getInt(4);
                    long j3 = cursorM40627b.getLong(13);
                    long j4 = cursorM40627b.getLong(14);
                    long j5 = cursorM40627b.getLong(15);
                    BackoffPolicy backoffPolicyM42419c = WorkTypeConverters.m42419c(cursorM40627b.getInt(16));
                    long j6 = cursorM40627b.getLong(17);
                    long j7 = cursorM40627b.getLong(18);
                    int i5 = cursorM40627b.getInt(19);
                    long j8 = cursorM40627b.getLong(20);
                    int i6 = cursorM40627b.getInt(21);
                    Constraints constraints = new Constraints(WorkTypeConverters.m42420d(cursorM40627b.getInt(5)), cursorM40627b.getInt(6) != 0, cursorM40627b.getInt(7) != 0, cursorM40627b.getInt(8) != 0, cursorM40627b.getInt(9) != 0, cursorM40627b.getLong(10), cursorM40627b.getLong(11), WorkTypeConverters.m42418b(cursorM40627b.isNull(12) ? null : cursorM40627b.getBlob(12)));
                    ArrayList arrayList2 = (ArrayList) map.get(cursorM40627b.getString(0));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    ArrayList arrayList3 = arrayList2;
                    ArrayList arrayList4 = (ArrayList) map2.get(cursorM40627b.getString(0));
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateM42422f, dataM41873g, j3, j4, j5, constraints, i3, backoffPolicyM42419c, j6, j7, i5, i4, j8, i6, arrayList3, arrayList4));
                }
                this.f49241a.m40517D();
                cursorM40627b.close();
                roomSQLiteQueryM40586a.release();
                this.f49241a.m40524i();
                return arrayList;
            } catch (Throwable th) {
                cursorM40627b.close();
                roomSQLiteQueryM40586a.release();
                throw th;
            }
        } catch (Throwable th2) {
            this.f49241a.m40524i();
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: G */
    public int mo42365G(String str) {
        this.f49241a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f49250j.m40608b();
        if (str == null) {
            supportSQLiteStatementM40608b.mo40382C0(1);
        } else {
            supportSQLiteStatementM40608b.mo40386f(1, str);
        }
        this.f49241a.m40520e();
        try {
            int iMo40383O = supportSQLiteStatementM40608b.mo40383O();
            this.f49241a.m40517D();
            return iMo40383O;
        } finally {
            this.f49241a.m40524i();
            this.f49250j.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: H */
    public List mo42366H(List list) {
        StringBuilder sbM40631b = StringUtil.m40631b();
        sbM40631b.append("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = list.size();
        StringUtil.m40630a(sbM40631b, size);
        sbM40631b.append(")");
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a(sbM40631b.toString(), size);
        Iterator it = list.iterator();
        int i3 = 1;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str == null) {
                roomSQLiteQueryM40586a.mo40382C0(i3);
            } else {
                roomSQLiteQueryM40586a.mo40386f(i3, str);
            }
            i3++;
        }
        this.f49241a.m40519d();
        this.f49241a.m40520e();
        try {
            Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, true, null);
            try {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                while (cursorM40627b.moveToNext()) {
                    String string = cursorM40627b.getString(0);
                    if (((ArrayList) map.get(string)) == null) {
                        map.put(string, new ArrayList());
                    }
                    String string2 = cursorM40627b.getString(0);
                    if (((ArrayList) map2.get(string2)) == null) {
                        map2.put(string2, new ArrayList());
                    }
                }
                cursorM40627b.moveToPosition(-1);
                m42394J(map);
                m42393I(map2);
                ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                while (cursorM40627b.moveToNext()) {
                    String string3 = cursorM40627b.isNull(0) ? null : cursorM40627b.getString(0);
                    WorkInfo.State stateM42422f = WorkTypeConverters.m42422f(cursorM40627b.getInt(1));
                    Data dataM41873g = Data.m41873g(cursorM40627b.isNull(2) ? null : cursorM40627b.getBlob(2));
                    int i4 = cursorM40627b.getInt(3);
                    int i5 = cursorM40627b.getInt(4);
                    long j3 = cursorM40627b.getLong(13);
                    long j4 = cursorM40627b.getLong(14);
                    long j5 = cursorM40627b.getLong(15);
                    BackoffPolicy backoffPolicyM42419c = WorkTypeConverters.m42419c(cursorM40627b.getInt(16));
                    long j6 = cursorM40627b.getLong(17);
                    long j7 = cursorM40627b.getLong(18);
                    int i6 = cursorM40627b.getInt(19);
                    long j8 = cursorM40627b.getLong(20);
                    int i7 = cursorM40627b.getInt(21);
                    Constraints constraints = new Constraints(WorkTypeConverters.m42420d(cursorM40627b.getInt(5)), cursorM40627b.getInt(6) != 0, cursorM40627b.getInt(7) != 0, cursorM40627b.getInt(8) != 0, cursorM40627b.getInt(9) != 0, cursorM40627b.getLong(10), cursorM40627b.getLong(11), WorkTypeConverters.m42418b(cursorM40627b.isNull(12) ? null : cursorM40627b.getBlob(12)));
                    ArrayList arrayList2 = (ArrayList) map.get(cursorM40627b.getString(0));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    ArrayList arrayList3 = arrayList2;
                    ArrayList arrayList4 = (ArrayList) map2.get(cursorM40627b.getString(0));
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateM42422f, dataM41873g, j3, j4, j5, constraints, i4, backoffPolicyM42419c, j6, j7, i6, i5, j8, i7, arrayList3, arrayList4));
                }
                this.f49241a.m40517D();
                cursorM40627b.close();
                roomSQLiteQueryM40586a.release();
                this.f49241a.m40524i();
                return arrayList;
            } catch (Throwable th) {
                cursorM40627b.close();
                roomSQLiteQueryM40586a.release();
                throw th;
            }
        } catch (Throwable th2) {
            this.f49241a.m40524i();
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: a */
    public void mo42367a(String str, int i3) {
        this.f49241a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f49258r.m40608b();
        supportSQLiteStatementM40608b.mo40388u0(1, i3);
        if (str == null) {
            supportSQLiteStatementM40608b.mo40382C0(2);
        } else {
            supportSQLiteStatementM40608b.mo40386f(2, str);
        }
        this.f49241a.m40520e();
        try {
            supportSQLiteStatementM40608b.mo40383O();
            this.f49241a.m40517D();
        } finally {
            this.f49241a.m40524i();
            this.f49258r.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: b */
    public void mo42368b(String str) {
        this.f49241a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f49244d.m40608b();
        if (str == null) {
            supportSQLiteStatementM40608b.mo40382C0(1);
        } else {
            supportSQLiteStatementM40608b.mo40386f(1, str);
        }
        this.f49241a.m40520e();
        try {
            supportSQLiteStatementM40608b.mo40383O();
            this.f49241a.m40517D();
        } finally {
            this.f49241a.m40524i();
            this.f49244d.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: c */
    public void mo42369c() {
        this.f49241a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f49256p.m40608b();
        this.f49241a.m40520e();
        try {
            supportSQLiteStatementM40608b.mo40383O();
            this.f49241a.m40517D();
        } finally {
            this.f49241a.m40524i();
            this.f49256p.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: d */
    public void mo42370d(WorkSpec workSpec) {
        this.f49241a.m40519d();
        this.f49241a.m40520e();
        try {
            this.f49242b.m40405j(workSpec);
            this.f49241a.m40517D();
        } finally {
            this.f49241a.m40524i();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: e */
    public List mo42371e(String str) {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            roomSQLiteQueryM40586a.mo40382C0(1);
        } else {
            roomSQLiteQueryM40586a.mo40386f(1, str);
        }
        this.f49241a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, false, null);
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

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: f */
    public WorkInfo.State mo42372f(String str) {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            roomSQLiteQueryM40586a.mo40382C0(1);
        } else {
            roomSQLiteQueryM40586a.mo40386f(1, str);
        }
        this.f49241a.m40519d();
        WorkInfo.State stateM42422f = null;
        Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, false, null);
        try {
            if (cursorM40627b.moveToFirst()) {
                Integer numValueOf = cursorM40627b.isNull(0) ? null : Integer.valueOf(cursorM40627b.getInt(0));
                if (numValueOf != null) {
                    WorkTypeConverters workTypeConverters = WorkTypeConverters.f49299a;
                    stateM42422f = WorkTypeConverters.m42422f(numValueOf.intValue());
                }
            }
            return stateM42422f;
        } finally {
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: g */
    public int mo42373g(String str) {
        this.f49241a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f49246f.m40608b();
        if (str == null) {
            supportSQLiteStatementM40608b.mo40382C0(1);
        } else {
            supportSQLiteStatementM40608b.mo40386f(1, str);
        }
        this.f49241a.m40520e();
        try {
            int iMo40383O = supportSQLiteStatementM40608b.mo40383O();
            this.f49241a.m40517D();
            return iMo40383O;
        } finally {
            this.f49241a.m40524i();
            this.f49246f.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: h */
    public List mo42374h(String str) {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            roomSQLiteQueryM40586a.mo40382C0(1);
        } else {
            roomSQLiteQueryM40586a.mo40386f(1, str);
        }
        this.f49241a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, false, null);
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

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: i */
    public List mo42375i(String str) {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            roomSQLiteQueryM40586a.mo40382C0(1);
        } else {
            roomSQLiteQueryM40586a.mo40386f(1, str);
        }
        this.f49241a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
            while (cursorM40627b.moveToNext()) {
                arrayList.add(Data.m41873g(cursorM40627b.isNull(0) ? null : cursorM40627b.getBlob(0)));
            }
            return arrayList;
        } finally {
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: j */
    public List mo42376j(String str) {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            roomSQLiteQueryM40586a.mo40382C0(1);
        } else {
            roomSQLiteQueryM40586a.mo40386f(1, str);
        }
        this.f49241a.m40519d();
        this.f49241a.m40520e();
        try {
            Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, true, null);
            try {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                while (cursorM40627b.moveToNext()) {
                    String string = cursorM40627b.getString(0);
                    if (((ArrayList) map.get(string)) == null) {
                        map.put(string, new ArrayList());
                    }
                    String string2 = cursorM40627b.getString(0);
                    if (((ArrayList) map2.get(string2)) == null) {
                        map2.put(string2, new ArrayList());
                    }
                }
                cursorM40627b.moveToPosition(-1);
                m42394J(map);
                m42393I(map2);
                ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                while (cursorM40627b.moveToNext()) {
                    String string3 = cursorM40627b.isNull(0) ? null : cursorM40627b.getString(0);
                    WorkInfo.State stateM42422f = WorkTypeConverters.m42422f(cursorM40627b.getInt(1));
                    Data dataM41873g = Data.m41873g(cursorM40627b.isNull(2) ? null : cursorM40627b.getBlob(2));
                    int i3 = cursorM40627b.getInt(3);
                    int i4 = cursorM40627b.getInt(4);
                    long j3 = cursorM40627b.getLong(13);
                    long j4 = cursorM40627b.getLong(14);
                    long j5 = cursorM40627b.getLong(15);
                    BackoffPolicy backoffPolicyM42419c = WorkTypeConverters.m42419c(cursorM40627b.getInt(16));
                    long j6 = cursorM40627b.getLong(17);
                    long j7 = cursorM40627b.getLong(18);
                    int i5 = cursorM40627b.getInt(19);
                    long j8 = cursorM40627b.getLong(20);
                    int i6 = cursorM40627b.getInt(21);
                    Constraints constraints = new Constraints(WorkTypeConverters.m42420d(cursorM40627b.getInt(5)), cursorM40627b.getInt(6) != 0, cursorM40627b.getInt(7) != 0, cursorM40627b.getInt(8) != 0, cursorM40627b.getInt(9) != 0, cursorM40627b.getLong(10), cursorM40627b.getLong(11), WorkTypeConverters.m42418b(cursorM40627b.isNull(12) ? null : cursorM40627b.getBlob(12)));
                    ArrayList arrayList2 = (ArrayList) map.get(cursorM40627b.getString(0));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    ArrayList arrayList3 = arrayList2;
                    ArrayList arrayList4 = (ArrayList) map2.get(cursorM40627b.getString(0));
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateM42422f, dataM41873g, j3, j4, j5, constraints, i3, backoffPolicyM42419c, j6, j7, i5, i4, j8, i6, arrayList3, arrayList4));
                }
                this.f49241a.m40517D();
                cursorM40627b.close();
                roomSQLiteQueryM40586a.release();
                this.f49241a.m40524i();
                return arrayList;
            } catch (Throwable th) {
                cursorM40627b.close();
                roomSQLiteQueryM40586a.release();
                throw th;
            }
        } catch (Throwable th2) {
            this.f49241a.m40524i();
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: k */
    public List mo42377k(int i3) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", 1);
        roomSQLiteQueryM40586a.mo40388u0(1, i3);
        this.f49241a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, false, null);
        try {
            int iM40625e = CursorUtil.m40625e(cursorM40627b, "id");
            int iM40625e2 = CursorUtil.m40625e(cursorM40627b, "state");
            int iM40625e3 = CursorUtil.m40625e(cursorM40627b, "worker_class_name");
            int iM40625e4 = CursorUtil.m40625e(cursorM40627b, "input_merger_class_name");
            int iM40625e5 = CursorUtil.m40625e(cursorM40627b, "input");
            int iM40625e6 = CursorUtil.m40625e(cursorM40627b, "output");
            int iM40625e7 = CursorUtil.m40625e(cursorM40627b, "initial_delay");
            int iM40625e8 = CursorUtil.m40625e(cursorM40627b, "interval_duration");
            int iM40625e9 = CursorUtil.m40625e(cursorM40627b, "flex_duration");
            int iM40625e10 = CursorUtil.m40625e(cursorM40627b, "run_attempt_count");
            int iM40625e11 = CursorUtil.m40625e(cursorM40627b, "backoff_policy");
            int iM40625e12 = CursorUtil.m40625e(cursorM40627b, "backoff_delay_duration");
            int iM40625e13 = CursorUtil.m40625e(cursorM40627b, "last_enqueue_time");
            int iM40625e14 = CursorUtil.m40625e(cursorM40627b, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryM40586a;
            try {
                int iM40625e15 = CursorUtil.m40625e(cursorM40627b, "schedule_requested_at");
                int iM40625e16 = CursorUtil.m40625e(cursorM40627b, "run_in_foreground");
                int iM40625e17 = CursorUtil.m40625e(cursorM40627b, "out_of_quota_policy");
                int iM40625e18 = CursorUtil.m40625e(cursorM40627b, "period_count");
                int iM40625e19 = CursorUtil.m40625e(cursorM40627b, "generation");
                int iM40625e20 = CursorUtil.m40625e(cursorM40627b, "next_schedule_time_override");
                int iM40625e21 = CursorUtil.m40625e(cursorM40627b, "next_schedule_time_override_generation");
                int iM40625e22 = CursorUtil.m40625e(cursorM40627b, "stop_reason");
                int iM40625e23 = CursorUtil.m40625e(cursorM40627b, "required_network_type");
                int iM40625e24 = CursorUtil.m40625e(cursorM40627b, "requires_charging");
                int iM40625e25 = CursorUtil.m40625e(cursorM40627b, "requires_device_idle");
                int iM40625e26 = CursorUtil.m40625e(cursorM40627b, "requires_battery_not_low");
                int iM40625e27 = CursorUtil.m40625e(cursorM40627b, "requires_storage_not_low");
                int iM40625e28 = CursorUtil.m40625e(cursorM40627b, "trigger_content_update_delay");
                int iM40625e29 = CursorUtil.m40625e(cursorM40627b, "trigger_max_content_delay");
                int iM40625e30 = CursorUtil.m40625e(cursorM40627b, "content_uri_triggers");
                int i4 = iM40625e14;
                ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                while (cursorM40627b.moveToNext()) {
                    String string = cursorM40627b.isNull(iM40625e) ? null : cursorM40627b.getString(iM40625e);
                    WorkInfo.State stateM42422f = WorkTypeConverters.m42422f(cursorM40627b.getInt(iM40625e2));
                    String string2 = cursorM40627b.isNull(iM40625e3) ? null : cursorM40627b.getString(iM40625e3);
                    String string3 = cursorM40627b.isNull(iM40625e4) ? null : cursorM40627b.getString(iM40625e4);
                    Data dataM41873g = Data.m41873g(cursorM40627b.isNull(iM40625e5) ? null : cursorM40627b.getBlob(iM40625e5));
                    Data dataM41873g2 = Data.m41873g(cursorM40627b.isNull(iM40625e6) ? null : cursorM40627b.getBlob(iM40625e6));
                    long j3 = cursorM40627b.getLong(iM40625e7);
                    long j4 = cursorM40627b.getLong(iM40625e8);
                    long j5 = cursorM40627b.getLong(iM40625e9);
                    int i5 = cursorM40627b.getInt(iM40625e10);
                    BackoffPolicy backoffPolicyM42419c = WorkTypeConverters.m42419c(cursorM40627b.getInt(iM40625e11));
                    long j6 = cursorM40627b.getLong(iM40625e12);
                    long j7 = cursorM40627b.getLong(iM40625e13);
                    int i6 = i4;
                    long j8 = cursorM40627b.getLong(i6);
                    int i7 = iM40625e;
                    int i8 = iM40625e15;
                    long j9 = cursorM40627b.getLong(i8);
                    iM40625e15 = i8;
                    iM40625e16 = iM40625e16;
                    boolean z2 = cursorM40627b.getInt(iM40625e16) != 0;
                    OutOfQuotaPolicy outOfQuotaPolicyM42421e = WorkTypeConverters.m42421e(cursorM40627b.getInt(iM40625e17));
                    iM40625e17 = iM40625e17;
                    int i9 = iM40625e18;
                    int i10 = cursorM40627b.getInt(i9);
                    iM40625e18 = i9;
                    int i11 = iM40625e19;
                    int i12 = cursorM40627b.getInt(i11);
                    iM40625e19 = i11;
                    int i13 = iM40625e20;
                    long j10 = cursorM40627b.getLong(i13);
                    iM40625e20 = i13;
                    int i14 = iM40625e21;
                    int i15 = cursorM40627b.getInt(i14);
                    iM40625e21 = i14;
                    int i16 = iM40625e22;
                    int i17 = cursorM40627b.getInt(i16);
                    iM40625e22 = i16;
                    int i18 = iM40625e23;
                    NetworkType networkTypeM42420d = WorkTypeConverters.m42420d(cursorM40627b.getInt(i18));
                    iM40625e23 = i18;
                    iM40625e24 = iM40625e24;
                    boolean z3 = cursorM40627b.getInt(iM40625e24) != 0;
                    boolean z4 = cursorM40627b.getInt(iM40625e25) != 0;
                    boolean z5 = cursorM40627b.getInt(iM40625e26) != 0;
                    boolean z6 = cursorM40627b.getInt(iM40625e27) != 0;
                    long j11 = cursorM40627b.getLong(iM40625e28);
                    iM40625e28 = iM40625e28;
                    int i19 = iM40625e29;
                    long j12 = cursorM40627b.getLong(i19);
                    iM40625e29 = i19;
                    int i20 = iM40625e30;
                    iM40625e30 = i20;
                    arrayList.add(new WorkSpec(string, stateM42422f, string2, string3, dataM41873g, dataM41873g2, j3, j4, j5, new Constraints(networkTypeM42420d, z3, z4, z5, z6, j11, j12, WorkTypeConverters.m42418b(cursorM40627b.isNull(i20) ? null : cursorM40627b.getBlob(i20))), i5, backoffPolicyM42419c, j6, j7, j8, j9, z2, outOfQuotaPolicyM42421e, i10, i12, j10, i15, i17));
                    iM40625e = i7;
                    i4 = i6;
                }
                cursorM40627b.close();
                roomSQLiteQuery.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorM40627b.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryM40586a;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: l */
    public int mo42378l(WorkInfo.State state, String str) {
        this.f49241a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f49245e.m40608b();
        supportSQLiteStatementM40608b.mo40388u0(1, WorkTypeConverters.m42426j(state));
        if (str == null) {
            supportSQLiteStatementM40608b.mo40382C0(2);
        } else {
            supportSQLiteStatementM40608b.mo40386f(2, str);
        }
        this.f49241a.m40520e();
        try {
            int iMo40383O = supportSQLiteStatementM40608b.mo40383O();
            this.f49241a.m40517D();
            return iMo40383O;
        } finally {
            this.f49241a.m40524i();
            this.f49245e.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: m */
    public void mo42379m(String str, long j3) {
        this.f49241a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f49249i.m40608b();
        supportSQLiteStatementM40608b.mo40388u0(1, j3);
        if (str == null) {
            supportSQLiteStatementM40608b.mo40382C0(2);
        } else {
            supportSQLiteStatementM40608b.mo40386f(2, str);
        }
        this.f49241a.m40520e();
        try {
            supportSQLiteStatementM40608b.mo40383O();
            this.f49241a.m40517D();
        } finally {
            this.f49241a.m40524i();
            this.f49249i.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: n */
    public List mo42380n() {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)", 0);
        this.f49241a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, false, null);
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

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: o */
    public boolean mo42381o() {
        boolean z2 = false;
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.f49241a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, false, null);
        try {
            if (cursorM40627b.moveToFirst() && cursorM40627b.getInt(0) != 0) {
                z2 = true;
            }
            return z2;
        } finally {
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: p */
    public List mo42382p() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time", 0);
        this.f49241a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, false, null);
        try {
            int iM40625e = CursorUtil.m40625e(cursorM40627b, "id");
            int iM40625e2 = CursorUtil.m40625e(cursorM40627b, "state");
            int iM40625e3 = CursorUtil.m40625e(cursorM40627b, "worker_class_name");
            int iM40625e4 = CursorUtil.m40625e(cursorM40627b, "input_merger_class_name");
            int iM40625e5 = CursorUtil.m40625e(cursorM40627b, "input");
            int iM40625e6 = CursorUtil.m40625e(cursorM40627b, "output");
            int iM40625e7 = CursorUtil.m40625e(cursorM40627b, "initial_delay");
            int iM40625e8 = CursorUtil.m40625e(cursorM40627b, "interval_duration");
            int iM40625e9 = CursorUtil.m40625e(cursorM40627b, "flex_duration");
            int iM40625e10 = CursorUtil.m40625e(cursorM40627b, "run_attempt_count");
            int iM40625e11 = CursorUtil.m40625e(cursorM40627b, "backoff_policy");
            int iM40625e12 = CursorUtil.m40625e(cursorM40627b, "backoff_delay_duration");
            int iM40625e13 = CursorUtil.m40625e(cursorM40627b, "last_enqueue_time");
            int iM40625e14 = CursorUtil.m40625e(cursorM40627b, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryM40586a;
            try {
                int iM40625e15 = CursorUtil.m40625e(cursorM40627b, "schedule_requested_at");
                int iM40625e16 = CursorUtil.m40625e(cursorM40627b, "run_in_foreground");
                int iM40625e17 = CursorUtil.m40625e(cursorM40627b, "out_of_quota_policy");
                int iM40625e18 = CursorUtil.m40625e(cursorM40627b, "period_count");
                int iM40625e19 = CursorUtil.m40625e(cursorM40627b, "generation");
                int iM40625e20 = CursorUtil.m40625e(cursorM40627b, "next_schedule_time_override");
                int iM40625e21 = CursorUtil.m40625e(cursorM40627b, "next_schedule_time_override_generation");
                int iM40625e22 = CursorUtil.m40625e(cursorM40627b, "stop_reason");
                int iM40625e23 = CursorUtil.m40625e(cursorM40627b, "required_network_type");
                int iM40625e24 = CursorUtil.m40625e(cursorM40627b, "requires_charging");
                int iM40625e25 = CursorUtil.m40625e(cursorM40627b, "requires_device_idle");
                int iM40625e26 = CursorUtil.m40625e(cursorM40627b, "requires_battery_not_low");
                int iM40625e27 = CursorUtil.m40625e(cursorM40627b, "requires_storage_not_low");
                int iM40625e28 = CursorUtil.m40625e(cursorM40627b, "trigger_content_update_delay");
                int iM40625e29 = CursorUtil.m40625e(cursorM40627b, "trigger_max_content_delay");
                int iM40625e30 = CursorUtil.m40625e(cursorM40627b, "content_uri_triggers");
                int i3 = iM40625e14;
                ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                while (cursorM40627b.moveToNext()) {
                    String string = cursorM40627b.isNull(iM40625e) ? null : cursorM40627b.getString(iM40625e);
                    WorkInfo.State stateM42422f = WorkTypeConverters.m42422f(cursorM40627b.getInt(iM40625e2));
                    String string2 = cursorM40627b.isNull(iM40625e3) ? null : cursorM40627b.getString(iM40625e3);
                    String string3 = cursorM40627b.isNull(iM40625e4) ? null : cursorM40627b.getString(iM40625e4);
                    Data dataM41873g = Data.m41873g(cursorM40627b.isNull(iM40625e5) ? null : cursorM40627b.getBlob(iM40625e5));
                    Data dataM41873g2 = Data.m41873g(cursorM40627b.isNull(iM40625e6) ? null : cursorM40627b.getBlob(iM40625e6));
                    long j3 = cursorM40627b.getLong(iM40625e7);
                    long j4 = cursorM40627b.getLong(iM40625e8);
                    long j5 = cursorM40627b.getLong(iM40625e9);
                    int i4 = cursorM40627b.getInt(iM40625e10);
                    BackoffPolicy backoffPolicyM42419c = WorkTypeConverters.m42419c(cursorM40627b.getInt(iM40625e11));
                    long j6 = cursorM40627b.getLong(iM40625e12);
                    long j7 = cursorM40627b.getLong(iM40625e13);
                    int i5 = i3;
                    long j8 = cursorM40627b.getLong(i5);
                    int i6 = iM40625e;
                    int i7 = iM40625e15;
                    long j9 = cursorM40627b.getLong(i7);
                    iM40625e15 = i7;
                    iM40625e16 = iM40625e16;
                    boolean z2 = cursorM40627b.getInt(iM40625e16) != 0;
                    OutOfQuotaPolicy outOfQuotaPolicyM42421e = WorkTypeConverters.m42421e(cursorM40627b.getInt(iM40625e17));
                    iM40625e17 = iM40625e17;
                    int i8 = iM40625e18;
                    int i9 = cursorM40627b.getInt(i8);
                    iM40625e18 = i8;
                    int i10 = iM40625e19;
                    int i11 = cursorM40627b.getInt(i10);
                    iM40625e19 = i10;
                    int i12 = iM40625e20;
                    long j10 = cursorM40627b.getLong(i12);
                    iM40625e20 = i12;
                    int i13 = iM40625e21;
                    int i14 = cursorM40627b.getInt(i13);
                    iM40625e21 = i13;
                    int i15 = iM40625e22;
                    int i16 = cursorM40627b.getInt(i15);
                    iM40625e22 = i15;
                    int i17 = iM40625e23;
                    NetworkType networkTypeM42420d = WorkTypeConverters.m42420d(cursorM40627b.getInt(i17));
                    iM40625e23 = i17;
                    iM40625e24 = iM40625e24;
                    boolean z3 = cursorM40627b.getInt(iM40625e24) != 0;
                    boolean z4 = cursorM40627b.getInt(iM40625e25) != 0;
                    boolean z5 = cursorM40627b.getInt(iM40625e26) != 0;
                    boolean z6 = cursorM40627b.getInt(iM40625e27) != 0;
                    long j11 = cursorM40627b.getLong(iM40625e28);
                    iM40625e28 = iM40625e28;
                    int i18 = iM40625e29;
                    long j12 = cursorM40627b.getLong(i18);
                    iM40625e29 = i18;
                    int i19 = iM40625e30;
                    iM40625e30 = i19;
                    arrayList.add(new WorkSpec(string, stateM42422f, string2, string3, dataM41873g, dataM41873g2, j3, j4, j5, new Constraints(networkTypeM42420d, z3, z4, z5, z6, j11, j12, WorkTypeConverters.m42418b(cursorM40627b.isNull(i19) ? null : cursorM40627b.getBlob(i19))), i4, backoffPolicyM42419c, j6, j7, j8, j9, z2, outOfQuotaPolicyM42421e, i9, i11, j10, i14, i16));
                    iM40625e = i6;
                    i3 = i5;
                }
                cursorM40627b.close();
                roomSQLiteQuery.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorM40627b.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryM40586a;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: q */
    public int mo42383q(String str) {
        this.f49241a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f49251k.m40608b();
        if (str == null) {
            supportSQLiteStatementM40608b.mo40382C0(1);
        } else {
            supportSQLiteStatementM40608b.mo40386f(1, str);
        }
        this.f49241a.m40520e();
        try {
            int iMo40383O = supportSQLiteStatementM40608b.mo40383O();
            this.f49241a.m40517D();
            return iMo40383O;
        } finally {
            this.f49241a.m40524i();
            this.f49251k.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: r */
    public LiveData mo42384r(List list) {
        StringBuilder sbM40631b = StringUtil.m40631b();
        sbM40631b.append("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = list.size();
        StringUtil.m40630a(sbM40631b, size);
        sbM40631b.append(")");
        final RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a(sbM40631b.toString(), size);
        Iterator it = list.iterator();
        int i3 = 1;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str == null) {
                roomSQLiteQueryM40586a.mo40382C0(i3);
            } else {
                roomSQLiteQueryM40586a.mo40386f(i3, str);
            }
            i3++;
        }
        return this.f49241a.getInvalidationTracker().m40426d(new String[]{"WorkTag", "WorkProgress", "workspec"}, true, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.19
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List call() {
                WorkSpecDao_Impl.this.f49241a.m40520e();
                try {
                    Cursor cursorM40627b = DBUtil.m40627b(WorkSpecDao_Impl.this.f49241a, roomSQLiteQueryM40586a, true, null);
                    try {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        while (cursorM40627b.moveToNext()) {
                            String string = cursorM40627b.getString(0);
                            if (((ArrayList) map.get(string)) == null) {
                                map.put(string, new ArrayList());
                            }
                            String string2 = cursorM40627b.getString(0);
                            if (((ArrayList) map2.get(string2)) == null) {
                                map2.put(string2, new ArrayList());
                            }
                        }
                        cursorM40627b.moveToPosition(-1);
                        WorkSpecDao_Impl.this.m42394J(map);
                        WorkSpecDao_Impl.this.m42393I(map2);
                        ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                        while (cursorM40627b.moveToNext()) {
                            String string3 = cursorM40627b.isNull(0) ? null : cursorM40627b.getString(0);
                            WorkInfo.State stateM42422f = WorkTypeConverters.m42422f(cursorM40627b.getInt(1));
                            Data dataM41873g = Data.m41873g(cursorM40627b.isNull(2) ? null : cursorM40627b.getBlob(2));
                            int i4 = cursorM40627b.getInt(3);
                            int i5 = cursorM40627b.getInt(4);
                            long j3 = cursorM40627b.getLong(13);
                            long j4 = cursorM40627b.getLong(14);
                            long j5 = cursorM40627b.getLong(15);
                            BackoffPolicy backoffPolicyM42419c = WorkTypeConverters.m42419c(cursorM40627b.getInt(16));
                            long j6 = cursorM40627b.getLong(17);
                            long j7 = cursorM40627b.getLong(18);
                            int i6 = cursorM40627b.getInt(19);
                            long j8 = cursorM40627b.getLong(20);
                            int i7 = cursorM40627b.getInt(21);
                            Constraints constraints = new Constraints(WorkTypeConverters.m42420d(cursorM40627b.getInt(5)), cursorM40627b.getInt(6) != 0, cursorM40627b.getInt(7) != 0, cursorM40627b.getInt(8) != 0, cursorM40627b.getInt(9) != 0, cursorM40627b.getLong(10), cursorM40627b.getLong(11), WorkTypeConverters.m42418b(cursorM40627b.isNull(12) ? null : cursorM40627b.getBlob(12)));
                            ArrayList arrayList2 = (ArrayList) map.get(cursorM40627b.getString(0));
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            ArrayList arrayList3 = arrayList2;
                            ArrayList arrayList4 = (ArrayList) map2.get(cursorM40627b.getString(0));
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                            }
                            arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateM42422f, dataM41873g, j3, j4, j5, constraints, i4, backoffPolicyM42419c, j6, j7, i6, i5, j8, i7, arrayList3, arrayList4));
                        }
                        WorkSpecDao_Impl.this.f49241a.m40517D();
                        cursorM40627b.close();
                        WorkSpecDao_Impl.this.f49241a.m40524i();
                        return arrayList;
                    } catch (Throwable th) {
                        cursorM40627b.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    WorkSpecDao_Impl.this.f49241a.m40524i();
                    throw th2;
                }
            }

            protected void finalize() {
                roomSQLiteQueryM40586a.release();
            }
        });
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: s */
    public int mo42385s() {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)", 0);
        this.f49241a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, false, null);
        try {
            return cursorM40627b.moveToFirst() ? cursorM40627b.getInt(0) : 0;
        } finally {
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: t */
    public void mo42386t(String str, int i3) {
        this.f49241a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f49253m.m40608b();
        if (str == null) {
            supportSQLiteStatementM40608b.mo40382C0(1);
        } else {
            supportSQLiteStatementM40608b.mo40386f(1, str);
        }
        supportSQLiteStatementM40608b.mo40388u0(2, i3);
        this.f49241a.m40520e();
        try {
            supportSQLiteStatementM40608b.mo40383O();
            this.f49241a.m40517D();
        } finally {
            this.f49241a.m40524i();
            this.f49253m.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: u */
    public void mo42387u(String str) {
        this.f49241a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f49247g.m40608b();
        if (str == null) {
            supportSQLiteStatementM40608b.mo40382C0(1);
        } else {
            supportSQLiteStatementM40608b.mo40386f(1, str);
        }
        this.f49241a.m40520e();
        try {
            supportSQLiteStatementM40608b.mo40383O();
            this.f49241a.m40517D();
        } finally {
            this.f49241a.m40524i();
            this.f49247g.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: v */
    public List mo42388v(long j3) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC", 1);
        roomSQLiteQueryM40586a.mo40388u0(1, j3);
        this.f49241a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, false, null);
        try {
            int iM40625e = CursorUtil.m40625e(cursorM40627b, "id");
            int iM40625e2 = CursorUtil.m40625e(cursorM40627b, "state");
            int iM40625e3 = CursorUtil.m40625e(cursorM40627b, "worker_class_name");
            int iM40625e4 = CursorUtil.m40625e(cursorM40627b, "input_merger_class_name");
            int iM40625e5 = CursorUtil.m40625e(cursorM40627b, "input");
            int iM40625e6 = CursorUtil.m40625e(cursorM40627b, "output");
            int iM40625e7 = CursorUtil.m40625e(cursorM40627b, "initial_delay");
            int iM40625e8 = CursorUtil.m40625e(cursorM40627b, "interval_duration");
            int iM40625e9 = CursorUtil.m40625e(cursorM40627b, "flex_duration");
            int iM40625e10 = CursorUtil.m40625e(cursorM40627b, "run_attempt_count");
            int iM40625e11 = CursorUtil.m40625e(cursorM40627b, "backoff_policy");
            int iM40625e12 = CursorUtil.m40625e(cursorM40627b, "backoff_delay_duration");
            int iM40625e13 = CursorUtil.m40625e(cursorM40627b, "last_enqueue_time");
            int iM40625e14 = CursorUtil.m40625e(cursorM40627b, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryM40586a;
            try {
                int iM40625e15 = CursorUtil.m40625e(cursorM40627b, "schedule_requested_at");
                int iM40625e16 = CursorUtil.m40625e(cursorM40627b, "run_in_foreground");
                int iM40625e17 = CursorUtil.m40625e(cursorM40627b, "out_of_quota_policy");
                int iM40625e18 = CursorUtil.m40625e(cursorM40627b, "period_count");
                int iM40625e19 = CursorUtil.m40625e(cursorM40627b, "generation");
                int iM40625e20 = CursorUtil.m40625e(cursorM40627b, "next_schedule_time_override");
                int iM40625e21 = CursorUtil.m40625e(cursorM40627b, "next_schedule_time_override_generation");
                int iM40625e22 = CursorUtil.m40625e(cursorM40627b, "stop_reason");
                int iM40625e23 = CursorUtil.m40625e(cursorM40627b, "required_network_type");
                int iM40625e24 = CursorUtil.m40625e(cursorM40627b, "requires_charging");
                int iM40625e25 = CursorUtil.m40625e(cursorM40627b, "requires_device_idle");
                int iM40625e26 = CursorUtil.m40625e(cursorM40627b, "requires_battery_not_low");
                int iM40625e27 = CursorUtil.m40625e(cursorM40627b, "requires_storage_not_low");
                int iM40625e28 = CursorUtil.m40625e(cursorM40627b, "trigger_content_update_delay");
                int iM40625e29 = CursorUtil.m40625e(cursorM40627b, "trigger_max_content_delay");
                int iM40625e30 = CursorUtil.m40625e(cursorM40627b, "content_uri_triggers");
                int i3 = iM40625e14;
                ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                while (cursorM40627b.moveToNext()) {
                    String string = cursorM40627b.isNull(iM40625e) ? null : cursorM40627b.getString(iM40625e);
                    WorkInfo.State stateM42422f = WorkTypeConverters.m42422f(cursorM40627b.getInt(iM40625e2));
                    String string2 = cursorM40627b.isNull(iM40625e3) ? null : cursorM40627b.getString(iM40625e3);
                    String string3 = cursorM40627b.isNull(iM40625e4) ? null : cursorM40627b.getString(iM40625e4);
                    Data dataM41873g = Data.m41873g(cursorM40627b.isNull(iM40625e5) ? null : cursorM40627b.getBlob(iM40625e5));
                    Data dataM41873g2 = Data.m41873g(cursorM40627b.isNull(iM40625e6) ? null : cursorM40627b.getBlob(iM40625e6));
                    long j4 = cursorM40627b.getLong(iM40625e7);
                    long j5 = cursorM40627b.getLong(iM40625e8);
                    long j6 = cursorM40627b.getLong(iM40625e9);
                    int i4 = cursorM40627b.getInt(iM40625e10);
                    BackoffPolicy backoffPolicyM42419c = WorkTypeConverters.m42419c(cursorM40627b.getInt(iM40625e11));
                    long j7 = cursorM40627b.getLong(iM40625e12);
                    long j8 = cursorM40627b.getLong(iM40625e13);
                    int i5 = i3;
                    long j9 = cursorM40627b.getLong(i5);
                    int i6 = iM40625e;
                    int i7 = iM40625e15;
                    long j10 = cursorM40627b.getLong(i7);
                    iM40625e15 = i7;
                    iM40625e16 = iM40625e16;
                    boolean z2 = cursorM40627b.getInt(iM40625e16) != 0;
                    OutOfQuotaPolicy outOfQuotaPolicyM42421e = WorkTypeConverters.m42421e(cursorM40627b.getInt(iM40625e17));
                    iM40625e17 = iM40625e17;
                    int i8 = iM40625e18;
                    int i9 = cursorM40627b.getInt(i8);
                    iM40625e18 = i8;
                    int i10 = iM40625e19;
                    int i11 = cursorM40627b.getInt(i10);
                    iM40625e19 = i10;
                    int i12 = iM40625e20;
                    long j11 = cursorM40627b.getLong(i12);
                    iM40625e20 = i12;
                    int i13 = iM40625e21;
                    int i14 = cursorM40627b.getInt(i13);
                    iM40625e21 = i13;
                    int i15 = iM40625e22;
                    int i16 = cursorM40627b.getInt(i15);
                    iM40625e22 = i15;
                    int i17 = iM40625e23;
                    NetworkType networkTypeM42420d = WorkTypeConverters.m42420d(cursorM40627b.getInt(i17));
                    iM40625e23 = i17;
                    iM40625e24 = iM40625e24;
                    boolean z3 = cursorM40627b.getInt(iM40625e24) != 0;
                    boolean z4 = cursorM40627b.getInt(iM40625e25) != 0;
                    boolean z5 = cursorM40627b.getInt(iM40625e26) != 0;
                    boolean z6 = cursorM40627b.getInt(iM40625e27) != 0;
                    long j12 = cursorM40627b.getLong(iM40625e28);
                    iM40625e28 = iM40625e28;
                    int i18 = iM40625e29;
                    long j13 = cursorM40627b.getLong(i18);
                    iM40625e29 = i18;
                    int i19 = iM40625e30;
                    iM40625e30 = i19;
                    arrayList.add(new WorkSpec(string, stateM42422f, string2, string3, dataM41873g, dataM41873g2, j4, j5, j6, new Constraints(networkTypeM42420d, z3, z4, z5, z6, j12, j13, WorkTypeConverters.m42418b(cursorM40627b.isNull(i19) ? null : cursorM40627b.getBlob(i19))), i4, backoffPolicyM42419c, j7, j8, j9, j10, z2, outOfQuotaPolicyM42421e, i9, i11, j11, i14, i16));
                    iM40625e = i6;
                    i3 = i5;
                }
                cursorM40627b.close();
                roomSQLiteQuery.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorM40627b.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryM40586a;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: w */
    public List mo42389w() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f49241a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, false, null);
        try {
            int iM40625e = CursorUtil.m40625e(cursorM40627b, "id");
            int iM40625e2 = CursorUtil.m40625e(cursorM40627b, "state");
            int iM40625e3 = CursorUtil.m40625e(cursorM40627b, "worker_class_name");
            int iM40625e4 = CursorUtil.m40625e(cursorM40627b, "input_merger_class_name");
            int iM40625e5 = CursorUtil.m40625e(cursorM40627b, "input");
            int iM40625e6 = CursorUtil.m40625e(cursorM40627b, "output");
            int iM40625e7 = CursorUtil.m40625e(cursorM40627b, "initial_delay");
            int iM40625e8 = CursorUtil.m40625e(cursorM40627b, "interval_duration");
            int iM40625e9 = CursorUtil.m40625e(cursorM40627b, "flex_duration");
            int iM40625e10 = CursorUtil.m40625e(cursorM40627b, "run_attempt_count");
            int iM40625e11 = CursorUtil.m40625e(cursorM40627b, "backoff_policy");
            int iM40625e12 = CursorUtil.m40625e(cursorM40627b, "backoff_delay_duration");
            int iM40625e13 = CursorUtil.m40625e(cursorM40627b, "last_enqueue_time");
            int iM40625e14 = CursorUtil.m40625e(cursorM40627b, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryM40586a;
            try {
                int iM40625e15 = CursorUtil.m40625e(cursorM40627b, "schedule_requested_at");
                int iM40625e16 = CursorUtil.m40625e(cursorM40627b, "run_in_foreground");
                int iM40625e17 = CursorUtil.m40625e(cursorM40627b, "out_of_quota_policy");
                int iM40625e18 = CursorUtil.m40625e(cursorM40627b, "period_count");
                int iM40625e19 = CursorUtil.m40625e(cursorM40627b, "generation");
                int iM40625e20 = CursorUtil.m40625e(cursorM40627b, "next_schedule_time_override");
                int iM40625e21 = CursorUtil.m40625e(cursorM40627b, "next_schedule_time_override_generation");
                int iM40625e22 = CursorUtil.m40625e(cursorM40627b, "stop_reason");
                int iM40625e23 = CursorUtil.m40625e(cursorM40627b, "required_network_type");
                int iM40625e24 = CursorUtil.m40625e(cursorM40627b, "requires_charging");
                int iM40625e25 = CursorUtil.m40625e(cursorM40627b, "requires_device_idle");
                int iM40625e26 = CursorUtil.m40625e(cursorM40627b, "requires_battery_not_low");
                int iM40625e27 = CursorUtil.m40625e(cursorM40627b, "requires_storage_not_low");
                int iM40625e28 = CursorUtil.m40625e(cursorM40627b, "trigger_content_update_delay");
                int iM40625e29 = CursorUtil.m40625e(cursorM40627b, "trigger_max_content_delay");
                int iM40625e30 = CursorUtil.m40625e(cursorM40627b, "content_uri_triggers");
                int i3 = iM40625e14;
                ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                while (cursorM40627b.moveToNext()) {
                    String string = cursorM40627b.isNull(iM40625e) ? null : cursorM40627b.getString(iM40625e);
                    WorkInfo.State stateM42422f = WorkTypeConverters.m42422f(cursorM40627b.getInt(iM40625e2));
                    String string2 = cursorM40627b.isNull(iM40625e3) ? null : cursorM40627b.getString(iM40625e3);
                    String string3 = cursorM40627b.isNull(iM40625e4) ? null : cursorM40627b.getString(iM40625e4);
                    Data dataM41873g = Data.m41873g(cursorM40627b.isNull(iM40625e5) ? null : cursorM40627b.getBlob(iM40625e5));
                    Data dataM41873g2 = Data.m41873g(cursorM40627b.isNull(iM40625e6) ? null : cursorM40627b.getBlob(iM40625e6));
                    long j3 = cursorM40627b.getLong(iM40625e7);
                    long j4 = cursorM40627b.getLong(iM40625e8);
                    long j5 = cursorM40627b.getLong(iM40625e9);
                    int i4 = cursorM40627b.getInt(iM40625e10);
                    BackoffPolicy backoffPolicyM42419c = WorkTypeConverters.m42419c(cursorM40627b.getInt(iM40625e11));
                    long j6 = cursorM40627b.getLong(iM40625e12);
                    long j7 = cursorM40627b.getLong(iM40625e13);
                    int i5 = i3;
                    long j8 = cursorM40627b.getLong(i5);
                    int i6 = iM40625e;
                    int i7 = iM40625e15;
                    long j9 = cursorM40627b.getLong(i7);
                    iM40625e15 = i7;
                    iM40625e16 = iM40625e16;
                    boolean z2 = cursorM40627b.getInt(iM40625e16) != 0;
                    OutOfQuotaPolicy outOfQuotaPolicyM42421e = WorkTypeConverters.m42421e(cursorM40627b.getInt(iM40625e17));
                    iM40625e17 = iM40625e17;
                    int i8 = iM40625e18;
                    int i9 = cursorM40627b.getInt(i8);
                    iM40625e18 = i8;
                    int i10 = iM40625e19;
                    int i11 = cursorM40627b.getInt(i10);
                    iM40625e19 = i10;
                    int i12 = iM40625e20;
                    long j10 = cursorM40627b.getLong(i12);
                    iM40625e20 = i12;
                    int i13 = iM40625e21;
                    int i14 = cursorM40627b.getInt(i13);
                    iM40625e21 = i13;
                    int i15 = iM40625e22;
                    int i16 = cursorM40627b.getInt(i15);
                    iM40625e22 = i15;
                    int i17 = iM40625e23;
                    NetworkType networkTypeM42420d = WorkTypeConverters.m42420d(cursorM40627b.getInt(i17));
                    iM40625e23 = i17;
                    iM40625e24 = iM40625e24;
                    boolean z3 = cursorM40627b.getInt(iM40625e24) != 0;
                    boolean z4 = cursorM40627b.getInt(iM40625e25) != 0;
                    boolean z5 = cursorM40627b.getInt(iM40625e26) != 0;
                    boolean z6 = cursorM40627b.getInt(iM40625e27) != 0;
                    long j11 = cursorM40627b.getLong(iM40625e28);
                    iM40625e28 = iM40625e28;
                    int i18 = iM40625e29;
                    long j12 = cursorM40627b.getLong(i18);
                    iM40625e29 = i18;
                    int i19 = iM40625e30;
                    iM40625e30 = i19;
                    arrayList.add(new WorkSpec(string, stateM42422f, string2, string3, dataM41873g, dataM41873g2, j3, j4, j5, new Constraints(networkTypeM42420d, z3, z4, z5, z6, j11, j12, WorkTypeConverters.m42418b(cursorM40627b.isNull(i19) ? null : cursorM40627b.getBlob(i19))), i4, backoffPolicyM42419c, j6, j7, j8, j9, z2, outOfQuotaPolicyM42421e, i9, i11, j10, i14, i16));
                    iM40625e = i6;
                    i3 = i5;
                }
                cursorM40627b.close();
                roomSQLiteQuery.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorM40627b.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryM40586a;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: x */
    public WorkSpec.WorkInfoPojo mo42390x(String str) {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id=?", 1);
        if (str == null) {
            roomSQLiteQueryM40586a.mo40382C0(1);
        } else {
            roomSQLiteQueryM40586a.mo40386f(1, str);
        }
        this.f49241a.m40519d();
        this.f49241a.m40520e();
        try {
            WorkSpec.WorkInfoPojo workInfoPojo = null;
            byte[] blob = null;
            Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, true, null);
            try {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                while (cursorM40627b.moveToNext()) {
                    String string = cursorM40627b.getString(0);
                    if (((ArrayList) map.get(string)) == null) {
                        map.put(string, new ArrayList());
                    }
                    String string2 = cursorM40627b.getString(0);
                    if (((ArrayList) map2.get(string2)) == null) {
                        map2.put(string2, new ArrayList());
                    }
                }
                cursorM40627b.moveToPosition(-1);
                m42394J(map);
                m42393I(map2);
                if (cursorM40627b.moveToFirst()) {
                    String string3 = cursorM40627b.isNull(0) ? null : cursorM40627b.getString(0);
                    WorkInfo.State stateM42422f = WorkTypeConverters.m42422f(cursorM40627b.getInt(1));
                    Data dataM41873g = Data.m41873g(cursorM40627b.isNull(2) ? null : cursorM40627b.getBlob(2));
                    int i3 = cursorM40627b.getInt(3);
                    int i4 = cursorM40627b.getInt(4);
                    long j3 = cursorM40627b.getLong(13);
                    long j4 = cursorM40627b.getLong(14);
                    long j5 = cursorM40627b.getLong(15);
                    BackoffPolicy backoffPolicyM42419c = WorkTypeConverters.m42419c(cursorM40627b.getInt(16));
                    long j6 = cursorM40627b.getLong(17);
                    long j7 = cursorM40627b.getLong(18);
                    int i5 = cursorM40627b.getInt(19);
                    long j8 = cursorM40627b.getLong(20);
                    int i6 = cursorM40627b.getInt(21);
                    NetworkType networkTypeM42420d = WorkTypeConverters.m42420d(cursorM40627b.getInt(5));
                    boolean z2 = cursorM40627b.getInt(6) != 0;
                    boolean z3 = cursorM40627b.getInt(7) != 0;
                    boolean z4 = cursorM40627b.getInt(8) != 0;
                    boolean z5 = cursorM40627b.getInt(9) != 0;
                    long j9 = cursorM40627b.getLong(10);
                    long j10 = cursorM40627b.getLong(11);
                    if (!cursorM40627b.isNull(12)) {
                        blob = cursorM40627b.getBlob(12);
                    }
                    Constraints constraints = new Constraints(networkTypeM42420d, z2, z3, z4, z5, j9, j10, WorkTypeConverters.m42418b(blob));
                    ArrayList arrayList = (ArrayList) map.get(cursorM40627b.getString(0));
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    ArrayList arrayList2 = arrayList;
                    ArrayList arrayList3 = (ArrayList) map2.get(cursorM40627b.getString(0));
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    workInfoPojo = new WorkSpec.WorkInfoPojo(string3, stateM42422f, dataM41873g, j3, j4, j5, constraints, i3, backoffPolicyM42419c, j6, j7, i5, i4, j8, i6, arrayList2, arrayList3);
                }
                this.f49241a.m40517D();
                cursorM40627b.close();
                roomSQLiteQueryM40586a.release();
                this.f49241a.m40524i();
                return workInfoPojo;
            } catch (Throwable th) {
                cursorM40627b.close();
                roomSQLiteQueryM40586a.release();
                throw th;
            }
        } catch (Throwable th2) {
            this.f49241a.m40524i();
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: y */
    public WorkSpec mo42391y(String str) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        WorkSpec workSpec;
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT * FROM workspec WHERE id=?", 1);
        if (str == null) {
            roomSQLiteQueryM40586a.mo40382C0(1);
        } else {
            roomSQLiteQueryM40586a.mo40386f(1, str);
        }
        this.f49241a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49241a, roomSQLiteQueryM40586a, false, null);
        try {
            int iM40625e = CursorUtil.m40625e(cursorM40627b, "id");
            int iM40625e2 = CursorUtil.m40625e(cursorM40627b, "state");
            int iM40625e3 = CursorUtil.m40625e(cursorM40627b, "worker_class_name");
            int iM40625e4 = CursorUtil.m40625e(cursorM40627b, "input_merger_class_name");
            int iM40625e5 = CursorUtil.m40625e(cursorM40627b, "input");
            int iM40625e6 = CursorUtil.m40625e(cursorM40627b, "output");
            int iM40625e7 = CursorUtil.m40625e(cursorM40627b, "initial_delay");
            int iM40625e8 = CursorUtil.m40625e(cursorM40627b, "interval_duration");
            int iM40625e9 = CursorUtil.m40625e(cursorM40627b, "flex_duration");
            int iM40625e10 = CursorUtil.m40625e(cursorM40627b, "run_attempt_count");
            int iM40625e11 = CursorUtil.m40625e(cursorM40627b, "backoff_policy");
            int iM40625e12 = CursorUtil.m40625e(cursorM40627b, "backoff_delay_duration");
            int iM40625e13 = CursorUtil.m40625e(cursorM40627b, "last_enqueue_time");
            int iM40625e14 = CursorUtil.m40625e(cursorM40627b, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryM40586a;
            try {
                int iM40625e15 = CursorUtil.m40625e(cursorM40627b, "schedule_requested_at");
                int iM40625e16 = CursorUtil.m40625e(cursorM40627b, "run_in_foreground");
                int iM40625e17 = CursorUtil.m40625e(cursorM40627b, "out_of_quota_policy");
                int iM40625e18 = CursorUtil.m40625e(cursorM40627b, "period_count");
                int iM40625e19 = CursorUtil.m40625e(cursorM40627b, "generation");
                int iM40625e20 = CursorUtil.m40625e(cursorM40627b, "next_schedule_time_override");
                int iM40625e21 = CursorUtil.m40625e(cursorM40627b, "next_schedule_time_override_generation");
                int iM40625e22 = CursorUtil.m40625e(cursorM40627b, "stop_reason");
                int iM40625e23 = CursorUtil.m40625e(cursorM40627b, "required_network_type");
                int iM40625e24 = CursorUtil.m40625e(cursorM40627b, "requires_charging");
                int iM40625e25 = CursorUtil.m40625e(cursorM40627b, "requires_device_idle");
                int iM40625e26 = CursorUtil.m40625e(cursorM40627b, "requires_battery_not_low");
                int iM40625e27 = CursorUtil.m40625e(cursorM40627b, "requires_storage_not_low");
                int iM40625e28 = CursorUtil.m40625e(cursorM40627b, "trigger_content_update_delay");
                int iM40625e29 = CursorUtil.m40625e(cursorM40627b, "trigger_max_content_delay");
                int iM40625e30 = CursorUtil.m40625e(cursorM40627b, "content_uri_triggers");
                if (cursorM40627b.moveToFirst()) {
                    workSpec = new WorkSpec(cursorM40627b.isNull(iM40625e) ? null : cursorM40627b.getString(iM40625e), WorkTypeConverters.m42422f(cursorM40627b.getInt(iM40625e2)), cursorM40627b.isNull(iM40625e3) ? null : cursorM40627b.getString(iM40625e3), cursorM40627b.isNull(iM40625e4) ? null : cursorM40627b.getString(iM40625e4), Data.m41873g(cursorM40627b.isNull(iM40625e5) ? null : cursorM40627b.getBlob(iM40625e5)), Data.m41873g(cursorM40627b.isNull(iM40625e6) ? null : cursorM40627b.getBlob(iM40625e6)), cursorM40627b.getLong(iM40625e7), cursorM40627b.getLong(iM40625e8), cursorM40627b.getLong(iM40625e9), new Constraints(WorkTypeConverters.m42420d(cursorM40627b.getInt(iM40625e23)), cursorM40627b.getInt(iM40625e24) != 0, cursorM40627b.getInt(iM40625e25) != 0, cursorM40627b.getInt(iM40625e26) != 0, cursorM40627b.getInt(iM40625e27) != 0, cursorM40627b.getLong(iM40625e28), cursorM40627b.getLong(iM40625e29), WorkTypeConverters.m42418b(cursorM40627b.isNull(iM40625e30) ? null : cursorM40627b.getBlob(iM40625e30))), cursorM40627b.getInt(iM40625e10), WorkTypeConverters.m42419c(cursorM40627b.getInt(iM40625e11)), cursorM40627b.getLong(iM40625e12), cursorM40627b.getLong(iM40625e13), cursorM40627b.getLong(iM40625e14), cursorM40627b.getLong(iM40625e15), cursorM40627b.getInt(iM40625e16) != 0, WorkTypeConverters.m42421e(cursorM40627b.getInt(iM40625e17)), cursorM40627b.getInt(iM40625e18), cursorM40627b.getInt(iM40625e19), cursorM40627b.getLong(iM40625e20), cursorM40627b.getInt(iM40625e21), cursorM40627b.getInt(iM40625e22));
                } else {
                    workSpec = null;
                }
                cursorM40627b.close();
                roomSQLiteQuery.release();
                return workSpec;
            } catch (Throwable th) {
                th = th;
                cursorM40627b.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryM40586a;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: z */
    public int mo42392z() {
        this.f49241a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f49255o.m40608b();
        this.f49241a.m40520e();
        try {
            int iMo40383O = supportSQLiteStatementM40608b.mo40383O();
            this.f49241a.m40517D();
            return iMo40383O;
        } finally {
            this.f49241a.m40524i();
            this.f49255o.m40611h(supportSQLiteStatementM40608b);
        }
    }
}
