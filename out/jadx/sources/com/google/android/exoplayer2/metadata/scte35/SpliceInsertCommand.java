package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new Parcelable.Creator<SpliceInsertCommand>() { // from class: com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpliceInsertCommand createFromParcel(Parcel parcel) {
            return new SpliceInsertCommand(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpliceInsertCommand[] newArray(int i3) {
            return new SpliceInsertCommand[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public final long f76658b;

    /* JADX INFO: renamed from: c */
    public final boolean f76659c;

    /* JADX INFO: renamed from: d */
    public final boolean f76660d;

    /* JADX INFO: renamed from: f */
    public final boolean f76661f;

    /* JADX INFO: renamed from: g */
    public final boolean f76662g;

    /* JADX INFO: renamed from: h */
    public final long f76663h;

    /* JADX INFO: renamed from: i */
    public final long f76664i;

    /* JADX INFO: renamed from: j */
    public final List f76665j;

    /* JADX INFO: renamed from: k */
    public final boolean f76666k;

    /* JADX INFO: renamed from: l */
    public final long f76667l;

    /* JADX INFO: renamed from: m */
    public final int f76668m;

    /* JADX INFO: renamed from: n */
    public final int f76669n;

    /* JADX INFO: renamed from: o */
    public final int f76670o;

    public static final class ComponentSplice {

        /* JADX INFO: renamed from: a */
        public final int f76671a;

        /* JADX INFO: renamed from: b */
        public final long f76672b;

        /* JADX INFO: renamed from: c */
        public final long f76673c;

        private ComponentSplice(int i3, long j3, long j4) {
            this.f76671a = i3;
            this.f76672b = j3;
            this.f76673c = j4;
        }

        /* JADX INFO: renamed from: a */
        public static ComponentSplice m70379a(Parcel parcel) {
            return new ComponentSplice(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        /* JADX INFO: renamed from: b */
        public void m70380b(Parcel parcel) {
            parcel.writeInt(this.f76671a);
            parcel.writeLong(this.f76672b);
            parcel.writeLong(this.f76673c);
        }
    }

    private SpliceInsertCommand(long j3, boolean z2, boolean z3, boolean z4, boolean z5, long j4, long j5, List list, boolean z6, long j6, int i3, int i4, int i5) {
        this.f76658b = j3;
        this.f76659c = z2;
        this.f76660d = z3;
        this.f76661f = z4;
        this.f76662g = z5;
        this.f76663h = j4;
        this.f76664i = j5;
        this.f76665j = Collections.unmodifiableList(list);
        this.f76666k = z6;
        this.f76667l = j6;
        this.f76668m = i3;
        this.f76669n = i4;
        this.f76670o = i5;
    }

    private SpliceInsertCommand(Parcel parcel) {
        this.f76658b = parcel.readLong();
        this.f76659c = parcel.readByte() == 1;
        this.f76660d = parcel.readByte() == 1;
        this.f76661f = parcel.readByte() == 1;
        this.f76662g = parcel.readByte() == 1;
        this.f76663h = parcel.readLong();
        this.f76664i = parcel.readLong();
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add(ComponentSplice.m70379a(parcel));
        }
        this.f76665j = Collections.unmodifiableList(arrayList);
        this.f76666k = parcel.readByte() == 1;
        this.f76667l = parcel.readLong();
        this.f76668m = parcel.readInt();
        this.f76669n = parcel.readInt();
        this.f76670o = parcel.readInt();
    }

    /* JADX INFO: renamed from: a */
    static SpliceInsertCommand m70376a(ParsableByteArray parsableByteArray, long j3, TimestampAdjuster timestampAdjuster) {
        List list;
        boolean z2;
        boolean z3;
        long j4;
        boolean z4;
        long j5;
        int iM73846N;
        int iM73840H;
        int iM73840H2;
        boolean z5;
        boolean z6;
        long jM73842J;
        long jM73842J2 = parsableByteArray.m73842J();
        boolean z7 = (parsableByteArray.m73840H() & 128) != 0;
        List listEmptyList = Collections.emptyList();
        if (z7) {
            list = listEmptyList;
            z2 = false;
            z3 = false;
            j4 = C16907C.TIME_UNSET;
            z4 = false;
            j5 = C16907C.TIME_UNSET;
            iM73846N = 0;
            iM73840H = 0;
            iM73840H2 = 0;
            z5 = false;
        } else {
            int iM73840H3 = parsableByteArray.m73840H();
            boolean z8 = (iM73840H3 & 128) != 0;
            boolean z9 = (iM73840H3 & 64) != 0;
            boolean z10 = (iM73840H3 & 32) != 0;
            boolean z11 = (iM73840H3 & 16) != 0;
            long jM70397b = (!z9 || z11) ? C16907C.TIME_UNSET : TimeSignalCommand.m70397b(parsableByteArray, j3);
            if (!z9) {
                int iM73840H4 = parsableByteArray.m73840H();
                ArrayList arrayList = new ArrayList(iM73840H4);
                for (int i3 = 0; i3 < iM73840H4; i3++) {
                    int iM73840H5 = parsableByteArray.m73840H();
                    long jM70397b2 = !z11 ? TimeSignalCommand.m70397b(parsableByteArray, j3) : C16907C.TIME_UNSET;
                    arrayList.add(new ComponentSplice(iM73840H5, jM70397b2, timestampAdjuster.m73941b(jM70397b2)));
                }
                listEmptyList = arrayList;
            }
            if (z10) {
                long jM73840H = parsableByteArray.m73840H();
                boolean z12 = (128 & jM73840H) != 0;
                jM73842J = ((((jM73840H & 1) << 32) | parsableByteArray.m73842J()) * 1000) / 90;
                z6 = z12;
            } else {
                z6 = false;
                jM73842J = C16907C.TIME_UNSET;
            }
            iM73846N = parsableByteArray.m73846N();
            z5 = z9;
            iM73840H = parsableByteArray.m73840H();
            iM73840H2 = parsableByteArray.m73840H();
            list = listEmptyList;
            long j6 = jM70397b;
            z4 = z6;
            j5 = jM73842J;
            z3 = z11;
            z2 = z8;
            j4 = j6;
        }
        return new SpliceInsertCommand(jM73842J2, z7, z2, z5, z3, j4, timestampAdjuster.m73941b(j4), list, z4, j5, iM73846N, iM73840H, iM73840H2);
    }

    @Override // com.google.android.exoplayer2.metadata.scte35.SpliceCommand
    public String toString() {
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f76663h + ", programSplicePlaybackPositionUs= " + this.f76664i + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f76658b);
        parcel.writeByte(this.f76659c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76660d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76661f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76662g ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f76663h);
        parcel.writeLong(this.f76664i);
        int size = this.f76665j.size();
        parcel.writeInt(size);
        for (int i4 = 0; i4 < size; i4++) {
            ((ComponentSplice) this.f76665j.get(i4)).m70380b(parcel);
        }
        parcel.writeByte(this.f76666k ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f76667l);
        parcel.writeInt(this.f76668m);
        parcel.writeInt(this.f76669n);
        parcel.writeInt(this.f76670o);
    }
}
