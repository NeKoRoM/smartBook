package com.yandex.mobile.ads.impl;

import com.monetization.ads.exo.metadata.mp4.SlowMotionData;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
final class pq1 {

    /* JADX INFO: renamed from: d */
    private static final xu1 f156828d = xu1.m142835a(':');

    /* JADX INFO: renamed from: e */
    private static final xu1 f156829e = xu1.m142835a('*');

    /* JADX INFO: renamed from: a */
    private final ArrayList f156830a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private int f156831b = 0;

    /* JADX INFO: renamed from: c */
    private int f156832c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pq1$a */
    private static final class C22265a {

        /* JADX INFO: renamed from: a */
        public final long f156833a;

        /* JADX INFO: renamed from: b */
        public final int f156834b;

        public C22265a(int i3, long j3) {
            this.f156833a = j3;
            this.f156834b = i3;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m139855a() {
        this.f156830a.clear();
        this.f156831b = 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0074  */
    /* JADX INFO: renamed from: a */
    public final void m139856a(h40 h40Var, od1 od1Var, ArrayList arrayList) throws IOException {
        char c3;
        int i3 = 4;
        int i4 = 8;
        int i5 = this.f156831b;
        if (i5 == 0) {
            long jMo135102b = h40Var.mo135102b();
            od1Var.f156251a = (jMo135102b == -1 || jMo135102b < 8) ? 0L : jMo135102b - 8;
            this.f156831b = 1;
            return;
        }
        if (i5 == 1) {
            ca1 ca1Var = new ca1(8);
            h40Var.mo135104b(ca1Var.m134762c(), 0, 8);
            this.f156832c = ca1Var.m134773k() + 8;
            if (ca1Var.m134770h() != 1397048916) {
                od1Var.f156251a = 0L;
                return;
            } else {
                od1Var.f156251a = h40Var.mo135097a() - ((long) (this.f156832c - 12));
                this.f156831b = 2;
                return;
            }
        }
        short s2 = 2817;
        if (i5 == 2) {
            long jMo135102b2 = h40Var.mo135102b();
            int i6 = this.f156832c - 20;
            ca1 ca1Var2 = new ca1(i6);
            h40Var.mo135104b(ca1Var2.m134762c(), 0, i6);
            int i7 = 0;
            while (i7 < i6 / 12) {
                ca1Var2.m134768f(2);
                short sM134775m = ca1Var2.m134775m();
                if (sM134775m == 2192 || sM134775m == 2816 || sM134775m == s2 || sM134775m == 2819 || sM134775m == 2820) {
                    this.f156830a.add(new C22265a(ca1Var2.m134773k(), (jMo135102b2 - ((long) this.f156832c)) - ((long) ca1Var2.m134773k())));
                } else {
                    ca1Var2.m134768f(8);
                }
                i7++;
                s2 = 2817;
            }
            if (this.f156830a.isEmpty()) {
                od1Var.f156251a = 0L;
                return;
            } else {
                this.f156831b = 3;
                od1Var.f156251a = ((C22265a) this.f156830a.get(0)).f156833a;
                return;
            }
        }
        if (i5 != 3) {
            throw new IllegalStateException();
        }
        long jMo135097a = h40Var.mo135097a();
        int iMo135102b = (int) ((h40Var.mo135102b() - h40Var.mo135097a()) - ((long) this.f156832c));
        ca1 ca1Var3 = new ca1(iMo135102b);
        h40Var.mo135104b(ca1Var3.m134762c(), 0, iMo135102b);
        int i8 = 0;
        while (i8 < this.f156830a.size()) {
            C22265a c22265a = (C22265a) this.f156830a.get(i8);
            ca1Var3.m134766e((int) (c22265a.f156833a - jMo135097a));
            ca1Var3.m134768f(i3);
            int iM134773k = ca1Var3.m134773k();
            Charset charset = C21557em.f152019c;
            String strM134754a = ca1Var3.m134754a(iM134773k, charset);
            strM134754a.hashCode();
            switch (strM134754a) {
                case "SlowMotion_Data":
                    c3 = 2192;
                    break;
                case "Super_SlowMotion_Edit_Data":
                    c3 = 2819;
                    break;
                case "Super_SlowMotion_Data":
                    c3 = 2816;
                    break;
                case "Super_SlowMotion_Deflickering_On":
                    c3 = 2820;
                    break;
                case "Super_SlowMotion_BGM":
                    c3 = 2817;
                    break;
                default:
                    throw ga1.m136630a("Invalid SEF name", (Exception) null);
            }
            int i9 = c22265a.f156834b - (iM134773k + i4);
            if (c3 == 2192) {
                ArrayList arrayList2 = new ArrayList();
                List<String> listM142836a = f156829e.m142836a(ca1Var3.m134754a(i9, charset));
                for (int i10 = 0; i10 < listM142836a.size(); i10++) {
                    List<String> listM142836a2 = f156828d.m142836a(listM142836a.get(i10));
                    if (listM142836a2.size() != 3) {
                        throw ga1.m136630a((String) null, (Exception) null);
                    }
                    try {
                        arrayList2.add(new SlowMotionData.Segment(1 << (Integer.parseInt(listM142836a2.get(2)) - 1), Long.parseLong(listM142836a2.get(0)), Long.parseLong(listM142836a2.get(1))));
                    } catch (NumberFormatException e3) {
                        throw ga1.m136630a((String) null, (Exception) e3);
                    }
                }
                arrayList.add(new SlowMotionData(arrayList2));
            } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                throw new IllegalStateException();
            }
            i8++;
            i3 = 4;
            i4 = 8;
        }
        od1Var.f156251a = 0L;
    }
}
