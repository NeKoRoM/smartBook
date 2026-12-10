package androidx.versionedparcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"BanParcelableUsage"})
@RestrictTo
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new Parcelable.Creator<ParcelImpl>() { // from class: androidx.versionedparcelable.ParcelImpl.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelImpl createFromParcel(Parcel parcel) {
            return new ParcelImpl(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelImpl[] newArray(int i3) {
            return new ParcelImpl[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private final VersionedParcelable f48048b;

    protected ParcelImpl(Parcel parcel) {
        this.f48048b = new VersionedParcelParcel(parcel).m41252u();
    }

    public ParcelImpl(VersionedParcelable versionedParcelable) {
        this.f48048b = versionedParcelable;
    }

    /* JADX INFO: renamed from: c */
    public VersionedParcelable m41211c() {
        return this.f48048b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        new VersionedParcelParcel(parcel).m41233L(this.f48048b);
    }
}
