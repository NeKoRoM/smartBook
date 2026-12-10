package com.yandex.mobile.ads.impl;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.json.C14170v8;
import com.json.C14330zk;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes8.dex */
final class l71 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l71$a */
    /* JADX INFO: loaded from: classes13.dex */
    static class C21979a {

        /* JADX INFO: renamed from: a */
        private final String f155008a;

        /* JADX INFO: renamed from: b */
        private final sa2 f155009b;

        private C21979a(String str, sa2 sa2Var) {
            this.f155008a = str;
            this.f155009b = sa2Var;
        }
    }

    /* JADX INFO: renamed from: a */
    static d71 m138485a(kj1<?> kj1Var, long j3, List<hb0> list) {
        InterfaceC22194ok.a aVarM138248c = kj1Var.m138248c();
        if (aVarM138248c == null) {
            return new d71(304, (byte[]) null, true, j3, list);
        }
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (!list.isEmpty()) {
            Iterator<hb0> it = list.iterator();
            while (it.hasNext()) {
                treeSet.add(it.next().m136943a());
            }
        }
        ArrayList arrayList = new ArrayList(list);
        List<hb0> list2 = aVarM138248c.f156359h;
        if (list2 != null) {
            if (!list2.isEmpty()) {
                for (hb0 hb0Var : aVarM138248c.f156359h) {
                    if (!treeSet.contains(hb0Var.m136943a())) {
                        arrayList.add(hb0Var);
                    }
                }
            }
        } else if (!aVarM138248c.f156358g.isEmpty()) {
            for (Map.Entry<String, String> entry : aVarM138248c.f156358g.entrySet()) {
                if (!treeSet.contains(entry.getKey())) {
                    arrayList.add(new hb0(entry.getKey(), entry.getValue()));
                }
            }
        }
        return new d71(304, aVarM138248c.f156352a, true, j3, (List<hb0>) arrayList);
    }

    /* JADX INFO: renamed from: a */
    static C21979a m138486a(kj1<?> kj1Var, IOException iOException, long j3, @Nullable xd0 xd0Var, @Nullable byte[] bArr) throws sa2 {
        if (iOException instanceof SocketTimeoutException) {
            return new C21979a("socket", new fy1());
        }
        if (iOException instanceof MalformedURLException) {
            throw new RuntimeException("Bad URL " + kj1Var.mo138256l(), iOException);
        }
        if (xd0Var == null) {
            if (kj1Var.m138265u()) {
                return new C21979a("connection", new s71());
            }
            throw new s71(iOException);
        }
        int iM142713d = xd0Var.m142713d();
        Object[] objArr = {Integer.valueOf(iM142713d), kj1Var.mo138256l()};
        boolean z2 = ta2.f158706a;
        dl0.m135497b(objArr);
        if (bArr == null) {
            return new C21979a("network", new a71());
        }
        d71 d71Var = new d71(iM142713d, bArr, false, SystemClock.elapsedRealtime() - j3, xd0Var.m142712c());
        if (iM142713d == 401 || iM142713d == 403) {
            return new C21979a("auth", new C21478dg(d71Var));
        }
        if (iM142713d >= 400 && iM142713d <= 499) {
            throw new C22703wm(d71Var);
        }
        if (iM142713d < 500 || iM142713d > 599 || !kj1Var.m138266v()) {
            throw new uq1(d71Var);
        }
        return new C21979a(C14330zk.f104882a, new uq1(d71Var));
    }

    /* JADX INFO: renamed from: a */
    static void m138487a(long j3, kj1<?> kj1Var, byte[] bArr, int i3) {
        if (ta2.f158706a || j3 > 3000) {
            dl0.m135495a(kj1Var, Long.valueOf(j3), bArr != null ? Integer.valueOf(bArr.length) : "null", Integer.valueOf(i3), Integer.valueOf(kj1Var.m138252h().mo134014b()));
        }
    }

    /* JADX INFO: renamed from: a */
    static void m138488a(kj1<?> kj1Var, C21979a c21979a) throws sa2 {
        al1 al1VarM138252h = kj1Var.m138252h();
        int iM138254j = kj1Var.m138254j();
        try {
            al1VarM138252h.mo134013a(c21979a.f155009b);
            kj1Var.m138244a(c21979a.f155008a + "-retry [timeout=" + iM138254j + C14170v8.i.f104248e);
        } catch (sa2 e3) {
            kj1Var.m138244a(c21979a.f155008a + "-timeout-giveup [timeout=" + iM138254j + C14170v8.i.f104248e);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: a */
    static byte[] m138489a(InputStream inputStream, int i3, C21937kk c21937kk) throws Throwable {
        byte[] bArrM138269a;
        jd1 jd1Var = new jd1(c21937kk, i3);
        try {
            bArrM138269a = c21937kk.m138269a(1024);
            while (true) {
                try {
                    int i4 = inputStream.read(bArrM138269a);
                    if (i4 == -1) {
                        break;
                    }
                    jd1Var.write(bArrM138269a, 0, i4);
                } catch (Throwable th) {
                    th = th;
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                        boolean z2 = ta2.f158706a;
                        dl0.m135500e(new Object[0]);
                    }
                    c21937kk.m138268a(bArrM138269a);
                    jd1Var.close();
                    throw th;
                }
            }
            byte[] byteArray = jd1Var.toByteArray();
            try {
                inputStream.close();
            } catch (IOException unused2) {
                boolean z3 = ta2.f158706a;
                dl0.m135500e(new Object[0]);
            }
            c21937kk.m138268a(bArrM138269a);
            jd1Var.close();
            return byteArray;
        } catch (Throwable th2) {
            th = th2;
            bArrM138269a = null;
        }
    }
}
