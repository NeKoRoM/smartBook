package com.dynatrace.android.agent.p191db;

import android.content.Context;
import android.database.Cursor;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.BasicSegment;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.comm.MonitoringDataPacket;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import com.unity3d.ads.metadata.PlayerMetaData;
import java.util.ArrayList;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes7.dex */
public class DataAccessObject {

    /* JADX INFO: renamed from: c */
    private static final String f68782c = Global.f68522a + "DataAccessObject";

    /* JADX INFO: renamed from: a */
    private final ParmDbHelper f68783a;

    /* JADX INFO: renamed from: b */
    private final EventsDbHelper f68784b;

    public DataAccessObject(Context context) {
        this(new EventsDbHelper(context), new ParmDbHelper(context));
    }

    public DataAccessObject(EventsDbHelper eventsDbHelper, ParmDbHelper parmDbHelper) {
        this.f68784b = eventsDbHelper;
        this.f68783a = parmDbHelper;
    }

    /* JADX INFO: renamed from: a */
    public boolean m61339a() {
        try {
            return this.f68784b.m61358a();
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61512u(f68782c, "Database error.", e3);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m61340b(long j3, long j4) {
        try {
            this.f68784b.m61361d(j3, j4);
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61510s(f68782c, "Database error.", e3);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m61341c(String str) {
        try {
            this.f68784b.m61362e(str);
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61510s(f68782c, "Database error.", e3);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m61342d(int i3) {
        try {
            this.f68784b.m61360c(EventsDbHelper.f68796f, i3);
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61512u(f68782c, "Database error.", e3);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m61343e(long j3, boolean z2) {
        try {
            this.f68784b.m61359b(j3 - 540000, z2);
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61512u(f68782c, "Database error.", e3);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m61344f(MonitoringDataEntity monitoringDataEntity) {
        try {
            this.f68784b.m61363g(monitoringDataEntity.f68801a, monitoringDataEntity.f68802b, monitoringDataEntity.f68803c, monitoringDataEntity.f68804d, monitoringDataEntity.f68805e);
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61510s(f68782c, "Database error.", e3);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m61345g() {
        try {
            this.f68783a.m61374h();
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61512u(f68782c, "Database error.", e3);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public MonitoringDataEntity m61346h(long j3, BasicSegment.UpdatableDataGenerator updatableDataGenerator, long j4) {
        String str;
        int i3;
        int i4;
        int i5;
        long j5;
        long j6;
        boolean z2;
        long j7;
        Cursor cursorM61364i = this.f68784b.m61364i();
        String str2 = null;
        if (cursorM61364i == null) {
            if (Global.f68523b) {
                Utility.m61509r(f68782c, "null cursor for fetchEvents");
            }
            return null;
        }
        if (!cursorM61364i.moveToFirst()) {
            cursorM61364i.close();
            return null;
        }
        int columnIndexOrThrow = cursorM61364i.getColumnIndexOrThrow("id");
        int columnIndexOrThrow2 = cursorM61364i.getColumnIndexOrThrow("visitor_id");
        int columnIndexOrThrow3 = cursorM61364i.getColumnIndexOrThrow("session_id");
        int columnIndexOrThrow4 = cursorM61364i.getColumnIndexOrThrow("sequence_nr");
        int columnIndexOrThrow5 = cursorM61364i.getColumnIndexOrThrow("basic_segment");
        int columnIndexOrThrow6 = cursorM61364i.getColumnIndexOrThrow("event_segment");
        int columnIndexOrThrow7 = cursorM61364i.getColumnIndexOrThrow("event_id");
        int columnIndexOrThrow8 = cursorM61364i.getColumnIndexOrThrow("session_start");
        cursorM61364i.getColumnIndexOrThrow("event_start");
        int columnIndexOrThrow9 = cursorM61364i.getColumnIndexOrThrow("multiplicity");
        int columnIndexOrThrow10 = cursorM61364i.getColumnIndexOrThrow(PlayerMetaData.KEY_SERVER_ID);
        ArrayList arrayList = new ArrayList();
        long j8 = 0;
        long j9 = -1;
        int i6 = 0;
        int length = 0;
        int i7 = 0;
        long j10 = 0;
        while (true) {
            long j11 = cursorM61364i.getLong(columnIndexOrThrow2);
            long j12 = cursorM61364i.getLong(columnIndexOrThrow3);
            int i8 = columnIndexOrThrow2;
            int i9 = cursorM61364i.getInt(columnIndexOrThrow4);
            int i10 = columnIndexOrThrow3;
            String string = cursorM61364i.getString(columnIndexOrThrow6);
            cursorM61364i.getInt(columnIndexOrThrow7);
            int i11 = columnIndexOrThrow4;
            int i12 = cursorM61364i.getInt(columnIndexOrThrow10);
            if (str2 == null) {
                String str3 = cursorM61364i.getString(columnIndexOrThrow5) + updatableDataGenerator.m60882a(cursorM61364i.getLong(columnIndexOrThrow8), cursorM61364i.getInt(columnIndexOrThrow9));
                arrayList.add(string);
                length = str3.length() + 1 + string.length();
                i7 = i12;
                j9 = cursorM61364i.getLong(columnIndexOrThrow);
                j8 = j11;
                j10 = j12;
                str2 = str3;
                i6 = i9;
            } else {
                str = str2;
                int length2 = length + 1 + string.length();
                if (j8 != j11 || j10 != j12 || i6 != i9) {
                    i3 = i7;
                    break;
                }
                i3 = i7;
                if (i3 != i12 || length2 > j3) {
                    break;
                }
                arrayList.add(string);
                length = length2;
                i7 = i3;
                j9 = cursorM61364i.getLong(columnIndexOrThrow);
                str2 = str;
            }
            if (!cursorM61364i.moveToNext()) {
                i4 = i6;
                j7 = j8;
                j5 = j10;
                j6 = j9;
                i5 = i7;
                z2 = true;
                cursorM61364i.close();
                return new MonitoringDataEntity(j7, j5, i4, i5, j6, new MonitoringDataPacket(str2, arrayList), z2);
            }
            columnIndexOrThrow2 = i8;
            columnIndexOrThrow3 = i10;
            columnIndexOrThrow4 = i11;
            columnIndexOrThrow5 = columnIndexOrThrow5;
        }
        i4 = i6;
        i5 = i3;
        j5 = j10;
        j6 = j9;
        str2 = str;
        z2 = false;
        j7 = j8;
        cursorM61364i.close();
        return new MonitoringDataEntity(j7, j5, i4, i5, j6, new MonitoringDataPacket(str2, arrayList), z2);
    }

    /* JADX INFO: renamed from: i */
    public long m61347i() {
        long jLongValue = 0;
        for (int i3 = 0; i3 < 3; i3++) {
            jLongValue += Double.valueOf(Math.random() * 65536.0d).longValue() << (i3 * 8);
        }
        return jLongValue;
    }

    /* JADX INFO: renamed from: j */
    public long m61348j() {
        try {
            Long lM61373e = this.f68783a.m61373e();
            if (lM61373e == null) {
                this.f68783a.m61371a();
            } else if (lM61373e.longValue() != 0) {
                return lM61373e.longValue();
            }
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61512u(f68782c, "Database error.", e3);
            }
        }
        long jM61347i = m61347i();
        try {
            AdkSettings.m60857e().m60864i(false);
            this.f68783a.m61376j(jM61347i);
        } catch (Exception e4) {
            if (Global.f68523b) {
                Utility.m61512u(f68782c, "Database error.", e4);
            }
        }
        return jM61347i;
    }

    /* JADX INFO: renamed from: k */
    public synchronized void m61349k(LinkedList linkedList, ServerConfiguration serverConfiguration) {
        this.f68784b.m61366k(linkedList);
        if (serverConfiguration.m61195B()) {
            for (int i3 = 0; i3 < linkedList.size(); i3++) {
                int i4 = ((DatabaseWriteQueue.DatabaseRecord) linkedList.get(i3)).f68792d;
                int i5 = EventsDbHelper.f68796f;
                if (i4 == i5) {
                    try {
                        this.f68784b.m61360c(i5, serverConfiguration.m61203r());
                        break;
                    } catch (Exception e3) {
                        if (Global.f68523b) {
                            Utility.m61510s(f68782c, "Database error.", e3);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public synchronized boolean m61350l(Session session) {
        try {
        } catch (Exception e3) {
            if (!Global.f68523b) {
                return false;
            }
            Utility.m61512u(f68782c, "can't update multiplicity", e3);
            return false;
        }
        return this.f68784b.m61367m(session);
    }

    /* JADX INFO: renamed from: m */
    public long m61351m() {
        try {
            synchronized (this.f68783a) {
                try {
                    Long lM61372d = this.f68783a.m61372d();
                    if (lM61372d == null) {
                        return -1L;
                    }
                    long jLongValue = lM61372d.longValue() + 1;
                    this.f68783a.m61375i(jLongValue);
                    return jLongValue;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61512u(f68782c, "Database error.", e3);
            }
            return -1L;
        }
    }
}
