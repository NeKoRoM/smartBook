package com.applovin.impl;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.protobuf.DescriptorProtos;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.j7 */
/* JADX INFO: loaded from: classes3.dex */
final class C4500j7 {

    /* JADX INFO: renamed from: h */
    private static final byte[] f55393h = {0, 7, 8, Ascii.f52489SI};

    /* JADX INFO: renamed from: i */
    private static final byte[] f55394i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j */
    private static final byte[] f55395j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a */
    private final Paint f55396a;

    /* JADX INFO: renamed from: b */
    private final Paint f55397b;

    /* JADX INFO: renamed from: c */
    private final Canvas f55398c;

    /* JADX INFO: renamed from: d */
    private final b f55399d;

    /* JADX INFO: renamed from: e */
    private final a f55400e;

    /* JADX INFO: renamed from: f */
    private final h f55401f;

    /* JADX INFO: renamed from: g */
    private Bitmap f55402g;

    /* JADX INFO: renamed from: com.applovin.impl.j7$a */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public final int f55403a;

        /* JADX INFO: renamed from: b */
        public final int[] f55404b;

        /* JADX INFO: renamed from: c */
        public final int[] f55405c;

        /* JADX INFO: renamed from: d */
        public final int[] f55406d;

        public a(int i3, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f55403a = i3;
            this.f55404b = iArr;
            this.f55405c = iArr2;
            this.f55406d = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.j7$b */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class b {

        /* JADX INFO: renamed from: a */
        public final int f55407a;

        /* JADX INFO: renamed from: b */
        public final int f55408b;

        /* JADX INFO: renamed from: c */
        public final int f55409c;

        /* JADX INFO: renamed from: d */
        public final int f55410d;

        /* JADX INFO: renamed from: e */
        public final int f55411e;

        /* JADX INFO: renamed from: f */
        public final int f55412f;

        public b(int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f55407a = i3;
            this.f55408b = i4;
            this.f55409c = i5;
            this.f55410d = i6;
            this.f55411e = i7;
            this.f55412f = i8;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.j7$c */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class c {

        /* JADX INFO: renamed from: a */
        public final int f55413a;

        /* JADX INFO: renamed from: b */
        public final boolean f55414b;

        /* JADX INFO: renamed from: c */
        public final byte[] f55415c;

        /* JADX INFO: renamed from: d */
        public final byte[] f55416d;

        public c(int i3, boolean z2, byte[] bArr, byte[] bArr2) {
            this.f55413a = i3;
            this.f55414b = z2;
            this.f55415c = bArr;
            this.f55416d = bArr2;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.j7$d */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class d {

        /* JADX INFO: renamed from: a */
        public final int f55417a;

        /* JADX INFO: renamed from: b */
        public final int f55418b;

        /* JADX INFO: renamed from: c */
        public final int f55419c;

        /* JADX INFO: renamed from: d */
        public final SparseArray f55420d;

        public d(int i3, int i4, int i5, SparseArray sparseArray) {
            this.f55417a = i3;
            this.f55418b = i4;
            this.f55419c = i5;
            this.f55420d = sparseArray;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.j7$e */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class e {

        /* JADX INFO: renamed from: a */
        public final int f55421a;

        /* JADX INFO: renamed from: b */
        public final int f55422b;

        public e(int i3, int i4) {
            this.f55421a = i3;
            this.f55422b = i4;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.j7$f */
    private static final class f {

        /* JADX INFO: renamed from: a */
        public final int f55423a;

        /* JADX INFO: renamed from: b */
        public final boolean f55424b;

        /* JADX INFO: renamed from: c */
        public final int f55425c;

        /* JADX INFO: renamed from: d */
        public final int f55426d;

        /* JADX INFO: renamed from: e */
        public final int f55427e;

        /* JADX INFO: renamed from: f */
        public final int f55428f;

        /* JADX INFO: renamed from: g */
        public final int f55429g;

        /* JADX INFO: renamed from: h */
        public final int f55430h;

        /* JADX INFO: renamed from: i */
        public final int f55431i;

        /* JADX INFO: renamed from: j */
        public final int f55432j;

        /* JADX INFO: renamed from: k */
        public final SparseArray f55433k;

        public f(int i3, boolean z2, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, SparseArray sparseArray) {
            this.f55423a = i3;
            this.f55424b = z2;
            this.f55425c = i4;
            this.f55426d = i5;
            this.f55427e = i6;
            this.f55428f = i7;
            this.f55429g = i8;
            this.f55430h = i9;
            this.f55431i = i10;
            this.f55432j = i11;
            this.f55433k = sparseArray;
        }

        /* JADX INFO: renamed from: a */
        public void m48955a(f fVar) {
            SparseArray sparseArray = fVar.f55433k;
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                this.f55433k.put(sparseArray.keyAt(i3), (g) sparseArray.valueAt(i3));
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.j7$g */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class g {

        /* JADX INFO: renamed from: a */
        public final int f55434a;

        /* JADX INFO: renamed from: b */
        public final int f55435b;

        /* JADX INFO: renamed from: c */
        public final int f55436c;

        /* JADX INFO: renamed from: d */
        public final int f55437d;

        /* JADX INFO: renamed from: e */
        public final int f55438e;

        /* JADX INFO: renamed from: f */
        public final int f55439f;

        public g(int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f55434a = i3;
            this.f55435b = i4;
            this.f55436c = i5;
            this.f55437d = i6;
            this.f55438e = i7;
            this.f55439f = i8;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.j7$h */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class h {

        /* JADX INFO: renamed from: a */
        public final int f55440a;

        /* JADX INFO: renamed from: b */
        public final int f55441b;

        /* JADX INFO: renamed from: c */
        public final SparseArray f55442c = new SparseArray();

        /* JADX INFO: renamed from: d */
        public final SparseArray f55443d = new SparseArray();

        /* JADX INFO: renamed from: e */
        public final SparseArray f55444e = new SparseArray();

        /* JADX INFO: renamed from: f */
        public final SparseArray f55445f = new SparseArray();

        /* JADX INFO: renamed from: g */
        public final SparseArray f55446g = new SparseArray();

        /* JADX INFO: renamed from: h */
        public b f55447h;

        /* JADX INFO: renamed from: i */
        public d f55448i;

        public h(int i3, int i4) {
            this.f55440a = i3;
            this.f55441b = i4;
        }

        /* JADX INFO: renamed from: a */
        public void m48956a() {
            this.f55442c.clear();
            this.f55443d.clear();
            this.f55444e.clear();
            this.f55445f.clear();
            this.f55446g.clear();
            this.f55447h = null;
            this.f55448i = null;
        }
    }

    public C4500j7(int i3, int i4) {
        Paint paint = new Paint();
        this.f55396a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f55397b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f55398c = new Canvas();
        this.f55399d = new b(719, 575, 0, 719, 0, 575);
        this.f55400e = new a(0, m48945a(), m48949b(), m48952c());
        this.f55401f = new h(i3, i4);
    }

    /* JADX INFO: renamed from: a */
    private static int m48937a(int i3, int i4, int i5, int i6) {
        return (i3 << 24) | (i4 << 16) | (i5 << 8) | i6;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:33:0x0083 A[LOOP:0: B:3:0x0009->B:33:0x0083, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0082 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private static int m48938a(C5353zg c5353zg, int[] iArr, byte[] bArr, int i3, int i4, Paint paint, Canvas canvas) {
        int i5;
        int iM54469a;
        int iM54469a2;
        int i6 = i3;
        boolean z2 = false;
        while (true) {
            int iM54469a3 = c5353zg.m54469a(2);
            if (iM54469a3 == 0) {
                if (c5353zg.m54485f()) {
                    iM54469a = c5353zg.m54469a(3) + 3;
                    iM54469a2 = c5353zg.m54469a(2);
                } else {
                    if (c5353zg.m54485f()) {
                        iM54469a3 = 0;
                    } else {
                        int iM54469a4 = c5353zg.m54469a(2);
                        if (iM54469a4 == 0) {
                            iM54469a3 = 0;
                            z2 = true;
                        } else if (iM54469a4 == 1) {
                            z2 = z2;
                            iM54469a3 = 0;
                            i5 = 2;
                        } else if (iM54469a4 == 2) {
                            iM54469a = c5353zg.m54469a(4) + 12;
                            iM54469a2 = c5353zg.m54469a(2);
                        } else if (iM54469a4 != 3) {
                            z2 = z2;
                            iM54469a3 = 0;
                        } else {
                            iM54469a = c5353zg.m54469a(8) + 29;
                            iM54469a2 = c5353zg.m54469a(2);
                        }
                        i5 = 0;
                    }
                    if (i5 != 0 && paint != null) {
                        if (bArr != null) {
                            iM54469a3 = bArr[iM54469a3];
                        }
                        paint.setColor(iArr[iM54469a3]);
                        canvas.drawRect(i6, i4, i6 + i5, i4 + 1, paint);
                    }
                    i6 += i5;
                    if (z2) {
                        return i6;
                    }
                    z2 = z2;
                }
                z2 = z2;
                i5 = iM54469a;
                iM54469a3 = iM54469a2;
                if (i5 != 0) {
                    if (bArr != null) {
                        iM54469a3 = bArr[iM54469a3];
                    }
                    paint.setColor(iArr[iM54469a3]);
                    canvas.drawRect(i6, i4, i6 + i5, i4 + 1, paint);
                }
                i6 += i5;
                if (z2) {
                    return i6;
                }
                z2 = z2;
            }
            i5 = 1;
            if (i5 != 0) {
                if (bArr != null) {
                    iM54469a3 = bArr[iM54469a3];
                }
                paint.setColor(iArr[iM54469a3]);
                canvas.drawRect(i6, i4, i6 + i5, i4 + 1, paint);
            }
            i6 += i5;
            if (z2) {
                return i6;
            }
            z2 = z2;
        }
    }

    /* JADX INFO: renamed from: a */
    private static a m48939a(C5353zg c5353zg, int i3) {
        int[] iArr;
        int iM54469a;
        int i4;
        int iM54469a2;
        int iM54469a3;
        int iM54469a4;
        int i5 = 8;
        int iM54469a5 = c5353zg.m54469a(8);
        c5353zg.m54482d(8);
        int i6 = 2;
        int i7 = i3 - 2;
        int[] iArrM48945a = m48945a();
        int[] iArrM48949b = m48949b();
        int[] iArrM48952c = m48952c();
        while (i7 > 0) {
            int iM54469a6 = c5353zg.m54469a(i5);
            int iM54469a7 = c5353zg.m54469a(i5);
            if ((iM54469a7 & 128) != 0) {
                iArr = iArrM48945a;
            } else {
                iArr = (iM54469a7 & 64) != 0 ? iArrM48949b : iArrM48952c;
            }
            if ((iM54469a7 & 1) != 0) {
                iM54469a3 = c5353zg.m54469a(i5);
                iM54469a4 = c5353zg.m54469a(i5);
                iM54469a = c5353zg.m54469a(i5);
                iM54469a2 = c5353zg.m54469a(i5);
                i4 = i7 - 6;
            } else {
                int iM54469a8 = c5353zg.m54469a(6) << i6;
                int iM54469a9 = c5353zg.m54469a(4) << 4;
                iM54469a = c5353zg.m54469a(4) << 4;
                i4 = i7 - 4;
                iM54469a2 = c5353zg.m54469a(i6) << 6;
                iM54469a3 = iM54469a8;
                iM54469a4 = iM54469a9;
            }
            if (iM54469a3 == 0) {
                iM54469a4 = 0;
                iM54469a = 0;
                iM54469a2 = 255;
            }
            double d3 = iM54469a3;
            double d4 = iM54469a4 - 128;
            double d5 = iM54469a - 128;
            iArr[iM54469a6] = m48937a((byte) (255 - (iM54469a2 & 255)), AbstractC5288xp.m53913a((int) (d3 + (1.402d * d4)), 0, 255), AbstractC5288xp.m53913a((int) ((d3 - (0.34414d * d5)) - (d4 * 0.71414d)), 0, 255), AbstractC5288xp.m53913a((int) (d3 + (d5 * 1.772d)), 0, 255));
            i7 = i4;
            iM54469a5 = iM54469a5;
            i5 = 8;
            i6 = 2;
        }
        return new a(iM54469a5, iArrM48945a, iArrM48949b, iArrM48952c);
    }

    /* JADX INFO: renamed from: a */
    private static b m48940a(C5353zg c5353zg) {
        int i3;
        int iM54469a;
        int i4;
        int i5;
        c5353zg.m54482d(4);
        boolean zM54485f = c5353zg.m54485f();
        c5353zg.m54482d(3);
        int iM54469a2 = c5353zg.m54469a(16);
        int iM54469a3 = c5353zg.m54469a(16);
        if (zM54485f) {
            int iM54469a4 = c5353zg.m54469a(16);
            int iM54469a5 = c5353zg.m54469a(16);
            int iM54469a6 = c5353zg.m54469a(16);
            iM54469a = c5353zg.m54469a(16);
            i3 = iM54469a5;
            i5 = iM54469a6;
            i4 = iM54469a4;
        } else {
            i3 = iM54469a2;
            iM54469a = iM54469a3;
            i4 = 0;
            i5 = 0;
        }
        return new b(iM54469a2, iM54469a3, i4, i3, i5, iM54469a);
    }

    /* JADX INFO: renamed from: a */
    private static void m48941a(c cVar, a aVar, int i3, int i4, int i5, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i3 == 3) {
            iArr = aVar.f55406d;
        } else {
            iArr = i3 == 2 ? aVar.f55405c : aVar.f55404b;
        }
        int[] iArr2 = iArr;
        m48943a(cVar.f55415c, iArr2, i3, i4, i5, paint, canvas);
        m48943a(cVar.f55416d, iArr2, i3, i4, i5 + 1, paint, canvas);
    }

    /* JADX INFO: renamed from: a */
    private static void m48942a(C5353zg c5353zg, h hVar) {
        f fVar;
        int iM54469a = c5353zg.m54469a(8);
        int iM54469a2 = c5353zg.m54469a(16);
        int iM54469a3 = c5353zg.m54469a(16);
        int iM54481d = c5353zg.m54481d() + iM54469a3;
        if (iM54469a3 * 8 > c5353zg.m54476b()) {
            AbstractC4791oc.m50452d("DvbParser", "Data field length exceeds limit");
            c5353zg.m54482d(c5353zg.m54476b());
            return;
        }
        switch (iM54469a) {
            case 16:
                if (iM54469a2 == hVar.f55440a) {
                    d dVar = hVar.f55448i;
                    d dVarM48948b = m48948b(c5353zg, iM54469a3);
                    if (dVarM48948b.f55419c != 0) {
                        hVar.f55448i = dVarM48948b;
                        hVar.f55442c.clear();
                        hVar.f55443d.clear();
                        hVar.f55444e.clear();
                    } else if (dVar != null && dVar.f55418b != dVarM48948b.f55418b) {
                        hVar.f55448i = dVarM48948b;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.f55448i;
                if (iM54469a2 == hVar.f55440a && dVar2 != null) {
                    f fVarM48951c = m48951c(c5353zg, iM54469a3);
                    if (dVar2.f55419c == 0 && (fVar = (f) hVar.f55442c.get(fVarM48951c.f55423a)) != null) {
                        fVarM48951c.m48955a(fVar);
                    }
                    hVar.f55442c.put(fVarM48951c.f55423a, fVarM48951c);
                }
                break;
            case 18:
                if (iM54469a2 == hVar.f55440a) {
                    a aVarM48939a = m48939a(c5353zg, iM54469a3);
                    hVar.f55443d.put(aVarM48939a.f55403a, aVarM48939a);
                } else if (iM54469a2 == hVar.f55441b) {
                    a aVarM48939a2 = m48939a(c5353zg, iM54469a3);
                    hVar.f55445f.put(aVarM48939a2.f55403a, aVarM48939a2);
                }
                break;
            case 19:
                if (iM54469a2 == hVar.f55440a) {
                    c cVarM48947b = m48947b(c5353zg);
                    hVar.f55444e.put(cVarM48947b.f55413a, cVarM48947b);
                } else if (iM54469a2 == hVar.f55441b) {
                    c cVarM48947b2 = m48947b(c5353zg);
                    hVar.f55446g.put(cVarM48947b2.f55413a, cVarM48947b2);
                }
                break;
            case 20:
                if (iM54469a2 == hVar.f55440a) {
                    hVar.f55447h = m48940a(c5353zg);
                }
                break;
        }
        c5353zg.m54484e(iM54481d - c5353zg.m54481d());
    }

    /* JADX INFO: renamed from: a */
    private static void m48943a(byte[] bArr, int[] iArr, int i3, int i4, int i5, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        C5353zg c5353zg = new C5353zg(bArr);
        int iM48938a = i4;
        int i6 = i5;
        byte[] bArrM48944a = null;
        byte[] bArrM48944a2 = null;
        byte[] bArrM48944a3 = null;
        while (c5353zg.m54476b() != 0) {
            int iM54469a = c5353zg.m54469a(8);
            if (iM54469a != 240) {
                switch (iM54469a) {
                    case 16:
                        if (i3 == 3) {
                            if (bArrM48944a == null) {
                                bArr3 = f55394i;
                                bArr2 = bArr3;
                            } else {
                                bArr2 = bArrM48944a;
                            }
                        } else if (i3 != 2) {
                            bArr2 = null;
                        } else if (bArrM48944a3 == null) {
                            bArr3 = f55393h;
                            bArr2 = bArr3;
                        } else {
                            bArr2 = bArrM48944a3;
                        }
                        iM48938a = m48938a(c5353zg, iArr, bArr2, iM48938a, i6, paint, canvas);
                        c5353zg.m54479c();
                        break;
                    case 17:
                        if (i3 == 3) {
                            bArr4 = bArrM48944a2 == null ? f55395j : bArrM48944a2;
                        } else {
                            bArr4 = null;
                        }
                        iM48938a = m48946b(c5353zg, iArr, bArr4, iM48938a, i6, paint, canvas);
                        c5353zg.m54479c();
                        break;
                    case 18:
                        iM48938a = m48950c(c5353zg, iArr, null, iM48938a, i6, paint, canvas);
                        break;
                    default:
                        switch (iM54469a) {
                            case 32:
                                bArrM48944a3 = m48944a(4, 4, c5353zg);
                                break;
                            case 33:
                                bArrM48944a = m48944a(4, 8, c5353zg);
                                break;
                            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                bArrM48944a2 = m48944a(16, 8, c5353zg);
                                break;
                        }
                        break;
                }
            } else {
                i6 += 2;
                iM48938a = i4;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m48944a(int i3, int i4, C5353zg c5353zg) {
        byte[] bArr = new byte[i3];
        for (int i5 = 0; i5 < i3; i5++) {
            bArr[i5] = (byte) c5353zg.m54469a(i4);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    private static int[] m48945a() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    /* JADX WARN: Code duplicated, block: B:36:0x0090 A[LOOP:0: B:3:0x0009->B:36:0x0090, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x008f A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    private static int m48946b(C5353zg c5353zg, int[] iArr, byte[] bArr, int i3, int i4, Paint paint, Canvas canvas) {
        int i5;
        int iM54469a;
        int iM54469a2;
        int i6 = i3;
        boolean z2 = false;
        while (true) {
            int iM54469a3 = c5353zg.m54469a(4);
            if (iM54469a3 == 0) {
                if (c5353zg.m54485f()) {
                    if (c5353zg.m54485f()) {
                        int iM54469a4 = c5353zg.m54469a(2);
                        if (iM54469a4 == 0) {
                            iM54469a3 = 0;
                        } else if (iM54469a4 == 1) {
                            z2 = z2;
                            iM54469a3 = 0;
                            i5 = 2;
                        } else if (iM54469a4 == 2) {
                            iM54469a = c5353zg.m54469a(4) + 9;
                            iM54469a2 = c5353zg.m54469a(4);
                        } else if (iM54469a4 != 3) {
                            z2 = z2;
                            iM54469a3 = 0;
                            i5 = 0;
                        } else {
                            iM54469a = c5353zg.m54469a(8) + 25;
                            iM54469a2 = c5353zg.m54469a(4);
                        }
                    } else {
                        iM54469a = c5353zg.m54469a(2) + 4;
                        iM54469a2 = c5353zg.m54469a(4);
                    }
                    z2 = z2;
                    i5 = iM54469a;
                    iM54469a3 = iM54469a2;
                } else {
                    int iM54469a5 = c5353zg.m54469a(3);
                    if (iM54469a5 != 0) {
                        z2 = z2;
                        i5 = iM54469a5 + 2;
                        iM54469a3 = 0;
                    } else {
                        iM54469a3 = 0;
                        z2 = true;
                        i5 = 0;
                    }
                }
                if (i5 != 0 && paint != null) {
                    if (bArr != null) {
                        iM54469a3 = bArr[iM54469a3];
                    }
                    paint.setColor(iArr[iM54469a3]);
                    canvas.drawRect(i6, i4, i6 + i5, i4 + 1, paint);
                }
                i6 += i5;
                if (z2) {
                    return i6;
                }
                z2 = z2;
            }
            i5 = 1;
            if (i5 != 0) {
                if (bArr != null) {
                    iM54469a3 = bArr[iM54469a3];
                }
                paint.setColor(iArr[iM54469a3]);
                canvas.drawRect(i6, i4, i6 + i5, i4 + 1, paint);
            }
            i6 += i5;
            if (z2) {
                return i6;
            }
            z2 = z2;
        }
    }

    /* JADX INFO: renamed from: b */
    private static c m48947b(C5353zg c5353zg) {
        byte[] bArr;
        int iM54469a = c5353zg.m54469a(16);
        c5353zg.m54482d(4);
        int iM54469a2 = c5353zg.m54469a(2);
        boolean zM54485f = c5353zg.m54485f();
        c5353zg.m54482d(1);
        byte[] bArr2 = AbstractC5288xp.f60492f;
        if (iM54469a2 != 1) {
            if (iM54469a2 == 0) {
                int iM54469a3 = c5353zg.m54469a(16);
                int iM54469a4 = c5353zg.m54469a(16);
                if (iM54469a3 > 0) {
                    bArr2 = new byte[iM54469a3];
                    c5353zg.m54478b(bArr2, 0, iM54469a3);
                }
                if (iM54469a4 > 0) {
                    bArr = new byte[iM54469a4];
                    c5353zg.m54478b(bArr, 0, iM54469a4);
                }
            }
            return new c(iM54469a, zM54485f, bArr2, bArr);
        }
        c5353zg.m54482d(c5353zg.m54469a(8) * 16);
        bArr = bArr2;
        return new c(iM54469a, zM54485f, bArr2, bArr);
    }

    /* JADX INFO: renamed from: b */
    private static d m48948b(C5353zg c5353zg, int i3) {
        int iM54469a = c5353zg.m54469a(8);
        int iM54469a2 = c5353zg.m54469a(4);
        int iM54469a3 = c5353zg.m54469a(2);
        c5353zg.m54482d(2);
        int i4 = i3 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i4 > 0) {
            int iM54469a4 = c5353zg.m54469a(8);
            c5353zg.m54482d(8);
            i4 -= 6;
            sparseArray.put(iM54469a4, new e(c5353zg.m54469a(16), c5353zg.m54469a(16)));
        }
        return new d(iM54469a, iM54469a2, iM54469a3, sparseArray);
    }

    /* JADX INFO: renamed from: b */
    private static int[] m48949b() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i3 = 1; i3 < 16; i3++) {
            if (i3 < 8) {
                iArr[i3] = m48937a(255, (i3 & 1) != 0 ? 255 : 0, (i3 & 2) != 0 ? 255 : 0, (i3 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i3] = m48937a(255, (i3 & 1) != 0 ? 127 : 0, (i3 & 2) != 0 ? 127 : 0, (i3 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: c */
    private static int m48950c(C5353zg c5353zg, int[] iArr, byte[] bArr, int i3, int i4, Paint paint, Canvas canvas) {
        boolean z2;
        int iM54469a;
        int i5 = i3;
        boolean z3 = false;
        while (true) {
            int iM54469a2 = c5353zg.m54469a(8);
            if (iM54469a2 != 0) {
                z2 = z3;
                iM54469a = 1;
            } else if (c5353zg.m54485f()) {
                z2 = z3;
                iM54469a = c5353zg.m54469a(7);
                iM54469a2 = c5353zg.m54469a(8);
            } else {
                int iM54469a3 = c5353zg.m54469a(7);
                if (iM54469a3 != 0) {
                    z2 = z3;
                    iM54469a = iM54469a3;
                    iM54469a2 = 0;
                } else {
                    iM54469a2 = 0;
                    z2 = true;
                    iM54469a = 0;
                }
            }
            if (iM54469a != 0 && paint != null) {
                if (bArr != null) {
                    iM54469a2 = bArr[iM54469a2];
                }
                paint.setColor(iArr[iM54469a2]);
                canvas.drawRect(i5, i4, i5 + iM54469a, i4 + 1, paint);
            }
            i5 += iM54469a;
            if (z2) {
                return i5;
            }
            z3 = z2;
        }
    }

    /* JADX INFO: renamed from: c */
    private static f m48951c(C5353zg c5353zg, int i3) {
        int iM54469a;
        int iM54469a2;
        int iM54469a3 = c5353zg.m54469a(8);
        c5353zg.m54482d(4);
        boolean zM54485f = c5353zg.m54485f();
        c5353zg.m54482d(3);
        int i4 = 16;
        int iM54469a4 = c5353zg.m54469a(16);
        int iM54469a5 = c5353zg.m54469a(16);
        int iM54469a6 = c5353zg.m54469a(3);
        int iM54469a7 = c5353zg.m54469a(3);
        int i5 = 2;
        c5353zg.m54482d(2);
        int iM54469a8 = c5353zg.m54469a(8);
        int iM54469a9 = c5353zg.m54469a(8);
        int iM54469a10 = c5353zg.m54469a(4);
        int iM54469a11 = c5353zg.m54469a(2);
        c5353zg.m54482d(2);
        int i6 = i3 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i6 > 0) {
            int iM54469a12 = c5353zg.m54469a(i4);
            int iM54469a13 = c5353zg.m54469a(i5);
            int iM54469a14 = c5353zg.m54469a(i5);
            int iM54469a15 = c5353zg.m54469a(12);
            int i7 = iM54469a11;
            c5353zg.m54482d(4);
            int iM54469a16 = c5353zg.m54469a(12);
            int i8 = i6 - 6;
            if (iM54469a13 == 1 || iM54469a13 == 2) {
                i6 -= 8;
                iM54469a2 = c5353zg.m54469a(8);
                iM54469a = c5353zg.m54469a(8);
            } else {
                i6 = i8;
                iM54469a2 = 0;
                iM54469a = 0;
            }
            sparseArray.put(iM54469a12, new g(iM54469a13, iM54469a14, iM54469a15, iM54469a16, iM54469a2, iM54469a));
            iM54469a11 = i7;
            i5 = 2;
            i4 = 16;
        }
        return new f(iM54469a3, zM54485f, iM54469a4, iM54469a5, iM54469a6, iM54469a7, iM54469a8, iM54469a9, iM54469a10, iM54469a11, sparseArray);
    }

    /* JADX INFO: renamed from: c */
    private static int[] m48952c() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            if (i3 < 8) {
                iArr[i3] = m48937a(63, (i3 & 1) != 0 ? 255 : 0, (i3 & 2) != 0 ? 255 : 0, (i3 & 4) == 0 ? 0 : 255);
            } else {
                int i4 = i3 & 136;
                if (i4 == 0) {
                    iArr[i3] = m48937a(255, ((i3 & 1) != 0 ? 85 : 0) + ((i3 & 16) != 0 ? 170 : 0), ((i3 & 2) != 0 ? 85 : 0) + ((i3 & 32) != 0 ? 170 : 0), ((i3 & 4) == 0 ? 0 : 85) + ((i3 & 64) == 0 ? 0 : 170));
                } else if (i4 == 8) {
                    iArr[i3] = m48937a(127, ((i3 & 1) != 0 ? 85 : 0) + ((i3 & 16) != 0 ? 170 : 0), ((i3 & 2) != 0 ? 85 : 0) + ((i3 & 32) != 0 ? 170 : 0), ((i3 & 4) == 0 ? 0 : 85) + ((i3 & 64) == 0 ? 0 : 170));
                } else if (i4 == 128) {
                    iArr[i3] = m48937a(255, ((i3 & 1) != 0 ? 43 : 0) + 127 + ((i3 & 16) != 0 ? 85 : 0), ((i3 & 2) != 0 ? 43 : 0) + 127 + ((i3 & 32) != 0 ? 85 : 0), ((i3 & 4) == 0 ? 0 : 43) + 127 + ((i3 & 64) == 0 ? 0 : 85));
                } else if (i4 == 136) {
                    iArr[i3] = m48937a(255, ((i3 & 1) != 0 ? 43 : 0) + ((i3 & 16) != 0 ? 85 : 0), ((i3 & 2) != 0 ? 43 : 0) + ((i3 & 32) != 0 ? 85 : 0), ((i3 & 4) == 0 ? 0 : 43) + ((i3 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    public List m48953a(byte[] bArr, int i3) {
        C5353zg c5353zg = new C5353zg(bArr, i3);
        while (c5353zg.m54476b() >= 48 && c5353zg.m54469a(8) == 15) {
            m48942a(c5353zg, this.f55401f);
        }
        h hVar = this.f55401f;
        d dVar = hVar.f55448i;
        if (dVar == null) {
            return Collections.emptyList();
        }
        b bVar = hVar.f55447h;
        if (bVar == null) {
            bVar = this.f55399d;
        }
        Bitmap bitmap = this.f55402g;
        if (bitmap == null || bVar.f55407a + 1 != bitmap.getWidth() || bVar.f55408b + 1 != this.f55402g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.f55407a + 1, bVar.f55408b + 1, Bitmap.Config.ARGB_8888);
            this.f55402g = bitmapCreateBitmap;
            this.f55398c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = dVar.f55420d;
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            this.f55398c.save();
            e eVar = (e) sparseArray.valueAt(i4);
            f fVar = (f) this.f55401f.f55442c.get(sparseArray.keyAt(i4));
            int i5 = eVar.f55421a + bVar.f55409c;
            int i6 = eVar.f55422b + bVar.f55411e;
            this.f55398c.clipRect(i5, i6, Math.min(fVar.f55425c + i5, bVar.f55410d), Math.min(fVar.f55426d + i6, bVar.f55412f));
            a aVar = (a) this.f55401f.f55443d.get(fVar.f55429g);
            if (aVar == null && (aVar = (a) this.f55401f.f55445f.get(fVar.f55429g)) == null) {
                aVar = this.f55400e;
            }
            int i7 = 0;
            for (SparseArray sparseArray2 = fVar.f55433k; i7 < sparseArray2.size(); sparseArray2 = sparseArray2) {
                int iKeyAt = sparseArray2.keyAt(i7);
                g gVar = (g) sparseArray2.valueAt(i7);
                c cVar = (c) this.f55401f.f55444e.get(iKeyAt);
                c cVar2 = cVar == null ? (c) this.f55401f.f55446g.get(iKeyAt) : cVar;
                if (cVar2 != null) {
                    m48941a(cVar2, aVar, fVar.f55428f, gVar.f55436c + i5, i6 + gVar.f55437d, cVar2.f55414b ? null : this.f55396a, this.f55398c);
                }
                i7++;
            }
            if (fVar.f55424b) {
                int i8 = fVar.f55428f;
                this.f55397b.setColor(i8 == 3 ? aVar.f55406d[fVar.f55430h] : i8 == 2 ? aVar.f55405c[fVar.f55431i] : aVar.f55404b[fVar.f55432j]);
                this.f55398c.drawRect(i5, i6, fVar.f55425c + i5, fVar.f55426d + i6, this.f55397b);
            }
            arrayList.add(new C4124a5.b().m45778a(Bitmap.createBitmap(this.f55402g, i5, i6, fVar.f55425c, fVar.f55426d)).m45783b(i5 / bVar.f55407a).m45785b(0).m45776a(i6 / bVar.f55408b, 0).m45777a(0).m45791d(fVar.f55425c / bVar.f55407a).m45775a(fVar.f55426d / bVar.f55408b).m45781a());
            this.f55398c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f55398c.restore();
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: d */
    public void m48954d() {
        this.f55401f.m48956a();
    }
}
