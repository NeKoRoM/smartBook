package androidx.media3.exoplayer.source;

import androidx.media3.common.DataReader;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoInfo;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.upstream.Allocation;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.extractor.TrackOutput;
import com.applovin.exoplayer2.common.base.Ascii;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
class SampleDataQueue {

    /* JADX INFO: renamed from: a */
    private final Allocator f42771a;

    /* JADX INFO: renamed from: b */
    private final int f42772b;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f42773c;

    /* JADX INFO: renamed from: d */
    private AllocationNode f42774d;

    /* JADX INFO: renamed from: e */
    private AllocationNode f42775e;

    /* JADX INFO: renamed from: f */
    private AllocationNode f42776f;

    /* JADX INFO: renamed from: g */
    private long f42777g;

    private static final class AllocationNode implements Allocator.AllocationNode {

        /* JADX INFO: renamed from: a */
        public long f42778a;

        /* JADX INFO: renamed from: b */
        public long f42779b;

        /* JADX INFO: renamed from: c */
        public Allocation f42780c;

        /* JADX INFO: renamed from: d */
        public AllocationNode f42781d;

        public AllocationNode(long j3, int i3) {
            m36134d(j3, i3);
        }

        @Override // androidx.media3.exoplayer.upstream.Allocator.AllocationNode
        /* JADX INFO: renamed from: a */
        public Allocation mo36131a() {
            return (Allocation) Assertions.m32644e(this.f42780c);
        }

        /* JADX INFO: renamed from: b */
        public AllocationNode m36132b() {
            this.f42780c = null;
            AllocationNode allocationNode = this.f42781d;
            this.f42781d = null;
            return allocationNode;
        }

        /* JADX INFO: renamed from: c */
        public void m36133c(Allocation allocation, AllocationNode allocationNode) {
            this.f42780c = allocation;
            this.f42781d = allocationNode;
        }

        /* JADX INFO: renamed from: d */
        public void m36134d(long j3, int i3) {
            Assertions.m32646g(this.f42780c == null);
            this.f42778a = j3;
            this.f42779b = j3 + ((long) i3);
        }

        /* JADX INFO: renamed from: e */
        public int m36135e(long j3) {
            return ((int) (j3 - this.f42778a)) + this.f42780c.f43363b;
        }

        @Override // androidx.media3.exoplayer.upstream.Allocator.AllocationNode
        public Allocator.AllocationNode next() {
            AllocationNode allocationNode = this.f42781d;
            if (allocationNode == null || allocationNode.f42780c == null) {
                return null;
            }
            return allocationNode;
        }
    }

    public SampleDataQueue(Allocator allocator) {
        this.f42771a = allocator;
        int individualAllocationLength = allocator.getIndividualAllocationLength();
        this.f42772b = individualAllocationLength;
        this.f42773c = new ParsableByteArray(32);
        AllocationNode allocationNode = new AllocationNode(0L, individualAllocationLength);
        this.f42774d = allocationNode;
        this.f42775e = allocationNode;
        this.f42776f = allocationNode;
    }

    /* JADX INFO: renamed from: a */
    private void m36114a(AllocationNode allocationNode) {
        if (allocationNode.f42780c == null) {
            return;
        }
        this.f42771a.mo36662a(allocationNode);
        allocationNode.m36132b();
    }

    /* JADX INFO: renamed from: d */
    private static AllocationNode m36115d(AllocationNode allocationNode, long j3) {
        while (j3 >= allocationNode.f42779b) {
            allocationNode = allocationNode.f42781d;
        }
        return allocationNode;
    }

    /* JADX INFO: renamed from: g */
    private void m36116g(int i3) {
        long j3 = this.f42777g + ((long) i3);
        this.f42777g = j3;
        AllocationNode allocationNode = this.f42776f;
        if (j3 == allocationNode.f42779b) {
            this.f42776f = allocationNode.f42781d;
        }
    }

    /* JADX INFO: renamed from: h */
    private int m36117h(int i3) {
        AllocationNode allocationNode = this.f42776f;
        if (allocationNode.f42780c == null) {
            allocationNode.m36133c(this.f42771a.allocate(), new AllocationNode(this.f42776f.f42779b, this.f42772b));
        }
        return Math.min(i3, (int) (this.f42776f.f42779b - this.f42777g));
    }

    /* JADX INFO: renamed from: i */
    private static AllocationNode m36118i(AllocationNode allocationNode, long j3, ByteBuffer byteBuffer, int i3) {
        AllocationNode allocationNodeM36115d = m36115d(allocationNode, j3);
        while (i3 > 0) {
            int iMin = Math.min(i3, (int) (allocationNodeM36115d.f42779b - j3));
            byteBuffer.put(allocationNodeM36115d.f42780c.f43362a, allocationNodeM36115d.m36135e(j3), iMin);
            i3 -= iMin;
            j3 += (long) iMin;
            if (j3 == allocationNodeM36115d.f42779b) {
                allocationNodeM36115d = allocationNodeM36115d.f42781d;
            }
        }
        return allocationNodeM36115d;
    }

    /* JADX INFO: renamed from: j */
    private static AllocationNode m36119j(AllocationNode allocationNode, long j3, byte[] bArr, int i3) {
        AllocationNode allocationNodeM36115d = m36115d(allocationNode, j3);
        int i4 = i3;
        while (i4 > 0) {
            int iMin = Math.min(i4, (int) (allocationNodeM36115d.f42779b - j3));
            System.arraycopy(allocationNodeM36115d.f42780c.f43362a, allocationNodeM36115d.m36135e(j3), bArr, i3 - i4, iMin);
            i4 -= iMin;
            j3 += (long) iMin;
            if (j3 == allocationNodeM36115d.f42779b) {
                allocationNodeM36115d = allocationNodeM36115d.f42781d;
            }
        }
        return allocationNodeM36115d;
    }

    /* JADX INFO: renamed from: k */
    private static AllocationNode m36120k(AllocationNode allocationNode, DecoderInputBuffer decoderInputBuffer, SampleQueue.SampleExtrasHolder sampleExtrasHolder, ParsableByteArray parsableByteArray) {
        int iM32845N;
        long j3 = sampleExtrasHolder.f42816b;
        parsableByteArray.m32848Q(1);
        AllocationNode allocationNodeM36119j = m36119j(allocationNode, j3, parsableByteArray.m32857e(), 1);
        long j4 = j3 + 1;
        byte b3 = parsableByteArray.m32857e()[0];
        boolean z2 = (b3 & 128) != 0;
        int i3 = b3 & Ascii.DEL;
        CryptoInfo cryptoInfo = decoderInputBuffer.f40324d;
        byte[] bArr = cryptoInfo.f40311a;
        if (bArr == null) {
            cryptoInfo.f40311a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        AllocationNode allocationNodeM36119j2 = m36119j(allocationNodeM36119j, j4, cryptoInfo.f40311a, i3);
        long j5 = j4 + ((long) i3);
        if (z2) {
            parsableByteArray.m32848Q(2);
            allocationNodeM36119j2 = m36119j(allocationNodeM36119j2, j5, parsableByteArray.m32857e(), 2);
            j5 += 2;
            iM32845N = parsableByteArray.m32845N();
        } else {
            iM32845N = 1;
        }
        int[] iArr = cryptoInfo.f40314d;
        if (iArr == null || iArr.length < iM32845N) {
            iArr = new int[iM32845N];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = cryptoInfo.f40315e;
        if (iArr3 == null || iArr3.length < iM32845N) {
            iArr3 = new int[iM32845N];
        }
        int[] iArr4 = iArr3;
        if (z2) {
            int i4 = iM32845N * 6;
            parsableByteArray.m32848Q(i4);
            allocationNodeM36119j2 = m36119j(allocationNodeM36119j2, j5, parsableByteArray.m32857e(), i4);
            j5 += (long) i4;
            parsableByteArray.m32852U(0);
            for (int i5 = 0; i5 < iM32845N; i5++) {
                iArr2[i5] = parsableByteArray.m32845N();
                iArr4[i5] = parsableByteArray.m32843L();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = sampleExtrasHolder.f42815a - ((int) (j5 - sampleExtrasHolder.f42816b));
        }
        TrackOutput.CryptoData cryptoData = (TrackOutput.CryptoData) Util.m32999i(sampleExtrasHolder.f42817c);
        cryptoInfo.m33362c(iM32845N, iArr2, iArr4, cryptoData.f44102b, cryptoInfo.f40311a, cryptoData.f44101a, cryptoData.f44103c, cryptoData.f44104d);
        long j6 = sampleExtrasHolder.f42816b;
        int i6 = (int) (j5 - j6);
        sampleExtrasHolder.f42816b = j6 + ((long) i6);
        sampleExtrasHolder.f42815a -= i6;
        return allocationNodeM36119j2;
    }

    /* JADX INFO: renamed from: l */
    private static AllocationNode m36121l(AllocationNode allocationNode, DecoderInputBuffer decoderInputBuffer, SampleQueue.SampleExtrasHolder sampleExtrasHolder, ParsableByteArray parsableByteArray) {
        if (decoderInputBuffer.m33370q()) {
            allocationNode = m36120k(allocationNode, decoderInputBuffer, sampleExtrasHolder, parsableByteArray);
        }
        if (!decoderInputBuffer.m33353e()) {
            decoderInputBuffer.m33368n(sampleExtrasHolder.f42815a);
            return m36118i(allocationNode, sampleExtrasHolder.f42816b, decoderInputBuffer.f40325f, sampleExtrasHolder.f42815a);
        }
        parsableByteArray.m32848Q(4);
        AllocationNode allocationNodeM36119j = m36119j(allocationNode, sampleExtrasHolder.f42816b, parsableByteArray.m32857e(), 4);
        int iM32843L = parsableByteArray.m32843L();
        sampleExtrasHolder.f42816b += 4;
        sampleExtrasHolder.f42815a -= 4;
        decoderInputBuffer.m33368n(iM32843L);
        AllocationNode allocationNodeM36118i = m36118i(allocationNodeM36119j, sampleExtrasHolder.f42816b, decoderInputBuffer.f40325f, iM32843L);
        sampleExtrasHolder.f42816b += (long) iM32843L;
        int i3 = sampleExtrasHolder.f42815a - iM32843L;
        sampleExtrasHolder.f42815a = i3;
        decoderInputBuffer.m33371s(i3);
        return m36118i(allocationNodeM36118i, sampleExtrasHolder.f42816b, decoderInputBuffer.f40328i, sampleExtrasHolder.f42815a);
    }

    /* JADX INFO: renamed from: b */
    public void m36122b(long j3) {
        AllocationNode allocationNode;
        if (j3 == -1) {
            return;
        }
        while (true) {
            allocationNode = this.f42774d;
            if (j3 < allocationNode.f42779b) {
                break;
            }
            this.f42771a.mo36663b(allocationNode.f42780c);
            this.f42774d = this.f42774d.m36132b();
        }
        if (this.f42775e.f42778a < allocationNode.f42778a) {
            this.f42775e = allocationNode;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m36123c(long j3) {
        Assertions.m32640a(j3 <= this.f42777g);
        this.f42777g = j3;
        if (j3 != 0) {
            AllocationNode allocationNode = this.f42774d;
            if (j3 != allocationNode.f42778a) {
                while (this.f42777g > allocationNode.f42779b) {
                    allocationNode = allocationNode.f42781d;
                }
                AllocationNode allocationNode2 = (AllocationNode) Assertions.m32644e(allocationNode.f42781d);
                m36114a(allocationNode2);
                AllocationNode allocationNode3 = new AllocationNode(allocationNode.f42779b, this.f42772b);
                allocationNode.f42781d = allocationNode3;
                if (this.f42777g == allocationNode.f42779b) {
                    allocationNode = allocationNode3;
                }
                this.f42776f = allocationNode;
                if (this.f42775e == allocationNode2) {
                    this.f42775e = allocationNode3;
                    return;
                }
                return;
            }
        }
        m36114a(this.f42774d);
        AllocationNode allocationNode4 = new AllocationNode(this.f42777g, this.f42772b);
        this.f42774d = allocationNode4;
        this.f42775e = allocationNode4;
        this.f42776f = allocationNode4;
    }

    /* JADX INFO: renamed from: e */
    public long m36124e() {
        return this.f42777g;
    }

    /* JADX INFO: renamed from: f */
    public void m36125f(DecoderInputBuffer decoderInputBuffer, SampleQueue.SampleExtrasHolder sampleExtrasHolder) {
        m36121l(this.f42775e, decoderInputBuffer, sampleExtrasHolder, this.f42773c);
    }

    /* JADX INFO: renamed from: m */
    public void m36126m(DecoderInputBuffer decoderInputBuffer, SampleQueue.SampleExtrasHolder sampleExtrasHolder) {
        this.f42775e = m36121l(this.f42775e, decoderInputBuffer, sampleExtrasHolder, this.f42773c);
    }

    /* JADX INFO: renamed from: n */
    public void m36127n() {
        m36114a(this.f42774d);
        this.f42774d.m36134d(0L, this.f42772b);
        AllocationNode allocationNode = this.f42774d;
        this.f42775e = allocationNode;
        this.f42776f = allocationNode;
        this.f42777g = 0L;
        this.f42771a.trim();
    }

    /* JADX INFO: renamed from: o */
    public void m36128o() {
        this.f42775e = this.f42774d;
    }

    /* JADX INFO: renamed from: p */
    public int m36129p(DataReader dataReader, int i3, boolean z2) throws EOFException {
        int iM36117h = m36117h(i3);
        AllocationNode allocationNode = this.f42776f;
        int i4 = dataReader.read(allocationNode.f42780c.f43362a, allocationNode.m36135e(this.f42777g), iM36117h);
        if (i4 != -1) {
            m36116g(i4);
            return i4;
        }
        if (z2) {
            return -1;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: q */
    public void m36130q(ParsableByteArray parsableByteArray, int i3) {
        while (i3 > 0) {
            int iM36117h = m36117h(i3);
            AllocationNode allocationNode = this.f42776f;
            parsableByteArray.m32863l(allocationNode.f42780c.f43362a, allocationNode.m36135e(this.f42777g), iM36117h);
            i3 -= iM36117h;
            m36116g(iM36117h);
        }
    }
}
