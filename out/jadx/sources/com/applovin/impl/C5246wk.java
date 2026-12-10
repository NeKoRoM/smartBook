package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.wk */
/* JADX INFO: loaded from: classes10.dex */
public final class C5246wk extends AbstractC5098sk {
    public static final Parcelable.Creator<C5246wk> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final List f60092a;

    /* JADX INFO: renamed from: com.applovin.impl.wk$a */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5246wk createFromParcel(Parcel parcel) {
            return new C5246wk(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5246wk[] newArray(int i3) {
            return new C5246wk[i3];
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.wk$b */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f60093a;

        /* JADX INFO: renamed from: b */
        public final long f60094b;

        private b(int i3, long j3) {
            this.f60093a = i3;
            this.f60094b = j3;
        }

        /* synthetic */ b(int i3, long j3, a aVar) {
            this(i3, j3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static b m53521b(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m53522c(Parcel parcel) {
            parcel.writeInt(this.f60093a);
            parcel.writeLong(this.f60094b);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.wk$c */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final long f60095a;

        /* JADX INFO: renamed from: b */
        public final boolean f60096b;

        /* JADX INFO: renamed from: c */
        public final boolean f60097c;

        /* JADX INFO: renamed from: d */
        public final boolean f60098d;

        /* JADX INFO: renamed from: e */
        public final long f60099e;

        /* JADX INFO: renamed from: f */
        public final List f60100f;

        /* JADX INFO: renamed from: g */
        public final boolean f60101g;

        /* JADX INFO: renamed from: h */
        public final long f60102h;

        /* JADX INFO: renamed from: i */
        public final int f60103i;

        /* JADX INFO: renamed from: j */
        public final int f60104j;

        /* JADX INFO: renamed from: k */
        public final int f60105k;

        private c(long j3, boolean z2, boolean z3, boolean z4, List list, long j4, boolean z5, long j5, int i3, int i4, int i5) {
            this.f60095a = j3;
            this.f60096b = z2;
            this.f60097c = z3;
            this.f60098d = z4;
            this.f60100f = Collections.unmodifiableList(list);
            this.f60099e = j4;
            this.f60101g = z5;
            this.f60102h = j5;
            this.f60103i = i3;
            this.f60104j = i4;
            this.f60105k = i5;
        }

        private c(Parcel parcel) {
            this.f60095a = parcel.readLong();
            this.f60096b = parcel.readByte() == 1;
            this.f60097c = parcel.readByte() == 1;
            this.f60098d = parcel.readByte() == 1;
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 < i3; i4++) {
                arrayList.add(b.m53521b(parcel));
            }
            this.f60100f = Collections.unmodifiableList(arrayList);
            this.f60099e = parcel.readLong();
            this.f60101g = parcel.readByte() == 1;
            this.f60102h = parcel.readLong();
            this.f60103i = parcel.readInt();
            this.f60104j = parcel.readInt();
            this.f60105k = parcel.readInt();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static c m53526b(Parcel parcel) {
            return new c(parcel);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static c m53527b(C4177ah c4177ah) {
            ArrayList arrayList;
            boolean z2;
            long j3;
            boolean z3;
            long j4;
            int i3;
            int i4;
            int iM46111w;
            boolean z4;
            boolean z5;
            long jM46113y;
            long jM46113y2 = c4177ah.m46113y();
            boolean z6 = (c4177ah.m46111w() & 128) != 0;
            ArrayList arrayList2 = new ArrayList();
            if (z6) {
                arrayList = arrayList2;
                z2 = false;
                j3 = C16907C.TIME_UNSET;
                z3 = false;
                j4 = C16907C.TIME_UNSET;
                i3 = 0;
                i4 = 0;
                iM46111w = 0;
                z4 = false;
            } else {
                int iM46111w2 = c4177ah.m46111w();
                boolean z7 = (iM46111w2 & 128) != 0;
                boolean z8 = (iM46111w2 & 64) != 0;
                boolean z9 = (iM46111w2 & 32) != 0;
                long jM46113y3 = z8 ? c4177ah.m46113y() : C16907C.TIME_UNSET;
                if (!z8) {
                    int iM46111w3 = c4177ah.m46111w();
                    ArrayList arrayList3 = new ArrayList(iM46111w3);
                    for (int i5 = 0; i5 < iM46111w3; i5++) {
                        arrayList3.add(new b(c4177ah.m46111w(), c4177ah.m46113y(), null));
                    }
                    arrayList2 = arrayList3;
                }
                if (z9) {
                    long jM46111w = c4177ah.m46111w();
                    boolean z10 = (128 & jM46111w) != 0;
                    jM46113y = ((((jM46111w & 1) << 32) | c4177ah.m46113y()) * 1000) / 90;
                    z5 = z10;
                } else {
                    z5 = false;
                    jM46113y = C16907C.TIME_UNSET;
                }
                int iM46074C = c4177ah.m46074C();
                int iM46111w4 = c4177ah.m46111w();
                z4 = z8;
                iM46111w = c4177ah.m46111w();
                j4 = jM46113y;
                arrayList = arrayList2;
                long j5 = jM46113y3;
                i3 = iM46074C;
                i4 = iM46111w4;
                j3 = j5;
                boolean z11 = z7;
                z3 = z5;
                z2 = z11;
            }
            return new c(jM46113y2, z6, z2, z4, arrayList, j3, z3, j4, i3, i4, iM46111w);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m53528c(Parcel parcel) {
            parcel.writeLong(this.f60095a);
            parcel.writeByte(this.f60096b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f60097c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f60098d ? (byte) 1 : (byte) 0);
            int size = this.f60100f.size();
            parcel.writeInt(size);
            for (int i3 = 0; i3 < size; i3++) {
                ((b) this.f60100f.get(i3)).m53522c(parcel);
            }
            parcel.writeLong(this.f60099e);
            parcel.writeByte(this.f60101g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f60102h);
            parcel.writeInt(this.f60103i);
            parcel.writeInt(this.f60104j);
            parcel.writeInt(this.f60105k);
        }
    }

    private C5246wk(Parcel parcel) {
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add(c.m53526b(parcel));
        }
        this.f60092a = Collections.unmodifiableList(arrayList);
    }

    /* synthetic */ C5246wk(Parcel parcel, a aVar) {
        this(parcel);
    }

    private C5246wk(List list) {
        this.f60092a = Collections.unmodifiableList(list);
    }

    /* JADX INFO: renamed from: a */
    static C5246wk m53516a(C4177ah c4177ah) {
        int iM46111w = c4177ah.m46111w();
        ArrayList arrayList = new ArrayList(iM46111w);
        for (int i3 = 0; i3 < iM46111w; i3++) {
            arrayList.add(c.m53527b(c4177ah));
        }
        return new C5246wk(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        int size = this.f60092a.size();
        parcel.writeInt(size);
        for (int i4 = 0; i4 < size; i4++) {
            ((c) this.f60092a.get(i4)).m53528c(parcel);
        }
    }
}
