package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Splitter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.mj */
/* JADX INFO: loaded from: classes6.dex */
final class C4724mj {

    /* JADX INFO: renamed from: d */
    private static final Splitter f56787d = Splitter.m45502on(':');

    /* JADX INFO: renamed from: e */
    private static final Splitter f56788e = Splitter.m45502on('*');

    /* JADX INFO: renamed from: a */
    private final List f56789a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private int f56790b = 0;

    /* JADX INFO: renamed from: c */
    private int f56791c;

    /* JADX INFO: renamed from: com.applovin.impl.mj$a */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public final int f56792a;

        /* JADX INFO: renamed from: b */
        public final long f56793b;

        /* JADX INFO: renamed from: c */
        public final int f56794c;

        public a(int i3, long j3, int i4) {
            this.f56792a = i3;
            this.f56793b = j3;
            this.f56794c = i4;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m50140a(String str) throws C4250ch {
        str.hashCode();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw C4250ch.m46849a("Invalid SEF name", null);
        }
    }

    /* JADX INFO: renamed from: a */
    private static C4513jk m50141a(C4177ah c4177ah, int i3) throws C4250ch {
        ArrayList arrayList = new ArrayList();
        List<String> listSplitToList = f56788e.splitToList(c4177ah.m46086c(i3));
        for (int i4 = 0; i4 < listSplitToList.size(); i4++) {
            List<String> listSplitToList2 = f56787d.splitToList(listSplitToList.get(i4));
            if (listSplitToList2.size() != 3) {
                throw C4250ch.m46849a(null, null);
            }
            try {
                arrayList.add(new C4513jk.b(Long.parseLong(listSplitToList2.get(0)), Long.parseLong(listSplitToList2.get(1)), 1 << (Integer.parseInt(listSplitToList2.get(2)) - 1)));
            } catch (NumberFormatException e3) {
                throw C4250ch.m46849a(null, e3);
            }
        }
        return new C4513jk(arrayList);
    }

    /* JADX INFO: renamed from: a */
    private void m50142a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) {
        C4177ah c4177ah = new C4177ah(8);
        interfaceC4538k8.mo45813d(c4177ah.m46087c(), 0, 8);
        this.f56791c = c4177ah.m46101m() + 8;
        if (c4177ah.m46098j() != 1397048916) {
            c5132th.f59257a = 0L;
        } else {
            c5132th.f59257a = interfaceC4538k8.mo45814f() - ((long) (this.f56791c - 12));
            this.f56790b = 2;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m50143a(InterfaceC4538k8 interfaceC4538k8, List list) throws C4250ch {
        long jMo45814f = interfaceC4538k8.mo45814f();
        int iMo45801a = (int) ((interfaceC4538k8.mo45801a() - interfaceC4538k8.mo45814f()) - ((long) this.f56791c));
        C4177ah c4177ah = new C4177ah(iMo45801a);
        interfaceC4538k8.mo45813d(c4177ah.m46087c(), 0, iMo45801a);
        for (int i3 = 0; i3 < this.f56789a.size(); i3++) {
            a aVar = (a) this.f56789a.get(i3);
            c4177ah.m46093f((int) (aVar.f56793b - jMo45814f));
            c4177ah.m46095g(4);
            int iM46101m = c4177ah.m46101m();
            int iM50140a = m50140a(c4177ah.m46086c(iM46101m));
            int i4 = aVar.f56794c - (iM46101m + 8);
            if (iM50140a == 2192) {
                list.add(m50141a(c4177ah, i4));
            } else if (iM50140a != 2816 && iM50140a != 2817 && iM50140a != 2819 && iM50140a != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m50144b(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) {
        long jMo45801a = interfaceC4538k8.mo45801a();
        int i3 = this.f56791c - 20;
        C4177ah c4177ah = new C4177ah(i3);
        interfaceC4538k8.mo45813d(c4177ah.m46087c(), 0, i3);
        for (int i4 = 0; i4 < i3 / 12; i4++) {
            c4177ah.m46095g(2);
            short sM46103o = c4177ah.m46103o();
            if (sM46103o == 2192 || sM46103o == 2816 || sM46103o == 2817 || sM46103o == 2819 || sM46103o == 2820) {
                this.f56789a.add(new a(sM46103o, (jMo45801a - ((long) this.f56791c)) - ((long) c4177ah.m46101m()), c4177ah.m46101m()));
            } else {
                c4177ah.m46095g(8);
            }
        }
        if (this.f56789a.isEmpty()) {
            c5132th.f59257a = 0L;
        } else {
            this.f56790b = 3;
            c5132th.f59257a = ((a) this.f56789a.get(0)).f56793b;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m50145a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th, List list) throws C4250ch {
        int i3 = this.f56790b;
        long j3 = 0;
        if (i3 == 0) {
            long jMo45801a = interfaceC4538k8.mo45801a();
            if (jMo45801a != -1 && jMo45801a >= 8) {
                j3 = jMo45801a - 8;
            }
            c5132th.f59257a = j3;
            this.f56790b = 1;
        } else if (i3 == 1) {
            m50142a(interfaceC4538k8, c5132th);
        } else if (i3 == 2) {
            m50144b(interfaceC4538k8, c5132th);
        } else {
            if (i3 != 3) {
                throw new IllegalStateException();
            }
            m50143a(interfaceC4538k8, list);
            c5132th.f59257a = 0L;
        }
        return 1;
    }

    /* JADX INFO: renamed from: a */
    public void m50146a() {
        this.f56789a.clear();
        this.f56790b = 0;
    }
}
