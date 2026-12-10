package com.yandex.mobile.ads.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rg */
/* JADX INFO: loaded from: classes14.dex */
public final class C22371rg implements g40 {

    /* JADX INFO: renamed from: c */
    private int f157706c;

    /* JADX INFO: renamed from: e */
    private C22445sg f157708e;

    /* JADX INFO: renamed from: h */
    private long f157711h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private C21679gm f157712i;

    /* JADX INFO: renamed from: m */
    private int f157716m;

    /* JADX INFO: renamed from: n */
    private boolean f157717n;

    /* JADX INFO: renamed from: a */
    private final ca1 f157704a = new ca1(12);

    /* JADX INFO: renamed from: b */
    private final b f157705b = new b();

    /* JADX INFO: renamed from: d */
    private i40 f157707d = new e10();

    /* JADX INFO: renamed from: g */
    private C21679gm[] f157710g = new C21679gm[0];

    /* JADX INFO: renamed from: k */
    private long f157714k = -1;

    /* JADX INFO: renamed from: l */
    private long f157715l = -1;

    /* JADX INFO: renamed from: j */
    private int f157713j = -1;

    /* JADX INFO: renamed from: f */
    private long f157709f = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rg$a */
    /* JADX INFO: loaded from: classes7.dex */
    private class a implements lq1 {

        /* JADX INFO: renamed from: a */
        private final long f157718a;

        public a(long j3) {
            this.f157718a = j3;
        }

        @Override // com.yandex.mobile.ads.impl.lq1
        /* JADX INFO: renamed from: b */
        public final lq1.C22016a mo133863b(long j3) {
            lq1.C22016a c22016aM136754b = C22371rg.this.f157710g[0].m136754b(j3);
            int i3 = 1;
            while (true) {
                C21679gm[] c21679gmArr = C22371rg.this.f157710g;
                if (i3 >= c21679gmArr.length) {
                    return c22016aM136754b;
                }
                lq1.C22016a c22016aM136754b2 = c21679gmArr[i3].m136754b(j3);
                if (c22016aM136754b2.f155212a.f155988b < c22016aM136754b.f155212a.f155988b) {
                    c22016aM136754b = c22016aM136754b2;
                }
                i3++;
            }
        }

        @Override // com.yandex.mobile.ads.impl.lq1
        /* JADX INFO: renamed from: b */
        public final boolean mo133864b() {
            return true;
        }

        @Override // com.yandex.mobile.ads.impl.lq1
        /* JADX INFO: renamed from: c */
        public final long mo133865c() {
            return this.f157718a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rg$b */
    /* JADX INFO: loaded from: classes12.dex */
    private static class b {

        /* JADX INFO: renamed from: a */
        public int f157720a;

        /* JADX INFO: renamed from: b */
        public int f157721b;

        /* JADX INFO: renamed from: c */
        public int f157722c;

        private b() {
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x032b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00da  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e3  */
    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final int mo134116a(h40 h40Var, od1 od1Var) throws IOException {
        boolean z2;
        C21679gm c21679gm;
        long j3;
        C21679gm c21679gm2;
        if (this.f157711h != -1) {
            C21435cx c21435cx = (C21435cx) h40Var;
            long jMo135097a = c21435cx.mo135097a();
            long j4 = this.f157711h;
            if (j4 < jMo135097a || j4 > PlaybackStateCompat.ACTION_SET_REPEAT_MODE + jMo135097a) {
                od1Var.f156251a = j4;
                z2 = true;
            } else {
                c21435cx.mo135098a((int) (j4 - jMo135097a));
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.f157711h = -1L;
        if (z2) {
            return 1;
        }
        C21679gm c21679gm3 = null;
        switch (this.f157706c) {
            case 0:
                if (!mo134119a(h40Var)) {
                    throw ga1.m136630a("AVI Header List not found", (Exception) null);
                }
                ((C21435cx) h40Var).mo135098a(12);
                this.f157706c = 1;
                return 0;
            case 1:
                ((C21435cx) h40Var).mo135101a(this.f157704a.m134762c(), 0, 12, false);
                this.f157704a.m134766e(0);
                b bVar = this.f157705b;
                ca1 ca1Var = this.f157704a;
                bVar.getClass();
                bVar.f157720a = ca1Var.m134773k();
                bVar.f157721b = ca1Var.m134773k();
                bVar.f157722c = 0;
                if (bVar.f157720a != 1414744396) {
                    throw ga1.m136630a("LIST expected, found: " + bVar.f157720a, (Exception) null);
                }
                bVar.f157722c = ca1Var.m134773k();
                b bVar2 = this.f157705b;
                if (bVar2.f157722c == 1819436136) {
                    this.f157713j = bVar2.f157721b;
                    this.f157706c = 2;
                    return 0;
                }
                throw ga1.m136630a("hdrl expected, found: " + this.f157705b.f157722c, (Exception) null);
            case 2:
                int i3 = this.f157713j - 4;
                ca1 ca1Var2 = new ca1(i3);
                ((C21435cx) h40Var).mo135101a(ca1Var2.m134762c(), 0, i3, false);
                in0 in0VarM137548a = in0.m137548a(1819436136, ca1Var2);
                if (in0VarM137548a.getType() != 1819436136) {
                    throw ga1.m136630a("Unexpected header list type " + in0VarM137548a.getType(), (Exception) null);
                }
                C22445sg c22445sg = (C22445sg) in0VarM137548a.m137549a(C22445sg.class);
                if (c22445sg == null) {
                    throw ga1.m136630a("AviHeader not found", (Exception) null);
                }
                this.f157708e = c22445sg;
                this.f157709f = ((long) c22445sg.f158344c) * ((long) c22445sg.f158342a);
                ArrayList arrayList = new ArrayList();
                a12<InterfaceC22317qg> a12VarListIterator = in0VarM137548a.f153867a.listIterator(0);
                int i4 = 0;
                while (a12VarListIterator.hasNext()) {
                    InterfaceC22317qg next = a12VarListIterator.next();
                    if (next.getType() == 1819440243) {
                        in0 in0Var = (in0) next;
                        int i5 = i4 + 1;
                        C22499tg c22499tg = (C22499tg) in0Var.m137549a(C22499tg.class);
                        tv1 tv1Var = (tv1) in0Var.m137549a(tv1.class);
                        if (c22499tg == null) {
                            oo0.m139506d("AviExtractor", "Missing Stream Header");
                        } else if (tv1Var == null) {
                            oo0.m139506d("AviExtractor", "Missing Stream Format");
                        } else {
                            long jM141287a = u12.m141287a(c22499tg.f158766d, 1000000 * ((long) c22499tg.f158764b), c22499tg.f158765c);
                            k80 k80Var = tv1Var.f158991a;
                            k80.C21912a c21912aM137954a = k80Var.m137954a();
                            c21912aM137954a.m138039g(i4);
                            int i6 = c22499tg.f158767e;
                            if (i6 != 0) {
                                c21912aM137954a.m138040h(i6);
                            }
                            uv1 uv1Var = (uv1) in0Var.m137549a(uv1.class);
                            if (uv1Var != null) {
                                c21912aM137954a.m138033c(uv1Var.f159618a);
                            }
                            int iM142843c = xv0.m142843c(k80Var.f154455m);
                            if (iM142843c == 1 || iM142843c == 2) {
                                ty1 ty1VarMo135627a = this.f157707d.mo135627a(i4, iM142843c);
                                ty1VarMo135627a.mo136066a(c21912aM137954a.m138026a());
                                c21679gm = new C21679gm(i4, iM142843c, jM141287a, c22499tg.f158766d, ty1VarMo135627a);
                                this.f157709f = jM141287a;
                            }
                            if (c21679gm != null) {
                                arrayList.add(c21679gm);
                            }
                            i4 = i5;
                        }
                        c21679gm = null;
                        if (c21679gm != null) {
                            arrayList.add(c21679gm);
                        }
                        i4 = i5;
                    }
                }
                this.f157710g = (C21679gm[]) arrayList.toArray(new C21679gm[0]);
                this.f157707d.mo135628a();
                this.f157706c = 3;
                return 0;
            case 3:
                if (this.f157714k != -1) {
                    long jMo135097a2 = ((C21435cx) h40Var).mo135097a();
                    long j5 = this.f157714k;
                    if (jMo135097a2 != j5) {
                        this.f157711h = j5;
                        return 0;
                    }
                }
                C21435cx c21435cx2 = (C21435cx) h40Var;
                c21435cx2.mo135105b(this.f157704a.m134762c(), 0, 12, false);
                c21435cx2.mo135108c();
                this.f157704a.m134766e(0);
                b bVar3 = this.f157705b;
                ca1 ca1Var3 = this.f157704a;
                bVar3.getClass();
                bVar3.f157720a = ca1Var3.m134773k();
                bVar3.f157721b = ca1Var3.m134773k();
                bVar3.f157722c = 0;
                int iM134773k = this.f157704a.m134773k();
                int i7 = this.f157705b.f157720a;
                if (i7 == 1179011410) {
                    c21435cx2.mo135098a(12);
                    return 0;
                }
                if (i7 != 1414744396 || iM134773k != 1769369453) {
                    this.f157711h = c21435cx2.mo135097a() + ((long) this.f157705b.f157721b) + 8;
                    return 0;
                }
                long jMo135097a3 = c21435cx2.mo135097a();
                this.f157714k = jMo135097a3;
                this.f157715l = jMo135097a3 + ((long) this.f157705b.f157721b) + 8;
                if (!this.f157717n) {
                    C22445sg c22445sg2 = this.f157708e;
                    c22445sg2.getClass();
                    if ((c22445sg2.f158343b & 16) == 16) {
                        this.f157706c = 4;
                        this.f157711h = this.f157715l;
                        return 0;
                    }
                    this.f157707d.mo135629a(new lq1.C22017b(this.f157709f, 0L));
                    this.f157717n = true;
                }
                this.f157711h = c21435cx2.mo135097a() + 12;
                this.f157706c = 6;
                return 0;
            case 4:
                C21435cx c21435cx3 = (C21435cx) h40Var;
                c21435cx3.mo135101a(this.f157704a.m134762c(), 0, 8, false);
                this.f157704a.m134766e(0);
                int iM134773k2 = this.f157704a.m134773k();
                int iM134773k3 = this.f157704a.m134773k();
                if (iM134773k2 == 829973609) {
                    this.f157706c = 5;
                    this.f157716m = iM134773k3;
                } else {
                    this.f157711h = c21435cx3.mo135097a() + ((long) iM134773k3);
                }
                return 0;
            case 5:
                ca1 ca1Var4 = new ca1(this.f157716m);
                ((C21435cx) h40Var).mo135101a(ca1Var4.m134762c(), 0, this.f157716m, false);
                if (ca1Var4.m134753a() < 16) {
                    j3 = 0;
                } else {
                    int iM134763d = ca1Var4.m134763d();
                    ca1Var4.m134768f(8);
                    long jM134773k = ca1Var4.m134773k();
                    long j6 = this.f157714k;
                    j3 = jM134773k > j6 ? 0L : j6 + 8;
                    ca1Var4.m134766e(iM134763d);
                }
                while (ca1Var4.m134753a() >= 16) {
                    int iM134773k4 = ca1Var4.m134773k();
                    int iM134773k5 = ca1Var4.m134773k();
                    long jM134773k2 = ((long) ca1Var4.m134773k()) + j3;
                    ca1Var4.m134773k();
                    C21679gm[] c21679gmArr = this.f157710g;
                    int length = c21679gmArr.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 < length) {
                            c21679gm2 = c21679gmArr[i8];
                            if (!c21679gm2.m136752a(iM134773k4)) {
                                i8++;
                            }
                        } else {
                            c21679gm2 = null;
                        }
                    }
                    if (c21679gm2 != null) {
                        if ((iM134773k5 & 16) == 16) {
                            c21679gm2.m136751a(jM134773k2);
                        }
                        c21679gm2.m136755b();
                    }
                }
                for (C21679gm c21679gm4 : this.f157710g) {
                    c21679gm4.m136750a();
                }
                this.f157717n = true;
                this.f157707d.mo135629a(new a(this.f157709f));
                this.f157706c = 6;
                this.f157711h = this.f157714k;
                return 0;
            case 6:
                C21435cx c21435cx4 = (C21435cx) h40Var;
                if (c21435cx4.mo135097a() >= this.f157715l) {
                    return -1;
                }
                C21679gm c21679gm5 = this.f157712i;
                if (c21679gm5 != null) {
                    if (!c21679gm5.m136753a(c21435cx4)) {
                        return 0;
                    }
                    this.f157712i = null;
                    return 0;
                }
                if ((c21435cx4.mo135097a() & 1) == 1) {
                    c21435cx4.mo135098a(1);
                }
                c21435cx4.mo135105b(this.f157704a.m134762c(), 0, 12, false);
                this.f157704a.m134766e(0);
                int iM134773k6 = this.f157704a.m134773k();
                if (iM134773k6 == 1414744396) {
                    this.f157704a.m134766e(8);
                    c21435cx4.mo135098a(this.f157704a.m134773k() == 1769369453 ? 12 : 8);
                    c21435cx4.mo135108c();
                    return 0;
                }
                int iM134773k7 = this.f157704a.m134773k();
                if (iM134773k6 == 1263424842) {
                    this.f157711h = c21435cx4.mo135097a() + ((long) iM134773k7) + 8;
                    return 0;
                }
                c21435cx4.mo135098a(8);
                c21435cx4.mo135108c();
                for (C21679gm c21679gm6 : this.f157710g) {
                    if (c21679gm6.m136752a(iM134773k6)) {
                        c21679gm3 = c21679gm6;
                        if (c21679gm3 == null) {
                            this.f157711h = c21435cx4.mo135097a() + ((long) iM134773k7);
                            return 0;
                        }
                        c21679gm3.m136756b(iM134773k7);
                        this.f157712i = c21679gm3;
                        return 0;
                    }
                }
                if (c21679gm3 == null) {
                    this.f157711h = c21435cx4.mo135097a() + ((long) iM134773k7);
                    return 0;
                }
                c21679gm3.m136756b(iM134773k7);
                this.f157712i = c21679gm3;
                return 0;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134117a(long j3, long j4) {
        this.f157711h = -1L;
        this.f157712i = null;
        for (C21679gm c21679gm : this.f157710g) {
            c21679gm.m136757c(j3);
        }
        if (j3 != 0) {
            this.f157706c = 6;
        } else if (this.f157710g.length == 0) {
            this.f157706c = 0;
        } else {
            this.f157706c = 3;
        }
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134118a(i40 i40Var) {
        this.f157706c = 0;
        this.f157707d = i40Var;
        this.f157711h = -1L;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final boolean mo134119a(h40 h40Var) throws IOException {
        ((C21435cx) h40Var).mo135105b(this.f157704a.m134762c(), 0, 12, false);
        this.f157704a.m134766e(0);
        if (this.f157704a.m134773k() != 1179011410) {
            return false;
        }
        this.f157704a.m134768f(4);
        return this.f157704a.m134773k() == 541677121;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    public final void release() {
    }
}
