package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.uk */
/* JADX INFO: loaded from: classes6.dex */
public final class C5172uk extends AbstractC5098sk {
    public static final Parcelable.Creator<C5172uk> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final long f59674a;

    /* JADX INFO: renamed from: b */
    public final boolean f59675b;

    /* JADX INFO: renamed from: c */
    public final boolean f59676c;

    /* JADX INFO: renamed from: d */
    public final boolean f59677d;

    /* JADX INFO: renamed from: f */
    public final boolean f59678f;

    /* JADX INFO: renamed from: g */
    public final long f59679g;

    /* JADX INFO: renamed from: h */
    public final long f59680h;

    /* JADX INFO: renamed from: i */
    public final List f59681i;

    /* JADX INFO: renamed from: j */
    public final boolean f59682j;

    /* JADX INFO: renamed from: k */
    public final long f59683k;

    /* JADX INFO: renamed from: l */
    public final int f59684l;

    /* JADX INFO: renamed from: m */
    public final int f59685m;

    /* JADX INFO: renamed from: n */
    public final int f59686n;

    /* JADX INFO: renamed from: com.applovin.impl.uk$a */
    /* JADX INFO: loaded from: classes8.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5172uk createFromParcel(Parcel parcel) {
            return new C5172uk(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5172uk[] newArray(int i3) {
            return new C5172uk[i3];
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.uk$b */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f59687a;

        /* JADX INFO: renamed from: b */
        public final long f59688b;

        /* JADX INFO: renamed from: c */
        public final long f59689c;

        private b(int i3, long j3, long j4) {
            this.f59687a = i3;
            this.f59688b = j3;
            this.f59689c = j4;
        }

        /* synthetic */ b(int i3, long j3, long j4, a aVar) {
            this(i3, j3, j4);
        }

        /* JADX INFO: renamed from: a */
        public static b m53010a(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        /* JADX INFO: renamed from: b */
        public void m53011b(Parcel parcel) {
            parcel.writeInt(this.f59687a);
            parcel.writeLong(this.f59688b);
            parcel.writeLong(this.f59689c);
        }
    }

    private C5172uk(long j3, boolean z2, boolean z3, boolean z4, boolean z5, long j4, long j5, List list, boolean z6, long j6, int i3, int i4, int i5) {
        this.f59674a = j3;
        this.f59675b = z2;
        this.f59676c = z3;
        this.f59677d = z4;
        this.f59678f = z5;
        this.f59679g = j4;
        this.f59680h = j5;
        this.f59681i = Collections.unmodifiableList(list);
        this.f59682j = z6;
        this.f59683k = j6;
        this.f59684l = i3;
        this.f59685m = i4;
        this.f59686n = i5;
    }

    private C5172uk(Parcel parcel) {
        this.f59674a = parcel.readLong();
        this.f59675b = parcel.readByte() == 1;
        this.f59676c = parcel.readByte() == 1;
        this.f59677d = parcel.readByte() == 1;
        this.f59678f = parcel.readByte() == 1;
        this.f59679g = parcel.readLong();
        this.f59680h = parcel.readLong();
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add(b.m53010a(parcel));
        }
        this.f59681i = Collections.unmodifiableList(arrayList);
        this.f59682j = parcel.readByte() == 1;
        this.f59683k = parcel.readLong();
        this.f59684l = parcel.readInt();
        this.f59685m = parcel.readInt();
        this.f59686n = parcel.readInt();
    }

    /* synthetic */ C5172uk(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX INFO: renamed from: a */
    static C5172uk m53007a(C4177ah c4177ah, long j3, C4444ho c4444ho) {
        List list;
        boolean z2;
        boolean z3;
        long j4;
        boolean z4;
        long j5;
        int iM46074C;
        int iM46111w;
        int iM46111w2;
        boolean z5;
        boolean z6;
        long jM46113y;
        long jM46113y2 = c4177ah.m46113y();
        boolean z7 = (c4177ah.m46111w() & 128) != 0;
        List listEmptyList = Collections.emptyList();
        if (z7) {
            list = listEmptyList;
            z2 = false;
            z3 = false;
            j4 = C16907C.TIME_UNSET;
            z4 = false;
            j5 = C16907C.TIME_UNSET;
            iM46074C = 0;
            iM46111w = 0;
            iM46111w2 = 0;
            z5 = false;
        } else {
            int iM46111w3 = c4177ah.m46111w();
            boolean z8 = (iM46111w3 & 128) != 0;
            boolean z9 = (iM46111w3 & 64) != 0;
            boolean z10 = (iM46111w3 & 32) != 0;
            boolean z11 = (iM46111w3 & 16) != 0;
            long jM47373a = (!z9 || z11) ? C16907C.TIME_UNSET : C4296do.m47373a(c4177ah, j3);
            if (!z9) {
                int iM46111w4 = c4177ah.m46111w();
                ArrayList arrayList = new ArrayList(iM46111w4);
                for (int i3 = 0; i3 < iM46111w4; i3++) {
                    int iM46111w5 = c4177ah.m46111w();
                    long jM47373a2 = !z11 ? C4296do.m47373a(c4177ah, j3) : C16907C.TIME_UNSET;
                    arrayList.add(new b(iM46111w5, jM47373a2, c4444ho.m48597b(jM47373a2), null));
                }
                listEmptyList = arrayList;
            }
            if (z10) {
                long jM46111w = c4177ah.m46111w();
                boolean z12 = (128 & jM46111w) != 0;
                jM46113y = ((((jM46111w & 1) << 32) | c4177ah.m46113y()) * 1000) / 90;
                z6 = z12;
            } else {
                z6 = false;
                jM46113y = C16907C.TIME_UNSET;
            }
            iM46074C = c4177ah.m46074C();
            z5 = z9;
            iM46111w = c4177ah.m46111w();
            iM46111w2 = c4177ah.m46111w();
            list = listEmptyList;
            long j6 = jM47373a;
            z4 = z6;
            j5 = jM46113y;
            z3 = z11;
            z2 = z8;
            j4 = j6;
        }
        return new C5172uk(jM46113y2, z7, z2, z5, z3, j4, c4444ho.m48597b(j4), list, z4, j5, iM46074C, iM46111w, iM46111w2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f59674a);
        parcel.writeByte(this.f59675b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f59676c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f59677d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f59678f ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f59679g);
        parcel.writeLong(this.f59680h);
        int size = this.f59681i.size();
        parcel.writeInt(size);
        for (int i4 = 0; i4 < size; i4++) {
            ((b) this.f59681i.get(i4)).m53011b(parcel);
        }
        parcel.writeByte(this.f59682j ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f59683k);
        parcel.writeInt(this.f59684l);
        parcel.writeInt(this.f59685m);
        parcel.writeInt(this.f59686n);
    }
}
