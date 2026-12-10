package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new Parcelable.Creator<SpliceScheduleCommand>() { // from class: androidx.media3.extractor.metadata.scte35.SpliceScheduleCommand.1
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
    public final List f44390b;

    /* JADX INFO: loaded from: classes5.dex */
    public static final class ComponentSplice {

        /* JADX INFO: renamed from: a */
        public final int f44391a;

        /* JADX INFO: renamed from: b */
        public final long f44392b;

        private ComponentSplice(int i3, long j3) {
            this.f44391a = i3;
            this.f44392b = j3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static ComponentSplice m37566c(Parcel parcel) {
            return new ComponentSplice(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public void m37567d(Parcel parcel) {
            parcel.writeInt(this.f44391a);
            parcel.writeLong(this.f44392b);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Event {

        /* JADX INFO: renamed from: a */
        public final long f44393a;

        /* JADX INFO: renamed from: b */
        public final boolean f44394b;

        /* JADX INFO: renamed from: c */
        public final boolean f44395c;

        /* JADX INFO: renamed from: d */
        public final boolean f44396d;

        /* JADX INFO: renamed from: e */
        public final long f44397e;

        /* JADX INFO: renamed from: f */
        public final List f44398f;

        /* JADX INFO: renamed from: g */
        public final boolean f44399g;

        /* JADX INFO: renamed from: h */
        public final long f44400h;

        /* JADX INFO: renamed from: i */
        public final int f44401i;

        /* JADX INFO: renamed from: j */
        public final int f44402j;

        /* JADX INFO: renamed from: k */
        public final int f44403k;

        private Event(long j3, boolean z2, boolean z3, boolean z4, List list, long j4, boolean z5, long j5, int i3, int i4, int i5) {
            this.f44393a = j3;
            this.f44394b = z2;
            this.f44395c = z3;
            this.f44396d = z4;
            this.f44398f = Collections.unmodifiableList(list);
            this.f44397e = j4;
            this.f44399g = z5;
            this.f44400h = j5;
            this.f44401i = i3;
            this.f44402j = i4;
            this.f44403k = i5;
        }

        private Event(Parcel parcel) {
            this.f44393a = parcel.readLong();
            this.f44394b = parcel.readByte() == 1;
            this.f44395c = parcel.readByte() == 1;
            this.f44396d = parcel.readByte() == 1;
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 < i3; i4++) {
                arrayList.add(ComponentSplice.m37566c(parcel));
            }
            this.f44398f = Collections.unmodifiableList(arrayList);
            this.f44397e = parcel.readLong();
            this.f44399g = parcel.readByte() == 1;
            this.f44400h = parcel.readLong();
            this.f44401i = parcel.readInt();
            this.f44402j = parcel.readInt();
            this.f44403k = parcel.readInt();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static Event m37571d(Parcel parcel) {
            return new Event(parcel);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static Event m37572e(ParsableByteArray parsableByteArray) {
            ArrayList arrayList;
            boolean z2;
            long j3;
            boolean z3;
            long j4;
            int i3;
            int i4;
            int iM32839H;
            boolean z4;
            boolean z5;
            long jM32841J;
            long jM32841J2 = parsableByteArray.m32841J();
            boolean z6 = (parsableByteArray.m32839H() & 128) != 0;
            ArrayList arrayList2 = new ArrayList();
            if (z6) {
                arrayList = arrayList2;
                z2 = false;
                j3 = C16907C.TIME_UNSET;
                z3 = false;
                j4 = C16907C.TIME_UNSET;
                i3 = 0;
                i4 = 0;
                iM32839H = 0;
                z4 = false;
            } else {
                int iM32839H2 = parsableByteArray.m32839H();
                boolean z7 = (iM32839H2 & 128) != 0;
                boolean z8 = (iM32839H2 & 64) != 0;
                boolean z9 = (iM32839H2 & 32) != 0;
                long jM32841J3 = z8 ? parsableByteArray.m32841J() : C16907C.TIME_UNSET;
                if (!z8) {
                    int iM32839H3 = parsableByteArray.m32839H();
                    ArrayList arrayList3 = new ArrayList(iM32839H3);
                    for (int i5 = 0; i5 < iM32839H3; i5++) {
                        arrayList3.add(new ComponentSplice(parsableByteArray.m32839H(), parsableByteArray.m32841J()));
                    }
                    arrayList2 = arrayList3;
                }
                if (z9) {
                    long jM32839H = parsableByteArray.m32839H();
                    boolean z10 = (128 & jM32839H) != 0;
                    jM32841J = ((((jM32839H & 1) << 32) | parsableByteArray.m32841J()) * 1000) / 90;
                    z5 = z10;
                } else {
                    z5 = false;
                    jM32841J = C16907C.TIME_UNSET;
                }
                int iM32845N = parsableByteArray.m32845N();
                int iM32839H4 = parsableByteArray.m32839H();
                z4 = z8;
                iM32839H = parsableByteArray.m32839H();
                j4 = jM32841J;
                arrayList = arrayList2;
                long j5 = jM32841J3;
                i3 = iM32845N;
                i4 = iM32839H4;
                j3 = j5;
                boolean z11 = z7;
                z3 = z5;
                z2 = z11;
            }
            return new Event(jM32841J2, z6, z2, z4, arrayList, j3, z3, j4, i3, i4, iM32839H);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public void m37573f(Parcel parcel) {
            parcel.writeLong(this.f44393a);
            parcel.writeByte(this.f44394b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f44395c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f44396d ? (byte) 1 : (byte) 0);
            int size = this.f44398f.size();
            parcel.writeInt(size);
            for (int i3 = 0; i3 < size; i3++) {
                ((ComponentSplice) this.f44398f.get(i3)).m37567d(parcel);
            }
            parcel.writeLong(this.f44397e);
            parcel.writeByte(this.f44399g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f44400h);
            parcel.writeInt(this.f44401i);
            parcel.writeInt(this.f44402j);
            parcel.writeInt(this.f44403k);
        }
    }

    private SpliceScheduleCommand(Parcel parcel) {
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add(Event.m37571d(parcel));
        }
        this.f44390b = Collections.unmodifiableList(arrayList);
    }

    private SpliceScheduleCommand(List list) {
        this.f44390b = Collections.unmodifiableList(list);
    }

    /* JADX INFO: renamed from: a */
    static SpliceScheduleCommand m37561a(ParsableByteArray parsableByteArray) {
        int iM32839H = parsableByteArray.m32839H();
        ArrayList arrayList = new ArrayList(iM32839H);
        for (int i3 = 0; i3 < iM32839H; i3++) {
            arrayList.add(Event.m37572e(parsableByteArray));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        int size = this.f44390b.size();
        parcel.writeInt(size);
        for (int i4 = 0; i4 < size; i4++) {
            ((Event) this.f44390b.get(i4)).m37573f(parcel);
        }
    }
}
