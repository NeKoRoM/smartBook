package androidx.media3.extractor.mkv;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.ExtractorInput;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes11.dex */
final class DefaultEbmlReader implements EbmlReader {

    /* JADX INFO: renamed from: a */
    private final byte[] f44406a = new byte[8];

    /* JADX INFO: renamed from: b */
    private final ArrayDeque f44407b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    private final VarintReader f44408c = new VarintReader();

    /* JADX INFO: renamed from: d */
    private EbmlProcessor f44409d;

    /* JADX INFO: renamed from: e */
    private int f44410e;

    /* JADX INFO: renamed from: f */
    private int f44411f;

    /* JADX INFO: renamed from: g */
    private long f44412g;

    private static final class MasterElement {

        /* JADX INFO: renamed from: a */
        private final int f44413a;

        /* JADX INFO: renamed from: b */
        private final long f44414b;

        private MasterElement(int i3, long j3) {
            this.f44413a = i3;
            this.f44414b = j3;
        }
    }

    /* JADX INFO: renamed from: c */
    private long m37580c(ExtractorInput extractorInput) {
        extractorInput.resetPeekPosition();
        while (true) {
            extractorInput.peekFully(this.f44406a, 0, 4);
            int iM37641c = VarintReader.m37641c(this.f44406a[0]);
            if (iM37641c != -1 && iM37641c <= 4) {
                int iM37640a = (int) VarintReader.m37640a(this.f44406a, iM37641c, false);
                if (this.f44409d.isLevel1Element(iM37640a)) {
                    extractorInput.skipFully(iM37641c);
                    return iM37640a;
                }
            }
            extractorInput.skipFully(1);
        }
    }

    /* JADX INFO: renamed from: d */
    private double m37581d(ExtractorInput extractorInput, int i3) {
        long jM37582e = m37582e(extractorInput, i3);
        return i3 == 4 ? Float.intBitsToFloat((int) jM37582e) : Double.longBitsToDouble(jM37582e);
    }

    /* JADX INFO: renamed from: e */
    private long m37582e(ExtractorInput extractorInput, int i3) {
        extractorInput.readFully(this.f44406a, 0, i3);
        long j3 = 0;
        for (int i4 = 0; i4 < i3; i4++) {
            j3 = (j3 << 8) | ((long) (this.f44406a[i4] & 255));
        }
        return j3;
    }

    /* JADX INFO: renamed from: f */
    private static String m37583f(ExtractorInput extractorInput, int i3) {
        if (i3 == 0) {
            return "";
        }
        byte[] bArr = new byte[i3];
        extractorInput.readFully(bArr, 0, i3);
        while (i3 > 0 && bArr[i3 - 1] == 0) {
            i3--;
        }
        return new String(bArr, 0, i3);
    }

    @Override // androidx.media3.extractor.mkv.EbmlReader
    /* JADX INFO: renamed from: a */
    public boolean mo37584a(ExtractorInput extractorInput) throws ParserException {
        Assertions.m32648i(this.f44409d);
        while (true) {
            MasterElement masterElement = (MasterElement) this.f44407b.peek();
            if (masterElement != null && extractorInput.getPosition() >= masterElement.f44414b) {
                this.f44409d.endMasterElement(((MasterElement) this.f44407b.pop()).f44413a);
                return true;
            }
            if (this.f44410e == 0) {
                long jM37643d = this.f44408c.m37643d(extractorInput, true, false, 4);
                if (jM37643d == -2) {
                    jM37643d = m37580c(extractorInput);
                }
                if (jM37643d == -1) {
                    return false;
                }
                this.f44411f = (int) jM37643d;
                this.f44410e = 1;
            }
            if (this.f44410e == 1) {
                this.f44412g = this.f44408c.m37643d(extractorInput, false, true, 8);
                this.f44410e = 2;
            }
            int elementType = this.f44409d.getElementType(this.f44411f);
            if (elementType != 0) {
                if (elementType == 1) {
                    long position = extractorInput.getPosition();
                    this.f44407b.push(new MasterElement(this.f44411f, this.f44412g + position));
                    this.f44409d.startMasterElement(this.f44411f, position, this.f44412g);
                    this.f44410e = 0;
                    return true;
                }
                if (elementType == 2) {
                    long j3 = this.f44412g;
                    if (j3 <= 8) {
                        this.f44409d.integerElement(this.f44411f, m37582e(extractorInput, (int) j3));
                        this.f44410e = 0;
                        return true;
                    }
                    throw ParserException.m32133a("Invalid integer size: " + this.f44412g, null);
                }
                if (elementType == 3) {
                    long j4 = this.f44412g;
                    if (j4 <= 2147483647L) {
                        this.f44409d.stringElement(this.f44411f, m37583f(extractorInput, (int) j4));
                        this.f44410e = 0;
                        return true;
                    }
                    throw ParserException.m32133a("String element size: " + this.f44412g, null);
                }
                if (elementType == 4) {
                    this.f44409d.mo37588a(this.f44411f, (int) this.f44412g, extractorInput);
                    this.f44410e = 0;
                    return true;
                }
                if (elementType != 5) {
                    throw ParserException.m32133a("Invalid element type " + elementType, null);
                }
                long j5 = this.f44412g;
                if (j5 == 4 || j5 == 8) {
                    this.f44409d.floatElement(this.f44411f, m37581d(extractorInput, (int) j5));
                    this.f44410e = 0;
                    return true;
                }
                throw ParserException.m32133a("Invalid float size: " + this.f44412g, null);
            }
            extractorInput.skipFully((int) this.f44412g);
            this.f44410e = 0;
        }
    }

    @Override // androidx.media3.extractor.mkv.EbmlReader
    /* JADX INFO: renamed from: b */
    public void mo37585b(EbmlProcessor ebmlProcessor) {
        this.f44409d = ebmlProcessor;
    }

    @Override // androidx.media3.extractor.mkv.EbmlReader
    public void reset() {
        this.f44410e = 0;
        this.f44407b.clear();
        this.f44408c.m37644e();
    }
}
