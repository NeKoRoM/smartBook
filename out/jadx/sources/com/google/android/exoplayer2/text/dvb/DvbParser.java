package com.google.android.exoplayer2.text.dvb;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.Util;
import com.google.protobuf.DescriptorProtos;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
final class DvbParser {

    /* JADX INFO: renamed from: h */
    private static final byte[] f78948h = {0, 7, 8, Ascii.f52489SI};

    /* JADX INFO: renamed from: i */
    private static final byte[] f78949i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j */
    private static final byte[] f78950j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a */
    private final Paint f78951a;

    /* JADX INFO: renamed from: b */
    private final Paint f78952b;

    /* JADX INFO: renamed from: c */
    private final Canvas f78953c;

    /* JADX INFO: renamed from: d */
    private final DisplayDefinition f78954d;

    /* JADX INFO: renamed from: e */
    private final ClutDefinition f78955e;

    /* JADX INFO: renamed from: f */
    private final SubtitleService f78956f;

    /* JADX INFO: renamed from: g */
    private Bitmap f78957g;

    /* JADX INFO: loaded from: classes12.dex */
    private static final class ClutDefinition {

        /* JADX INFO: renamed from: a */
        public final int f78958a;

        /* JADX INFO: renamed from: b */
        public final int[] f78959b;

        /* JADX INFO: renamed from: c */
        public final int[] f78960c;

        /* JADX INFO: renamed from: d */
        public final int[] f78961d;

        public ClutDefinition(int i3, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f78958a = i3;
            this.f78959b = iArr;
            this.f78960c = iArr2;
            this.f78961d = iArr3;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class DisplayDefinition {

        /* JADX INFO: renamed from: a */
        public final int f78962a;

        /* JADX INFO: renamed from: b */
        public final int f78963b;

        /* JADX INFO: renamed from: c */
        public final int f78964c;

        /* JADX INFO: renamed from: d */
        public final int f78965d;

        /* JADX INFO: renamed from: e */
        public final int f78966e;

        /* JADX INFO: renamed from: f */
        public final int f78967f;

        public DisplayDefinition(int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f78962a = i3;
            this.f78963b = i4;
            this.f78964c = i5;
            this.f78965d = i6;
            this.f78966e = i7;
            this.f78967f = i8;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class ObjectData {

        /* JADX INFO: renamed from: a */
        public final int f78968a;

        /* JADX INFO: renamed from: b */
        public final boolean f78969b;

        /* JADX INFO: renamed from: c */
        public final byte[] f78970c;

        /* JADX INFO: renamed from: d */
        public final byte[] f78971d;

        public ObjectData(int i3, boolean z2, byte[] bArr, byte[] bArr2) {
            this.f78968a = i3;
            this.f78969b = z2;
            this.f78970c = bArr;
            this.f78971d = bArr2;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class PageComposition {

        /* JADX INFO: renamed from: a */
        public final int f78972a;

        /* JADX INFO: renamed from: b */
        public final int f78973b;

        /* JADX INFO: renamed from: c */
        public final int f78974c;

        /* JADX INFO: renamed from: d */
        public final SparseArray f78975d;

        public PageComposition(int i3, int i4, int i5, SparseArray sparseArray) {
            this.f78972a = i3;
            this.f78973b = i4;
            this.f78974c = i5;
            this.f78975d = sparseArray;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class PageRegion {

        /* JADX INFO: renamed from: a */
        public final int f78976a;

        /* JADX INFO: renamed from: b */
        public final int f78977b;

        public PageRegion(int i3, int i4) {
            this.f78976a = i3;
            this.f78977b = i4;
        }
    }

    private static final class RegionComposition {

        /* JADX INFO: renamed from: a */
        public final int f78978a;

        /* JADX INFO: renamed from: b */
        public final boolean f78979b;

        /* JADX INFO: renamed from: c */
        public final int f78980c;

        /* JADX INFO: renamed from: d */
        public final int f78981d;

        /* JADX INFO: renamed from: e */
        public final int f78982e;

        /* JADX INFO: renamed from: f */
        public final int f78983f;

        /* JADX INFO: renamed from: g */
        public final int f78984g;

        /* JADX INFO: renamed from: h */
        public final int f78985h;

        /* JADX INFO: renamed from: i */
        public final int f78986i;

        /* JADX INFO: renamed from: j */
        public final int f78987j;

        /* JADX INFO: renamed from: k */
        public final SparseArray f78988k;

        public RegionComposition(int i3, boolean z2, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, SparseArray sparseArray) {
            this.f78978a = i3;
            this.f78979b = z2;
            this.f78980c = i4;
            this.f78981d = i5;
            this.f78982e = i6;
            this.f78983f = i7;
            this.f78984g = i8;
            this.f78985h = i9;
            this.f78986i = i10;
            this.f78987j = i11;
            this.f78988k = sparseArray;
        }

        /* JADX INFO: renamed from: a */
        public void m72375a(RegionComposition regionComposition) {
            SparseArray sparseArray = regionComposition.f78988k;
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                this.f78988k.put(sparseArray.keyAt(i3), (RegionObject) sparseArray.valueAt(i3));
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class RegionObject {

        /* JADX INFO: renamed from: a */
        public final int f78989a;

        /* JADX INFO: renamed from: b */
        public final int f78990b;

        /* JADX INFO: renamed from: c */
        public final int f78991c;

        /* JADX INFO: renamed from: d */
        public final int f78992d;

        /* JADX INFO: renamed from: e */
        public final int f78993e;

        /* JADX INFO: renamed from: f */
        public final int f78994f;

        public RegionObject(int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f78989a = i3;
            this.f78990b = i4;
            this.f78991c = i5;
            this.f78992d = i6;
            this.f78993e = i7;
            this.f78994f = i8;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class SubtitleService {

        /* JADX INFO: renamed from: a */
        public final int f78995a;

        /* JADX INFO: renamed from: b */
        public final int f78996b;

        /* JADX INFO: renamed from: c */
        public final SparseArray f78997c = new SparseArray();

        /* JADX INFO: renamed from: d */
        public final SparseArray f78998d = new SparseArray();

        /* JADX INFO: renamed from: e */
        public final SparseArray f78999e = new SparseArray();

        /* JADX INFO: renamed from: f */
        public final SparseArray f79000f = new SparseArray();

        /* JADX INFO: renamed from: g */
        public final SparseArray f79001g = new SparseArray();

        /* JADX INFO: renamed from: h */
        public DisplayDefinition f79002h;

        /* JADX INFO: renamed from: i */
        public PageComposition f79003i;

        public SubtitleService(int i3, int i4) {
            this.f78995a = i3;
            this.f78996b = i4;
        }

        /* JADX INFO: renamed from: a */
        public void m72376a() {
            this.f78997c.clear();
            this.f78998d.clear();
            this.f78999e.clear();
            this.f79000f.clear();
            this.f79001g.clear();
            this.f79002h = null;
            this.f79003i = null;
        }
    }

    public DvbParser(int i3, int i4) {
        Paint paint = new Paint();
        this.f78951a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f78952b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f78953c = new Canvas();
        this.f78954d = new DisplayDefinition(719, 575, 0, 719, 0, 575);
        this.f78955e = new ClutDefinition(0, m72358c(), m72359d(), m72360e());
        this.f78956f = new SubtitleService(i3, i4);
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m72357a(int i3, int i4, ParsableBitArray parsableBitArray) {
        byte[] bArr = new byte[i3];
        for (int i5 = 0; i5 < i3; i5++) {
            bArr[i5] = (byte) parsableBitArray.m73817h(i4);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    private static int[] m72358c() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    /* JADX INFO: renamed from: d */
    private static int[] m72359d() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i3 = 1; i3 < 16; i3++) {
            if (i3 < 8) {
                iArr[i3] = m72361f(255, (i3 & 1) != 0 ? 255 : 0, (i3 & 2) != 0 ? 255 : 0, (i3 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i3] = m72361f(255, (i3 & 1) != 0 ? 127 : 0, (i3 & 2) != 0 ? 127 : 0, (i3 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: e */
    private static int[] m72360e() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            if (i3 < 8) {
                iArr[i3] = m72361f(63, (i3 & 1) != 0 ? 255 : 0, (i3 & 2) != 0 ? 255 : 0, (i3 & 4) == 0 ? 0 : 255);
            } else {
                int i4 = i3 & 136;
                if (i4 == 0) {
                    iArr[i3] = m72361f(255, ((i3 & 1) != 0 ? 85 : 0) + ((i3 & 16) != 0 ? 170 : 0), ((i3 & 2) != 0 ? 85 : 0) + ((i3 & 32) != 0 ? 170 : 0), ((i3 & 4) == 0 ? 0 : 85) + ((i3 & 64) == 0 ? 0 : 170));
                } else if (i4 == 8) {
                    iArr[i3] = m72361f(127, ((i3 & 1) != 0 ? 85 : 0) + ((i3 & 16) != 0 ? 170 : 0), ((i3 & 2) != 0 ? 85 : 0) + ((i3 & 32) != 0 ? 170 : 0), ((i3 & 4) == 0 ? 0 : 85) + ((i3 & 64) == 0 ? 0 : 170));
                } else if (i4 == 128) {
                    iArr[i3] = m72361f(255, ((i3 & 1) != 0 ? 43 : 0) + 127 + ((i3 & 16) != 0 ? 85 : 0), ((i3 & 2) != 0 ? 43 : 0) + 127 + ((i3 & 32) != 0 ? 85 : 0), ((i3 & 4) == 0 ? 0 : 43) + 127 + ((i3 & 64) == 0 ? 0 : 85));
                } else if (i4 == 136) {
                    iArr[i3] = m72361f(255, ((i3 & 1) != 0 ? 43 : 0) + ((i3 & 16) != 0 ? 85 : 0), ((i3 & 2) != 0 ? 43 : 0) + ((i3 & 32) != 0 ? 85 : 0), ((i3 & 4) == 0 ? 0 : 43) + ((i3 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: f */
    private static int m72361f(int i3, int i4, int i5, int i6) {
        return (i3 << 24) | (i4 << 16) | (i5 << 8) | i6;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:33:0x0083 A[LOOP:0: B:3:0x0009->B:33:0x0083, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0082 A[SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    private static int m72362g(ParsableBitArray parsableBitArray, int[] iArr, byte[] bArr, int i3, int i4, Paint paint, Canvas canvas) {
        int i5;
        int iM73817h;
        int iM73817h2;
        int i6 = i3;
        boolean z2 = false;
        while (true) {
            int iM73817h3 = parsableBitArray.m73817h(2);
            if (iM73817h3 == 0) {
                if (parsableBitArray.m73816g()) {
                    iM73817h = parsableBitArray.m73817h(3) + 3;
                    iM73817h2 = parsableBitArray.m73817h(2);
                } else {
                    if (parsableBitArray.m73816g()) {
                        iM73817h3 = 0;
                    } else {
                        int iM73817h4 = parsableBitArray.m73817h(2);
                        if (iM73817h4 == 0) {
                            iM73817h3 = 0;
                            z2 = true;
                        } else if (iM73817h4 == 1) {
                            z2 = z2;
                            iM73817h3 = 0;
                            i5 = 2;
                        } else if (iM73817h4 == 2) {
                            iM73817h = parsableBitArray.m73817h(4) + 12;
                            iM73817h2 = parsableBitArray.m73817h(2);
                        } else if (iM73817h4 != 3) {
                            z2 = z2;
                            iM73817h3 = 0;
                        } else {
                            iM73817h = parsableBitArray.m73817h(8) + 29;
                            iM73817h2 = parsableBitArray.m73817h(2);
                        }
                        i5 = 0;
                    }
                    if (i5 != 0 && paint != null) {
                        if (bArr != null) {
                            iM73817h3 = bArr[iM73817h3];
                        }
                        paint.setColor(iArr[iM73817h3]);
                        canvas.drawRect(i6, i4, i6 + i5, i4 + 1, paint);
                    }
                    i6 += i5;
                    if (z2) {
                        return i6;
                    }
                    z2 = z2;
                }
                z2 = z2;
                i5 = iM73817h;
                iM73817h3 = iM73817h2;
                if (i5 != 0) {
                    if (bArr != null) {
                        iM73817h3 = bArr[iM73817h3];
                    }
                    paint.setColor(iArr[iM73817h3]);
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
                    iM73817h3 = bArr[iM73817h3];
                }
                paint.setColor(iArr[iM73817h3]);
                canvas.drawRect(i6, i4, i6 + i5, i4 + 1, paint);
            }
            i6 += i5;
            if (z2) {
                return i6;
            }
            z2 = z2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    /* JADX WARN: Code duplicated, block: B:36:0x0090 A[LOOP:0: B:3:0x0009->B:36:0x0090, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x008f A[SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    private static int m72363h(ParsableBitArray parsableBitArray, int[] iArr, byte[] bArr, int i3, int i4, Paint paint, Canvas canvas) {
        int i5;
        int iM73817h;
        int iM73817h2;
        int i6 = i3;
        boolean z2 = false;
        while (true) {
            int iM73817h3 = parsableBitArray.m73817h(4);
            if (iM73817h3 == 0) {
                if (parsableBitArray.m73816g()) {
                    if (parsableBitArray.m73816g()) {
                        int iM73817h4 = parsableBitArray.m73817h(2);
                        if (iM73817h4 == 0) {
                            iM73817h3 = 0;
                        } else if (iM73817h4 == 1) {
                            z2 = z2;
                            iM73817h3 = 0;
                            i5 = 2;
                        } else if (iM73817h4 == 2) {
                            iM73817h = parsableBitArray.m73817h(4) + 9;
                            iM73817h2 = parsableBitArray.m73817h(4);
                        } else if (iM73817h4 != 3) {
                            z2 = z2;
                            iM73817h3 = 0;
                            i5 = 0;
                        } else {
                            iM73817h = parsableBitArray.m73817h(8) + 25;
                            iM73817h2 = parsableBitArray.m73817h(4);
                        }
                    } else {
                        iM73817h = parsableBitArray.m73817h(2) + 4;
                        iM73817h2 = parsableBitArray.m73817h(4);
                    }
                    z2 = z2;
                    i5 = iM73817h;
                    iM73817h3 = iM73817h2;
                } else {
                    int iM73817h5 = parsableBitArray.m73817h(3);
                    if (iM73817h5 != 0) {
                        z2 = z2;
                        i5 = iM73817h5 + 2;
                        iM73817h3 = 0;
                    } else {
                        iM73817h3 = 0;
                        z2 = true;
                        i5 = 0;
                    }
                }
                if (i5 != 0 && paint != null) {
                    if (bArr != null) {
                        iM73817h3 = bArr[iM73817h3];
                    }
                    paint.setColor(iArr[iM73817h3]);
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
                    iM73817h3 = bArr[iM73817h3];
                }
                paint.setColor(iArr[iM73817h3]);
                canvas.drawRect(i6, i4, i6 + i5, i4 + 1, paint);
            }
            i6 += i5;
            if (z2) {
                return i6;
            }
            z2 = z2;
        }
    }

    /* JADX INFO: renamed from: i */
    private static int m72364i(ParsableBitArray parsableBitArray, int[] iArr, byte[] bArr, int i3, int i4, Paint paint, Canvas canvas) {
        boolean z2;
        int iM73817h;
        int i5 = i3;
        boolean z3 = false;
        while (true) {
            int iM73817h2 = parsableBitArray.m73817h(8);
            if (iM73817h2 != 0) {
                z2 = z3;
                iM73817h = 1;
            } else if (parsableBitArray.m73816g()) {
                z2 = z3;
                iM73817h = parsableBitArray.m73817h(7);
                iM73817h2 = parsableBitArray.m73817h(8);
            } else {
                int iM73817h3 = parsableBitArray.m73817h(7);
                if (iM73817h3 != 0) {
                    z2 = z3;
                    iM73817h = iM73817h3;
                    iM73817h2 = 0;
                } else {
                    iM73817h2 = 0;
                    z2 = true;
                    iM73817h = 0;
                }
            }
            if (iM73817h != 0 && paint != null) {
                if (bArr != null) {
                    iM73817h2 = bArr[iM73817h2];
                }
                paint.setColor(iArr[iM73817h2]);
                canvas.drawRect(i5, i4, i5 + iM73817h, i4 + 1, paint);
            }
            i5 += iM73817h;
            if (z2) {
                return i5;
            }
            z3 = z2;
        }
    }

    /* JADX INFO: renamed from: j */
    private static void m72365j(byte[] bArr, int[] iArr, int i3, int i4, int i5, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr);
        int iM72362g = i4;
        int i6 = i5;
        byte[] bArrM72357a = null;
        byte[] bArrM72357a2 = null;
        byte[] bArrM72357a3 = null;
        while (parsableBitArray.m73811b() != 0) {
            int iM73817h = parsableBitArray.m73817h(8);
            if (iM73817h != 240) {
                switch (iM73817h) {
                    case 16:
                        if (i3 != 3) {
                            if (i3 == 2) {
                                bArr3 = bArrM72357a3 == null ? f78948h : bArrM72357a3;
                            } else {
                                bArr2 = null;
                            }
                            iM72362g = m72362g(parsableBitArray, iArr, bArr2, iM72362g, i6, paint, canvas);
                            parsableBitArray.m73812c();
                        } else {
                            bArr3 = bArrM72357a == null ? f78949i : bArrM72357a;
                        }
                        bArr2 = bArr3;
                        iM72362g = m72362g(parsableBitArray, iArr, bArr2, iM72362g, i6, paint, canvas);
                        parsableBitArray.m73812c();
                        break;
                    case 17:
                        iM72362g = m72363h(parsableBitArray, iArr, i3 == 3 ? bArrM72357a2 == null ? f78950j : bArrM72357a2 : null, iM72362g, i6, paint, canvas);
                        parsableBitArray.m73812c();
                        break;
                    case 18:
                        iM72362g = m72364i(parsableBitArray, iArr, null, iM72362g, i6, paint, canvas);
                        break;
                    default:
                        switch (iM73817h) {
                            case 32:
                                bArrM72357a3 = m72357a(4, 4, parsableBitArray);
                                break;
                            case 33:
                                bArrM72357a = m72357a(4, 8, parsableBitArray);
                                break;
                            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                bArrM72357a2 = m72357a(16, 8, parsableBitArray);
                                break;
                        }
                        break;
                }
            } else {
                i6 += 2;
                iM72362g = i4;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private static void m72366k(ObjectData objectData, ClutDefinition clutDefinition, int i3, int i4, int i5, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i3 == 3) {
            iArr = clutDefinition.f78961d;
        } else {
            iArr = i3 == 2 ? clutDefinition.f78960c : clutDefinition.f78959b;
        }
        int[] iArr2 = iArr;
        m72365j(objectData.f78970c, iArr2, i3, i4, i5, paint, canvas);
        m72365j(objectData.f78971d, iArr2, i3, i4, i5 + 1, paint, canvas);
    }

    /* JADX INFO: renamed from: l */
    private static ClutDefinition m72367l(ParsableBitArray parsableBitArray, int i3) {
        int[] iArr;
        int iM73817h;
        int i4;
        int iM73817h2;
        int iM73817h3;
        int iM73817h4;
        int i5 = 8;
        int iM73817h5 = parsableBitArray.m73817h(8);
        parsableBitArray.m73827r(8);
        int i6 = 2;
        int i7 = i3 - 2;
        int[] iArrM72358c = m72358c();
        int[] iArrM72359d = m72359d();
        int[] iArrM72360e = m72360e();
        while (i7 > 0) {
            int iM73817h6 = parsableBitArray.m73817h(i5);
            int iM73817h7 = parsableBitArray.m73817h(i5);
            if ((iM73817h7 & 128) != 0) {
                iArr = iArrM72358c;
            } else {
                iArr = (iM73817h7 & 64) != 0 ? iArrM72359d : iArrM72360e;
            }
            if ((iM73817h7 & 1) != 0) {
                iM73817h3 = parsableBitArray.m73817h(i5);
                iM73817h4 = parsableBitArray.m73817h(i5);
                iM73817h = parsableBitArray.m73817h(i5);
                iM73817h2 = parsableBitArray.m73817h(i5);
                i4 = i7 - 6;
            } else {
                int iM73817h8 = parsableBitArray.m73817h(6) << i6;
                int iM73817h9 = parsableBitArray.m73817h(4) << 4;
                iM73817h = parsableBitArray.m73817h(4) << 4;
                i4 = i7 - 4;
                iM73817h2 = parsableBitArray.m73817h(i6) << 6;
                iM73817h3 = iM73817h8;
                iM73817h4 = iM73817h9;
            }
            if (iM73817h3 == 0) {
                iM73817h4 = 0;
                iM73817h = 0;
                iM73817h2 = 255;
            }
            double d3 = iM73817h3;
            double d4 = iM73817h4 - 128;
            double d5 = iM73817h - 128;
            iArr[iM73817h6] = m72361f((byte) (255 - (iM73817h2 & 255)), Util.m74050q((int) (d3 + (1.402d * d4)), 0, 255), Util.m74050q((int) ((d3 - (0.34414d * d5)) - (d4 * 0.71414d)), 0, 255), Util.m74050q((int) (d3 + (d5 * 1.772d)), 0, 255));
            i7 = i4;
            iM73817h5 = iM73817h5;
            i5 = 8;
            i6 = 2;
        }
        return new ClutDefinition(iM73817h5, iArrM72358c, iArrM72359d, iArrM72360e);
    }

    /* JADX INFO: renamed from: m */
    private static DisplayDefinition m72368m(ParsableBitArray parsableBitArray) {
        int i3;
        int iM73817h;
        int i4;
        int i5;
        parsableBitArray.m73827r(4);
        boolean zM73816g = parsableBitArray.m73816g();
        parsableBitArray.m73827r(3);
        int iM73817h2 = parsableBitArray.m73817h(16);
        int iM73817h3 = parsableBitArray.m73817h(16);
        if (zM73816g) {
            int iM73817h4 = parsableBitArray.m73817h(16);
            int iM73817h5 = parsableBitArray.m73817h(16);
            int iM73817h6 = parsableBitArray.m73817h(16);
            iM73817h = parsableBitArray.m73817h(16);
            i3 = iM73817h5;
            i5 = iM73817h6;
            i4 = iM73817h4;
        } else {
            i3 = iM73817h2;
            iM73817h = iM73817h3;
            i4 = 0;
            i5 = 0;
        }
        return new DisplayDefinition(iM73817h2, iM73817h3, i4, i3, i5, iM73817h);
    }

    /* JADX INFO: renamed from: n */
    private static ObjectData m72369n(ParsableBitArray parsableBitArray) {
        byte[] bArr;
        int iM73817h = parsableBitArray.m73817h(16);
        parsableBitArray.m73827r(4);
        int iM73817h2 = parsableBitArray.m73817h(2);
        boolean zM73816g = parsableBitArray.m73816g();
        parsableBitArray.m73827r(1);
        byte[] bArr2 = Util.f80622f;
        if (iM73817h2 != 1) {
            if (iM73817h2 == 0) {
                int iM73817h3 = parsableBitArray.m73817h(16);
                int iM73817h4 = parsableBitArray.m73817h(16);
                if (iM73817h3 > 0) {
                    bArr2 = new byte[iM73817h3];
                    parsableBitArray.m73820k(bArr2, 0, iM73817h3);
                }
                if (iM73817h4 > 0) {
                    bArr = new byte[iM73817h4];
                    parsableBitArray.m73820k(bArr, 0, iM73817h4);
                }
            }
            return new ObjectData(iM73817h, zM73816g, bArr2, bArr);
        }
        parsableBitArray.m73827r(parsableBitArray.m73817h(8) * 16);
        bArr = bArr2;
        return new ObjectData(iM73817h, zM73816g, bArr2, bArr);
    }

    /* JADX INFO: renamed from: o */
    private static PageComposition m72370o(ParsableBitArray parsableBitArray, int i3) {
        int iM73817h = parsableBitArray.m73817h(8);
        int iM73817h2 = parsableBitArray.m73817h(4);
        int iM73817h3 = parsableBitArray.m73817h(2);
        parsableBitArray.m73827r(2);
        int i4 = i3 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i4 > 0) {
            int iM73817h4 = parsableBitArray.m73817h(8);
            parsableBitArray.m73827r(8);
            i4 -= 6;
            sparseArray.put(iM73817h4, new PageRegion(parsableBitArray.m73817h(16), parsableBitArray.m73817h(16)));
        }
        return new PageComposition(iM73817h, iM73817h2, iM73817h3, sparseArray);
    }

    /* JADX INFO: renamed from: p */
    private static RegionComposition m72371p(ParsableBitArray parsableBitArray, int i3) {
        int iM73817h;
        int iM73817h2;
        int iM73817h3 = parsableBitArray.m73817h(8);
        parsableBitArray.m73827r(4);
        boolean zM73816g = parsableBitArray.m73816g();
        parsableBitArray.m73827r(3);
        int i4 = 16;
        int iM73817h4 = parsableBitArray.m73817h(16);
        int iM73817h5 = parsableBitArray.m73817h(16);
        int iM73817h6 = parsableBitArray.m73817h(3);
        int iM73817h7 = parsableBitArray.m73817h(3);
        int i5 = 2;
        parsableBitArray.m73827r(2);
        int iM73817h8 = parsableBitArray.m73817h(8);
        int iM73817h9 = parsableBitArray.m73817h(8);
        int iM73817h10 = parsableBitArray.m73817h(4);
        int iM73817h11 = parsableBitArray.m73817h(2);
        parsableBitArray.m73827r(2);
        int i6 = i3 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i6 > 0) {
            int iM73817h12 = parsableBitArray.m73817h(i4);
            int iM73817h13 = parsableBitArray.m73817h(i5);
            int iM73817h14 = parsableBitArray.m73817h(i5);
            int iM73817h15 = parsableBitArray.m73817h(12);
            int i7 = iM73817h11;
            parsableBitArray.m73827r(4);
            int iM73817h16 = parsableBitArray.m73817h(12);
            int i8 = i6 - 6;
            if (iM73817h13 == 1 || iM73817h13 == 2) {
                i6 -= 8;
                iM73817h2 = parsableBitArray.m73817h(8);
                iM73817h = parsableBitArray.m73817h(8);
            } else {
                i6 = i8;
                iM73817h2 = 0;
                iM73817h = 0;
            }
            sparseArray.put(iM73817h12, new RegionObject(iM73817h13, iM73817h14, iM73817h15, iM73817h16, iM73817h2, iM73817h));
            iM73817h11 = i7;
            i5 = 2;
            i4 = 16;
        }
        return new RegionComposition(iM73817h3, zM73816g, iM73817h4, iM73817h5, iM73817h6, iM73817h7, iM73817h8, iM73817h9, iM73817h10, iM73817h11, sparseArray);
    }

    /* JADX INFO: renamed from: q */
    private static void m72372q(ParsableBitArray parsableBitArray, SubtitleService subtitleService) {
        RegionComposition regionComposition;
        int iM73817h = parsableBitArray.m73817h(8);
        int iM73817h2 = parsableBitArray.m73817h(16);
        int iM73817h3 = parsableBitArray.m73817h(16);
        int iM73813d = parsableBitArray.m73813d() + iM73817h3;
        if (iM73817h3 * 8 > parsableBitArray.m73811b()) {
            Log.m73742i("DvbParser", "Data field length exceeds limit");
            parsableBitArray.m73827r(parsableBitArray.m73811b());
            return;
        }
        switch (iM73817h) {
            case 16:
                if (iM73817h2 == subtitleService.f78995a) {
                    PageComposition pageComposition = subtitleService.f79003i;
                    PageComposition pageCompositionM72370o = m72370o(parsableBitArray, iM73817h3);
                    if (pageCompositionM72370o.f78974c != 0) {
                        subtitleService.f79003i = pageCompositionM72370o;
                        subtitleService.f78997c.clear();
                        subtitleService.f78998d.clear();
                        subtitleService.f78999e.clear();
                    } else if (pageComposition != null && pageComposition.f78973b != pageCompositionM72370o.f78973b) {
                        subtitleService.f79003i = pageCompositionM72370o;
                    }
                }
                break;
            case 17:
                PageComposition pageComposition2 = subtitleService.f79003i;
                if (iM73817h2 == subtitleService.f78995a && pageComposition2 != null) {
                    RegionComposition regionCompositionM72371p = m72371p(parsableBitArray, iM73817h3);
                    if (pageComposition2.f78974c == 0 && (regionComposition = (RegionComposition) subtitleService.f78997c.get(regionCompositionM72371p.f78978a)) != null) {
                        regionCompositionM72371p.m72375a(regionComposition);
                    }
                    subtitleService.f78997c.put(regionCompositionM72371p.f78978a, regionCompositionM72371p);
                }
                break;
            case 18:
                if (iM73817h2 == subtitleService.f78995a) {
                    ClutDefinition clutDefinitionM72367l = m72367l(parsableBitArray, iM73817h3);
                    subtitleService.f78998d.put(clutDefinitionM72367l.f78958a, clutDefinitionM72367l);
                } else if (iM73817h2 == subtitleService.f78996b) {
                    ClutDefinition clutDefinitionM72367l2 = m72367l(parsableBitArray, iM73817h3);
                    subtitleService.f79000f.put(clutDefinitionM72367l2.f78958a, clutDefinitionM72367l2);
                }
                break;
            case 19:
                if (iM73817h2 == subtitleService.f78995a) {
                    ObjectData objectDataM72369n = m72369n(parsableBitArray);
                    subtitleService.f78999e.put(objectDataM72369n.f78968a, objectDataM72369n);
                } else if (iM73817h2 == subtitleService.f78996b) {
                    ObjectData objectDataM72369n2 = m72369n(parsableBitArray);
                    subtitleService.f79001g.put(objectDataM72369n2.f78968a, objectDataM72369n2);
                }
                break;
            case 20:
                if (iM73817h2 == subtitleService.f78995a) {
                    subtitleService.f79002h = m72368m(parsableBitArray);
                }
                break;
        }
        parsableBitArray.m73828s(iM73813d - parsableBitArray.m73813d());
    }

    /* JADX INFO: renamed from: b */
    public List m72373b(byte[] bArr, int i3) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr, i3);
        while (parsableBitArray.m73811b() >= 48 && parsableBitArray.m73817h(8) == 15) {
            m72372q(parsableBitArray, this.f78956f);
        }
        SubtitleService subtitleService = this.f78956f;
        PageComposition pageComposition = subtitleService.f79003i;
        if (pageComposition == null) {
            return Collections.emptyList();
        }
        DisplayDefinition displayDefinition = subtitleService.f79002h;
        if (displayDefinition == null) {
            displayDefinition = this.f78954d;
        }
        Bitmap bitmap = this.f78957g;
        if (bitmap == null || displayDefinition.f78962a + 1 != bitmap.getWidth() || displayDefinition.f78963b + 1 != this.f78957g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(displayDefinition.f78962a + 1, displayDefinition.f78963b + 1, Bitmap.Config.ARGB_8888);
            this.f78957g = bitmapCreateBitmap;
            this.f78953c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = pageComposition.f78975d;
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            this.f78953c.save();
            PageRegion pageRegion = (PageRegion) sparseArray.valueAt(i4);
            RegionComposition regionComposition = (RegionComposition) this.f78956f.f78997c.get(sparseArray.keyAt(i4));
            int i5 = pageRegion.f78976a + displayDefinition.f78964c;
            int i6 = pageRegion.f78977b + displayDefinition.f78966e;
            this.f78953c.clipRect(i5, i6, Math.min(regionComposition.f78980c + i5, displayDefinition.f78965d), Math.min(regionComposition.f78981d + i6, displayDefinition.f78967f));
            ClutDefinition clutDefinition = (ClutDefinition) this.f78956f.f78998d.get(regionComposition.f78984g);
            if (clutDefinition == null && (clutDefinition = (ClutDefinition) this.f78956f.f79000f.get(regionComposition.f78984g)) == null) {
                clutDefinition = this.f78955e;
            }
            int i7 = 0;
            for (SparseArray sparseArray2 = regionComposition.f78988k; i7 < sparseArray2.size(); sparseArray2 = sparseArray2) {
                int iKeyAt = sparseArray2.keyAt(i7);
                RegionObject regionObject = (RegionObject) sparseArray2.valueAt(i7);
                ObjectData objectData = (ObjectData) this.f78956f.f78999e.get(iKeyAt);
                ObjectData objectData2 = objectData == null ? (ObjectData) this.f78956f.f79001g.get(iKeyAt) : objectData;
                if (objectData2 != null) {
                    m72366k(objectData2, clutDefinition, regionComposition.f78983f, regionObject.f78991c + i5, i6 + regionObject.f78992d, objectData2.f78969b ? null : this.f78951a, this.f78953c);
                }
                i7++;
            }
            if (regionComposition.f78979b) {
                int i8 = regionComposition.f78983f;
                this.f78952b.setColor(i8 == 3 ? clutDefinition.f78961d[regionComposition.f78985h] : i8 == 2 ? clutDefinition.f78960c[regionComposition.f78986i] : clutDefinition.f78959b[regionComposition.f78987j]);
                this.f78953c.drawRect(i5, i6, regionComposition.f78980c + i5, regionComposition.f78981d + i6, this.f78952b);
            }
            arrayList.add(new Cue.Builder().m72214f(Bitmap.createBitmap(this.f78957g, i5, i6, regionComposition.f78980c, regionComposition.f78981d)).m72219k(i5 / displayDefinition.f78962a).m72220l(0).m72216h(i6 / displayDefinition.f78963b, 0).m72217i(0).m72222n(regionComposition.f78980c / displayDefinition.f78962a).m72215g(regionComposition.f78981d / displayDefinition.f78963b).m72209a());
            this.f78953c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f78953c.restore();
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: r */
    public void m72374r() {
        this.f78956f.m72376a();
    }
}
