package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
final class dn1 extends bx1 {

    /* JADX INFO: renamed from: b */
    private long f151613b;

    /* JADX INFO: renamed from: c */
    private long[] f151614c;

    /* JADX INFO: renamed from: d */
    private long[] f151615d;

    public dn1() {
        super(new f10());
        this.f151613b = C16907C.TIME_UNSET;
        this.f151614c = new long[0];
        this.f151615d = new long[0];
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static Serializable m135511a(int i3, ca1 ca1Var) {
        if (i3 == 8) {
            return m135512a(ca1Var);
        }
        if (i3 == 10) {
            int iM134786x = ca1Var.m134786x();
            ArrayList arrayList = new ArrayList(iM134786x);
            for (int i4 = 0; i4 < iM134786x; i4++) {
                Serializable serializableM135511a = m135511a(ca1Var.m134782t(), ca1Var);
                if (serializableM135511a != null) {
                    arrayList.add(serializableM135511a);
                }
            }
            return arrayList;
        }
        if (i3 == 11) {
            Date date = new Date((long) Double.longBitsToDouble(ca1Var.m134778p()));
            ca1Var.m134768f(2);
            return date;
        }
        if (i3 == 0) {
            return Double.valueOf(Double.longBitsToDouble(ca1Var.m134778p()));
        }
        if (i3 == 1) {
            return Boolean.valueOf(ca1Var.m134782t() == 1);
        }
        if (i3 == 2) {
            int iM134788z = ca1Var.m134788z();
            int iM134763d = ca1Var.m134763d();
            ca1Var.m134768f(iM134788z);
            return new String(ca1Var.m134762c(), iM134763d, iM134788z);
        }
        if (i3 != 3) {
            return null;
        }
        HashMap map = new HashMap();
        while (true) {
            int iM134788z2 = ca1Var.m134788z();
            int iM134763d2 = ca1Var.m134763d();
            ca1Var.m134768f(iM134788z2);
            String str = new String(ca1Var.m134762c(), iM134763d2, iM134788z2);
            int iM134782t = ca1Var.m134782t();
            if (iM134782t == 9) {
                return map;
            }
            Serializable serializableM135511a2 = m135511a(iM134782t, ca1Var);
            if (serializableM135511a2 != null) {
                map.put(str, serializableM135511a2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static HashMap<String, Object> m135512a(ca1 ca1Var) {
        int iM134786x = ca1Var.m134786x();
        HashMap<String, Object> map = new HashMap<>(iM134786x);
        for (int i3 = 0; i3 < iM134786x; i3++) {
            int iM134788z = ca1Var.m134788z();
            int iM134763d = ca1Var.m134763d();
            ca1Var.m134768f(iM134788z);
            String str = new String(ca1Var.m134762c(), iM134763d, iM134788z);
            Serializable serializableM135511a = m135511a(ca1Var.m134782t(), ca1Var);
            if (serializableM135511a != null) {
                map.put(str, serializableM135511a);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public final long m135513a() {
        return this.f151613b;
    }

    /* JADX INFO: renamed from: a */
    protected final boolean m135514a(long j3, ca1 ca1Var) {
        if (ca1Var.m134782t() != 2) {
            return false;
        }
        int iM134788z = ca1Var.m134788z();
        int iM134763d = ca1Var.m134763d();
        ca1Var.m134768f(iM134788z);
        if (!"onMetaData".equals(new String(ca1Var.m134762c(), iM134763d, iM134788z)) || ca1Var.m134753a() == 0 || ca1Var.m134782t() != 8) {
            return false;
        }
        HashMap<String, Object> mapM135512a = m135512a(ca1Var);
        Object obj = mapM135512a.get(IronSourceConstants.EVENTS_DURATION);
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f151613b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapM135512a.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f151614c = new long[size];
                this.f151615d = new long[size];
                for (int i3 = 0; i3 < size; i3++) {
                    Object obj5 = list.get(i3);
                    Object obj6 = list2.get(i3);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f151614c = new long[0];
                        this.f151615d = new long[0];
                        break;
                    }
                    this.f151614c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f151615d[i3] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final long[] m135515b() {
        return this.f151615d;
    }

    /* JADX INFO: renamed from: c */
    public final long[] m135516c() {
        return this.f151614c;
    }
}
