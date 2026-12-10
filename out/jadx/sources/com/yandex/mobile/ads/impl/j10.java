package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.protobuf.DescriptorProtos;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
final class j10 {

    /* JADX INFO: renamed from: h */
    private static final byte[] f154002h = {0, 7, 8, Ascii.f52489SI};

    /* JADX INFO: renamed from: i */
    private static final byte[] f154003i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j */
    private static final byte[] f154004j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a */
    private final Paint f154005a;

    /* JADX INFO: renamed from: b */
    private final Paint f154006b;

    /* JADX INFO: renamed from: c */
    private final Canvas f154007c;

    /* JADX INFO: renamed from: d */
    private final C21829b f154008d;

    /* JADX INFO: renamed from: e */
    private final C21828a f154009e;

    /* JADX INFO: renamed from: f */
    private final C21835h f154010f;

    /* JADX INFO: renamed from: g */
    private Bitmap f154011g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j10$a */
    /* JADX INFO: loaded from: classes10.dex */
    private static final class C21828a {

        /* JADX INFO: renamed from: a */
        public final int f154012a;

        /* JADX INFO: renamed from: b */
        public final int[] f154013b;

        /* JADX INFO: renamed from: c */
        public final int[] f154014c;

        /* JADX INFO: renamed from: d */
        public final int[] f154015d;

        public C21828a(int i3, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f154012a = i3;
            this.f154013b = iArr;
            this.f154014c = iArr2;
            this.f154015d = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j10$b */
    private static final class C21829b {

        /* JADX INFO: renamed from: a */
        public final int f154016a;

        /* JADX INFO: renamed from: b */
        public final int f154017b;

        /* JADX INFO: renamed from: c */
        public final int f154018c;

        /* JADX INFO: renamed from: d */
        public final int f154019d;

        /* JADX INFO: renamed from: e */
        public final int f154020e;

        /* JADX INFO: renamed from: f */
        public final int f154021f;

        public C21829b(int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f154016a = i3;
            this.f154017b = i4;
            this.f154018c = i5;
            this.f154019d = i6;
            this.f154020e = i7;
            this.f154021f = i8;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j10$c */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class C21830c {

        /* JADX INFO: renamed from: a */
        public final int f154022a;

        /* JADX INFO: renamed from: b */
        public final boolean f154023b;

        /* JADX INFO: renamed from: c */
        public final byte[] f154024c;

        /* JADX INFO: renamed from: d */
        public final byte[] f154025d;

        public C21830c(int i3, boolean z2, byte[] bArr, byte[] bArr2) {
            this.f154022a = i3;
            this.f154023b = z2;
            this.f154024c = bArr;
            this.f154025d = bArr2;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j10$d */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class C21831d {

        /* JADX INFO: renamed from: a */
        public final int f154026a;

        /* JADX INFO: renamed from: b */
        public final int f154027b;

        /* JADX INFO: renamed from: c */
        public final SparseArray<C21832e> f154028c;

        public C21831d(int i3, int i4, SparseArray sparseArray) {
            this.f154026a = i3;
            this.f154027b = i4;
            this.f154028c = sparseArray;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j10$e */
    /* JADX INFO: loaded from: classes10.dex */
    private static final class C21832e {

        /* JADX INFO: renamed from: a */
        public final int f154029a;

        /* JADX INFO: renamed from: b */
        public final int f154030b;

        public C21832e(int i3, int i4) {
            this.f154029a = i3;
            this.f154030b = i4;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j10$f */
    private static final class C21833f {

        /* JADX INFO: renamed from: a */
        public final int f154031a;

        /* JADX INFO: renamed from: b */
        public final boolean f154032b;

        /* JADX INFO: renamed from: c */
        public final int f154033c;

        /* JADX INFO: renamed from: d */
        public final int f154034d;

        /* JADX INFO: renamed from: e */
        public final int f154035e;

        /* JADX INFO: renamed from: f */
        public final int f154036f;

        /* JADX INFO: renamed from: g */
        public final int f154037g;

        /* JADX INFO: renamed from: h */
        public final int f154038h;

        /* JADX INFO: renamed from: i */
        public final int f154039i;

        /* JADX INFO: renamed from: j */
        public final SparseArray<C21834g> f154040j;

        public C21833f(int i3, boolean z2, int i4, int i5, int i6, int i7, int i8, int i9, int i10, SparseArray sparseArray) {
            this.f154031a = i3;
            this.f154032b = z2;
            this.f154033c = i4;
            this.f154034d = i5;
            this.f154035e = i6;
            this.f154036f = i7;
            this.f154037g = i8;
            this.f154038h = i9;
            this.f154039i = i10;
            this.f154040j = sparseArray;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j10$g */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class C21834g {

        /* JADX INFO: renamed from: a */
        public final int f154041a;

        /* JADX INFO: renamed from: b */
        public final int f154042b;

        public C21834g(int i3, int i4) {
            this.f154041a = i3;
            this.f154042b = i4;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j10$h */
    /* JADX INFO: loaded from: classes14.dex */
    private static final class C21835h {

        /* JADX INFO: renamed from: a */
        public final int f154043a;

        /* JADX INFO: renamed from: b */
        public final int f154044b;

        /* JADX INFO: renamed from: c */
        public final SparseArray<C21833f> f154045c = new SparseArray<>();

        /* JADX INFO: renamed from: d */
        public final SparseArray<C21828a> f154046d = new SparseArray<>();

        /* JADX INFO: renamed from: e */
        public final SparseArray<C21830c> f154047e = new SparseArray<>();

        /* JADX INFO: renamed from: f */
        public final SparseArray<C21828a> f154048f = new SparseArray<>();

        /* JADX INFO: renamed from: g */
        public final SparseArray<C21830c> f154049g = new SparseArray<>();

        /* JADX INFO: renamed from: h */
        @Nullable
        public C21829b f154050h;

        /* JADX INFO: renamed from: i */
        @Nullable
        public C21831d f154051i;

        public C21835h(int i3, int i4) {
            this.f154043a = i3;
            this.f154044b = i4;
        }
    }

    public j10(int i3, int i4) {
        Paint paint = new Paint();
        this.f154005a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f154006b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f154007c = new Canvas();
        this.f154008d = new C21829b(719, 575, 0, 719, 0, 575);
        this.f154009e = new C21828a(0, m137651a(), m137652b(), m137653c());
        this.f154010f = new C21835h(i3, i4);
    }

    /* JADX INFO: renamed from: a */
    private static int m137647a(int i3, int i4, int i5, int i6) {
        return (i3 << 24) | (i4 << 16) | (i5 << 8) | i6;
    }

    /* JADX INFO: renamed from: a */
    private static C21828a m137648a(ba1 ba1Var, int i3) {
        int[] iArr;
        int iM134269b;
        int i4;
        int iM134269b2;
        int iM134269b3;
        int iM134269b4;
        int i5 = 8;
        int iM134269b5 = ba1Var.m134269b(8);
        ba1Var.m134274d(8);
        int i6 = 2;
        int i7 = i3 - 2;
        int[] iArrM137651a = m137651a();
        int[] iArrM137652b = m137652b();
        int[] iArrM137653c = m137653c();
        while (i7 > 0) {
            int iM134269b6 = ba1Var.m134269b(i5);
            int iM134269b7 = ba1Var.m134269b(i5);
            if ((iM134269b7 & 128) != 0) {
                iArr = iArrM137651a;
            } else {
                iArr = (iM134269b7 & 64) != 0 ? iArrM137652b : iArrM137653c;
            }
            if ((iM134269b7 & 1) != 0) {
                iM134269b3 = ba1Var.m134269b(i5);
                iM134269b4 = ba1Var.m134269b(i5);
                iM134269b = ba1Var.m134269b(i5);
                iM134269b2 = ba1Var.m134269b(i5);
                i4 = i7 - 6;
            } else {
                int iM134269b8 = ba1Var.m134269b(6) << i6;
                int iM134269b9 = ba1Var.m134269b(4) << 4;
                iM134269b = ba1Var.m134269b(4) << 4;
                i4 = i7 - 4;
                iM134269b2 = ba1Var.m134269b(i6) << 6;
                iM134269b3 = iM134269b8;
                iM134269b4 = iM134269b9;
            }
            if (iM134269b3 == 0) {
                iM134269b4 = 0;
                iM134269b = 0;
                iM134269b2 = 255;
            }
            double d3 = iM134269b3;
            int i8 = iM134269b5;
            double d4 = iM134269b4 - 128;
            int i9 = (int) ((1.402d * d4) + d3);
            double d5 = iM134269b - 128;
            int i10 = (int) ((d3 - (0.34414d * d5)) - (d4 * 0.71414d));
            int i11 = (int) ((d5 * 1.772d) + d3);
            int i12 = u12.f159069a;
            iArr[iM134269b6] = m137647a((byte) (255 - (iM134269b2 & 255)), Math.max(0, Math.min(i9, 255)), Math.max(0, Math.min(i10, 255)), Math.max(0, Math.min(i11, 255)));
            i7 = i4;
            iM134269b5 = i8;
            i5 = 8;
            i6 = 2;
        }
        return new C21828a(iM134269b5, iArrM137651a, iArrM137652b, iArrM137653c);
    }

    /* JADX INFO: renamed from: a */
    private static C21830c m137649a(ba1 ba1Var) {
        byte[] bArr;
        int iM134269b = ba1Var.m134269b(16);
        ba1Var.m134274d(4);
        int iM134269b2 = ba1Var.m134269b(2);
        boolean zM134277f = ba1Var.m134277f();
        ba1Var.m134274d(1);
        byte[] bArr2 = u12.f159074f;
        if (iM134269b2 != 1) {
            if (iM134269b2 == 0) {
                int iM134269b3 = ba1Var.m134269b(16);
                int iM134269b4 = ba1Var.m134269b(16);
                if (iM134269b3 > 0) {
                    bArr2 = new byte[iM134269b3];
                    ba1Var.m134270b(bArr2, iM134269b3);
                }
                if (iM134269b4 > 0) {
                    bArr = new byte[iM134269b4];
                    ba1Var.m134270b(bArr, iM134269b4);
                }
            }
            return new C21830c(iM134269b, zM134277f, bArr2, bArr);
        }
        ba1Var.m134274d(ba1Var.m134269b(8) * 16);
        bArr = bArr2;
        return new C21830c(iM134269b, zM134277f, bArr2, bArr);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x022f  */
    /* JADX WARN: Code duplicated, block: B:123:0x023e A[LOOP:3: B:93:0x018b->B:123:0x023e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:146:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x0238 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x015a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0167 A[LOOP:2: B:46:0x00cb->B:80:0x0167, LOOP_END] */
    /* JADX INFO: renamed from: a */
    private static void m137650a(byte[] bArr, int[] iArr, int i3, int i4, int i5, @Nullable Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        int iM134269b;
        int i6;
        int iM134269b2;
        int iM134269b3;
        boolean z2;
        int iM134269b4;
        ba1 ba1Var = new ba1(bArr.length, bArr);
        int i7 = i4;
        int i8 = i5;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        byte[] bArr6 = null;
        while (ba1Var.m134268b() != 0) {
            int i9 = 8;
            int iM134269b5 = ba1Var.m134269b(8);
            if (iM134269b5 != 240) {
                int i10 = 4;
                int i11 = 2;
                switch (iM134269b5) {
                    case 16:
                        int i12 = 1;
                        if (i3 == 3) {
                            if (bArr4 == null) {
                                bArr3 = f154003i;
                                bArr2 = bArr3;
                            } else {
                                bArr2 = bArr4;
                            }
                        } else if (i3 != 2) {
                            bArr2 = null;
                        } else if (bArr6 == null) {
                            bArr3 = f154002h;
                            bArr2 = bArr3;
                        } else {
                            bArr2 = bArr6;
                        }
                        int i13 = i7;
                        boolean z3 = false;
                        while (true) {
                            int iM134269b6 = ba1Var.m134269b(2);
                            if (iM134269b6 == 0) {
                                if (ba1Var.m134277f()) {
                                    int iM134269b7 = ba1Var.m134269b(3) + 3;
                                    iM134269b6 = ba1Var.m134269b(2);
                                    z3 = z3;
                                    iM134269b = iM134269b7;
                                } else if (ba1Var.m134277f()) {
                                    iM134269b6 = 0;
                                } else {
                                    int iM134269b8 = ba1Var.m134269b(2);
                                    if (iM134269b8 == 0) {
                                        iM134269b6 = 0;
                                        z3 = true;
                                    } else if (iM134269b8 == i12) {
                                        z3 = z3;
                                        iM134269b6 = 0;
                                        iM134269b = 2;
                                    } else if (iM134269b8 == 2) {
                                        iM134269b = ba1Var.m134269b(4) + 12;
                                        iM134269b6 = ba1Var.m134269b(2);
                                        z3 = z3;
                                    } else if (iM134269b8 != 3) {
                                        z3 = z3;
                                        iM134269b6 = 0;
                                    } else {
                                        iM134269b = ba1Var.m134269b(8) + 29;
                                        iM134269b6 = ba1Var.m134269b(2);
                                        z3 = z3;
                                    }
                                    iM134269b = 0;
                                }
                                if (iM134269b == 0 && paint != null) {
                                    if (bArr2 != 0) {
                                        iM134269b6 = bArr2[iM134269b6];
                                    }
                                    paint.setColor(iArr[iM134269b6]);
                                    canvas.drawRect(i13, i8, i13 + iM134269b, i8 + 1, paint);
                                }
                                i13 += iM134269b;
                                if (z3) {
                                    ba1Var.m134271c();
                                    i7 = i13;
                                } else {
                                    z3 = z3;
                                    i12 = 1;
                                }
                                break;
                            }
                            iM134269b = 1;
                            if (iM134269b == 0) {
                            }
                            i13 += iM134269b;
                            if (z3) {
                                ba1Var.m134271c();
                                i7 = i13;
                            } else {
                                z3 = z3;
                                i12 = 1;
                            }
                            break;
                        }
                        break;
                    case 17:
                        byte[] bArr7 = i3 == 3 ? bArr5 == null ? f154004j : bArr5 : null;
                        int i14 = i7;
                        boolean z4 = false;
                        while (true) {
                            int iM134269b9 = ba1Var.m134269b(i10);
                            if (iM134269b9 == 0) {
                                if (ba1Var.m134277f()) {
                                    if (ba1Var.m134277f()) {
                                        int iM134269b10 = ba1Var.m134269b(i11);
                                        if (iM134269b10 == 0) {
                                            iM134269b9 = 0;
                                        } else if (iM134269b10 == 1) {
                                            z4 = z4;
                                            iM134269b9 = 0;
                                            i6 = 2;
                                        } else if (iM134269b10 == i11) {
                                            iM134269b2 = ba1Var.m134269b(i10) + 9;
                                            iM134269b3 = ba1Var.m134269b(i10);
                                        } else if (iM134269b10 != 3) {
                                            z4 = z4;
                                            iM134269b9 = 0;
                                            i6 = 0;
                                        } else {
                                            iM134269b2 = ba1Var.m134269b(i9) + 25;
                                            iM134269b3 = ba1Var.m134269b(i10);
                                        }
                                    } else {
                                        iM134269b2 = ba1Var.m134269b(i11) + i10;
                                        iM134269b3 = ba1Var.m134269b(i10);
                                    }
                                    z4 = z4;
                                    i6 = iM134269b2;
                                    iM134269b9 = iM134269b3;
                                } else {
                                    int iM134269b11 = ba1Var.m134269b(3);
                                    if (iM134269b11 != 0) {
                                        z4 = z4;
                                        i6 = iM134269b11 + 2;
                                        iM134269b9 = 0;
                                    } else {
                                        iM134269b9 = 0;
                                        z4 = true;
                                        i6 = 0;
                                    }
                                }
                                if (i6 == 0 && paint != null) {
                                    if (bArr7 != 0) {
                                        iM134269b9 = bArr7[iM134269b9];
                                    }
                                    paint.setColor(iArr[iM134269b9]);
                                    canvas.drawRect(i14, i8, i14 + i6, i8 + 1, paint);
                                }
                                i14 += i6;
                                if (z4) {
                                    ba1Var.m134271c();
                                    i7 = i14;
                                } else {
                                    z4 = z4;
                                    i11 = 2;
                                    i10 = 4;
                                    i9 = 8;
                                }
                                break;
                            }
                            i6 = 1;
                            if (i6 == 0) {
                            }
                            i14 += i6;
                            if (z4) {
                                ba1Var.m134271c();
                                i7 = i14;
                            } else {
                                z4 = z4;
                                i11 = 2;
                                i10 = 4;
                                i9 = 8;
                            }
                            break;
                        }
                        break;
                    case 18:
                        int i15 = i7;
                        boolean z5 = false;
                        while (true) {
                            int iM134269b12 = ba1Var.m134269b(8);
                            if (iM134269b12 != 0) {
                                z2 = z5;
                                iM134269b4 = 1;
                            } else if (ba1Var.m134277f()) {
                                z2 = z5;
                                iM134269b4 = ba1Var.m134269b(7);
                                iM134269b12 = ba1Var.m134269b(8);
                            } else {
                                int iM134269b13 = ba1Var.m134269b(7);
                                if (iM134269b13 != 0) {
                                    z2 = z5;
                                    iM134269b4 = iM134269b13;
                                    iM134269b12 = 0;
                                } else {
                                    iM134269b12 = 0;
                                    z2 = true;
                                    iM134269b4 = 0;
                                }
                            }
                            if (iM134269b4 != 0 && paint != null) {
                                paint.setColor(iArr[iM134269b12]);
                                canvas.drawRect(i15, i8, i15 + iM134269b4, i8 + 1, paint);
                            }
                            i15 += iM134269b4;
                            if (z2) {
                                i7 = i15;
                            } else {
                                z5 = z2;
                            }
                            break;
                        }
                        break;
                    default:
                        switch (iM134269b5) {
                            case 32:
                                bArr6 = new byte[4];
                                for (int i16 = 0; i16 < 4; i16++) {
                                    bArr6[i16] = (byte) ba1Var.m134269b(4);
                                }
                                break;
                            case 33:
                                bArr4 = new byte[4];
                                for (int i17 = 0; i17 < 4; i17++) {
                                    bArr4[i17] = (byte) ba1Var.m134269b(8);
                                }
                                break;
                            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                bArr5 = new byte[16];
                                for (int i18 = 0; i18 < 16; i18++) {
                                    bArr5[i18] = (byte) ba1Var.m134269b(8);
                                }
                                break;
                        }
                        break;
                }
            } else {
                i8 += 2;
                i7 = i4;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static int[] m137651a() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    /* JADX INFO: renamed from: b */
    private static int[] m137652b() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i3 = 1; i3 < 16; i3++) {
            if (i3 < 8) {
                iArr[i3] = m137647a(255, (i3 & 1) != 0 ? 255 : 0, (i3 & 2) != 0 ? 255 : 0, (i3 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i3] = m137647a(255, (i3 & 1) != 0 ? 127 : 0, (i3 & 2) != 0 ? 127 : 0, (i3 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: c */
    private static int[] m137653c() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            if (i3 < 8) {
                iArr[i3] = m137647a(63, (i3 & 1) != 0 ? 255 : 0, (i3 & 2) != 0 ? 255 : 0, (i3 & 4) == 0 ? 0 : 255);
            } else {
                int i4 = i3 & 136;
                if (i4 == 0) {
                    iArr[i3] = m137647a(255, ((i3 & 1) != 0 ? 85 : 0) + ((i3 & 16) != 0 ? 170 : 0), ((i3 & 2) != 0 ? 85 : 0) + ((i3 & 32) != 0 ? 170 : 0), ((i3 & 4) == 0 ? 0 : 85) + ((i3 & 64) == 0 ? 0 : 170));
                } else if (i4 == 8) {
                    iArr[i3] = m137647a(127, ((i3 & 1) != 0 ? 85 : 0) + ((i3 & 16) != 0 ? 170 : 0), ((i3 & 2) != 0 ? 85 : 0) + ((i3 & 32) != 0 ? 170 : 0), ((i3 & 4) == 0 ? 0 : 85) + ((i3 & 64) == 0 ? 0 : 170));
                } else if (i4 == 128) {
                    iArr[i3] = m137647a(255, ((i3 & 1) != 0 ? 43 : 0) + 127 + ((i3 & 16) != 0 ? 85 : 0), ((i3 & 2) != 0 ? 43 : 0) + 127 + ((i3 & 32) != 0 ? 85 : 0), ((i3 & 4) == 0 ? 0 : 43) + 127 + ((i3 & 64) == 0 ? 0 : 85));
                } else if (i4 == 136) {
                    iArr[i3] = m137647a(255, ((i3 & 1) != 0 ? 43 : 0) + ((i3 & 16) != 0 ? 85 : 0), ((i3 & 2) != 0 ? 43 : 0) + ((i3 & 32) != 0 ? 85 : 0), ((i3 & 4) == 0 ? 0 : 43) + ((i3 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    public final List m137654a(int i3, byte[] bArr) {
        C21833f c21833f;
        int iM134269b;
        int iM134269b2;
        int i4;
        int iM134269b3;
        ba1 ba1Var = new ba1(i3, bArr);
        while (ba1Var.m134268b() >= 48 && ba1Var.m134269b(8) == 15) {
            C21835h c21835h = this.f154010f;
            int iM134269b4 = ba1Var.m134269b(8);
            int i5 = 16;
            int iM134269b5 = ba1Var.m134269b(16);
            int iM134269b6 = ba1Var.m134269b(16);
            int iM134273d = ba1Var.m134273d() + iM134269b6;
            if (iM134269b6 * 8 > ba1Var.m134268b()) {
                oo0.m139506d("DvbParser", "Data field length exceeds limit");
                ba1Var.m134274d(ba1Var.m134268b());
            } else {
                switch (iM134269b4) {
                    case 16:
                        if (iM134269b5 == c21835h.f154043a) {
                            C21831d c21831d = c21835h.f154051i;
                            ba1Var.m134269b(8);
                            int iM134269b7 = ba1Var.m134269b(4);
                            int iM134269b8 = ba1Var.m134269b(2);
                            ba1Var.m134274d(2);
                            int i6 = iM134269b6 - 2;
                            SparseArray sparseArray = new SparseArray();
                            while (i6 > 0) {
                                int iM134269b9 = ba1Var.m134269b(8);
                                ba1Var.m134274d(8);
                                i6 -= 6;
                                sparseArray.put(iM134269b9, new C21832e(ba1Var.m134269b(16), ba1Var.m134269b(16)));
                            }
                            C21831d c21831d2 = new C21831d(iM134269b7, iM134269b8, sparseArray);
                            if (iM134269b8 != 0) {
                                c21835h.f154051i = c21831d2;
                                c21835h.f154045c.clear();
                                c21835h.f154046d.clear();
                                c21835h.f154047e.clear();
                            } else if (c21831d != null && c21831d.f154026a != iM134269b7) {
                                c21835h.f154051i = c21831d2;
                            }
                        }
                        break;
                    case 17:
                        C21831d c21831d3 = c21835h.f154051i;
                        if (iM134269b5 == c21835h.f154043a && c21831d3 != null) {
                            int iM134269b10 = ba1Var.m134269b(8);
                            ba1Var.m134274d(4);
                            boolean zM134277f = ba1Var.m134277f();
                            ba1Var.m134274d(3);
                            int iM134269b11 = ba1Var.m134269b(16);
                            int iM134269b12 = ba1Var.m134269b(16);
                            ba1Var.m134269b(3);
                            int iM134269b13 = ba1Var.m134269b(3);
                            ba1Var.m134274d(2);
                            int iM134269b14 = ba1Var.m134269b(8);
                            int iM134269b15 = ba1Var.m134269b(8);
                            int iM134269b16 = ba1Var.m134269b(4);
                            int iM134269b17 = ba1Var.m134269b(2);
                            ba1Var.m134274d(2);
                            int i7 = iM134269b6 - 10;
                            SparseArray sparseArray2 = new SparseArray();
                            while (i7 > 0) {
                                int iM134269b18 = ba1Var.m134269b(i5);
                                int iM134269b19 = ba1Var.m134269b(2);
                                ba1Var.m134269b(2);
                                int iM134269b20 = ba1Var.m134269b(12);
                                ba1Var.m134274d(4);
                                int iM134269b21 = ba1Var.m134269b(12);
                                int i8 = i7 - 6;
                                if (iM134269b19 == 1 || iM134269b19 == 2) {
                                    ba1Var.m134269b(8);
                                    ba1Var.m134269b(8);
                                    i7 -= 8;
                                } else {
                                    i7 = i8;
                                }
                                sparseArray2.put(iM134269b18, new C21834g(iM134269b20, iM134269b21));
                                i5 = 16;
                            }
                            C21833f c21833f2 = new C21833f(iM134269b10, zM134277f, iM134269b11, iM134269b12, iM134269b13, iM134269b14, iM134269b15, iM134269b16, iM134269b17, sparseArray2);
                            if (c21831d3.f154027b == 0 && (c21833f = c21835h.f154045c.get(iM134269b10)) != null) {
                                SparseArray<C21834g> sparseArray3 = c21833f.f154040j;
                                for (int i9 = 0; i9 < sparseArray3.size(); i9++) {
                                    c21833f2.f154040j.put(sparseArray3.keyAt(i9), sparseArray3.valueAt(i9));
                                }
                            }
                            c21835h.f154045c.put(c21833f2.f154031a, c21833f2);
                        }
                        break;
                    case 18:
                        if (iM134269b5 == c21835h.f154043a) {
                            C21828a c21828aM137648a = m137648a(ba1Var, iM134269b6);
                            c21835h.f154046d.put(c21828aM137648a.f154012a, c21828aM137648a);
                        } else if (iM134269b5 == c21835h.f154044b) {
                            C21828a c21828aM137648a2 = m137648a(ba1Var, iM134269b6);
                            c21835h.f154048f.put(c21828aM137648a2.f154012a, c21828aM137648a2);
                        }
                        break;
                    case 19:
                        if (iM134269b5 == c21835h.f154043a) {
                            C21830c c21830cM137649a = m137649a(ba1Var);
                            c21835h.f154047e.put(c21830cM137649a.f154022a, c21830cM137649a);
                        } else if (iM134269b5 == c21835h.f154044b) {
                            C21830c c21830cM137649a2 = m137649a(ba1Var);
                            c21835h.f154049g.put(c21830cM137649a2.f154022a, c21830cM137649a2);
                        }
                        break;
                    case 20:
                        if (iM134269b5 == c21835h.f154043a) {
                            ba1Var.m134274d(4);
                            boolean zM134277f2 = ba1Var.m134277f();
                            ba1Var.m134274d(3);
                            int iM134269b22 = ba1Var.m134269b(16);
                            int iM134269b23 = ba1Var.m134269b(16);
                            if (zM134277f2) {
                                int iM134269b24 = ba1Var.m134269b(16);
                                iM134269b = ba1Var.m134269b(16);
                                iM134269b3 = ba1Var.m134269b(16);
                                iM134269b2 = ba1Var.m134269b(16);
                                i4 = iM134269b24;
                            } else {
                                iM134269b = iM134269b22;
                                iM134269b2 = iM134269b23;
                                i4 = 0;
                                iM134269b3 = 0;
                            }
                            c21835h.f154050h = new C21829b(iM134269b22, iM134269b23, i4, iM134269b, iM134269b3, iM134269b2);
                        }
                        break;
                }
                ba1Var.m134276e(iM134273d - ba1Var.m134273d());
            }
        }
        C21835h c21835h2 = this.f154010f;
        C21831d c21831d4 = c21835h2.f154051i;
        if (c21831d4 == null) {
            return Collections.emptyList();
        }
        C21829b c21829b = c21835h2.f154050h;
        if (c21829b == null) {
            c21829b = this.f154008d;
        }
        Bitmap bitmap = this.f154011g;
        if (bitmap == null || c21829b.f154016a + 1 != bitmap.getWidth() || c21829b.f154017b + 1 != this.f154011g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(c21829b.f154016a + 1, c21829b.f154017b + 1, Bitmap.Config.ARGB_8888);
            this.f154011g = bitmapCreateBitmap;
            this.f154007c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<C21832e> sparseArray4 = c21831d4.f154028c;
        int i10 = 0;
        while (i10 < sparseArray4.size()) {
            this.f154007c.save();
            C21832e c21832eValueAt = sparseArray4.valueAt(i10);
            C21833f c21833f3 = this.f154010f.f154045c.get(sparseArray4.keyAt(i10));
            int i11 = c21832eValueAt.f154029a + c21829b.f154018c;
            int i12 = c21832eValueAt.f154030b + c21829b.f154020e;
            this.f154007c.clipRect(i11, i12, Math.min(c21833f3.f154033c + i11, c21829b.f154019d), Math.min(c21833f3.f154034d + i12, c21829b.f154021f));
            C21828a c21828a = this.f154010f.f154046d.get(c21833f3.f154036f);
            if (c21828a == null && (c21828a = this.f154010f.f154048f.get(c21833f3.f154036f)) == null) {
                c21828a = this.f154009e;
            }
            SparseArray<C21834g> sparseArray5 = c21833f3.f154040j;
            int i13 = 0;
            while (i13 < sparseArray5.size()) {
                int iKeyAt = sparseArray5.keyAt(i13);
                C21834g c21834gValueAt = sparseArray5.valueAt(i13);
                C21830c c21830c = this.f154010f.f154047e.get(iKeyAt);
                if (c21830c == null) {
                    c21830c = this.f154010f.f154049g.get(iKeyAt);
                }
                if (c21830c != null) {
                    Paint paint = c21830c.f154023b ? null : this.f154005a;
                    int i14 = c21833f3.f154035e;
                    int i15 = c21834gValueAt.f154041a + i11;
                    int i16 = c21834gValueAt.f154042b + i12;
                    Canvas canvas = this.f154007c;
                    int[] iArr = i14 == 3 ? c21828a.f154015d : i14 == 2 ? c21828a.f154014c : c21828a.f154013b;
                    Paint paint2 = paint;
                    m137650a(c21830c.f154024c, iArr, i14, i15, i16, paint2, canvas);
                    m137650a(c21830c.f154025d, iArr, i14, i15, i16 + 1, paint2, canvas);
                }
                i13++;
                sparseArray4 = sparseArray4;
                sparseArray5 = sparseArray5;
                i10 = i10;
            }
            SparseArray<C21832e> sparseArray6 = sparseArray4;
            int i17 = i10;
            if (c21833f3.f154032b) {
                int i18 = c21833f3.f154035e;
                this.f154006b.setColor(i18 == 3 ? c21828a.f154015d[c21833f3.f154037g] : i18 == 2 ? c21828a.f154014c[c21833f3.f154038h] : c21828a.f154013b[c21833f3.f154039i]);
                this.f154007c.drawRect(i11, i12, c21833f3.f154033c + i11, c21833f3.f154034d + i12, this.f154006b);
            }
            arrayList.add(new C22460ss.a().m140850a(Bitmap.createBitmap(this.f154011g, i11, i12, c21833f3.f154033c, c21833f3.f154034d)).m140855b(i11 / c21829b.f154016a).m140856b(0).m140849a(0, i12 / c21829b.f154017b).m140848a(0).m140862d(c21833f3.f154033c / c21829b.f154016a).m140847a(c21833f3.f154034d / c21829b.f154017b).m140852a());
            this.f154007c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f154007c.restore();
            i10 = i17 + 1;
            sparseArray4 = sparseArray6;
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: d */
    public final void m137655d() {
        C21835h c21835h = this.f154010f;
        c21835h.f154045c.clear();
        c21835h.f154046d.clear();
        c21835h.f154047e.clear();
        c21835h.f154048f.clear();
        c21835h.f154049g.clear();
        c21835h.f154050h = null;
        c21835h.f154051i = null;
    }
}
