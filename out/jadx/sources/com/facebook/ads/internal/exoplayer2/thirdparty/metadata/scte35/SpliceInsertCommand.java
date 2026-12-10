package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.core.C7908Du;
import com.facebook.ads.redexgen.core.C7909Dv;
import com.facebook.ads.redexgen.core.C8145I4;
import com.facebook.ads.redexgen.core.C8157IG;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static String[] A0D = {"o7T1oZxGxBAHWlRkOQbegsoO93grXIxk", "XvHj8Hk7hABY8IbbTIjHE9pA", "b34rJCODGAR2kw7", "DkxrTnoqNZJiwxANPjTMYz", "HEmBXoCf3O0IVvOMBCnyZOWE", "qlaxw3mTgaR0aM1", "MzIHyiWSWVKcGZIDQW3LWEN9ullkmdDP", "EF2bbwfelQ72cJWGrchq3sqAmXqEDeOA"};
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new C7908Du();
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final List<C7909Dv> A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 27 out of bounds for length 20
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public SpliceInsertCommand(long j3, boolean z2, boolean z3, boolean z4, boolean z5, long j4, long j5, List<C7909Dv> list, boolean z6, long j6, int i3, int i4, int i5) {
        this.A06 = j3;
        this.A0B = z2;
        this.A09 = z3;
        this.A0A = z4;
        this.A0C = z5;
        this.A05 = j4;
        this.A04 = j5;
        this.A07 = Collections.unmodifiableList(list);
        this.A08 = z6;
        this.A03 = j6;
        this.A02 = i3;
        this.A00 = i4;
        this.A01 = i5;
    }

    public SpliceInsertCommand(Parcel parcel) {
        this.A06 = parcel.readLong();
        this.A0B = parcel.readByte() == 1;
        this.A09 = parcel.readByte() == 1;
        this.A0A = parcel.readByte() == 1;
        this.A0C = parcel.readByte() == 1;
        this.A05 = parcel.readLong();
        this.A04 = parcel.readLong();
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add(C7909Dv.A00(parcel));
        }
        this.A07 = Collections.unmodifiableList(arrayList);
        int componentSpliceListSize = parcel.readByte();
        this.A08 = componentSpliceListSize == 1;
        this.A03 = parcel.readLong();
        int componentSpliceListSize2 = parcel.readInt();
        this.A02 = componentSpliceListSize2;
        int componentSpliceListSize3 = parcel.readInt();
        this.A00 = componentSpliceListSize3;
        int componentSpliceListSize4 = parcel.readInt();
        this.A01 = componentSpliceListSize4;
    }

    public /* synthetic */ SpliceInsertCommand(Parcel parcel, C7908Du c7908Du) {
        this(parcel);
    }

    public static SpliceInsertCommand A00(C8145I4 c8145i4, long j3, C8157IG c8157ig) {
        long jA0M = c8145i4.A0M();
        boolean z2 = (c8145i4.A0E() & 128) != 0;
        boolean z3 = false;
        boolean outOfNetworkIndicator = false;
        boolean z4 = false;
        long jA00 = C16907C.TIME_UNSET;
        List listEmptyList = Collections.emptyList();
        int iA0I = 0;
        int iA0E = 0;
        int iA0E2 = 0;
        boolean z5 = false;
        long jA0M2 = C16907C.TIME_UNSET;
        if (!z2) {
            int iA0E3 = c8145i4.A0E();
            z3 = (iA0E3 & 128) != 0;
            outOfNetworkIndicator = (iA0E3 & 64) != 0;
            boolean autoReturn = (iA0E3 & 32) != 0;
            int i3 = iA0E3 & 16;
            if (A0D[3].length() != 22) {
                throw new RuntimeException();
            }
            A0D[3] = "PfD4phwgK3fDtd36VsgCIY";
            if (i3 != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (outOfNetworkIndicator && !z4) {
                jA00 = TimeSignalCommand.A00(c8145i4, j3);
            }
            if (!outOfNetworkIndicator) {
                int componentCount = c8145i4.A0E();
                listEmptyList = new ArrayList(componentCount);
                for (int i4 = 0; i4 < componentCount; i4++) {
                    int componentTag = c8145i4.A0E();
                    long jA01 = C16907C.TIME_UNSET;
                    if (!z4) {
                        jA01 = TimeSignalCommand.A00(c8145i4, j3);
                    }
                    listEmptyList.add(new C7909Dv(componentTag, jA01, c8157ig.A07(jA01), null));
                }
            }
            if (autoReturn) {
                long jA0E = c8145i4.A0E();
                z5 = (jA0E & 128) != 0;
                jA0M2 = (1000 * (((jA0E & 1) << 32) | c8145i4.A0M())) / 90;
            }
            iA0I = c8145i4.A0I();
            iA0E = c8145i4.A0E();
            iA0E2 = c8145i4.A0E();
        }
        return new SpliceInsertCommand(jA0M, z2, z3, outOfNetworkIndicator, z4, jA00, c8157ig.A07(jA00), listEmptyList, z5, jA0M2, iA0I, iA0E, iA0E2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.A06);
        parcel.writeByte(this.A0B ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A09 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A0A ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A0C ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.A05);
        parcel.writeLong(this.A04);
        int size = this.A07.size();
        parcel.writeInt(size);
        for (int i4 = 0; i4 < size; i4++) {
            List<C7909Dv> list = this.A07;
            String[] strArr = A0D;
            if (strArr[2].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0D;
            strArr2[1] = "4YWbA25kauTneX5iGtOo38Lw";
            strArr2[4] = "7oIVhYtWgczHhLZ4eBK9i0jf";
            list.get(i4).A01(parcel);
        }
        parcel.writeByte(this.A08 ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.A03);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
