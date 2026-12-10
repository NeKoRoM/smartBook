package com.monetization.ads.exo.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.yandex.mobile.ads.impl.ca1;
import com.yandex.mobile.ads.impl.jy1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new C17636a();

    /* JADX INFO: renamed from: b */
    public final long f127578b;

    /* JADX INFO: renamed from: c */
    public final boolean f127579c;

    /* JADX INFO: renamed from: d */
    public final boolean f127580d;

    /* JADX INFO: renamed from: e */
    public final boolean f127581e;

    /* JADX INFO: renamed from: f */
    public final boolean f127582f;

    /* JADX INFO: renamed from: g */
    public final long f127583g;

    /* JADX INFO: renamed from: h */
    public final long f127584h;

    /* JADX INFO: renamed from: i */
    public final List<C17637b> f127585i;

    /* JADX INFO: renamed from: j */
    public final boolean f127586j;

    /* JADX INFO: renamed from: k */
    public final long f127587k;

    /* JADX INFO: renamed from: l */
    public final int f127588l;

    /* JADX INFO: renamed from: m */
    public final int f127589m;

    /* JADX INFO: renamed from: n */
    public final int f127590n;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.scte35.SpliceInsertCommand$a */
    /* JADX INFO: loaded from: classes7.dex */
    final class C17636a implements Parcelable.Creator<SpliceInsertCommand> {
        C17636a() {
        }

        @Override // android.os.Parcelable.Creator
        public final SpliceInsertCommand createFromParcel(Parcel parcel) {
            return new SpliceInsertCommand(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final SpliceInsertCommand[] newArray(int i3) {
            return new SpliceInsertCommand[i3];
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.scte35.SpliceInsertCommand$b */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C17637b {

        /* JADX INFO: renamed from: a */
        public final int f127591a;

        /* JADX INFO: renamed from: b */
        public final long f127592b;

        /* JADX INFO: renamed from: c */
        public final long f127593c;

        private C17637b(int i3, long j3, long j4) {
            this.f127591a = i3;
            this.f127592b = j3;
            this.f127593c = j4;
        }

        /* JADX INFO: renamed from: a */
        public static C17637b m116268a(Parcel parcel) {
            return new C17637b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }
    }

    private SpliceInsertCommand(long j3, boolean z2, boolean z3, boolean z4, boolean z5, long j4, long j5, List<C17637b> list, boolean z6, long j6, int i3, int i4, int i5) {
        this.f127578b = j3;
        this.f127579c = z2;
        this.f127580d = z3;
        this.f127581e = z4;
        this.f127582f = z5;
        this.f127583g = j4;
        this.f127584h = j5;
        this.f127585i = Collections.unmodifiableList(list);
        this.f127586j = z6;
        this.f127587k = j6;
        this.f127588l = i3;
        this.f127589m = i4;
        this.f127590n = i5;
    }

    private SpliceInsertCommand(Parcel parcel) {
        this.f127578b = parcel.readLong();
        this.f127579c = parcel.readByte() == 1;
        this.f127580d = parcel.readByte() == 1;
        this.f127581e = parcel.readByte() == 1;
        this.f127582f = parcel.readByte() == 1;
        this.f127583g = parcel.readLong();
        this.f127584h = parcel.readLong();
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add(C17637b.m116268a(parcel));
        }
        this.f127585i = Collections.unmodifiableList(arrayList);
        this.f127586j = parcel.readByte() == 1;
        this.f127587k = parcel.readLong();
        this.f127588l = parcel.readInt();
        this.f127589m = parcel.readInt();
        this.f127590n = parcel.readInt();
    }

    /* JADX INFO: renamed from: a */
    static SpliceInsertCommand m116267a(ca1 ca1Var, long j3, jy1 jy1Var) {
        List list;
        int iM134788z;
        boolean z2;
        boolean z3;
        long j4;
        boolean z4;
        long j5;
        boolean z5;
        int iM134782t;
        int iM134782t2;
        boolean z6;
        long jM134784v;
        ca1 ca1Var2 = ca1Var;
        long jM134784v2 = ca1Var.m134784v();
        boolean z7 = (ca1Var.m134782t() & 128) != 0;
        List listEmptyList = Collections.emptyList();
        if (z7) {
            list = listEmptyList;
            iM134788z = 0;
            z2 = false;
            z3 = false;
            j4 = C16907C.TIME_UNSET;
            z4 = false;
            j5 = C16907C.TIME_UNSET;
            z5 = false;
            iM134782t = 0;
            iM134782t2 = 0;
        } else {
            int iM134782t3 = ca1Var.m134782t();
            boolean z8 = (iM134782t3 & 128) != 0;
            boolean z9 = (iM134782t3 & 64) != 0;
            boolean z10 = (iM134782t3 & 32) != 0;
            boolean z11 = (iM134782t3 & 16) != 0;
            long jM116274a = (!z9 || z11) ? C16907C.TIME_UNSET : TimeSignalCommand.m116274a(j3, ca1Var2);
            if (!z9) {
                int iM134782t4 = ca1Var.m134782t();
                ArrayList arrayList = new ArrayList(iM134782t4);
                int i3 = 0;
                while (i3 < iM134782t4) {
                    int iM134782t5 = ca1Var.m134782t();
                    long jM116274a2 = !z11 ? TimeSignalCommand.m116274a(j3, ca1Var2) : C16907C.TIME_UNSET;
                    arrayList.add(new C17637b(iM134782t5, jM116274a2, jy1Var.m137878b(jM116274a2)));
                    i3++;
                    ca1Var2 = ca1Var;
                }
                listEmptyList = arrayList;
            }
            if (z10) {
                long jM134782t = ca1Var.m134782t();
                boolean z12 = (128 & jM134782t) != 0;
                jM134784v = ((((jM134782t & 1) << 32) | ca1Var.m134784v()) * 1000) / 90;
                z6 = z12;
            } else {
                z6 = false;
                jM134784v = C16907C.TIME_UNSET;
            }
            iM134788z = ca1Var.m134788z();
            iM134782t = ca1Var.m134782t();
            iM134782t2 = ca1Var.m134782t();
            list = listEmptyList;
            z5 = z9;
            long j6 = jM116274a;
            z4 = z6;
            j5 = jM134784v;
            z3 = z11;
            z2 = z8;
            j4 = j6;
        }
        return new SpliceInsertCommand(jM134784v2, z7, z2, z5, z3, j4, jy1Var.m137878b(j4), list, z4, j5, iM134788z, iM134782t, iM134782t2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f127578b);
        parcel.writeByte(this.f127579c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f127580d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f127581e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f127582f ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f127583g);
        parcel.writeLong(this.f127584h);
        int size = this.f127585i.size();
        parcel.writeInt(size);
        for (int i4 = 0; i4 < size; i4++) {
            C17637b c17637b = this.f127585i.get(i4);
            parcel.writeInt(c17637b.f127591a);
            parcel.writeLong(c17637b.f127592b);
            parcel.writeLong(c17637b.f127593c);
        }
        parcel.writeByte(this.f127586j ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f127587k);
        parcel.writeInt(this.f127588l);
        parcel.writeInt(this.f127589m);
        parcel.writeInt(this.f127590n);
    }
}
