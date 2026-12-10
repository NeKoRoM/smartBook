package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ax */
/* JADX INFO: loaded from: classes11.dex */
final class C21298ax implements o10 {

    /* JADX INFO: renamed from: a */
    private final byte[] f150107a = new byte[8];

    /* JADX INFO: renamed from: b */
    private final ArrayDeque<a> f150108b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c */
    private final d22 f150109c = new d22();

    /* JADX INFO: renamed from: d */
    private n10 f150110d;

    /* JADX INFO: renamed from: e */
    private int f150111e;

    /* JADX INFO: renamed from: f */
    private int f150112f;

    /* JADX INFO: renamed from: g */
    private long f150113g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ax$a */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final int f150114a;

        /* JADX INFO: renamed from: b */
        private final long f150115b;

        private a(int i3, long j3) {
            this.f150114a = i3;
            this.f150115b = j3;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134105a() {
        this.f150111e = 0;
        this.f150108b.clear();
        this.f150109c.m135208b();
    }

    /* JADX INFO: renamed from: a */
    public final void m134106a(n10 n10Var) {
        this.f150110d = n10Var;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m134107a(C21435cx c21435cx) throws IOException {
        int i3;
        String str;
        int iM135204a;
        int iM135205a;
        if (this.f150110d == null) {
            throw new IllegalStateException();
        }
        while (true) {
            a aVarPeek = this.f150108b.peek();
            if (aVarPeek != null && c21435cx.mo135097a() >= aVarPeek.f150115b) {
                vp0.this.m142170b(this.f150108b.pop().f150114a);
                return true;
            }
            if (this.f150111e == 0) {
                long jM135207a = this.f150109c.m135207a(c21435cx, true, false, 4);
                if (jM135207a == -2) {
                    c21435cx.mo135108c();
                    while (true) {
                        c21435cx.mo135105b(this.f150107a, 0, 4, false);
                        iM135204a = d22.m135204a(this.f150107a[0]);
                        if (iM135204a != -1 && iM135204a <= 4) {
                            iM135205a = (int) d22.m135205a(this.f150107a, iM135204a, false);
                            vp0.this.getClass();
                            if (iM135205a == 357149030 || iM135205a == 524531317 || iM135205a == 475249515 || iM135205a == 374648427) {
                            }
                        }
                        c21435cx.mo135098a(1);
                    }
                    c21435cx.mo135098a(iM135204a);
                    jM135207a = iM135205a;
                }
                if (jM135207a == -1) {
                    return false;
                }
                this.f150112f = (int) jM135207a;
                this.f150111e = 1;
            }
            if (this.f150111e == 1) {
                this.f150113g = this.f150109c.m135207a(c21435cx, false, true, 8);
                this.f150111e = 2;
            }
            n10 n10Var = this.f150110d;
            int i4 = this.f150112f;
            vp0.this.getClass();
            switch (i4) {
                case 131:
                case 136:
                case 155:
                case 159:
                case 176:
                case 179:
                case 186:
                case 215:
                case 231:
                case 238:
                case 241:
                case 251:
                case 16871:
                case 16980:
                case 17029:
                case 17143:
                case 18401:
                case 18408:
                case 20529:
                case 20530:
                case 21420:
                case 21432:
                case 21680:
                case 21682:
                case 21690:
                case 21930:
                case 21945:
                case 21946:
                case 21947:
                case 21948:
                case 21949:
                case 21998:
                case 22186:
                case 22203:
                case 25188:
                case 30114:
                case 30321:
                case 2352003:
                case 2807729:
                    i3 = 2;
                    break;
                case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                case 17026:
                case 21358:
                case 2274716:
                    i3 = 3;
                    break;
                case 160:
                case 166:
                case 174:
                case 183:
                case 187:
                case 224:
                case 225:
                case 16868:
                case 18407:
                case 19899:
                case 20532:
                case 20533:
                case 21936:
                case 21968:
                case 25152:
                case 28032:
                case 30113:
                case 30320:
                case 290298740:
                case 357149030:
                case 374648427:
                case 408125543:
                case 440786851:
                case 475249515:
                case 524531317:
                    i3 = 1;
                    break;
                case 161:
                case 163:
                case 165:
                case 16877:
                case 16981:
                case 18402:
                case 21419:
                case 25506:
                case 30322:
                    i3 = 4;
                    break;
                case 181:
                case 17545:
                case 21969:
                case 21970:
                case 21971:
                case 21972:
                case 21973:
                case 21974:
                case 21975:
                case 21976:
                case 21977:
                case 21978:
                case 30323:
                case 30324:
                case 30325:
                    i3 = 5;
                    break;
                default:
                    i3 = 0;
                    break;
            }
            if (i3 != 0) {
                if (i3 == 1) {
                    long jMo135097a = c21435cx.mo135097a();
                    this.f150108b.push(new a(this.f150112f, this.f150113g + jMo135097a));
                    ((vp0.C22643a) this.f150110d).m142174a(this.f150112f, jMo135097a, this.f150113g);
                    this.f150111e = 0;
                    return true;
                }
                long j3 = 0;
                if (i3 == 2) {
                    long j4 = this.f150113g;
                    if (j4 > 8) {
                        throw ga1.m136630a("Invalid integer size: " + this.f150113g, (Exception) null);
                    }
                    n10 n10Var2 = this.f150110d;
                    int i5 = this.f150112f;
                    int i6 = (int) j4;
                    c21435cx.mo135101a(this.f150107a, 0, i6, false);
                    for (int i7 = 0; i7 < i6; i7++) {
                        j3 = (j3 << 8) | ((long) (this.f150107a[i7] & 255));
                    }
                    ((vp0.C22643a) n10Var2).m142173a(i5, j3);
                    this.f150111e = 0;
                    return true;
                }
                if (i3 == 3) {
                    long j5 = this.f150113g;
                    if (j5 > 2147483647L) {
                        throw ga1.m136630a("String element size: " + this.f150113g, (Exception) null);
                    }
                    n10 n10Var3 = this.f150110d;
                    int i8 = this.f150112f;
                    int i9 = (int) j5;
                    if (i9 == 0) {
                        str = "";
                    } else {
                        byte[] bArr = new byte[i9];
                        c21435cx.mo135101a(bArr, 0, i9, false);
                        while (i9 > 0 && bArr[i9 - 1] == 0) {
                            i9--;
                        }
                        str = new String(bArr, 0, i9);
                    }
                    ((vp0.C22643a) n10Var3).m142175a(i8, str);
                    this.f150111e = 0;
                    return true;
                }
                if (i3 == 4) {
                    ((vp0.C22643a) this.f150110d).m142172a(this.f150112f, (int) this.f150113g, c21435cx);
                    this.f150111e = 0;
                    return true;
                }
                if (i3 != 5) {
                    throw ga1.m136630a("Invalid element type " + i3, (Exception) null);
                }
                long j6 = this.f150113g;
                if (j6 != 4 && j6 != 8) {
                    throw ga1.m136630a("Invalid float size: " + this.f150113g, (Exception) null);
                }
                n10 n10Var4 = this.f150110d;
                int i10 = this.f150112f;
                int i11 = (int) j6;
                c21435cx.mo135101a(this.f150107a, 0, i11, false);
                for (int i12 = 0; i12 < i11; i12++) {
                    j3 = (j3 << 8) | ((long) (this.f150107a[i12] & 255));
                }
                ((vp0.C22643a) n10Var4).m142171a(i10, i11 == 4 ? Float.intBitsToFloat((int) j3) : Double.longBitsToDouble(j3));
                this.f150111e = 0;
                return true;
            }
            c21435cx.mo135098a((int) this.f150113g);
            this.f150111e = 0;
        }
    }
}
