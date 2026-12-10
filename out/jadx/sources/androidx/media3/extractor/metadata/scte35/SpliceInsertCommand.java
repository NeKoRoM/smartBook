package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new Parcelable.Creator<SpliceInsertCommand>() { // from class: androidx.media3.extractor.metadata.scte35.SpliceInsertCommand.1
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
    public final long f44374b;

    /* JADX INFO: renamed from: c */
    public final boolean f44375c;

    /* JADX INFO: renamed from: d */
    public final boolean f44376d;

    /* JADX INFO: renamed from: f */
    public final boolean f44377f;

    /* JADX INFO: renamed from: g */
    public final boolean f44378g;

    /* JADX INFO: renamed from: h */
    public final long f44379h;

    /* JADX INFO: renamed from: i */
    public final long f44380i;

    /* JADX INFO: renamed from: j */
    public final List f44381j;

    /* JADX INFO: renamed from: k */
    public final boolean f44382k;

    /* JADX INFO: renamed from: l */
    public final long f44383l;

    /* JADX INFO: renamed from: m */
    public final int f44384m;

    /* JADX INFO: renamed from: n */
    public final int f44385n;

    /* JADX INFO: renamed from: o */
    public final int f44386o;

    public static final class ComponentSplice {

        /* JADX INFO: renamed from: a */
        public final int f44387a;

        /* JADX INFO: renamed from: b */
        public final long f44388b;

        /* JADX INFO: renamed from: c */
        public final long f44389c;

        private ComponentSplice(int i3, long j3, long j4) {
            this.f44387a = i3;
            this.f44388b = j3;
            this.f44389c = j4;
        }

        /* JADX INFO: renamed from: a */
        public static ComponentSplice m37557a(Parcel parcel) {
            return new ComponentSplice(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        /* JADX INFO: renamed from: b */
        public void m37558b(Parcel parcel) {
            parcel.writeInt(this.f44387a);
            parcel.writeLong(this.f44388b);
            parcel.writeLong(this.f44389c);
        }
    }

    private SpliceInsertCommand(long j3, boolean z2, boolean z3, boolean z4, boolean z5, long j4, long j5, List list, boolean z6, long j6, int i3, int i4, int i5) {
        this.f44374b = j3;
        this.f44375c = z2;
        this.f44376d = z3;
        this.f44377f = z4;
        this.f44378g = z5;
        this.f44379h = j4;
        this.f44380i = j5;
        this.f44381j = Collections.unmodifiableList(list);
        this.f44382k = z6;
        this.f44383l = j6;
        this.f44384m = i3;
        this.f44385n = i4;
        this.f44386o = i5;
    }

    private SpliceInsertCommand(Parcel parcel) {
        this.f44374b = parcel.readLong();
        this.f44375c = parcel.readByte() == 1;
        this.f44376d = parcel.readByte() == 1;
        this.f44377f = parcel.readByte() == 1;
        this.f44378g = parcel.readByte() == 1;
        this.f44379h = parcel.readLong();
        this.f44380i = parcel.readLong();
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add(ComponentSplice.m37557a(parcel));
        }
        this.f44381j = Collections.unmodifiableList(arrayList);
        this.f44382k = parcel.readByte() == 1;
        this.f44383l = parcel.readLong();
        this.f44384m = parcel.readInt();
        this.f44385n = parcel.readInt();
        this.f44386o = parcel.readInt();
    }

    /* JADX INFO: renamed from: a */
    static SpliceInsertCommand m37554a(ParsableByteArray parsableByteArray, long j3, TimestampAdjuster timestampAdjuster) {
        List list;
        boolean z2;
        boolean z3;
        long j4;
        boolean z4;
        long j5;
        int iM32845N;
        int iM32839H;
        int iM32839H2;
        boolean z5;
        boolean z6;
        long jM32841J;
        long jM32841J2 = parsableByteArray.m32841J();
        boolean z7 = (parsableByteArray.m32839H() & 128) != 0;
        List listEmptyList = Collections.emptyList();
        if (z7) {
            list = listEmptyList;
            z2 = false;
            z3 = false;
            j4 = C16907C.TIME_UNSET;
            z4 = false;
            j5 = C16907C.TIME_UNSET;
            iM32845N = 0;
            iM32839H = 0;
            iM32839H2 = 0;
            z5 = false;
        } else {
            int iM32839H3 = parsableByteArray.m32839H();
            boolean z8 = (iM32839H3 & 128) != 0;
            boolean z9 = (iM32839H3 & 64) != 0;
            boolean z10 = (iM32839H3 & 32) != 0;
            boolean z11 = (iM32839H3 & 16) != 0;
            long jM37575b = (!z9 || z11) ? C16907C.TIME_UNSET : TimeSignalCommand.m37575b(parsableByteArray, j3);
            if (!z9) {
                int iM32839H4 = parsableByteArray.m32839H();
                ArrayList arrayList = new ArrayList(iM32839H4);
                for (int i3 = 0; i3 < iM32839H4; i3++) {
                    int iM32839H5 = parsableByteArray.m32839H();
                    long jM37575b2 = !z11 ? TimeSignalCommand.m37575b(parsableByteArray, j3) : C16907C.TIME_UNSET;
                    arrayList.add(new ComponentSplice(iM32839H5, jM37575b2, timestampAdjuster.m32906b(jM37575b2)));
                }
                listEmptyList = arrayList;
            }
            if (z10) {
                long jM32839H = parsableByteArray.m32839H();
                boolean z12 = (128 & jM32839H) != 0;
                jM32841J = ((((jM32839H & 1) << 32) | parsableByteArray.m32841J()) * 1000) / 90;
                z6 = z12;
            } else {
                z6 = false;
                jM32841J = C16907C.TIME_UNSET;
            }
            iM32845N = parsableByteArray.m32845N();
            z5 = z9;
            iM32839H = parsableByteArray.m32839H();
            iM32839H2 = parsableByteArray.m32839H();
            list = listEmptyList;
            long j6 = jM37575b;
            z4 = z6;
            j5 = jM32841J;
            z3 = z11;
            z2 = z8;
            j4 = j6;
        }
        return new SpliceInsertCommand(jM32841J2, z7, z2, z5, z3, j4, timestampAdjuster.m32906b(j4), list, z4, j5, iM32845N, iM32839H, iM32839H2);
    }

    @Override // androidx.media3.extractor.metadata.scte35.SpliceCommand
    public String toString() {
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f44379h + ", programSplicePlaybackPositionUs= " + this.f44380i + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f44374b);
        parcel.writeByte(this.f44375c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f44376d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f44377f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f44378g ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f44379h);
        parcel.writeLong(this.f44380i);
        int size = this.f44381j.size();
        parcel.writeInt(size);
        for (int i4 = 0; i4 < size; i4++) {
            ((ComponentSplice) this.f44381j.get(i4)).m37558b(parcel);
        }
        parcel.writeByte(this.f44382k ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f44383l);
        parcel.writeInt(this.f44384m);
        parcel.writeInt(this.f44385n);
        parcel.writeInt(this.f44386o);
    }
}
