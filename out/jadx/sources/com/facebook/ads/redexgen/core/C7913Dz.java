package com.facebook.ads.redexgen.core;

import android.os.Parcel;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dz */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7913Dz {
    public static String[] A0B = {"MbQlclBS93OpAIrGgy", "fr4nhdwawCkfl6xe", "", "jazGPK14ugDp9XSpPVwjXwSunadlaYol", "c8hCDXw30CLUJvo3hmXfNwPZepkI4Dm3", "1stzsAzc5mICw7Ui", "zsUepILv7pzPEMGeAcwpA2C", "FE9c5HnV3VVOUNIp57h4JuspLxtKtT80"};
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final List<C7912Dy> A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 24 out of bounds for length 23
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C7913Dz A02(C8145I4 c8145i4) {
        long jA0M = c8145i4.A0M();
        boolean z2 = (c8145i4.A0E() & 128) != 0;
        boolean z3 = false;
        boolean z4 = false;
        long jA0M2 = C16907C.TIME_UNSET;
        ArrayList arrayList = new ArrayList();
        int iA0I = 0;
        int iA0E = 0;
        int iA0E2 = 0;
        boolean z5 = false;
        long jA0M3 = C16907C.TIME_UNSET;
        if (!z2) {
            int iA0E3 = c8145i4.A0E();
            z3 = (iA0E3 & 128) != 0;
            z4 = (iA0E3 & 64) != 0;
            int i3 = iA0E3 & 32;
            if (A0B[4].charAt(19) != 'f') {
                throw new RuntimeException();
            }
            String[] strArr = A0B;
            strArr[1] = "lR24oTmvDHmhIRnH";
            strArr[5] = "ZGf4jEcTYFHAfCYP";
            boolean z6 = i3 != 0;
            if (z4) {
                jA0M2 = c8145i4.A0M();
            }
            if (!z4) {
                int iA0E4 = c8145i4.A0E();
                arrayList = new ArrayList(iA0E4);
                for (int i4 = 0; i4 < iA0E4; i4++) {
                    arrayList.add(new C7912Dy(c8145i4.A0E(), c8145i4.A0M(), null));
                }
            }
            if (z6) {
                long jA0E = c8145i4.A0E();
                z5 = (128 & jA0E) != 0;
                jA0M3 = (1000 * (((1 & jA0E) << 32) | c8145i4.A0M())) / 90;
            }
            iA0I = c8145i4.A0I();
            iA0E = c8145i4.A0E();
            iA0E2 = c8145i4.A0E();
        }
        return new C7913Dz(jA0M, z2, z3, z4, arrayList, jA0M2, z5, jA0M3, iA0I, iA0E, iA0E2);
    }

    public C7913Dz(long j3, boolean z2, boolean z3, boolean z4, List<C7912Dy> list, long j4, boolean z5, long j5, int i3, int i4, int i5) {
        this.A04 = j3;
        this.A0A = z2;
        this.A08 = z3;
        this.A09 = z4;
        this.A06 = Collections.unmodifiableList(list);
        this.A05 = j4;
        this.A07 = z5;
        this.A03 = j5;
        this.A02 = i3;
        this.A00 = i4;
        this.A01 = i5;
    }

    public C7913Dz(Parcel parcel) {
        this.A04 = parcel.readLong();
        this.A0A = parcel.readByte() == 1;
        this.A08 = parcel.readByte() == 1;
        this.A09 = parcel.readByte() == 1;
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add(C7912Dy.A00(parcel));
        }
        this.A06 = Collections.unmodifiableList(arrayList);
        this.A05 = parcel.readLong();
        int componentSpliceListLength = parcel.readByte();
        this.A07 = componentSpliceListLength == 1;
        this.A03 = parcel.readLong();
        int componentSpliceListLength2 = parcel.readInt();
        this.A02 = componentSpliceListLength2;
        int componentSpliceListLength3 = parcel.readInt();
        this.A00 = componentSpliceListLength3;
        int componentSpliceListLength4 = parcel.readInt();
        this.A01 = componentSpliceListLength4;
    }

    public static C7913Dz A00(Parcel parcel) {
        return new C7913Dz(parcel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(Parcel parcel) {
        parcel.writeLong(this.A04);
        parcel.writeByte(this.A0A ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A08 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A09 ? (byte) 1 : (byte) 0);
        int size = this.A06.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            this.A06.get(i3).A02(parcel);
        }
        parcel.writeLong(this.A05);
        parcel.writeByte(this.A07 ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.A03);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
