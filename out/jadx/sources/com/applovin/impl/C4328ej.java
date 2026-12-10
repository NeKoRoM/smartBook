package com.applovin.impl;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.ej */
/* JADX INFO: loaded from: classes9.dex */
final class C4328ej extends AbstractC5284xl {

    /* JADX INFO: renamed from: b */
    private long f54272b;

    /* JADX INFO: renamed from: c */
    private long[] f54273c;

    /* JADX INFO: renamed from: d */
    private long[] f54274d;

    public C4328ej() {
        super(new C4427h7());
        this.f54272b = C16907C.TIME_UNSET;
        this.f54273c = new long[0];
        this.f54274d = new long[0];
    }

    /* JADX INFO: renamed from: a */
    private static Object m47642a(C4177ah c4177ah, int i3) {
        if (i3 == 8) {
            return m47646e(c4177ah);
        }
        if (i3 == 10) {
            return m47648g(c4177ah);
        }
        if (i3 == 11) {
            return m47644c(c4177ah);
        }
        if (i3 == 0) {
            return m47645d(c4177ah);
        }
        if (i3 == 1) {
            return m47643b(c4177ah);
        }
        if (i3 == 2) {
            return m47649h(c4177ah);
        }
        if (i3 != 3) {
            return null;
        }
        return m47647f(c4177ah);
    }

    /* JADX INFO: renamed from: b */
    private static Boolean m47643b(C4177ah c4177ah) {
        return Boolean.valueOf(c4177ah.m46111w() == 1);
    }

    /* JADX INFO: renamed from: c */
    private static Date m47644c(C4177ah c4177ah) {
        Date date = new Date((long) m47645d(c4177ah).doubleValue());
        c4177ah.m46095g(2);
        return date;
    }

    /* JADX INFO: renamed from: d */
    private static Double m47645d(C4177ah c4177ah) {
        return Double.valueOf(Double.longBitsToDouble(c4177ah.m46107s()));
    }

    /* JADX INFO: renamed from: e */
    private static HashMap m47646e(C4177ah c4177ah) {
        int iM46072A = c4177ah.m46072A();
        HashMap map = new HashMap(iM46072A);
        for (int i3 = 0; i3 < iM46072A; i3++) {
            String strM47649h = m47649h(c4177ah);
            Object objM47642a = m47642a(c4177ah, m47650i(c4177ah));
            if (objM47642a != null) {
                map.put(strM47649h, objM47642a);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: f */
    private static HashMap m47647f(C4177ah c4177ah) {
        HashMap map = new HashMap();
        while (true) {
            String strM47649h = m47649h(c4177ah);
            int iM47650i = m47650i(c4177ah);
            if (iM47650i == 9) {
                return map;
            }
            Object objM47642a = m47642a(c4177ah, iM47650i);
            if (objM47642a != null) {
                map.put(strM47649h, objM47642a);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private static ArrayList m47648g(C4177ah c4177ah) {
        int iM46072A = c4177ah.m46072A();
        ArrayList arrayList = new ArrayList(iM46072A);
        for (int i3 = 0; i3 < iM46072A; i3++) {
            Object objM47642a = m47642a(c4177ah, m47650i(c4177ah));
            if (objM47642a != null) {
                arrayList.add(objM47642a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private static String m47649h(C4177ah c4177ah) {
        int iM46074C = c4177ah.m46074C();
        int iM46088d = c4177ah.m46088d();
        c4177ah.m46095g(iM46074C);
        return new String(c4177ah.m46087c(), iM46088d, iM46074C);
    }

    /* JADX INFO: renamed from: i */
    private static int m47650i(C4177ah c4177ah) {
        return c4177ah.m46111w();
    }

    /* JADX INFO: renamed from: a */
    public long m47651a() {
        return this.f54272b;
    }

    @Override // com.applovin.impl.AbstractC5284xl
    /* JADX INFO: renamed from: a */
    protected boolean mo47652a(C4177ah c4177ah) {
        return true;
    }

    @Override // com.applovin.impl.AbstractC5284xl
    /* JADX INFO: renamed from: b */
    protected boolean mo47653b(C4177ah c4177ah, long j3) {
        if (m47650i(c4177ah) != 2 || !"onMetaData".equals(m47649h(c4177ah)) || m47650i(c4177ah) != 8) {
            return false;
        }
        HashMap mapM47646e = m47646e(c4177ah);
        Object obj = mapM47646e.get(IronSourceConstants.EVENTS_DURATION);
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f54272b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapM47646e.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f54273c = new long[size];
                this.f54274d = new long[size];
                for (int i3 = 0; i3 < size; i3++) {
                    Object obj5 = list.get(i3);
                    Object obj6 = list2.get(i3);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f54273c = new long[0];
                        this.f54274d = new long[0];
                        break;
                    }
                    this.f54273c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f54274d[i3] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public long[] m47654b() {
        return this.f54274d;
    }

    /* JADX INFO: renamed from: c */
    public long[] m47655c() {
        return this.f54273c;
    }
}
