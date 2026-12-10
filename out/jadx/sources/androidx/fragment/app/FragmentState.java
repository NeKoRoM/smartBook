package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.p504lifecycle.Lifecycle;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new Parcelable.Creator<FragmentState>() { // from class: androidx.fragment.app.FragmentState.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentState[] newArray(int i3) {
            return new FragmentState[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    final String f37812b;

    /* JADX INFO: renamed from: c */
    final String f37813c;

    /* JADX INFO: renamed from: d */
    final boolean f37814d;

    /* JADX INFO: renamed from: f */
    final int f37815f;

    /* JADX INFO: renamed from: g */
    final int f37816g;

    /* JADX INFO: renamed from: h */
    final String f37817h;

    /* JADX INFO: renamed from: i */
    final boolean f37818i;

    /* JADX INFO: renamed from: j */
    final boolean f37819j;

    /* JADX INFO: renamed from: k */
    final boolean f37820k;

    /* JADX INFO: renamed from: l */
    final boolean f37821l;

    /* JADX INFO: renamed from: m */
    final int f37822m;

    /* JADX INFO: renamed from: n */
    final String f37823n;

    /* JADX INFO: renamed from: o */
    final int f37824o;

    /* JADX INFO: renamed from: p */
    final boolean f37825p;

    FragmentState(Parcel parcel) {
        this.f37812b = parcel.readString();
        this.f37813c = parcel.readString();
        this.f37814d = parcel.readInt() != 0;
        this.f37815f = parcel.readInt();
        this.f37816g = parcel.readInt();
        this.f37817h = parcel.readString();
        this.f37818i = parcel.readInt() != 0;
        this.f37819j = parcel.readInt() != 0;
        this.f37820k = parcel.readInt() != 0;
        this.f37821l = parcel.readInt() != 0;
        this.f37822m = parcel.readInt();
        this.f37823n = parcel.readString();
        this.f37824o = parcel.readInt();
        this.f37825p = parcel.readInt() != 0;
    }

    FragmentState(Fragment fragment) {
        this.f37812b = fragment.getClass().getName();
        this.f37813c = fragment.mWho;
        this.f37814d = fragment.mFromLayout;
        this.f37815f = fragment.mFragmentId;
        this.f37816g = fragment.mContainerId;
        this.f37817h = fragment.mTag;
        this.f37818i = fragment.mRetainInstance;
        this.f37819j = fragment.mRemoving;
        this.f37820k = fragment.mDetached;
        this.f37821l = fragment.mHidden;
        this.f37822m = fragment.mMaxState.ordinal();
        this.f37823n = fragment.mTargetWho;
        this.f37824o = fragment.mTargetRequestCode;
        this.f37825p = fragment.mUserVisibleHint;
    }

    /* JADX INFO: renamed from: a */
    Fragment m31074a(FragmentFactory fragmentFactory, ClassLoader classLoader) {
        Fragment fragmentInstantiate = fragmentFactory.instantiate(classLoader, this.f37812b);
        fragmentInstantiate.mWho = this.f37813c;
        fragmentInstantiate.mFromLayout = this.f37814d;
        fragmentInstantiate.mRestored = true;
        fragmentInstantiate.mFragmentId = this.f37815f;
        fragmentInstantiate.mContainerId = this.f37816g;
        fragmentInstantiate.mTag = this.f37817h;
        fragmentInstantiate.mRetainInstance = this.f37818i;
        fragmentInstantiate.mRemoving = this.f37819j;
        fragmentInstantiate.mDetached = this.f37820k;
        fragmentInstantiate.mHidden = this.f37821l;
        fragmentInstantiate.mMaxState = Lifecycle.State.values()[this.f37822m];
        fragmentInstantiate.mTargetWho = this.f37823n;
        fragmentInstantiate.mTargetRequestCode = this.f37824o;
        fragmentInstantiate.mUserVisibleHint = this.f37825p;
        return fragmentInstantiate;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f37812b);
        sb.append(" (");
        sb.append(this.f37813c);
        sb.append(")}:");
        if (this.f37814d) {
            sb.append(" fromLayout");
        }
        if (this.f37816g != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f37816g));
        }
        String str = this.f37817h;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f37817h);
        }
        if (this.f37818i) {
            sb.append(" retainInstance");
        }
        if (this.f37819j) {
            sb.append(" removing");
        }
        if (this.f37820k) {
            sb.append(" detached");
        }
        if (this.f37821l) {
            sb.append(" hidden");
        }
        if (this.f37823n != null) {
            sb.append(" targetWho=");
            sb.append(this.f37823n);
            sb.append(" targetRequestCode=");
            sb.append(this.f37824o);
        }
        if (this.f37825p) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f37812b);
        parcel.writeString(this.f37813c);
        parcel.writeInt(this.f37814d ? 1 : 0);
        parcel.writeInt(this.f37815f);
        parcel.writeInt(this.f37816g);
        parcel.writeString(this.f37817h);
        parcel.writeInt(this.f37818i ? 1 : 0);
        parcel.writeInt(this.f37819j ? 1 : 0);
        parcel.writeInt(this.f37820k ? 1 : 0);
        parcel.writeInt(this.f37821l ? 1 : 0);
        parcel.writeInt(this.f37822m);
        parcel.writeString(this.f37823n);
        parcel.writeInt(this.f37824o);
        parcel.writeInt(this.f37825p ? 1 : 0);
    }
}
