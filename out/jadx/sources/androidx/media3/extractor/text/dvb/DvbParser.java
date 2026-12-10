package androidx.media3.extractor.text.dvb;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.AbstractC3139d;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import com.google.protobuf.DescriptorProtos;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class DvbParser implements SubtitleParser {

    /* JADX INFO: renamed from: h */
    private static final byte[] f44968h = {0, 7, 8, Ascii.f52489SI};

    /* JADX INFO: renamed from: i */
    private static final byte[] f44969i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j */
    private static final byte[] f44970j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a */
    private final Paint f44971a;

    /* JADX INFO: renamed from: b */
    private final Paint f44972b;

    /* JADX INFO: renamed from: c */
    private final Canvas f44973c;

    /* JADX INFO: renamed from: d */
    private final DisplayDefinition f44974d;

    /* JADX INFO: renamed from: e */
    private final ClutDefinition f44975e;

    /* JADX INFO: renamed from: f */
    private final SubtitleService f44976f;

    /* JADX INFO: renamed from: g */
    private Bitmap f44977g;

    private static final class ClutDefinition {

        /* JADX INFO: renamed from: a */
        public final int f44978a;

        /* JADX INFO: renamed from: b */
        public final int[] f44979b;

        /* JADX INFO: renamed from: c */
        public final int[] f44980c;

        /* JADX INFO: renamed from: d */
        public final int[] f44981d;

        public ClutDefinition(int i3, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f44978a = i3;
            this.f44979b = iArr;
            this.f44980c = iArr2;
            this.f44981d = iArr3;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class DisplayDefinition {

        /* JADX INFO: renamed from: a */
        public final int f44982a;

        /* JADX INFO: renamed from: b */
        public final int f44983b;

        /* JADX INFO: renamed from: c */
        public final int f44984c;

        /* JADX INFO: renamed from: d */
        public final int f44985d;

        /* JADX INFO: renamed from: e */
        public final int f44986e;

        /* JADX INFO: renamed from: f */
        public final int f44987f;

        public DisplayDefinition(int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f44982a = i3;
            this.f44983b = i4;
            this.f44984c = i5;
            this.f44985d = i6;
            this.f44986e = i7;
            this.f44987f = i8;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class ObjectData {

        /* JADX INFO: renamed from: a */
        public final int f44988a;

        /* JADX INFO: renamed from: b */
        public final boolean f44989b;

        /* JADX INFO: renamed from: c */
        public final byte[] f44990c;

        /* JADX INFO: renamed from: d */
        public final byte[] f44991d;

        public ObjectData(int i3, boolean z2, byte[] bArr, byte[] bArr2) {
            this.f44988a = i3;
            this.f44989b = z2;
            this.f44990c = bArr;
            this.f44991d = bArr2;
        }
    }

    private static final class PageComposition {

        /* JADX INFO: renamed from: a */
        public final int f44992a;

        /* JADX INFO: renamed from: b */
        public final int f44993b;

        /* JADX INFO: renamed from: c */
        public final int f44994c;

        /* JADX INFO: renamed from: d */
        public final SparseArray f44995d;

        public PageComposition(int i3, int i4, int i5, SparseArray sparseArray) {
            this.f44992a = i3;
            this.f44993b = i4;
            this.f44994c = i5;
            this.f44995d = sparseArray;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class PageRegion {

        /* JADX INFO: renamed from: a */
        public final int f44996a;

        /* JADX INFO: renamed from: b */
        public final int f44997b;

        public PageRegion(int i3, int i4) {
            this.f44996a = i3;
            this.f44997b = i4;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class RegionComposition {

        /* JADX INFO: renamed from: a */
        public final int f44998a;

        /* JADX INFO: renamed from: b */
        public final boolean f44999b;

        /* JADX INFO: renamed from: c */
        public final int f45000c;

        /* JADX INFO: renamed from: d */
        public final int f45001d;

        /* JADX INFO: renamed from: e */
        public final int f45002e;

        /* JADX INFO: renamed from: f */
        public final int f45003f;

        /* JADX INFO: renamed from: g */
        public final int f45004g;

        /* JADX INFO: renamed from: h */
        public final int f45005h;

        /* JADX INFO: renamed from: i */
        public final int f45006i;

        /* JADX INFO: renamed from: j */
        public final int f45007j;

        /* JADX INFO: renamed from: k */
        public final SparseArray f45008k;

        public RegionComposition(int i3, boolean z2, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, SparseArray sparseArray) {
            this.f44998a = i3;
            this.f44999b = z2;
            this.f45000c = i4;
            this.f45001d = i5;
            this.f45002e = i6;
            this.f45003f = i7;
            this.f45004g = i8;
            this.f45005h = i9;
            this.f45006i = i10;
            this.f45007j = i11;
            this.f45008k = sparseArray;
        }

        /* JADX INFO: renamed from: a */
        public void m38042a(RegionComposition regionComposition) {
            SparseArray sparseArray = regionComposition.f45008k;
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                this.f45008k.put(sparseArray.keyAt(i3), (RegionObject) sparseArray.valueAt(i3));
            }
        }
    }

    private static final class RegionObject {

        /* JADX INFO: renamed from: a */
        public final int f45009a;

        /* JADX INFO: renamed from: b */
        public final int f45010b;

        /* JADX INFO: renamed from: c */
        public final int f45011c;

        /* JADX INFO: renamed from: d */
        public final int f45012d;

        /* JADX INFO: renamed from: e */
        public final int f45013e;

        /* JADX INFO: renamed from: f */
        public final int f45014f;

        public RegionObject(int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f45009a = i3;
            this.f45010b = i4;
            this.f45011c = i5;
            this.f45012d = i6;
            this.f45013e = i7;
            this.f45014f = i8;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class SubtitleService {

        /* JADX INFO: renamed from: a */
        public final int f45015a;

        /* JADX INFO: renamed from: b */
        public final int f45016b;

        /* JADX INFO: renamed from: c */
        public final SparseArray f45017c = new SparseArray();

        /* JADX INFO: renamed from: d */
        public final SparseArray f45018d = new SparseArray();

        /* JADX INFO: renamed from: e */
        public final SparseArray f45019e = new SparseArray();

        /* JADX INFO: renamed from: f */
        public final SparseArray f45020f = new SparseArray();

        /* JADX INFO: renamed from: g */
        public final SparseArray f45021g = new SparseArray();

        /* JADX INFO: renamed from: h */
        public DisplayDefinition f45022h;

        /* JADX INFO: renamed from: i */
        public PageComposition f45023i;

        public SubtitleService(int i3, int i4) {
            this.f45015a = i3;
            this.f45016b = i4;
        }

        /* JADX INFO: renamed from: a */
        public void m38043a() {
            this.f45017c.clear();
            this.f45018d.clear();
            this.f45019e.clear();
            this.f45020f.clear();
            this.f45021g.clear();
            this.f45022h = null;
            this.f45023i = null;
        }
    }

    public DvbParser(List list) {
        ParsableByteArray parsableByteArray = new ParsableByteArray((byte[]) list.get(0));
        int iM32845N = parsableByteArray.m32845N();
        int iM32845N2 = parsableByteArray.m32845N();
        Paint paint = new Paint();
        this.f44971a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f44972b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f44973c = new Canvas();
        this.f44974d = new DisplayDefinition(719, 575, 0, 719, 0, 575);
        this.f44975e = new ClutDefinition(0, m38026e(), m38027f(), m38028g());
        this.f44976f = new SubtitleService(iM32845N, iM32845N2);
    }

    /* JADX INFO: renamed from: d */
    private static byte[] m38025d(int i3, int i4, ParsableBitArray parsableBitArray) {
        byte[] bArr = new byte[i3];
        for (int i5 = 0; i5 < i3; i5++) {
            bArr[i5] = (byte) parsableBitArray.m32816h(i4);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: e */
    private static int[] m38026e() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    /* JADX INFO: renamed from: f */
    private static int[] m38027f() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i3 = 1; i3 < 16; i3++) {
            if (i3 < 8) {
                iArr[i3] = m38029h(255, (i3 & 1) != 0 ? 255 : 0, (i3 & 2) != 0 ? 255 : 0, (i3 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i3] = m38029h(255, (i3 & 1) != 0 ? 127 : 0, (i3 & 2) != 0 ? 127 : 0, (i3 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: g */
    private static int[] m38028g() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            if (i3 < 8) {
                iArr[i3] = m38029h(63, (i3 & 1) != 0 ? 255 : 0, (i3 & 2) != 0 ? 255 : 0, (i3 & 4) == 0 ? 0 : 255);
            } else {
                int i4 = i3 & 136;
                if (i4 == 0) {
                    iArr[i3] = m38029h(255, ((i3 & 1) != 0 ? 85 : 0) + ((i3 & 16) != 0 ? 170 : 0), ((i3 & 2) != 0 ? 85 : 0) + ((i3 & 32) != 0 ? 170 : 0), ((i3 & 4) == 0 ? 0 : 85) + ((i3 & 64) == 0 ? 0 : 170));
                } else if (i4 == 8) {
                    iArr[i3] = m38029h(127, ((i3 & 1) != 0 ? 85 : 0) + ((i3 & 16) != 0 ? 170 : 0), ((i3 & 2) != 0 ? 85 : 0) + ((i3 & 32) != 0 ? 170 : 0), ((i3 & 4) == 0 ? 0 : 85) + ((i3 & 64) == 0 ? 0 : 170));
                } else if (i4 == 128) {
                    iArr[i3] = m38029h(255, ((i3 & 1) != 0 ? 43 : 0) + 127 + ((i3 & 16) != 0 ? 85 : 0), ((i3 & 2) != 0 ? 43 : 0) + 127 + ((i3 & 32) != 0 ? 85 : 0), ((i3 & 4) == 0 ? 0 : 43) + 127 + ((i3 & 64) == 0 ? 0 : 85));
                } else if (i4 == 136) {
                    iArr[i3] = m38029h(255, ((i3 & 1) != 0 ? 43 : 0) + ((i3 & 16) != 0 ? 85 : 0), ((i3 & 2) != 0 ? 43 : 0) + ((i3 & 32) != 0 ? 85 : 0), ((i3 & 4) == 0 ? 0 : 43) + ((i3 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: h */
    private static int m38029h(int i3, int i4, int i5, int i6) {
        return (i3 << 24) | (i4 << 16) | (i5 << 8) | i6;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:33:0x0083 A[LOOP:0: B:3:0x0009->B:33:0x0083, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0082 A[SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    private static int m38030i(ParsableBitArray parsableBitArray, int[] iArr, byte[] bArr, int i3, int i4, Paint paint, Canvas canvas) {
        int i5;
        int iM32816h;
        int iM32816h2;
        int i6 = i3;
        boolean z2 = false;
        while (true) {
            int iM32816h3 = parsableBitArray.m32816h(2);
            if (iM32816h3 == 0) {
                if (parsableBitArray.m32815g()) {
                    iM32816h = parsableBitArray.m32816h(3) + 3;
                    iM32816h2 = parsableBitArray.m32816h(2);
                } else {
                    if (parsableBitArray.m32815g()) {
                        iM32816h3 = 0;
                    } else {
                        int iM32816h4 = parsableBitArray.m32816h(2);
                        if (iM32816h4 == 0) {
                            iM32816h3 = 0;
                            z2 = true;
                        } else if (iM32816h4 == 1) {
                            z2 = z2;
                            iM32816h3 = 0;
                            i5 = 2;
                        } else if (iM32816h4 == 2) {
                            iM32816h = parsableBitArray.m32816h(4) + 12;
                            iM32816h2 = parsableBitArray.m32816h(2);
                        } else if (iM32816h4 != 3) {
                            z2 = z2;
                            iM32816h3 = 0;
                        } else {
                            iM32816h = parsableBitArray.m32816h(8) + 29;
                            iM32816h2 = parsableBitArray.m32816h(2);
                        }
                        i5 = 0;
                    }
                    if (i5 != 0 && paint != null) {
                        if (bArr != null) {
                            iM32816h3 = bArr[iM32816h3];
                        }
                        paint.setColor(iArr[iM32816h3]);
                        canvas.drawRect(i6, i4, i6 + i5, i4 + 1, paint);
                    }
                    i6 += i5;
                    if (z2) {
                        return i6;
                    }
                    z2 = z2;
                }
                z2 = z2;
                i5 = iM32816h;
                iM32816h3 = iM32816h2;
                if (i5 != 0) {
                    if (bArr != null) {
                        iM32816h3 = bArr[iM32816h3];
                    }
                    paint.setColor(iArr[iM32816h3]);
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
                    iM32816h3 = bArr[iM32816h3];
                }
                paint.setColor(iArr[iM32816h3]);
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
    /* JADX INFO: renamed from: j */
    private static int m38031j(ParsableBitArray parsableBitArray, int[] iArr, byte[] bArr, int i3, int i4, Paint paint, Canvas canvas) {
        int i5;
        int iM32816h;
        int iM32816h2;
        int i6 = i3;
        boolean z2 = false;
        while (true) {
            int iM32816h3 = parsableBitArray.m32816h(4);
            if (iM32816h3 == 0) {
                if (parsableBitArray.m32815g()) {
                    if (parsableBitArray.m32815g()) {
                        int iM32816h4 = parsableBitArray.m32816h(2);
                        if (iM32816h4 == 0) {
                            iM32816h3 = 0;
                        } else if (iM32816h4 == 1) {
                            z2 = z2;
                            iM32816h3 = 0;
                            i5 = 2;
                        } else if (iM32816h4 == 2) {
                            iM32816h = parsableBitArray.m32816h(4) + 9;
                            iM32816h2 = parsableBitArray.m32816h(4);
                        } else if (iM32816h4 != 3) {
                            z2 = z2;
                            iM32816h3 = 0;
                            i5 = 0;
                        } else {
                            iM32816h = parsableBitArray.m32816h(8) + 25;
                            iM32816h2 = parsableBitArray.m32816h(4);
                        }
                    } else {
                        iM32816h = parsableBitArray.m32816h(2) + 4;
                        iM32816h2 = parsableBitArray.m32816h(4);
                    }
                    z2 = z2;
                    i5 = iM32816h;
                    iM32816h3 = iM32816h2;
                } else {
                    int iM32816h5 = parsableBitArray.m32816h(3);
                    if (iM32816h5 != 0) {
                        z2 = z2;
                        i5 = iM32816h5 + 2;
                        iM32816h3 = 0;
                    } else {
                        iM32816h3 = 0;
                        z2 = true;
                        i5 = 0;
                    }
                }
                if (i5 != 0 && paint != null) {
                    if (bArr != null) {
                        iM32816h3 = bArr[iM32816h3];
                    }
                    paint.setColor(iArr[iM32816h3]);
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
                    iM32816h3 = bArr[iM32816h3];
                }
                paint.setColor(iArr[iM32816h3]);
                canvas.drawRect(i6, i4, i6 + i5, i4 + 1, paint);
            }
            i6 += i5;
            if (z2) {
                return i6;
            }
            z2 = z2;
        }
    }

    /* JADX INFO: renamed from: k */
    private static int m38032k(ParsableBitArray parsableBitArray, int[] iArr, byte[] bArr, int i3, int i4, Paint paint, Canvas canvas) {
        boolean z2;
        int iM32816h;
        int i5 = i3;
        boolean z3 = false;
        while (true) {
            int iM32816h2 = parsableBitArray.m32816h(8);
            if (iM32816h2 != 0) {
                z2 = z3;
                iM32816h = 1;
            } else if (parsableBitArray.m32815g()) {
                z2 = z3;
                iM32816h = parsableBitArray.m32816h(7);
                iM32816h2 = parsableBitArray.m32816h(8);
            } else {
                int iM32816h3 = parsableBitArray.m32816h(7);
                if (iM32816h3 != 0) {
                    z2 = z3;
                    iM32816h = iM32816h3;
                    iM32816h2 = 0;
                } else {
                    iM32816h2 = 0;
                    z2 = true;
                    iM32816h = 0;
                }
            }
            if (iM32816h != 0 && paint != null) {
                if (bArr != null) {
                    iM32816h2 = bArr[iM32816h2];
                }
                paint.setColor(iArr[iM32816h2]);
                canvas.drawRect(i5, i4, i5 + iM32816h, i4 + 1, paint);
            }
            i5 += iM32816h;
            if (z2) {
                return i5;
            }
            z3 = z2;
        }
    }

    /* JADX INFO: renamed from: l */
    private static void m38033l(byte[] bArr, int[] iArr, int i3, int i4, int i5, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr);
        int iM38030i = i4;
        int i6 = i5;
        byte[] bArrM38025d = null;
        byte[] bArrM38025d2 = null;
        byte[] bArrM38025d3 = null;
        while (parsableBitArray.m32810b() != 0) {
            int iM32816h = parsableBitArray.m32816h(8);
            if (iM32816h != 240) {
                switch (iM32816h) {
                    case 16:
                        if (i3 != 3) {
                            if (i3 == 2) {
                                bArr3 = bArrM38025d3 == null ? f44968h : bArrM38025d3;
                            } else {
                                bArr2 = null;
                            }
                            iM38030i = m38030i(parsableBitArray, iArr, bArr2, iM38030i, i6, paint, canvas);
                            parsableBitArray.m32811c();
                        } else {
                            bArr3 = bArrM38025d == null ? f44969i : bArrM38025d;
                        }
                        bArr2 = bArr3;
                        iM38030i = m38030i(parsableBitArray, iArr, bArr2, iM38030i, i6, paint, canvas);
                        parsableBitArray.m32811c();
                        break;
                    case 17:
                        iM38030i = m38031j(parsableBitArray, iArr, i3 == 3 ? bArrM38025d2 == null ? f44970j : bArrM38025d2 : null, iM38030i, i6, paint, canvas);
                        parsableBitArray.m32811c();
                        break;
                    case 18:
                        iM38030i = m38032k(parsableBitArray, iArr, null, iM38030i, i6, paint, canvas);
                        break;
                    default:
                        switch (iM32816h) {
                            case 32:
                                bArrM38025d3 = m38025d(4, 4, parsableBitArray);
                                break;
                            case 33:
                                bArrM38025d = m38025d(4, 8, parsableBitArray);
                                break;
                            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                bArrM38025d2 = m38025d(16, 8, parsableBitArray);
                                break;
                        }
                        break;
                }
            } else {
                i6 += 2;
                iM38030i = i4;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private static void m38034m(ObjectData objectData, ClutDefinition clutDefinition, int i3, int i4, int i5, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i3 == 3) {
            iArr = clutDefinition.f44981d;
        } else {
            iArr = i3 == 2 ? clutDefinition.f44980c : clutDefinition.f44979b;
        }
        int[] iArr2 = iArr;
        m38033l(objectData.f44990c, iArr2, i3, i4, i5, paint, canvas);
        m38033l(objectData.f44991d, iArr2, i3, i4, i5 + 1, paint, canvas);
    }

    /* JADX INFO: renamed from: n */
    private CuesWithTiming m38035n(ParsableBitArray parsableBitArray) {
        while (parsableBitArray.m32810b() >= 48 && parsableBitArray.m32816h(8) == 15) {
            m38041t(parsableBitArray, this.f44976f);
        }
        SubtitleService subtitleService = this.f44976f;
        PageComposition pageComposition = subtitleService.f45023i;
        if (pageComposition == null) {
            return new CuesWithTiming(ImmutableList.m80208z(), C16907C.TIME_UNSET, C16907C.TIME_UNSET);
        }
        DisplayDefinition displayDefinition = subtitleService.f45022h;
        if (displayDefinition == null) {
            displayDefinition = this.f44974d;
        }
        Bitmap bitmap = this.f44977g;
        if (bitmap == null || displayDefinition.f44982a + 1 != bitmap.getWidth() || displayDefinition.f44983b + 1 != this.f44977g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(displayDefinition.f44982a + 1, displayDefinition.f44983b + 1, Bitmap.Config.ARGB_8888);
            this.f44977g = bitmapCreateBitmap;
            this.f44973c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = pageComposition.f44995d;
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            this.f44973c.save();
            PageRegion pageRegion = (PageRegion) sparseArray.valueAt(i3);
            RegionComposition regionComposition = (RegionComposition) this.f44976f.f45017c.get(sparseArray.keyAt(i3));
            int i4 = pageRegion.f44996a + displayDefinition.f44984c;
            int i5 = pageRegion.f44997b + displayDefinition.f44986e;
            this.f44973c.clipRect(i4, i5, Math.min(regionComposition.f45000c + i4, displayDefinition.f44985d), Math.min(regionComposition.f45001d + i5, displayDefinition.f44987f));
            ClutDefinition clutDefinition = (ClutDefinition) this.f44976f.f45018d.get(regionComposition.f45004g);
            if (clutDefinition == null && (clutDefinition = (ClutDefinition) this.f44976f.f45020f.get(regionComposition.f45004g)) == null) {
                clutDefinition = this.f44975e;
            }
            int i6 = 0;
            for (SparseArray sparseArray2 = regionComposition.f45008k; i6 < sparseArray2.size(); sparseArray2 = sparseArray2) {
                int iKeyAt = sparseArray2.keyAt(i6);
                RegionObject regionObject = (RegionObject) sparseArray2.valueAt(i6);
                ObjectData objectData = (ObjectData) this.f44976f.f45019e.get(iKeyAt);
                ObjectData objectData2 = objectData == null ? (ObjectData) this.f44976f.f45021g.get(iKeyAt) : objectData;
                if (objectData2 != null) {
                    m38034m(objectData2, clutDefinition, regionComposition.f45003f, regionObject.f45011c + i4, i5 + regionObject.f45012d, objectData2.f44989b ? null : this.f44971a, this.f44973c);
                }
                i6++;
            }
            if (regionComposition.f44999b) {
                int i7 = regionComposition.f45003f;
                this.f44972b.setColor(i7 == 3 ? clutDefinition.f44981d[regionComposition.f45005h] : i7 == 2 ? clutDefinition.f44980c[regionComposition.f45006i] : clutDefinition.f44979b[regionComposition.f45007j]);
                this.f44973c.drawRect(i4, i5, regionComposition.f45000c + i4, regionComposition.f45001d + i5, this.f44972b);
            }
            arrayList.add(new Cue.Builder().m32622f(Bitmap.createBitmap(this.f44977g, i4, i5, regionComposition.f45000c, regionComposition.f45001d)).m32627k(i4 / displayDefinition.f44982a).m32628l(0).m32624h(i5 / displayDefinition.f44983b, 0).m32625i(0).m32630n(regionComposition.f45000c / displayDefinition.f44982a).m32623g(regionComposition.f45001d / displayDefinition.f44983b).m32617a());
            this.f44973c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f44973c.restore();
        }
        return new CuesWithTiming(arrayList, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
    }

    /* JADX INFO: renamed from: o */
    private static ClutDefinition m38036o(ParsableBitArray parsableBitArray, int i3) {
        int[] iArr;
        int iM32816h;
        int i4;
        int iM32816h2;
        int iM32816h3;
        int iM32816h4;
        int i5 = 8;
        int iM32816h5 = parsableBitArray.m32816h(8);
        parsableBitArray.m32826r(8);
        int i6 = 2;
        int i7 = i3 - 2;
        int[] iArrM38026e = m38026e();
        int[] iArrM38027f = m38027f();
        int[] iArrM38028g = m38028g();
        while (i7 > 0) {
            int iM32816h6 = parsableBitArray.m32816h(i5);
            int iM32816h7 = parsableBitArray.m32816h(i5);
            if ((iM32816h7 & 128) != 0) {
                iArr = iArrM38026e;
            } else {
                iArr = (iM32816h7 & 64) != 0 ? iArrM38027f : iArrM38028g;
            }
            if ((iM32816h7 & 1) != 0) {
                iM32816h3 = parsableBitArray.m32816h(i5);
                iM32816h4 = parsableBitArray.m32816h(i5);
                iM32816h = parsableBitArray.m32816h(i5);
                iM32816h2 = parsableBitArray.m32816h(i5);
                i4 = i7 - 6;
            } else {
                int iM32816h8 = parsableBitArray.m32816h(6) << i6;
                int iM32816h9 = parsableBitArray.m32816h(4) << 4;
                iM32816h = parsableBitArray.m32816h(4) << 4;
                i4 = i7 - 4;
                iM32816h2 = parsableBitArray.m32816h(i6) << 6;
                iM32816h3 = iM32816h8;
                iM32816h4 = iM32816h9;
            }
            if (iM32816h3 == 0) {
                iM32816h4 = 0;
                iM32816h = 0;
                iM32816h2 = 255;
            }
            double d3 = iM32816h3;
            double d4 = iM32816h4 - 128;
            double d5 = iM32816h - 128;
            iArr[iM32816h6] = m38029h((byte) (255 - (iM32816h2 & 255)), Util.m33020p((int) (d3 + (1.402d * d4)), 0, 255), Util.m33020p((int) ((d3 - (0.34414d * d5)) - (d4 * 0.71414d)), 0, 255), Util.m33020p((int) (d3 + (d5 * 1.772d)), 0, 255));
            i7 = i4;
            iM32816h5 = iM32816h5;
            i5 = 8;
            i6 = 2;
        }
        return new ClutDefinition(iM32816h5, iArrM38026e, iArrM38027f, iArrM38028g);
    }

    /* JADX INFO: renamed from: p */
    private static DisplayDefinition m38037p(ParsableBitArray parsableBitArray) {
        int i3;
        int iM32816h;
        int i4;
        int i5;
        parsableBitArray.m32826r(4);
        boolean zM32815g = parsableBitArray.m32815g();
        parsableBitArray.m32826r(3);
        int iM32816h2 = parsableBitArray.m32816h(16);
        int iM32816h3 = parsableBitArray.m32816h(16);
        if (zM32815g) {
            int iM32816h4 = parsableBitArray.m32816h(16);
            int iM32816h5 = parsableBitArray.m32816h(16);
            int iM32816h6 = parsableBitArray.m32816h(16);
            iM32816h = parsableBitArray.m32816h(16);
            i3 = iM32816h5;
            i5 = iM32816h6;
            i4 = iM32816h4;
        } else {
            i3 = iM32816h2;
            iM32816h = iM32816h3;
            i4 = 0;
            i5 = 0;
        }
        return new DisplayDefinition(iM32816h2, iM32816h3, i4, i3, i5, iM32816h);
    }

    /* JADX INFO: renamed from: q */
    private static ObjectData m38038q(ParsableBitArray parsableBitArray) {
        byte[] bArr;
        int iM32816h = parsableBitArray.m32816h(16);
        parsableBitArray.m32826r(4);
        int iM32816h2 = parsableBitArray.m32816h(2);
        boolean zM32815g = parsableBitArray.m32815g();
        parsableBitArray.m32826r(1);
        byte[] bArr2 = Util.f39948f;
        if (iM32816h2 != 1) {
            if (iM32816h2 == 0) {
                int iM32816h3 = parsableBitArray.m32816h(16);
                int iM32816h4 = parsableBitArray.m32816h(16);
                if (iM32816h3 > 0) {
                    bArr2 = new byte[iM32816h3];
                    parsableBitArray.m32819k(bArr2, 0, iM32816h3);
                }
                if (iM32816h4 > 0) {
                    bArr = new byte[iM32816h4];
                    parsableBitArray.m32819k(bArr, 0, iM32816h4);
                }
            }
            return new ObjectData(iM32816h, zM32815g, bArr2, bArr);
        }
        parsableBitArray.m32826r(parsableBitArray.m32816h(8) * 16);
        bArr = bArr2;
        return new ObjectData(iM32816h, zM32815g, bArr2, bArr);
    }

    /* JADX INFO: renamed from: r */
    private static PageComposition m38039r(ParsableBitArray parsableBitArray, int i3) {
        int iM32816h = parsableBitArray.m32816h(8);
        int iM32816h2 = parsableBitArray.m32816h(4);
        int iM32816h3 = parsableBitArray.m32816h(2);
        parsableBitArray.m32826r(2);
        int i4 = i3 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i4 > 0) {
            int iM32816h4 = parsableBitArray.m32816h(8);
            parsableBitArray.m32826r(8);
            i4 -= 6;
            sparseArray.put(iM32816h4, new PageRegion(parsableBitArray.m32816h(16), parsableBitArray.m32816h(16)));
        }
        return new PageComposition(iM32816h, iM32816h2, iM32816h3, sparseArray);
    }

    /* JADX INFO: renamed from: s */
    private static RegionComposition m38040s(ParsableBitArray parsableBitArray, int i3) {
        int iM32816h;
        int iM32816h2;
        int iM32816h3 = parsableBitArray.m32816h(8);
        parsableBitArray.m32826r(4);
        boolean zM32815g = parsableBitArray.m32815g();
        parsableBitArray.m32826r(3);
        int i4 = 16;
        int iM32816h4 = parsableBitArray.m32816h(16);
        int iM32816h5 = parsableBitArray.m32816h(16);
        int iM32816h6 = parsableBitArray.m32816h(3);
        int iM32816h7 = parsableBitArray.m32816h(3);
        int i5 = 2;
        parsableBitArray.m32826r(2);
        int iM32816h8 = parsableBitArray.m32816h(8);
        int iM32816h9 = parsableBitArray.m32816h(8);
        int iM32816h10 = parsableBitArray.m32816h(4);
        int iM32816h11 = parsableBitArray.m32816h(2);
        parsableBitArray.m32826r(2);
        int i6 = i3 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i6 > 0) {
            int iM32816h12 = parsableBitArray.m32816h(i4);
            int iM32816h13 = parsableBitArray.m32816h(i5);
            int iM32816h14 = parsableBitArray.m32816h(i5);
            int iM32816h15 = parsableBitArray.m32816h(12);
            int i7 = iM32816h11;
            parsableBitArray.m32826r(4);
            int iM32816h16 = parsableBitArray.m32816h(12);
            int i8 = i6 - 6;
            if (iM32816h13 == 1 || iM32816h13 == 2) {
                i6 -= 8;
                iM32816h2 = parsableBitArray.m32816h(8);
                iM32816h = parsableBitArray.m32816h(8);
            } else {
                i6 = i8;
                iM32816h2 = 0;
                iM32816h = 0;
            }
            sparseArray.put(iM32816h12, new RegionObject(iM32816h13, iM32816h14, iM32816h15, iM32816h16, iM32816h2, iM32816h));
            iM32816h11 = i7;
            i5 = 2;
            i4 = 16;
        }
        return new RegionComposition(iM32816h3, zM32815g, iM32816h4, iM32816h5, iM32816h6, iM32816h7, iM32816h8, iM32816h9, iM32816h10, iM32816h11, sparseArray);
    }

    /* JADX INFO: renamed from: t */
    private static void m38041t(ParsableBitArray parsableBitArray, SubtitleService subtitleService) {
        RegionComposition regionComposition;
        int iM32816h = parsableBitArray.m32816h(8);
        int iM32816h2 = parsableBitArray.m32816h(16);
        int iM32816h3 = parsableBitArray.m32816h(16);
        int iM32812d = parsableBitArray.m32812d() + iM32816h3;
        if (iM32816h3 * 8 > parsableBitArray.m32810b()) {
            Log.m32767i("DvbParser", "Data field length exceeds limit");
            parsableBitArray.m32826r(parsableBitArray.m32810b());
            return;
        }
        switch (iM32816h) {
            case 16:
                if (iM32816h2 == subtitleService.f45015a) {
                    PageComposition pageComposition = subtitleService.f45023i;
                    PageComposition pageCompositionM38039r = m38039r(parsableBitArray, iM32816h3);
                    if (pageCompositionM38039r.f44994c != 0) {
                        subtitleService.f45023i = pageCompositionM38039r;
                        subtitleService.f45017c.clear();
                        subtitleService.f45018d.clear();
                        subtitleService.f45019e.clear();
                    } else if (pageComposition != null && pageComposition.f44993b != pageCompositionM38039r.f44993b) {
                        subtitleService.f45023i = pageCompositionM38039r;
                    }
                }
                break;
            case 17:
                PageComposition pageComposition2 = subtitleService.f45023i;
                if (iM32816h2 == subtitleService.f45015a && pageComposition2 != null) {
                    RegionComposition regionCompositionM38040s = m38040s(parsableBitArray, iM32816h3);
                    if (pageComposition2.f44994c == 0 && (regionComposition = (RegionComposition) subtitleService.f45017c.get(regionCompositionM38040s.f44998a)) != null) {
                        regionCompositionM38040s.m38042a(regionComposition);
                    }
                    subtitleService.f45017c.put(regionCompositionM38040s.f44998a, regionCompositionM38040s);
                }
                break;
            case 18:
                if (iM32816h2 == subtitleService.f45015a) {
                    ClutDefinition clutDefinitionM38036o = m38036o(parsableBitArray, iM32816h3);
                    subtitleService.f45018d.put(clutDefinitionM38036o.f44978a, clutDefinitionM38036o);
                } else if (iM32816h2 == subtitleService.f45016b) {
                    ClutDefinition clutDefinitionM38036o2 = m38036o(parsableBitArray, iM32816h3);
                    subtitleService.f45020f.put(clutDefinitionM38036o2.f44978a, clutDefinitionM38036o2);
                }
                break;
            case 19:
                if (iM32816h2 == subtitleService.f45015a) {
                    ObjectData objectDataM38038q = m38038q(parsableBitArray);
                    subtitleService.f45019e.put(objectDataM38038q.f44988a, objectDataM38038q);
                } else if (iM32816h2 == subtitleService.f45016b) {
                    ObjectData objectDataM38038q2 = m38038q(parsableBitArray);
                    subtitleService.f45021g.put(objectDataM38038q2.f44988a, objectDataM38038q2);
                }
                break;
            case 20:
                if (iM32816h2 == subtitleService.f45015a) {
                    subtitleService.f45022h = m38037p(parsableBitArray);
                }
                break;
        }
        parsableBitArray.m32827s(iM32812d - parsableBitArray.m32812d());
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: a */
    public void mo37916a(byte[] bArr, int i3, int i4, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr, i4 + i3);
        parsableBitArray.m32824p(i3);
        consumer.accept(m38035n(parsableBitArray));
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo37917b(byte[] bArr, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        AbstractC3139d.m38022a(this, bArr, outputOptions, consumer);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: c */
    public /* synthetic */ Subtitle mo37918c(byte[] bArr, int i3, int i4) {
        return AbstractC3139d.m38023b(this, bArr, i3, i4);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public void reset() {
        this.f44976f.m38043a();
    }
}
