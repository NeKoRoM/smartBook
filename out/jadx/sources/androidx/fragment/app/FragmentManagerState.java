package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new Parcelable.Creator<FragmentManagerState>() { // from class: androidx.fragment.app.FragmentManagerState.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState[] newArray(int i3) {
            return new FragmentManagerState[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    ArrayList f37791b;

    /* JADX INFO: renamed from: c */
    ArrayList f37792c;

    /* JADX INFO: renamed from: d */
    BackStackRecordState[] f37793d;

    /* JADX INFO: renamed from: f */
    int f37794f;

    /* JADX INFO: renamed from: g */
    String f37795g;

    /* JADX INFO: renamed from: h */
    ArrayList f37796h;

    /* JADX INFO: renamed from: i */
    ArrayList f37797i;

    /* JADX INFO: renamed from: j */
    ArrayList f37798j;

    public FragmentManagerState() {
        this.f37795g = null;
        this.f37796h = new ArrayList();
        this.f37797i = new ArrayList();
    }

    public FragmentManagerState(Parcel parcel) {
        this.f37795g = null;
        this.f37796h = new ArrayList();
        this.f37797i = new ArrayList();
        this.f37791b = parcel.createStringArrayList();
        this.f37792c = parcel.createStringArrayList();
        this.f37793d = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
        this.f37794f = parcel.readInt();
        this.f37795g = parcel.readString();
        this.f37796h = parcel.createStringArrayList();
        this.f37797i = parcel.createTypedArrayList(BackStackState.CREATOR);
        this.f37798j = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeStringList(this.f37791b);
        parcel.writeStringList(this.f37792c);
        parcel.writeTypedArray(this.f37793d, i3);
        parcel.writeInt(this.f37794f);
        parcel.writeString(this.f37795g);
        parcel.writeStringList(this.f37796h);
        parcel.writeTypedList(this.f37797i);
        parcel.writeTypedList(this.f37798j);
    }
}
