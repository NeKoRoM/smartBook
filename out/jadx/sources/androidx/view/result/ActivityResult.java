package androidx.view.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes13.dex */
@SuppressLint({"BanParcelableUsage"})
public final class ActivityResult implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityResult> CREATOR = new Parcelable.Creator<ActivityResult>() { // from class: androidx.activity.result.ActivityResult.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActivityResult createFromParcel(Parcel parcel) {
            return new ActivityResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActivityResult[] newArray(int i3) {
            return new ActivityResult[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private final int f1581b;

    /* JADX INFO: renamed from: c */
    private final Intent f1582c;

    public ActivityResult(int i3, Intent intent) {
        this.f1581b = i3;
        this.f1582c = intent;
    }

    ActivityResult(Parcel parcel) {
        this.f1581b = parcel.readInt();
        this.f1582c = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }

    /* JADX INFO: renamed from: e */
    public static String m408e(int i3) {
        if (i3 != -1) {
            return i3 != 0 ? String.valueOf(i3) : "RESULT_CANCELED";
        }
        return "RESULT_OK";
    }

    /* JADX INFO: renamed from: c */
    public Intent m409c() {
        return this.f1582c;
    }

    /* JADX INFO: renamed from: d */
    public int m410d() {
        return this.f1581b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + m408e(this.f1581b) + ", data=" + this.f1582c + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f1581b);
        parcel.writeInt(this.f1582c == null ? 0 : 1);
        Intent intent = this.f1582c;
        if (intent != null) {
            intent.writeToParcel(parcel, i3);
        }
    }
}
