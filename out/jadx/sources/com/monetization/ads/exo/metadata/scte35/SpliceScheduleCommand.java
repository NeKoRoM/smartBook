package com.monetization.ads.exo.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.yandex.mobile.ads.impl.ca1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new C17639a();

    /* JADX INFO: renamed from: b */
    public final List<C17641c> f127594b;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.scte35.SpliceScheduleCommand$a */
    final class C17639a implements Parcelable.Creator<SpliceScheduleCommand> {
        C17639a() {
        }

        @Override // android.os.Parcelable.Creator
        public final SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final SpliceScheduleCommand[] newArray(int i3) {
            return new SpliceScheduleCommand[i3];
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.scte35.SpliceScheduleCommand$b */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C17640b {

        /* JADX INFO: renamed from: a */
        public final int f127595a;

        /* JADX INFO: renamed from: b */
        public final long f127596b;

        private C17640b(int i3, long j3) {
            this.f127595a = i3;
            this.f127596b = j3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static C17640b m116270a(Parcel parcel) {
            return new C17640b(parcel.readInt(), parcel.readLong());
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.scte35.SpliceScheduleCommand$c */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C17641c {

        /* JADX INFO: renamed from: a */
        public final long f127597a;

        /* JADX INFO: renamed from: b */
        public final boolean f127598b;

        /* JADX INFO: renamed from: c */
        public final boolean f127599c;

        /* JADX INFO: renamed from: d */
        public final boolean f127600d;

        /* JADX INFO: renamed from: e */
        public final long f127601e;

        /* JADX INFO: renamed from: f */
        public final List<C17640b> f127602f;

        /* JADX INFO: renamed from: g */
        public final boolean f127603g;

        /* JADX INFO: renamed from: h */
        public final long f127604h;

        /* JADX INFO: renamed from: i */
        public final int f127605i;

        /* JADX INFO: renamed from: j */
        public final int f127606j;

        /* JADX INFO: renamed from: k */
        public final int f127607k;

        private C17641c(long j3, boolean z2, boolean z3, boolean z4, ArrayList arrayList, long j4, boolean z5, long j5, int i3, int i4, int i5) {
            this.f127597a = j3;
            this.f127598b = z2;
            this.f127599c = z3;
            this.f127600d = z4;
            this.f127602f = Collections.unmodifiableList(arrayList);
            this.f127601e = j4;
            this.f127603g = z5;
            this.f127604h = j5;
            this.f127605i = i3;
            this.f127606j = i4;
            this.f127607k = i5;
        }

        private C17641c(Parcel parcel) {
            this.f127597a = parcel.readLong();
            this.f127598b = parcel.readByte() == 1;
            this.f127599c = parcel.readByte() == 1;
            this.f127600d = parcel.readByte() == 1;
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 < i3; i4++) {
                arrayList.add(C17640b.m116270a(parcel));
            }
            this.f127602f = Collections.unmodifiableList(arrayList);
            this.f127601e = parcel.readLong();
            this.f127603g = parcel.readByte() == 1;
            this.f127604h = parcel.readLong();
            this.f127605i = parcel.readInt();
            this.f127606j = parcel.readInt();
            this.f127607k = parcel.readInt();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static C17641c m116272a(Parcel parcel) {
            return new C17641c(parcel);
        }
    }

    private SpliceScheduleCommand(Parcel parcel) {
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add(C17641c.m116272a(parcel));
        }
        this.f127594b = Collections.unmodifiableList(arrayList);
    }

    private SpliceScheduleCommand(ArrayList arrayList) {
        this.f127594b = Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: a */
    static SpliceScheduleCommand m116269a(ca1 ca1Var) {
        int i3;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        long j3;
        boolean z4;
        long j4;
        int iM134788z;
        int iM134782t;
        int iM134782t2;
        boolean z5;
        boolean z6;
        long jM134784v;
        int iM134782t3 = ca1Var.m134782t();
        ArrayList arrayList2 = new ArrayList(iM134782t3);
        int i4 = 0;
        while (i4 < iM134782t3) {
            long jM134784v2 = ca1Var.m134784v();
            boolean z7 = (ca1Var.m134782t() & 128) != 0;
            ArrayList arrayList3 = new ArrayList();
            if (z7) {
                i3 = iM134782t3;
                arrayList = arrayList3;
                z2 = false;
                z3 = false;
                j3 = C16907C.TIME_UNSET;
                z4 = false;
                j4 = C16907C.TIME_UNSET;
                iM134788z = 0;
                iM134782t = 0;
                iM134782t2 = 0;
            } else {
                int iM134782t4 = ca1Var.m134782t();
                boolean z8 = (iM134782t4 & 128) != 0;
                boolean z9 = (iM134782t4 & 64) != 0;
                boolean z10 = (iM134782t4 & 32) != 0;
                long jM134784v3 = z9 ? ca1Var.m134784v() : C16907C.TIME_UNSET;
                if (z9) {
                    i3 = iM134782t3;
                    z3 = z8;
                    z5 = z9;
                } else {
                    int iM134782t5 = ca1Var.m134782t();
                    ArrayList arrayList4 = new ArrayList(iM134782t5);
                    int i5 = 0;
                    while (i5 < iM134782t5) {
                        arrayList4.add(new C17640b(ca1Var.m134782t(), ca1Var.m134784v()));
                        i5++;
                        z8 = z8;
                        z9 = z9;
                        iM134782t3 = iM134782t3;
                        iM134782t5 = iM134782t5;
                    }
                    i3 = iM134782t3;
                    z3 = z8;
                    z5 = z9;
                    arrayList3 = arrayList4;
                }
                if (z10) {
                    long jM134782t = ca1Var.m134782t();
                    z6 = (jM134782t & 128) != 0;
                    jM134784v = ((((jM134782t & 1) << 32) | ca1Var.m134784v()) * 1000) / 90;
                } else {
                    z6 = false;
                    jM134784v = C16907C.TIME_UNSET;
                }
                iM134788z = ca1Var.m134788z();
                arrayList = arrayList3;
                z4 = z6;
                j3 = jM134784v3;
                j4 = jM134784v;
                iM134782t = ca1Var.m134782t();
                iM134782t2 = ca1Var.m134782t();
                z2 = z5;
            }
            arrayList2.add(new C17641c(jM134784v2, z7, z3, z2, arrayList, j3, z4, j4, iM134788z, iM134782t, iM134782t2));
            i4++;
            iM134782t3 = i3;
        }
        return new SpliceScheduleCommand(arrayList2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int size = this.f127594b.size();
        parcel.writeInt(size);
        for (int i4 = 0; i4 < size; i4++) {
            C17641c c17641c = this.f127594b.get(i4);
            parcel.writeLong(c17641c.f127597a);
            parcel.writeByte(c17641c.f127598b ? (byte) 1 : (byte) 0);
            parcel.writeByte(c17641c.f127599c ? (byte) 1 : (byte) 0);
            parcel.writeByte(c17641c.f127600d ? (byte) 1 : (byte) 0);
            int size2 = c17641c.f127602f.size();
            parcel.writeInt(size2);
            for (int i5 = 0; i5 < size2; i5++) {
                C17640b c17640b = c17641c.f127602f.get(i5);
                parcel.writeInt(c17640b.f127595a);
                parcel.writeLong(c17640b.f127596b);
            }
            parcel.writeLong(c17641c.f127601e);
            parcel.writeByte(c17641c.f127603g ? (byte) 1 : (byte) 0);
            parcel.writeLong(c17641c.f127604h);
            parcel.writeInt(c17641c.f127605i);
            parcel.writeInt(c17641c.f127606j);
            parcel.writeInt(c17641c.f127607k);
        }
    }
}
