package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.p010db.SupportSQLiteQuery;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.WorkInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class RawWorkInfoDao_Impl implements RawWorkInfoDao {

    /* JADX INFO: renamed from: a */
    private final RoomDatabase f49155a;

    /* JADX INFO: renamed from: androidx.work.impl.model.RawWorkInfoDao_Impl$1 */
    /* JADX INFO: loaded from: classes6.dex */
    class CallableC36511 implements Callable<List<WorkSpec.WorkInfoPojo>> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SupportSQLiteQuery f49156b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ RawWorkInfoDao_Impl f49157c;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List call() {
            Data dataM41873g;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            Set setM42418b;
            Cursor cursorM40627b = DBUtil.m40627b(this.f49157c.f49155a, this.f49156b, true, null);
            try {
                int iM40624d = CursorUtil.m40624d(cursorM40627b, "id");
                int iM40624d2 = CursorUtil.m40624d(cursorM40627b, "state");
                int iM40624d3 = CursorUtil.m40624d(cursorM40627b, "output");
                int iM40624d4 = CursorUtil.m40624d(cursorM40627b, "initial_delay");
                int iM40624d5 = CursorUtil.m40624d(cursorM40627b, "interval_duration");
                int iM40624d6 = CursorUtil.m40624d(cursorM40627b, "flex_duration");
                int iM40624d7 = CursorUtil.m40624d(cursorM40627b, "run_attempt_count");
                int iM40624d8 = CursorUtil.m40624d(cursorM40627b, "backoff_policy");
                int iM40624d9 = CursorUtil.m40624d(cursorM40627b, "backoff_delay_duration");
                int iM40624d10 = CursorUtil.m40624d(cursorM40627b, "last_enqueue_time");
                int iM40624d11 = CursorUtil.m40624d(cursorM40627b, "period_count");
                int iM40624d12 = CursorUtil.m40624d(cursorM40627b, "generation");
                int iM40624d13 = CursorUtil.m40624d(cursorM40627b, "next_schedule_time_override");
                int iM40624d14 = CursorUtil.m40624d(cursorM40627b, "stop_reason");
                int iM40624d15 = CursorUtil.m40624d(cursorM40627b, "required_network_type");
                int iM40624d16 = CursorUtil.m40624d(cursorM40627b, "requires_charging");
                int iM40624d17 = CursorUtil.m40624d(cursorM40627b, "requires_device_idle");
                int iM40624d18 = CursorUtil.m40624d(cursorM40627b, "requires_battery_not_low");
                int iM40624d19 = CursorUtil.m40624d(cursorM40627b, "requires_storage_not_low");
                int iM40624d20 = CursorUtil.m40624d(cursorM40627b, "trigger_content_update_delay");
                int iM40624d21 = CursorUtil.m40624d(cursorM40627b, "trigger_max_content_delay");
                int iM40624d22 = CursorUtil.m40624d(cursorM40627b, "content_uri_triggers");
                HashMap map = new HashMap();
                int i3 = iM40624d13;
                HashMap map2 = new HashMap();
                while (cursorM40627b.moveToNext()) {
                    int i4 = iM40624d12;
                    String string = cursorM40627b.getString(iM40624d);
                    if (((ArrayList) map.get(string)) == null) {
                        map.put(string, new ArrayList());
                    }
                    String string2 = cursorM40627b.getString(iM40624d);
                    if (((ArrayList) map2.get(string2)) == null) {
                        map2.put(string2, new ArrayList());
                    }
                    iM40624d12 = i4;
                    iM40624d11 = iM40624d11;
                }
                int i5 = iM40624d11;
                int i6 = iM40624d12;
                cursorM40627b.moveToPosition(-1);
                this.f49157c.m42305c(map);
                this.f49157c.m42304b(map2);
                ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                while (cursorM40627b.moveToNext()) {
                    String string3 = (iM40624d == -1 || cursorM40627b.isNull(iM40624d)) ? null : cursorM40627b.getString(iM40624d);
                    WorkInfo.State stateM42422f = iM40624d2 == -1 ? null : WorkTypeConverters.m42422f(cursorM40627b.getInt(iM40624d2));
                    if (iM40624d3 == -1) {
                        dataM41873g = null;
                    } else {
                        dataM41873g = Data.m41873g(cursorM40627b.isNull(iM40624d3) ? null : cursorM40627b.getBlob(iM40624d3));
                    }
                    long j3 = iM40624d4 == -1 ? 0L : cursorM40627b.getLong(iM40624d4);
                    long j4 = iM40624d5 == -1 ? 0L : cursorM40627b.getLong(iM40624d5);
                    long j5 = iM40624d6 == -1 ? 0L : cursorM40627b.getLong(iM40624d6);
                    int i7 = iM40624d7 == -1 ? 0 : cursorM40627b.getInt(iM40624d7);
                    BackoffPolicy backoffPolicyM42419c = iM40624d8 == -1 ? null : WorkTypeConverters.m42419c(cursorM40627b.getInt(iM40624d8));
                    long j6 = iM40624d9 == -1 ? 0L : cursorM40627b.getLong(iM40624d9);
                    long j7 = iM40624d10 == -1 ? 0L : cursorM40627b.getLong(iM40624d10);
                    int i8 = i5 == -1 ? 0 : cursorM40627b.getInt(i5);
                    int i9 = i6;
                    int i10 = i5;
                    int i11 = i9 == -1 ? 0 : cursorM40627b.getInt(i9);
                    int i12 = i3;
                    long j8 = i12 == -1 ? 0L : cursorM40627b.getLong(i12);
                    int i13 = iM40624d14;
                    int i14 = i13 == -1 ? 0 : cursorM40627b.getInt(i13);
                    int i15 = iM40624d15;
                    NetworkType networkTypeM42420d = i15 == -1 ? null : WorkTypeConverters.m42420d(cursorM40627b.getInt(i15));
                    int i16 = iM40624d16;
                    if (i16 == -1) {
                        z2 = false;
                    } else {
                        z2 = cursorM40627b.getInt(i16) != 0;
                    }
                    int i17 = iM40624d17;
                    if (i17 == -1) {
                        z3 = false;
                    } else {
                        z3 = cursorM40627b.getInt(i17) != 0;
                    }
                    int i18 = iM40624d18;
                    if (i18 == -1) {
                        z4 = false;
                    } else {
                        z4 = cursorM40627b.getInt(i18) != 0;
                    }
                    int i19 = iM40624d19;
                    if (i19 == -1) {
                        z5 = false;
                    } else {
                        z5 = cursorM40627b.getInt(i19) != 0;
                    }
                    int i20 = iM40624d20;
                    long j9 = i20 == -1 ? 0L : cursorM40627b.getLong(i20);
                    int i21 = iM40624d21;
                    long j10 = i21 != -1 ? cursorM40627b.getLong(i21) : 0L;
                    int i22 = iM40624d22;
                    if (i22 == -1) {
                        setM42418b = null;
                    } else {
                        setM42418b = WorkTypeConverters.m42418b(cursorM40627b.isNull(i22) ? null : cursorM40627b.getBlob(i22));
                    }
                    Constraints constraints = new Constraints(networkTypeM42420d, z2, z3, z4, z5, j9, j10, setM42418b);
                    ArrayList arrayList2 = (ArrayList) map.get(cursorM40627b.getString(iM40624d));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    ArrayList arrayList3 = arrayList2;
                    ArrayList arrayList4 = (ArrayList) map2.get(cursorM40627b.getString(iM40624d));
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateM42422f, dataM41873g, j3, j4, j5, constraints, i7, backoffPolicyM42419c, j6, j7, i8, i11, j8, i14, arrayList3, arrayList4));
                    i5 = i10;
                    i6 = i9;
                    i3 = i12;
                    iM40624d14 = i13;
                    iM40624d15 = i15;
                    iM40624d16 = i16;
                    iM40624d17 = i17;
                    iM40624d18 = i18;
                    iM40624d19 = i19;
                    iM40624d20 = i20;
                    iM40624d21 = i21;
                    iM40624d22 = i22;
                }
                return arrayList;
            } finally {
                cursorM40627b.close();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.RawWorkInfoDao_Impl$2 */
    /* JADX INFO: loaded from: classes14.dex */
    class CallableC36522 implements Callable<List<WorkSpec.WorkInfoPojo>> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SupportSQLiteQuery f49158b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ RawWorkInfoDao_Impl f49159c;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List call() {
            Data dataM41873g;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            Set setM42418b;
            Cursor cursorM40627b = DBUtil.m40627b(this.f49159c.f49155a, this.f49158b, true, null);
            try {
                int iM40624d = CursorUtil.m40624d(cursorM40627b, "id");
                int iM40624d2 = CursorUtil.m40624d(cursorM40627b, "state");
                int iM40624d3 = CursorUtil.m40624d(cursorM40627b, "output");
                int iM40624d4 = CursorUtil.m40624d(cursorM40627b, "initial_delay");
                int iM40624d5 = CursorUtil.m40624d(cursorM40627b, "interval_duration");
                int iM40624d6 = CursorUtil.m40624d(cursorM40627b, "flex_duration");
                int iM40624d7 = CursorUtil.m40624d(cursorM40627b, "run_attempt_count");
                int iM40624d8 = CursorUtil.m40624d(cursorM40627b, "backoff_policy");
                int iM40624d9 = CursorUtil.m40624d(cursorM40627b, "backoff_delay_duration");
                int iM40624d10 = CursorUtil.m40624d(cursorM40627b, "last_enqueue_time");
                int iM40624d11 = CursorUtil.m40624d(cursorM40627b, "period_count");
                int iM40624d12 = CursorUtil.m40624d(cursorM40627b, "generation");
                int iM40624d13 = CursorUtil.m40624d(cursorM40627b, "next_schedule_time_override");
                int iM40624d14 = CursorUtil.m40624d(cursorM40627b, "stop_reason");
                int iM40624d15 = CursorUtil.m40624d(cursorM40627b, "required_network_type");
                int iM40624d16 = CursorUtil.m40624d(cursorM40627b, "requires_charging");
                int iM40624d17 = CursorUtil.m40624d(cursorM40627b, "requires_device_idle");
                int iM40624d18 = CursorUtil.m40624d(cursorM40627b, "requires_battery_not_low");
                int iM40624d19 = CursorUtil.m40624d(cursorM40627b, "requires_storage_not_low");
                int iM40624d20 = CursorUtil.m40624d(cursorM40627b, "trigger_content_update_delay");
                int iM40624d21 = CursorUtil.m40624d(cursorM40627b, "trigger_max_content_delay");
                int iM40624d22 = CursorUtil.m40624d(cursorM40627b, "content_uri_triggers");
                HashMap map = new HashMap();
                int i3 = iM40624d13;
                HashMap map2 = new HashMap();
                while (cursorM40627b.moveToNext()) {
                    int i4 = iM40624d12;
                    String string = cursorM40627b.getString(iM40624d);
                    if (((ArrayList) map.get(string)) == null) {
                        map.put(string, new ArrayList());
                    }
                    String string2 = cursorM40627b.getString(iM40624d);
                    if (((ArrayList) map2.get(string2)) == null) {
                        map2.put(string2, new ArrayList());
                    }
                    iM40624d12 = i4;
                    iM40624d11 = iM40624d11;
                }
                int i5 = iM40624d11;
                int i6 = iM40624d12;
                cursorM40627b.moveToPosition(-1);
                this.f49159c.m42305c(map);
                this.f49159c.m42304b(map2);
                ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                while (cursorM40627b.moveToNext()) {
                    String string3 = (iM40624d == -1 || cursorM40627b.isNull(iM40624d)) ? null : cursorM40627b.getString(iM40624d);
                    WorkInfo.State stateM42422f = iM40624d2 == -1 ? null : WorkTypeConverters.m42422f(cursorM40627b.getInt(iM40624d2));
                    if (iM40624d3 == -1) {
                        dataM41873g = null;
                    } else {
                        dataM41873g = Data.m41873g(cursorM40627b.isNull(iM40624d3) ? null : cursorM40627b.getBlob(iM40624d3));
                    }
                    long j3 = iM40624d4 == -1 ? 0L : cursorM40627b.getLong(iM40624d4);
                    long j4 = iM40624d5 == -1 ? 0L : cursorM40627b.getLong(iM40624d5);
                    long j5 = iM40624d6 == -1 ? 0L : cursorM40627b.getLong(iM40624d6);
                    int i7 = iM40624d7 == -1 ? 0 : cursorM40627b.getInt(iM40624d7);
                    BackoffPolicy backoffPolicyM42419c = iM40624d8 == -1 ? null : WorkTypeConverters.m42419c(cursorM40627b.getInt(iM40624d8));
                    long j6 = iM40624d9 == -1 ? 0L : cursorM40627b.getLong(iM40624d9);
                    long j7 = iM40624d10 == -1 ? 0L : cursorM40627b.getLong(iM40624d10);
                    int i8 = i5 == -1 ? 0 : cursorM40627b.getInt(i5);
                    int i9 = i6;
                    int i10 = i5;
                    int i11 = i9 == -1 ? 0 : cursorM40627b.getInt(i9);
                    int i12 = i3;
                    long j8 = i12 == -1 ? 0L : cursorM40627b.getLong(i12);
                    int i13 = iM40624d14;
                    int i14 = i13 == -1 ? 0 : cursorM40627b.getInt(i13);
                    int i15 = iM40624d15;
                    NetworkType networkTypeM42420d = i15 == -1 ? null : WorkTypeConverters.m42420d(cursorM40627b.getInt(i15));
                    int i16 = iM40624d16;
                    if (i16 == -1) {
                        z2 = false;
                    } else {
                        z2 = cursorM40627b.getInt(i16) != 0;
                    }
                    int i17 = iM40624d17;
                    if (i17 == -1) {
                        z3 = false;
                    } else {
                        z3 = cursorM40627b.getInt(i17) != 0;
                    }
                    int i18 = iM40624d18;
                    if (i18 == -1) {
                        z4 = false;
                    } else {
                        z4 = cursorM40627b.getInt(i18) != 0;
                    }
                    int i19 = iM40624d19;
                    if (i19 == -1) {
                        z5 = false;
                    } else {
                        z5 = cursorM40627b.getInt(i19) != 0;
                    }
                    int i20 = iM40624d20;
                    long j9 = i20 == -1 ? 0L : cursorM40627b.getLong(i20);
                    int i21 = iM40624d21;
                    long j10 = i21 != -1 ? cursorM40627b.getLong(i21) : 0L;
                    int i22 = iM40624d22;
                    if (i22 == -1) {
                        setM42418b = null;
                    } else {
                        setM42418b = WorkTypeConverters.m42418b(cursorM40627b.isNull(i22) ? null : cursorM40627b.getBlob(i22));
                    }
                    Constraints constraints = new Constraints(networkTypeM42420d, z2, z3, z4, z5, j9, j10, setM42418b);
                    ArrayList arrayList2 = (ArrayList) map.get(cursorM40627b.getString(iM40624d));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    ArrayList arrayList3 = arrayList2;
                    ArrayList arrayList4 = (ArrayList) map2.get(cursorM40627b.getString(iM40624d));
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateM42422f, dataM41873g, j3, j4, j5, constraints, i7, backoffPolicyM42419c, j6, j7, i8, i11, j8, i14, arrayList3, arrayList4));
                    i5 = i10;
                    i6 = i9;
                    i3 = i12;
                    iM40624d14 = i13;
                    iM40624d15 = i15;
                    iM40624d16 = i16;
                    iM40624d17 = i17;
                    iM40624d18 = i18;
                    iM40624d19 = i19;
                    iM40624d20 = i20;
                    iM40624d21 = i21;
                    iM40624d22 = i22;
                }
                return arrayList;
            } finally {
                cursorM40627b.close();
            }
        }
    }

    public RawWorkInfoDao_Impl(RoomDatabase roomDatabase) {
        this.f49155a = roomDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m42304b(HashMap map) {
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
                m42304b(map2);
                map2 = new HashMap(999);
            }
            if (i3 > 0) {
                m42304b(map2);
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
        Cursor cursorM40627b = DBUtil.m40627b(this.f49155a, roomSQLiteQueryM40586a, false, null);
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
    /* JADX INFO: renamed from: c */
    public void m42305c(HashMap map) {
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
                m42305c(map2);
                map2 = new HashMap(999);
            }
            if (i3 > 0) {
                m42305c(map2);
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
        Cursor cursorM40627b = DBUtil.m40627b(this.f49155a, roomSQLiteQueryM40586a, false, null);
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

    /* JADX INFO: renamed from: g */
    public static List m42309g() {
        return Collections.emptyList();
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    /* JADX INFO: renamed from: a */
    public List mo42303a(SupportSQLiteQuery supportSQLiteQuery) {
        Data dataM41873g;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Set setM42418b;
        this.f49155a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f49155a, supportSQLiteQuery, true, null);
        try {
            int iM40624d = CursorUtil.m40624d(cursorM40627b, "id");
            int iM40624d2 = CursorUtil.m40624d(cursorM40627b, "state");
            int iM40624d3 = CursorUtil.m40624d(cursorM40627b, "output");
            int iM40624d4 = CursorUtil.m40624d(cursorM40627b, "initial_delay");
            int iM40624d5 = CursorUtil.m40624d(cursorM40627b, "interval_duration");
            int iM40624d6 = CursorUtil.m40624d(cursorM40627b, "flex_duration");
            int iM40624d7 = CursorUtil.m40624d(cursorM40627b, "run_attempt_count");
            int iM40624d8 = CursorUtil.m40624d(cursorM40627b, "backoff_policy");
            int iM40624d9 = CursorUtil.m40624d(cursorM40627b, "backoff_delay_duration");
            int iM40624d10 = CursorUtil.m40624d(cursorM40627b, "last_enqueue_time");
            int iM40624d11 = CursorUtil.m40624d(cursorM40627b, "period_count");
            int iM40624d12 = CursorUtil.m40624d(cursorM40627b, "generation");
            int iM40624d13 = CursorUtil.m40624d(cursorM40627b, "next_schedule_time_override");
            int iM40624d14 = CursorUtil.m40624d(cursorM40627b, "stop_reason");
            int iM40624d15 = CursorUtil.m40624d(cursorM40627b, "required_network_type");
            int iM40624d16 = CursorUtil.m40624d(cursorM40627b, "requires_charging");
            int iM40624d17 = CursorUtil.m40624d(cursorM40627b, "requires_device_idle");
            int iM40624d18 = CursorUtil.m40624d(cursorM40627b, "requires_battery_not_low");
            int iM40624d19 = CursorUtil.m40624d(cursorM40627b, "requires_storage_not_low");
            int iM40624d20 = CursorUtil.m40624d(cursorM40627b, "trigger_content_update_delay");
            int iM40624d21 = CursorUtil.m40624d(cursorM40627b, "trigger_max_content_delay");
            int iM40624d22 = CursorUtil.m40624d(cursorM40627b, "content_uri_triggers");
            HashMap map = new HashMap();
            int i3 = iM40624d13;
            HashMap map2 = new HashMap();
            while (cursorM40627b.moveToNext()) {
                int i4 = iM40624d12;
                String string = cursorM40627b.getString(iM40624d);
                if (((ArrayList) map.get(string)) == null) {
                    map.put(string, new ArrayList());
                }
                String string2 = cursorM40627b.getString(iM40624d);
                if (((ArrayList) map2.get(string2)) == null) {
                    map2.put(string2, new ArrayList());
                }
                iM40624d12 = i4;
                iM40624d11 = iM40624d11;
            }
            int i5 = iM40624d11;
            int i6 = iM40624d12;
            cursorM40627b.moveToPosition(-1);
            m42305c(map);
            m42304b(map2);
            ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
            while (cursorM40627b.moveToNext()) {
                String string3 = (iM40624d == -1 || cursorM40627b.isNull(iM40624d)) ? null : cursorM40627b.getString(iM40624d);
                WorkInfo.State stateM42422f = iM40624d2 == -1 ? null : WorkTypeConverters.m42422f(cursorM40627b.getInt(iM40624d2));
                if (iM40624d3 == -1) {
                    dataM41873g = null;
                } else {
                    dataM41873g = Data.m41873g(cursorM40627b.isNull(iM40624d3) ? null : cursorM40627b.getBlob(iM40624d3));
                }
                long j3 = iM40624d4 == -1 ? 0L : cursorM40627b.getLong(iM40624d4);
                long j4 = iM40624d5 == -1 ? 0L : cursorM40627b.getLong(iM40624d5);
                long j5 = iM40624d6 == -1 ? 0L : cursorM40627b.getLong(iM40624d6);
                int i7 = iM40624d7 == -1 ? 0 : cursorM40627b.getInt(iM40624d7);
                BackoffPolicy backoffPolicyM42419c = iM40624d8 == -1 ? null : WorkTypeConverters.m42419c(cursorM40627b.getInt(iM40624d8));
                long j6 = iM40624d9 == -1 ? 0L : cursorM40627b.getLong(iM40624d9);
                long j7 = iM40624d10 == -1 ? 0L : cursorM40627b.getLong(iM40624d10);
                int i8 = i5 == -1 ? 0 : cursorM40627b.getInt(i5);
                int i9 = i6;
                int i10 = i5;
                int i11 = i9 == -1 ? 0 : cursorM40627b.getInt(i9);
                int i12 = i3;
                long j8 = i12 == -1 ? 0L : cursorM40627b.getLong(i12);
                int i13 = iM40624d14;
                int i14 = i13 == -1 ? 0 : cursorM40627b.getInt(i13);
                int i15 = iM40624d15;
                NetworkType networkTypeM42420d = i15 == -1 ? null : WorkTypeConverters.m42420d(cursorM40627b.getInt(i15));
                int i16 = iM40624d16;
                if (i16 == -1) {
                    z2 = false;
                } else {
                    z2 = cursorM40627b.getInt(i16) != 0;
                }
                int i17 = iM40624d17;
                if (i17 == -1) {
                    z3 = false;
                } else {
                    z3 = cursorM40627b.getInt(i17) != 0;
                }
                int i18 = iM40624d18;
                if (i18 == -1) {
                    z4 = false;
                } else {
                    z4 = cursorM40627b.getInt(i18) != 0;
                }
                int i19 = iM40624d19;
                if (i19 == -1) {
                    z5 = false;
                } else {
                    z5 = cursorM40627b.getInt(i19) != 0;
                }
                int i20 = iM40624d20;
                long j9 = i20 == -1 ? 0L : cursorM40627b.getLong(i20);
                int i21 = iM40624d21;
                long j10 = i21 != -1 ? cursorM40627b.getLong(i21) : 0L;
                int i22 = iM40624d22;
                if (i22 == -1) {
                    setM42418b = null;
                } else {
                    setM42418b = WorkTypeConverters.m42418b(cursorM40627b.isNull(i22) ? null : cursorM40627b.getBlob(i22));
                }
                Constraints constraints = new Constraints(networkTypeM42420d, z2, z3, z4, z5, j9, j10, setM42418b);
                ArrayList arrayList2 = (ArrayList) map.get(cursorM40627b.getString(iM40624d));
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                ArrayList arrayList3 = arrayList2;
                ArrayList arrayList4 = (ArrayList) map2.get(cursorM40627b.getString(iM40624d));
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateM42422f, dataM41873g, j3, j4, j5, constraints, i7, backoffPolicyM42419c, j6, j7, i8, i11, j8, i14, arrayList3, arrayList4));
                i5 = i10;
                i6 = i9;
                i3 = i12;
                iM40624d14 = i13;
                iM40624d15 = i15;
                iM40624d16 = i16;
                iM40624d17 = i17;
                iM40624d18 = i18;
                iM40624d19 = i19;
                iM40624d20 = i20;
                iM40624d21 = i21;
                iM40624d22 = i22;
            }
            return arrayList;
        } finally {
            cursorM40627b.close();
        }
    }
}
