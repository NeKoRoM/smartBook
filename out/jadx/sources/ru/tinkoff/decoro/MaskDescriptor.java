package ru.tinkoff.decoro;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.Arrays;
import ru.tinkoff.decoro.slots.Slot;

/* JADX INFO: loaded from: classes3.dex */
public class MaskDescriptor implements Serializable, Parcelable {
    public static final Parcelable.Creator<MaskDescriptor> CREATOR = new Parcelable.Creator<MaskDescriptor>() { // from class: ru.tinkoff.decoro.MaskDescriptor.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MaskDescriptor createFromParcel(Parcel parcel) {
            return new MaskDescriptor(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MaskDescriptor[] newArray(int i3) {
            return new MaskDescriptor[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private Slot[] f188017b;

    /* JADX INFO: renamed from: c */
    private String f188018c;

    /* JADX INFO: renamed from: d */
    private String f188019d;

    /* JADX INFO: renamed from: f */
    private boolean f188020f;

    /* JADX INFO: renamed from: g */
    private boolean f188021g;

    /* JADX INFO: renamed from: h */
    private boolean f188022h;

    protected MaskDescriptor(Parcel parcel) {
        this.f188020f = true;
        this.f188021g = false;
        this.f188022h = false;
        this.f188017b = (Slot[]) parcel.createTypedArray(Slot.CREATOR);
        this.f188018c = parcel.readString();
        this.f188019d = parcel.readString();
        this.f188020f = parcel.readByte() != 0;
        this.f188021g = parcel.readByte() != 0;
        this.f188022h = parcel.readByte() != 0;
    }

    /* JADX INFO: renamed from: j */
    private String m165898j() {
        StringBuilder sb = new StringBuilder(this.f188017b.length);
        for (Slot slot : this.f188017b) {
            char cM165965j = slot.m165965j();
            if (cM165965j == null) {
                cM165965j = '_';
            }
            sb.append(cM165965j);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public String m165899c() {
        return this.f188018c;
    }

    /* JADX INFO: renamed from: d */
    public Slot[] m165900d() {
        return this.f188017b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public boolean m165901e() {
        return this.f188021g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MaskDescriptor maskDescriptor = (MaskDescriptor) obj;
        if (this.f188020f != maskDescriptor.f188020f || this.f188021g != maskDescriptor.f188021g || this.f188022h != maskDescriptor.f188022h || !Arrays.equals(this.f188017b, maskDescriptor.f188017b)) {
            return false;
        }
        String str = this.f188018c;
        if (str == null ? maskDescriptor.f188018c != null : !str.equals(maskDescriptor.f188018c)) {
            return false;
        }
        String str2 = this.f188019d;
        String str3 = maskDescriptor.f188019d;
        if (str2 != null) {
            return str2.equals(str3);
        }
        return str3 == null;
    }

    /* JADX INFO: renamed from: f */
    public boolean m165902f() {
        return this.f188022h;
    }

    /* JADX INFO: renamed from: g */
    public boolean m165903g() {
        return this.f188020f;
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.f188017b) * 31;
        String str = this.f188018c;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f188019d;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f188020f ? 1 : 0)) * 31) + (this.f188021g ? 1 : 0)) * 31) + (this.f188022h ? 1 : 0);
    }

    /* JADX INFO: renamed from: i */
    public boolean m165904i() {
        return (this.f188017b == null && TextUtils.m165939a(this.f188018c)) ? false : true;
    }

    /* JADX INFO: renamed from: k */
    public void m165905k() {
        if (!m165904i()) {
            throw new IllegalStateException("Mask descriptor is malformed. Should have at least slots array or raw mask (string representation)");
        }
    }

    public String toString() {
        if (!TextUtils.m165939a(this.f188018c)) {
            return this.f188018c;
        }
        Slot[] slotArr = this.f188017b;
        return (slotArr == null || slotArr.length <= 0) ? "(empty)" : m165898j();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeTypedArray(this.f188017b, i3);
        parcel.writeString(this.f188018c);
        parcel.writeString(this.f188019d);
        parcel.writeByte(this.f188020f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f188021g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f188022h ? (byte) 1 : (byte) 0);
    }
}
