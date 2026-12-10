package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new Parcelable.Creator<SpliceScheduleCommand>() { // from class: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpliceScheduleCommand[] newArray(int i3) {
            return new SpliceScheduleCommand[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public final List f76674b;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class ComponentSplice {

        /* JADX INFO: renamed from: a */
        public final int f76675a;

        /* JADX INFO: renamed from: b */
        public final long f76676b;

        private ComponentSplice(int i3, long j3) {
            this.f76675a = i3;
            this.f76676b = j3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static ComponentSplice m70388c(Parcel parcel) {
            return new ComponentSplice(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public void m70389d(Parcel parcel) {
            parcel.writeInt(this.f76675a);
            parcel.writeLong(this.f76676b);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Event {

        /* JADX INFO: renamed from: a */
        public final long f76677a;

        /* JADX INFO: renamed from: b */
        public final boolean f76678b;

        /* JADX INFO: renamed from: c */
        public final boolean f76679c;

        /* JADX INFO: renamed from: d */
        public final boolean f76680d;

        /* JADX INFO: renamed from: e */
        public final long f76681e;

        /* JADX INFO: renamed from: f */
        public final List f76682f;

        /* JADX INFO: renamed from: g */
        public final boolean f76683g;

        /* JADX INFO: renamed from: h */
        public final long f76684h;

        /* JADX INFO: renamed from: i */
        public final int f76685i;

        /* JADX INFO: renamed from: j */
        public final int f76686j;

        /* JADX INFO: renamed from: k */
        public final int f76687k;

        private Event(long j3, boolean z2, boolean z3, boolean z4, List list, long j4, boolean z5, long j5, int i3, int i4, int i5) {
            this.f76677a = j3;
            this.f76678b = z2;
            this.f76679c = z3;
            this.f76680d = z4;
            this.f76682f = Collections.unmodifiableList(list);
            this.f76681e = j4;
            this.f76683g = z5;
            this.f76684h = j5;
            this.f76685i = i3;
            this.f76686j = i4;
            this.f76687k = i5;
        }

        private Event(Parcel parcel) {
            this.f76677a = parcel.readLong();
            this.f76678b = parcel.readByte() == 1;
            this.f76679c = parcel.readByte() == 1;
            this.f76680d = parcel.readByte() == 1;
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 < i3; i4++) {
                arrayList.add(ComponentSplice.m70388c(parcel));
            }
            this.f76682f = Collections.unmodifiableList(arrayList);
            this.f76681e = parcel.readLong();
            this.f76683g = parcel.readByte() == 1;
            this.f76684h = parcel.readLong();
            this.f76685i = parcel.readInt();
            this.f76686j = parcel.readInt();
            this.f76687k = parcel.readInt();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static Event m70393d(Parcel parcel) {
            return new Event(parcel);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static Event m70394e(ParsableByteArray parsableByteArray) {
            ArrayList arrayList;
            boolean z2;
            long j3;
            boolean z3;
            long j4;
            int i3;
            int i4;
            int iM73840H;
            boolean z4;
            boolean z5;
            long jM73842J;
            long jM73842J2 = parsableByteArray.m73842J();
            boolean z6 = (parsableByteArray.m73840H() & 128) != 0;
            ArrayList arrayList2 = new ArrayList();
            if (z6) {
                arrayList = arrayList2;
                z2 = false;
                j3 = C16907C.TIME_UNSET;
                z3 = false;
                j4 = C16907C.TIME_UNSET;
                i3 = 0;
                i4 = 0;
                iM73840H = 0;
                z4 = false;
            } else {
                int iM73840H2 = parsableByteArray.m73840H();
                boolean z7 = (iM73840H2 & 128) != 0;
                boolean z8 = (iM73840H2 & 64) != 0;
                boolean z9 = (iM73840H2 & 32) != 0;
                long jM73842J3 = z8 ? parsableByteArray.m73842J() : C16907C.TIME_UNSET;
                if (!z8) {
                    int iM73840H3 = parsableByteArray.m73840H();
                    ArrayList arrayList3 = new ArrayList(iM73840H3);
                    for (int i5 = 0; i5 < iM73840H3; i5++) {
                        arrayList3.add(new ComponentSplice(parsableByteArray.m73840H(), parsableByteArray.m73842J()));
                    }
                    arrayList2 = arrayList3;
                }
                if (z9) {
                    long jM73840H = parsableByteArray.m73840H();
                    boolean z10 = (128 & jM73840H) != 0;
                    jM73842J = ((((jM73840H & 1) << 32) | parsableByteArray.m73842J()) * 1000) / 90;
                    z5 = z10;
                } else {
                    z5 = false;
                    jM73842J = C16907C.TIME_UNSET;
                }
                int iM73846N = parsableByteArray.m73846N();
                int iM73840H4 = parsableByteArray.m73840H();
                z4 = z8;
                iM73840H = parsableByteArray.m73840H();
                j4 = jM73842J;
                arrayList = arrayList2;
                long j5 = jM73842J3;
                i3 = iM73846N;
                i4 = iM73840H4;
                j3 = j5;
                boolean z11 = z7;
                z3 = z5;
                z2 = z11;
            }
            return new Event(jM73842J2, z6, z2, z4, arrayList, j3, z3, j4, i3, i4, iM73840H);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public void m70395f(Parcel parcel) {
            parcel.writeLong(this.f76677a);
            parcel.writeByte(this.f76678b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f76679c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f76680d ? (byte) 1 : (byte) 0);
            int size = this.f76682f.size();
            parcel.writeInt(size);
            for (int i3 = 0; i3 < size; i3++) {
                ((ComponentSplice) this.f76682f.get(i3)).m70389d(parcel);
            }
            parcel.writeLong(this.f76681e);
            parcel.writeByte(this.f76683g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f76684h);
            parcel.writeInt(this.f76685i);
            parcel.writeInt(this.f76686j);
            parcel.writeInt(this.f76687k);
        }
    }

    private SpliceScheduleCommand(Parcel parcel) {
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add(Event.m70393d(parcel));
        }
        this.f76674b = Collections.unmodifiableList(arrayList);
    }

    private SpliceScheduleCommand(List list) {
        this.f76674b = Collections.unmodifiableList(list);
    }

    /* JADX INFO: renamed from: a */
    static SpliceScheduleCommand m70383a(ParsableByteArray parsableByteArray) {
        int iM73840H = parsableByteArray.m73840H();
        ArrayList arrayList = new ArrayList(iM73840H);
        for (int i3 = 0; i3 < iM73840H; i3++) {
            arrayList.add(Event.m70394e(parsableByteArray));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        int size = this.f76674b.size();
        parcel.writeInt(size);
        for (int i4 = 0; i4 < size; i4++) {
            ((Event) this.f76674b.get(i4)).m70395f(parcel);
        }
    }
}
