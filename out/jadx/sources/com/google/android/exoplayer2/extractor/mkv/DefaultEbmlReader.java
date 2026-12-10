package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
final class DefaultEbmlReader implements EbmlReader {

    /* JADX INFO: renamed from: a */
    private final byte[] f75495a = new byte[8];

    /* JADX INFO: renamed from: b */
    private final ArrayDeque f75496b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    private final VarintReader f75497c = new VarintReader();

    /* JADX INFO: renamed from: d */
    private EbmlProcessor f75498d;

    /* JADX INFO: renamed from: e */
    private int f75499e;

    /* JADX INFO: renamed from: f */
    private int f75500f;

    /* JADX INFO: renamed from: g */
    private long f75501g;

    /* JADX INFO: loaded from: classes2.dex */
    private static final class MasterElement {

        /* JADX INFO: renamed from: a */
        private final int f75502a;

        /* JADX INFO: renamed from: b */
        private final long f75503b;

        private MasterElement(int i3, long j3) {
            this.f75502a = i3;
            this.f75503b = j3;
        }
    }

    /* JADX INFO: renamed from: c */
    private long m69515c(ExtractorInput extractorInput) {
        extractorInput.resetPeekPosition();
        while (true) {
            extractorInput.peekFully(this.f75495a, 0, 4);
            int iM69576c = VarintReader.m69576c(this.f75495a[0]);
            if (iM69576c != -1 && iM69576c <= 4) {
                int iM69575a = (int) VarintReader.m69575a(this.f75495a, iM69576c, false);
                if (this.f75498d.isLevel1Element(iM69575a)) {
                    extractorInput.skipFully(iM69576c);
                    return iM69575a;
                }
            }
            extractorInput.skipFully(1);
        }
    }

    /* JADX INFO: renamed from: d */
    private double m69516d(ExtractorInput extractorInput, int i3) {
        long jM69517e = m69517e(extractorInput, i3);
        return i3 == 4 ? Float.intBitsToFloat((int) jM69517e) : Double.longBitsToDouble(jM69517e);
    }

    /* JADX INFO: renamed from: e */
    private long m69517e(ExtractorInput extractorInput, int i3) {
        extractorInput.readFully(this.f75495a, 0, i3);
        long j3 = 0;
        for (int i4 = 0; i4 < i3; i4++) {
            j3 = (j3 << 8) | ((long) (this.f75495a[i4] & 255));
        }
        return j3;
    }

    /* JADX INFO: renamed from: f */
    private static String m69518f(ExtractorInput extractorInput, int i3) {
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

    @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReader
    /* JADX INFO: renamed from: a */
    public boolean mo69519a(ExtractorInput extractorInput) throws ParserException {
        Assertions.m73590i(this.f75498d);
        while (true) {
            MasterElement masterElement = (MasterElement) this.f75496b.peek();
            if (masterElement != null && extractorInput.getPosition() >= masterElement.f75503b) {
                this.f75498d.endMasterElement(((MasterElement) this.f75496b.pop()).f75502a);
                return true;
            }
            if (this.f75499e == 0) {
                long jM69578d = this.f75497c.m69578d(extractorInput, true, false, 4);
                if (jM69578d == -2) {
                    jM69578d = m69515c(extractorInput);
                }
                if (jM69578d == -1) {
                    return false;
                }
                this.f75500f = (int) jM69578d;
                this.f75499e = 1;
            }
            if (this.f75499e == 1) {
                this.f75501g = this.f75497c.m69578d(extractorInput, false, true, 8);
                this.f75499e = 2;
            }
            int elementType = this.f75498d.getElementType(this.f75500f);
            if (elementType != 0) {
                if (elementType == 1) {
                    long position = extractorInput.getPosition();
                    this.f75496b.push(new MasterElement(this.f75500f, this.f75501g + position));
                    this.f75498d.startMasterElement(this.f75500f, position, this.f75501g);
                    this.f75499e = 0;
                    return true;
                }
                if (elementType == 2) {
                    long j3 = this.f75501g;
                    if (j3 <= 8) {
                        this.f75498d.integerElement(this.f75500f, m69517e(extractorInput, (int) j3));
                        this.f75499e = 0;
                        return true;
                    }
                    throw ParserException.m67974a("Invalid integer size: " + this.f75501g, null);
                }
                if (elementType == 3) {
                    long j4 = this.f75501g;
                    if (j4 <= 2147483647L) {
                        this.f75498d.stringElement(this.f75500f, m69518f(extractorInput, (int) j4));
                        this.f75499e = 0;
                        return true;
                    }
                    throw ParserException.m67974a("String element size: " + this.f75501g, null);
                }
                if (elementType == 4) {
                    this.f75498d.mo69523a(this.f75500f, (int) this.f75501g, extractorInput);
                    this.f75499e = 0;
                    return true;
                }
                if (elementType != 5) {
                    throw ParserException.m67974a("Invalid element type " + elementType, null);
                }
                long j5 = this.f75501g;
                if (j5 == 4 || j5 == 8) {
                    this.f75498d.floatElement(this.f75500f, m69516d(extractorInput, (int) j5));
                    this.f75499e = 0;
                    return true;
                }
                throw ParserException.m67974a("Invalid float size: " + this.f75501g, null);
            }
            extractorInput.skipFully((int) this.f75501g);
            this.f75499e = 0;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReader
    /* JADX INFO: renamed from: b */
    public void mo69520b(EbmlProcessor ebmlProcessor) {
        this.f75498d = ebmlProcessor;
    }

    @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReader
    public void reset() {
        this.f75499e = 0;
        this.f75496b.clear();
        this.f75497c.m69579e();
    }
}
