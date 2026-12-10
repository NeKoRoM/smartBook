package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ZF */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9198ZF<T> implements InterfaceC76219C<T> {
    public static byte[] A06;
    public static String[] A07 = {"EKA8QeB4steRJ5RPBpFUjw3mjvi5", "fve4ITv79qbm2xvzEK1yqXI", "ABPapESs8CyLRtVNwfFPA7A05iROvZsV", "0Lyphf8QRYP2FOEDF4CKVyWqrMlG", "sjHSRvprFPL1Hzs2shXil", "0UuY0i89chpuUt8804PTKlfzEuvvqf4a", "FkeetCIpWmPLoPieiedf1X3IWnyHYH7Q", "bw9eqk6z"};
    public C761394 A00;
    public C761394 A01;
    public List<C9198ZF<T>.RecordFileBasedFetch> A02 = new ArrayList();
    public boolean A03;
    public final C761293 A04;
    public final C76289J A05;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 25);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {68, 102, 105, 39, 104, 105, 107, 126, 39, 99, 98, 107, 98, 115, 98, 39, 100, 114, 117, 116, 104, 117, 116, 39, 119, 104, 110, 105, 115, 110, 105, 96, 39, 102, 115, 39, 115, 111, 98, 39, 99, 102, 115, 102, 101, 102, 116, 98, 39, 116, 115, 102, 117, 115, 87, 97, 102, 103, 123, 102, 52, 100, 123, 103, 125, 96, 125, 123, 122, 52, 125, 103, 52, 117, 96, 52, 60, 49, 112, 56, 49, 112, 61, 56, 52, 117, 122, 112, 52, 102, 113, 119, 123, 102, 112, 52, 114, 125, 120, 113, 52, 103, 113, 101, 97, 113, 122, 119, 113, 52, 103, 96, 117, 102, 96, 103, 52, 117, 96, 52, 60, 49, 112, 56, 49, 112, 61, 46, 52, 112, 117, 96, 117, 52, 124, 117, 103, 52, 100, 102, 123, 118, 117, 118, 120, 109, 52, 118, 113, 113, 122, 52, 120, 123, 103, 96, Ascii.f52483FS, 42, 45, 44, 48, 45, Ascii.DEL, 47, 48, 44, 54, 43, 54, 48, 49, Ascii.DEL, 54, 44, Ascii.DEL, 62, 43, Ascii.DEL, 119, 122, 59, 115, 122, 59, 118, 115, Ascii.DEL, 61, 42, 43, Ascii.DEL, 45, 58, 60, 48, 45, 59, Ascii.DEL, 57, 54, 51, 58, Ascii.DEL, 44, 58, 46, 42, 58, 49, 60, 58, Ascii.DEL, 48, 49, 51, 38, Ascii.DEL, 55, 62, 44, Ascii.DEL, 57, 54, 51, 58, Ascii.DEL, 122, 59, 101, Ascii.DEL, 59, 62, 43, 62, Ascii.DEL, 55, 62, 44, Ascii.DEL, 47, 45, 48, 61, 62, 61, 51, 38, Ascii.DEL, 61, 58, 58, 49, Ascii.DEL, 51, 48, 44, 43, 97, 70, 78, 75, 66, 67, 7, 83, 72, 7, 70, 67, 67, 7, 67, 70, 83, 70, 7, 83, 72, 7, 75, 72, 64, 8, 47, 39, 34, 43, 42, 110, 58, 33, 110, 45, 34, 43, 47, 60, 110, 42, 47, 58, 47, 44, 47, 61, 43, Ascii.f52493VT, 44, 36, 33, 40, 41, 109, 57, 34, 109, 43, 40, 57, 46, 37, 109, 41, 44, 57, 44, 109, 43, Utf8.REPLACEMENT_BYTE, 34, 32, 109, 33, 34, 42, 102, 65, 73, 76, 69, 68, 0, 84, 79, 0, 71, 69, 84, 0, 82, 69, 67, 79, 82, 68, 0, 67, 79, 85, 78, 84, 73, 110, 102, 99, 106, 107, 47, 123, 96, 47, 122, Ascii.DEL, 107, 110, 123, 106, 47, 105, 102, 99, 106, 47, 124, 106, 126, 122, 106, 97, 108, 106, 48, 7, 1, Ascii.f52480CR, Ascii.DLE, 6, 36, Ascii.f52493VT, Ascii.f52490SO, 7, 32, 3, 17, 7, 6, 48, 7, 1, Ascii.f52480CR, Ascii.DLE, 6, 38, 3, Ascii.SYN, 3, 0, 3, 17, 7, 66, 1, Ascii.f52490SO, Ascii.f52480CR, 17, 7, 6, 119, 64, 70, 74, 87, 65, 99, 76, 73, 64, 103, 68, 86, 64, 65, 119, 64, 70, 74, 87, 65, 97, 68, 81, 68, 71, 68, 86, 64, 5, 76, 86, 5, 70, 73, 74, 86, 64, 65, 119, 76, 73, 76, 77, 85, 76, 2, 112, 71, 65, 77, 80, 70, 100, 75, 78, 71, 96, 67, 81, 71, 70, 112, 71, 65, 77, 80, 70, 102, 67, 86, 67, 64, 67, 81, 71, 2, 68, 71, 86, 65, 74, 70, 80, 87, 86, 74, 87, Ascii.SUB, Ascii.f52492US, 10, Ascii.f52492US};
        if (A07[6].charAt(28) == 'd') {
            throw new RuntimeException();
        }
        String[] strArr = A07;
        strArr[5] = "G0nCZJj0prSQWtMWq2fjymNjpmI3wJ1o";
        strArr[2] = "hmxAaa3VGXWJOtMylrC9mnhyviZ0JnjG";
        A06 = bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Incorrect inner types in method signature: (Lcom/facebook/ads/redexgen/X/ZF<TT;>.RecordFileBasedFetch;)Z */
    public synchronized boolean A06(C9199ZG c9199zg) {
        if (!this.A02.remove(c9199zg)) {
            return false;
        }
        if (c9199zg.A62() > 0 && c9199zg.A01().A02.A05(c9199zg.A01().A01).equals(this.A01)) {
            this.A01 = c9199zg.A00().A02;
        }
        return true;
    }

    static {
        A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ZF != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    public C9198ZF(C761899 c761899, InterfaceC76269H interfaceC76269H) throws IOException {
        this.A05 = new C76289J(c761899.A04(A00(IronSourceConstants.SDK_INIT_FAILED, 4, InterfaceC13347c3.d.b.f99513d)), interfaceC76269H);
        this.A04 = new C761293(new File(c761899.A05(), A00(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, 6, 60)));
        this.A00 = this.A04.A03();
        A05(interfaceC76269H);
        this.A01 = this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ZF != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    private void A02(int i3, int i4) throws IOException {
        this.A00 = new C761394(i3, i4);
        this.A04.A04(this.A00);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ZF != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ZG != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T>$RecordFileBasedFetch */
    /* JADX WARN: Incorrect inner types in method signature: (Lcom/facebook/ads/redexgen/X/ZF<TT;>.RecordFileBasedFetch;)V */
    public synchronized void A03(C9199ZG c9199zg) throws C76309L {
        if (!this.A03) {
            if (A06(c9199zg)) {
                if (c9199zg.A62() == 0) {
                    return;
                }
                if (this.A00.A04(c9199zg.A00().A02) == 0) {
                    try {
                        Iterator<C76259G> it = c9199zg.A00.iterator();
                        while (it.hasNext()) {
                            if (it.next().A00 == this.A05.A07() && this.A05.A0D()) {
                                A02(this.A05.A06(), 0);
                            } else {
                                A02(this.A05.A06(), c9199zg.A00().A00);
                                break;
                            }
                        }
                        if (this.A01.A04(this.A00) < 0) {
                            this.A01 = this.A00;
                        }
                        return;
                    } catch (IOException e3) {
                        throw new C76309L(A00(361, 30, 22), e3);
                    }
                }
                throw new C76309L(A00(0, 54, 30));
            }
            throw new C76309L(A00(466, 43, 59));
        }
        throw new C76309L(A00(427, 39, 60));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ZF != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    private void A05(InterfaceC76269H interfaceC76269H) throws IOException {
        C761394 c761394 = new C761394(this.A05.A06(), 0);
        C761394 recordSequenceStart = this.A00;
        if (c761394.A04(recordSequenceStart) > 0) {
            Locale locale = Locale.US;
            C761394 recordSequenceStart2 = this.A00;
            Integer numValueOf = Integer.valueOf(recordSequenceStart2.A02());
            C761394 recordSequenceStart3 = this.A00;
            interfaceC76269H.AFj(String.format(locale, A00(54, 102, 13), numValueOf, Integer.valueOf(recordSequenceStart3.A03()), Integer.valueOf(c761394.A02()), Integer.valueOf(c761394.A03())));
            this.A00 = c761394;
            return;
        }
        while (iA02 < recordSequenceStart.A02()) {
            if (this.A05.A0D()) {
                c761394 = new C761394(this.A05.A06(), 0);
            } else {
                Locale locale2 = Locale.US;
                C761394 recordSequenceStart4 = this.A00;
                Integer numValueOf2 = Integer.valueOf(recordSequenceStart4.A02());
                C761394 recordSequenceStart5 = this.A00;
                interfaceC76269H.AFj(String.format(locale2, A00(156, 101, 70), numValueOf2, Integer.valueOf(recordSequenceStart5.A03()), Integer.valueOf(c761394.A02())));
                C761394 recordSequenceStart6 = new C761394(this.A05.A06(), this.A05.A07());
                this.A00 = recordSequenceStart6;
                C761293 c761293 = this.A04;
                C761394 recordSequenceStart7 = this.A00;
                c761293.A04(recordSequenceStart7);
            }
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ZF != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ZG != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T>$RecordFileBasedFetch */
    @Override // com.facebook.ads.redexgen.core.InterfaceC76219C
    public final synchronized InterfaceC76209B A61(byte[] bArr, int[] iArr) throws C76309L {
        C9198ZF<T>.RecordFileBasedFetch c9199zg;
        if (!this.A03) {
            int i3 = 0;
            int i4 = 0;
            try {
                ArrayList arrayList = new ArrayList();
                boolean mayHaveMoreData = true;
                while (true) {
                    C761697 c761697A0A = this.A05.A0A(this.A01.A02(), this.A01.A03(), bArr, i3, iArr, i4);
                    int iA00 = c761697A0A.A01().A00();
                    int storageOffset = c761697A0A.A01().A01();
                    int i5 = iA00 - storageOffset;
                    int storageOffset2 = c761697A0A.A01().A02();
                    i3 += storageOffset2;
                    i4 += i5;
                    if (c761697A0A.A01().A03() == EnumC761495.A03) {
                        arrayList.add(c761697A0A);
                    }
                    if (c761697A0A.A01().A03() == EnumC761495.A04) {
                        break;
                    }
                    if (c761697A0A.A01().A03() == EnumC761495.A05) {
                        int countsOffset = this.A05.A06();
                        int storageOffset3 = this.A05.A08();
                        int countsOffset2 = countsOffset + storageOffset3;
                        int storageOffset4 = this.A01.A02();
                        if (countsOffset2 == storageOffset4 + 1) {
                            mayHaveMoreData = false;
                            break;
                        }
                        int storageOffset5 = this.A01.A02();
                        this.A01 = new C761394(storageOffset5 + 1, 0);
                    } else {
                        this.A01 = this.A01.A05(i5);
                    }
                }
                c9199zg = new C9199ZG(this, arrayList, mayHaveMoreData);
                this.A02.add(c9199zg);
                if (!arrayList.isEmpty()) {
                    C761394 c761394 = c9199zg.A01().A02;
                    int storageOffset6 = c9199zg.A01().A01;
                    this.A01 = c761394.A05(storageOffset6);
                }
            } catch (IOException e3) {
                throw new C76309L(A00(306, 29, 84), e3);
            }
        } else {
            throw new C76309L(A00(391, 36, 123));
        }
        return c9199zg;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ZF != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // com.facebook.ads.redexgen.core.InterfaceC76219C
    public final synchronized int A8B() throws C76309L {
        int iA09;
        if (!this.A03) {
            try {
                iA09 = this.A05.A09();
                int iA02 = this.A00.A02();
                int count = this.A05.A06();
                if (iA02 == count) {
                    int count2 = this.A00.A03();
                    iA09 -= count2;
                }
            } catch (IOException e3) {
                throw new C76309L(A00(335, 26, 57), e3);
            }
        } else {
            throw new C76309L(A00(427, 39, 60));
        }
        return iA09;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ZF != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // com.facebook.ads.redexgen.core.InterfaceC76219C
    public final synchronized void AH3(byte[] bArr) throws C76309L {
        if (!this.A03) {
            try {
                this.A05.A0C(bArr);
            } catch (IOException e3) {
                throw new C76309L(A00(257, 25, 62), e3);
            }
        } else {
            throw new C76309L(A00(427, 39, 60));
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ZF != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // com.facebook.ads.redexgen.core.InterfaceC76219C
    public final synchronized void clear() throws C76309L {
        try {
            this.A05.A0B();
            A02(this.A05.A06(), 0);
            this.A02.clear();
        } catch (IOException e3) {
            throw new C76309L(A00(282, 24, 87), e3);
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ZF != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        if (this.A03) {
            return;
        }
        this.A03 = true;
        this.A02.clear();
        this.A04.close();
        this.A05.close();
    }
}
