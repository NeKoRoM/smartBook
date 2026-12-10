package com.google.android.exoplayer2.source;

import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.decoder.CryptoInfo;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.Allocation;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
class SampleDataQueue {

    /* JADX INFO: renamed from: a */
    private final Allocator f77176a;

    /* JADX INFO: renamed from: b */
    private final int f77177b;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f77178c;

    /* JADX INFO: renamed from: d */
    private AllocationNode f77179d;

    /* JADX INFO: renamed from: e */
    private AllocationNode f77180e;

    /* JADX INFO: renamed from: f */
    private AllocationNode f77181f;

    /* JADX INFO: renamed from: g */
    private long f77182g;

    /* JADX INFO: loaded from: classes10.dex */
    private static final class AllocationNode implements Allocator.AllocationNode {

        /* JADX INFO: renamed from: a */
        public long f77183a;

        /* JADX INFO: renamed from: b */
        public long f77184b;

        /* JADX INFO: renamed from: c */
        public Allocation f77185c;

        /* JADX INFO: renamed from: d */
        public AllocationNode f77186d;

        public AllocationNode(long j3, int i3) {
            m70942d(j3, i3);
        }

        @Override // com.google.android.exoplayer2.upstream.Allocator.AllocationNode
        /* JADX INFO: renamed from: a */
        public Allocation mo70939a() {
            return (Allocation) Assertions.m73586e(this.f77185c);
        }

        /* JADX INFO: renamed from: b */
        public AllocationNode m70940b() {
            this.f77185c = null;
            AllocationNode allocationNode = this.f77186d;
            this.f77186d = null;
            return allocationNode;
        }

        /* JADX INFO: renamed from: c */
        public void m70941c(Allocation allocation, AllocationNode allocationNode) {
            this.f77185c = allocation;
            this.f77186d = allocationNode;
        }

        /* JADX INFO: renamed from: d */
        public void m70942d(long j3, int i3) {
            Assertions.m73588g(this.f77185c == null);
            this.f77183a = j3;
            this.f77184b = j3 + ((long) i3);
        }

        /* JADX INFO: renamed from: e */
        public int m70943e(long j3) {
            return ((int) (j3 - this.f77183a)) + this.f77185c.f79952b;
        }

        @Override // com.google.android.exoplayer2.upstream.Allocator.AllocationNode
        public Allocator.AllocationNode next() {
            AllocationNode allocationNode = this.f77186d;
            if (allocationNode == null || allocationNode.f77185c == null) {
                return null;
            }
            return allocationNode;
        }
    }

    public SampleDataQueue(Allocator allocator) {
        this.f77176a = allocator;
        int individualAllocationLength = allocator.getIndividualAllocationLength();
        this.f77177b = individualAllocationLength;
        this.f77178c = new ParsableByteArray(32);
        AllocationNode allocationNode = new AllocationNode(0L, individualAllocationLength);
        this.f77179d = allocationNode;
        this.f77180e = allocationNode;
        this.f77181f = allocationNode;
    }

    /* JADX INFO: renamed from: a */
    private void m70922a(AllocationNode allocationNode) {
        if (allocationNode.f77185c == null) {
            return;
        }
        this.f77176a.mo73206b(allocationNode);
        allocationNode.m70940b();
    }

    /* JADX INFO: renamed from: d */
    private static AllocationNode m70923d(AllocationNode allocationNode, long j3) {
        while (j3 >= allocationNode.f77184b) {
            allocationNode = allocationNode.f77186d;
        }
        return allocationNode;
    }

    /* JADX INFO: renamed from: g */
    private void m70924g(int i3) {
        long j3 = this.f77182g + ((long) i3);
        this.f77182g = j3;
        AllocationNode allocationNode = this.f77181f;
        if (j3 == allocationNode.f77184b) {
            this.f77181f = allocationNode.f77186d;
        }
    }

    /* JADX INFO: renamed from: h */
    private int m70925h(int i3) {
        AllocationNode allocationNode = this.f77181f;
        if (allocationNode.f77185c == null) {
            allocationNode.m70941c(this.f77176a.allocate(), new AllocationNode(this.f77181f.f77184b, this.f77177b));
        }
        return Math.min(i3, (int) (this.f77181f.f77184b - this.f77182g));
    }

    /* JADX INFO: renamed from: i */
    private static AllocationNode m70926i(AllocationNode allocationNode, long j3, ByteBuffer byteBuffer, int i3) {
        AllocationNode allocationNodeM70923d = m70923d(allocationNode, j3);
        while (i3 > 0) {
            int iMin = Math.min(i3, (int) (allocationNodeM70923d.f77184b - j3));
            byteBuffer.put(allocationNodeM70923d.f77185c.f79951a, allocationNodeM70923d.m70943e(j3), iMin);
            i3 -= iMin;
            j3 += (long) iMin;
            if (j3 == allocationNodeM70923d.f77184b) {
                allocationNodeM70923d = allocationNodeM70923d.f77186d;
            }
        }
        return allocationNodeM70923d;
    }

    /* JADX INFO: renamed from: j */
    private static AllocationNode m70927j(AllocationNode allocationNode, long j3, byte[] bArr, int i3) {
        AllocationNode allocationNodeM70923d = m70923d(allocationNode, j3);
        int i4 = i3;
        while (i4 > 0) {
            int iMin = Math.min(i4, (int) (allocationNodeM70923d.f77184b - j3));
            System.arraycopy(allocationNodeM70923d.f77185c.f79951a, allocationNodeM70923d.m70943e(j3), bArr, i3 - i4, iMin);
            i4 -= iMin;
            j3 += (long) iMin;
            if (j3 == allocationNodeM70923d.f77184b) {
                allocationNodeM70923d = allocationNodeM70923d.f77186d;
            }
        }
        return allocationNodeM70923d;
    }

    /* JADX INFO: renamed from: k */
    private static AllocationNode m70928k(AllocationNode allocationNode, DecoderInputBuffer decoderInputBuffer, SampleQueue.SampleExtrasHolder sampleExtrasHolder, ParsableByteArray parsableByteArray) {
        int iM73846N;
        long j3 = sampleExtrasHolder.f77221b;
        parsableByteArray.m73849Q(1);
        AllocationNode allocationNodeM70927j = m70927j(allocationNode, j3, parsableByteArray.m73858e(), 1);
        long j4 = j3 + 1;
        byte b3 = parsableByteArray.m73858e()[0];
        boolean z2 = (b3 & 128) != 0;
        int i3 = b3 & Ascii.DEL;
        CryptoInfo cryptoInfo = decoderInputBuffer.f75031d;
        byte[] bArr = cryptoInfo.f75006a;
        if (bArr == null) {
            cryptoInfo.f75006a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        AllocationNode allocationNodeM70927j2 = m70927j(allocationNodeM70927j, j4, cryptoInfo.f75006a, i3);
        long j5 = j4 + ((long) i3);
        if (z2) {
            parsableByteArray.m73849Q(2);
            allocationNodeM70927j2 = m70927j(allocationNodeM70927j2, j5, parsableByteArray.m73858e(), 2);
            j5 += 2;
            iM73846N = parsableByteArray.m73846N();
        } else {
            iM73846N = 1;
        }
        int[] iArr = cryptoInfo.f75009d;
        if (iArr == null || iArr.length < iM73846N) {
            iArr = new int[iM73846N];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = cryptoInfo.f75010e;
        if (iArr3 == null || iArr3.length < iM73846N) {
            iArr3 = new int[iM73846N];
        }
        int[] iArr4 = iArr3;
        if (z2) {
            int i4 = iM73846N * 6;
            parsableByteArray.m73849Q(i4);
            allocationNodeM70927j2 = m70927j(allocationNodeM70927j2, j5, parsableByteArray.m73858e(), i4);
            j5 += (long) i4;
            parsableByteArray.m73853U(0);
            for (int i5 = 0; i5 < iM73846N; i5++) {
                iArr2[i5] = parsableByteArray.m73846N();
                iArr4[i5] = parsableByteArray.m73844L();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = sampleExtrasHolder.f77220a - ((int) (j5 - sampleExtrasHolder.f77221b));
        }
        TrackOutput.CryptoData cryptoData = (TrackOutput.CryptoData) Util.m74036j(sampleExtrasHolder.f77222c);
        cryptoInfo.m69055c(iM73846N, iArr2, iArr4, cryptoData.f75324b, cryptoInfo.f75006a, cryptoData.f75323a, cryptoData.f75325c, cryptoData.f75326d);
        long j6 = sampleExtrasHolder.f77221b;
        int i6 = (int) (j5 - j6);
        sampleExtrasHolder.f77221b = j6 + ((long) i6);
        sampleExtrasHolder.f77220a -= i6;
        return allocationNodeM70927j2;
    }

    /* JADX INFO: renamed from: l */
    private static AllocationNode m70929l(AllocationNode allocationNode, DecoderInputBuffer decoderInputBuffer, SampleQueue.SampleExtrasHolder sampleExtrasHolder, ParsableByteArray parsableByteArray) {
        if (decoderInputBuffer.m69064q()) {
            allocationNode = m70928k(allocationNode, decoderInputBuffer, sampleExtrasHolder, parsableByteArray);
        }
        if (!decoderInputBuffer.m69046e()) {
            decoderInputBuffer.m69062n(sampleExtrasHolder.f77220a);
            return m70926i(allocationNode, sampleExtrasHolder.f77221b, decoderInputBuffer.f75032f, sampleExtrasHolder.f77220a);
        }
        parsableByteArray.m73849Q(4);
        AllocationNode allocationNodeM70927j = m70927j(allocationNode, sampleExtrasHolder.f77221b, parsableByteArray.m73858e(), 4);
        int iM73844L = parsableByteArray.m73844L();
        sampleExtrasHolder.f77221b += 4;
        sampleExtrasHolder.f77220a -= 4;
        decoderInputBuffer.m69062n(iM73844L);
        AllocationNode allocationNodeM70926i = m70926i(allocationNodeM70927j, sampleExtrasHolder.f77221b, decoderInputBuffer.f75032f, iM73844L);
        sampleExtrasHolder.f77221b += (long) iM73844L;
        int i3 = sampleExtrasHolder.f77220a - iM73844L;
        sampleExtrasHolder.f77220a = i3;
        decoderInputBuffer.m69065r(i3);
        return m70926i(allocationNodeM70926i, sampleExtrasHolder.f77221b, decoderInputBuffer.f75035i, sampleExtrasHolder.f77220a);
    }

    /* JADX INFO: renamed from: b */
    public void m70930b(long j3) {
        AllocationNode allocationNode;
        if (j3 == -1) {
            return;
        }
        while (true) {
            allocationNode = this.f77179d;
            if (j3 < allocationNode.f77184b) {
                break;
            }
            this.f77176a.mo73205a(allocationNode.f77185c);
            this.f77179d = this.f77179d.m70940b();
        }
        if (this.f77180e.f77183a < allocationNode.f77183a) {
            this.f77180e = allocationNode;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m70931c(long j3) {
        Assertions.m73582a(j3 <= this.f77182g);
        this.f77182g = j3;
        if (j3 != 0) {
            AllocationNode allocationNode = this.f77179d;
            if (j3 != allocationNode.f77183a) {
                while (this.f77182g > allocationNode.f77184b) {
                    allocationNode = allocationNode.f77186d;
                }
                AllocationNode allocationNode2 = (AllocationNode) Assertions.m73586e(allocationNode.f77186d);
                m70922a(allocationNode2);
                AllocationNode allocationNode3 = new AllocationNode(allocationNode.f77184b, this.f77177b);
                allocationNode.f77186d = allocationNode3;
                if (this.f77182g == allocationNode.f77184b) {
                    allocationNode = allocationNode3;
                }
                this.f77181f = allocationNode;
                if (this.f77180e == allocationNode2) {
                    this.f77180e = allocationNode3;
                    return;
                }
                return;
            }
        }
        m70922a(this.f77179d);
        AllocationNode allocationNode4 = new AllocationNode(this.f77182g, this.f77177b);
        this.f77179d = allocationNode4;
        this.f77180e = allocationNode4;
        this.f77181f = allocationNode4;
    }

    /* JADX INFO: renamed from: e */
    public long m70932e() {
        return this.f77182g;
    }

    /* JADX INFO: renamed from: f */
    public void m70933f(DecoderInputBuffer decoderInputBuffer, SampleQueue.SampleExtrasHolder sampleExtrasHolder) {
        m70929l(this.f77180e, decoderInputBuffer, sampleExtrasHolder, this.f77178c);
    }

    /* JADX INFO: renamed from: m */
    public void m70934m(DecoderInputBuffer decoderInputBuffer, SampleQueue.SampleExtrasHolder sampleExtrasHolder) {
        this.f77180e = m70929l(this.f77180e, decoderInputBuffer, sampleExtrasHolder, this.f77178c);
    }

    /* JADX INFO: renamed from: n */
    public void m70935n() {
        m70922a(this.f77179d);
        this.f77179d.m70942d(0L, this.f77177b);
        AllocationNode allocationNode = this.f77179d;
        this.f77180e = allocationNode;
        this.f77181f = allocationNode;
        this.f77182g = 0L;
        this.f77176a.trim();
    }

    /* JADX INFO: renamed from: o */
    public void m70936o() {
        this.f77180e = this.f77179d;
    }

    /* JADX INFO: renamed from: p */
    public int m70937p(DataReader dataReader, int i3, boolean z2) throws EOFException {
        int iM70925h = m70925h(i3);
        AllocationNode allocationNode = this.f77181f;
        int i4 = dataReader.read(allocationNode.f77185c.f79951a, allocationNode.m70943e(this.f77182g), iM70925h);
        if (i4 != -1) {
            m70924g(i4);
            return i4;
        }
        if (z2) {
            return -1;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: q */
    public void m70938q(ParsableByteArray parsableByteArray, int i3) {
        while (i3 > 0) {
            int iM70925h = m70925h(i3);
            AllocationNode allocationNode = this.f77181f;
            parsableByteArray.m73864l(allocationNode.f77185c.f79951a, allocationNode.m70943e(this.f77182g), iM70925h);
            i3 -= iM70925h;
            m70924g(iM70925h);
        }
    }
}
