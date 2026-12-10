package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.p504lifecycle.Lifecycle;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
@SuppressLint({"BanParcelableUsage"})
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new Parcelable.Creator<BackStackRecordState>() { // from class: androidx.fragment.app.BackStackRecordState.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState[] newArray(int i3) {
            return new BackStackRecordState[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    final int[] f37610b;

    /* JADX INFO: renamed from: c */
    final ArrayList f37611c;

    /* JADX INFO: renamed from: d */
    final int[] f37612d;

    /* JADX INFO: renamed from: f */
    final int[] f37613f;

    /* JADX INFO: renamed from: g */
    final int f37614g;

    /* JADX INFO: renamed from: h */
    final String f37615h;

    /* JADX INFO: renamed from: i */
    final int f37616i;

    /* JADX INFO: renamed from: j */
    final int f37617j;

    /* JADX INFO: renamed from: k */
    final CharSequence f37618k;

    /* JADX INFO: renamed from: l */
    final int f37619l;

    /* JADX INFO: renamed from: m */
    final CharSequence f37620m;

    /* JADX INFO: renamed from: n */
    final ArrayList f37621n;

    /* JADX INFO: renamed from: o */
    final ArrayList f37622o;

    /* JADX INFO: renamed from: p */
    final boolean f37623p;

    BackStackRecordState(Parcel parcel) {
        this.f37610b = parcel.createIntArray();
        this.f37611c = parcel.createStringArrayList();
        this.f37612d = parcel.createIntArray();
        this.f37613f = parcel.createIntArray();
        this.f37614g = parcel.readInt();
        this.f37615h = parcel.readString();
        this.f37616i = parcel.readInt();
        this.f37617j = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f37618k = (CharSequence) creator.createFromParcel(parcel);
        this.f37619l = parcel.readInt();
        this.f37620m = (CharSequence) creator.createFromParcel(parcel);
        this.f37621n = parcel.createStringArrayList();
        this.f37622o = parcel.createStringArrayList();
        this.f37623p = parcel.readInt() != 0;
    }

    BackStackRecordState(BackStackRecord backStackRecord) {
        int size = backStackRecord.f37860c.size();
        this.f37610b = new int[size * 6];
        if (!backStackRecord.f37866i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f37611c = new ArrayList(size);
        this.f37612d = new int[size];
        this.f37613f = new int[size];
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            FragmentTransaction.C2330Op c2330Op = (FragmentTransaction.C2330Op) backStackRecord.f37860c.get(i4);
            int i5 = i3 + 1;
            this.f37610b[i3] = c2330Op.f37877a;
            ArrayList arrayList = this.f37611c;
            Fragment fragment = c2330Op.f37878b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f37610b;
            iArr[i5] = c2330Op.f37879c ? 1 : 0;
            iArr[i3 + 2] = c2330Op.f37880d;
            iArr[i3 + 3] = c2330Op.f37881e;
            int i6 = i3 + 5;
            iArr[i3 + 4] = c2330Op.f37882f;
            i3 += 6;
            iArr[i6] = c2330Op.f37883g;
            this.f37612d[i4] = c2330Op.f37884h.ordinal();
            this.f37613f[i4] = c2330Op.f37885i.ordinal();
        }
        this.f37614g = backStackRecord.f37865h;
        this.f37615h = backStackRecord.f37868k;
        this.f37616i = backStackRecord.f37608v;
        this.f37617j = backStackRecord.f37869l;
        this.f37618k = backStackRecord.f37870m;
        this.f37619l = backStackRecord.f37871n;
        this.f37620m = backStackRecord.f37872o;
        this.f37621n = backStackRecord.f37873p;
        this.f37622o = backStackRecord.f37874q;
        this.f37623p = backStackRecord.f37875r;
    }

    /* JADX INFO: renamed from: a */
    private void m30770a(BackStackRecord backStackRecord) {
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z2 = true;
            if (i3 >= this.f37610b.length) {
                backStackRecord.f37865h = this.f37614g;
                backStackRecord.f37868k = this.f37615h;
                backStackRecord.f37866i = true;
                backStackRecord.f37869l = this.f37617j;
                backStackRecord.f37870m = this.f37618k;
                backStackRecord.f37871n = this.f37619l;
                backStackRecord.f37872o = this.f37620m;
                backStackRecord.f37873p = this.f37621n;
                backStackRecord.f37874q = this.f37622o;
                backStackRecord.f37875r = this.f37623p;
                return;
            }
            FragmentTransaction.C2330Op c2330Op = new FragmentTransaction.C2330Op();
            int i5 = i3 + 1;
            c2330Op.f37877a = this.f37610b[i3];
            if (FragmentManager.m30899P0(2)) {
                Log.v("FragmentManager", "Instantiate " + backStackRecord + " op #" + i4 + " base fragment #" + this.f37610b[i5]);
            }
            c2330Op.f37884h = Lifecycle.State.values()[this.f37612d[i4]];
            c2330Op.f37885i = Lifecycle.State.values()[this.f37613f[i4]];
            int[] iArr = this.f37610b;
            int i6 = i3 + 2;
            if (iArr[i5] == 0) {
                z2 = false;
            }
            c2330Op.f37879c = z2;
            int i7 = iArr[i6];
            c2330Op.f37880d = i7;
            int i8 = iArr[i3 + 3];
            c2330Op.f37881e = i8;
            int i9 = i3 + 5;
            int i10 = iArr[i3 + 4];
            c2330Op.f37882f = i10;
            i3 += 6;
            int i11 = iArr[i9];
            c2330Op.f37883g = i11;
            backStackRecord.f37861d = i7;
            backStackRecord.f37862e = i8;
            backStackRecord.f37863f = i10;
            backStackRecord.f37864g = i11;
            backStackRecord.m31136f(c2330Op);
            i4++;
        }
    }

    /* JADX INFO: renamed from: b */
    public BackStackRecord m30771b(FragmentManager fragmentManager) {
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        m30770a(backStackRecord);
        backStackRecord.f37608v = this.f37616i;
        for (int i3 = 0; i3 < this.f37611c.size(); i3++) {
            String str = (String) this.f37611c.get(i3);
            if (str != null) {
                ((FragmentTransaction.C2330Op) backStackRecord.f37860c.get(i3)).f37878b = fragmentManager.m31008j0(str);
            }
        }
        backStackRecord.m30768y(1);
        return backStackRecord;
    }

    /* JADX INFO: renamed from: c */
    public BackStackRecord m30772c(FragmentManager fragmentManager, Map map) {
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        m30770a(backStackRecord);
        for (int i3 = 0; i3 < this.f37611c.size(); i3++) {
            String str = (String) this.f37611c.get(i3);
            if (str != null) {
                Fragment fragment = (Fragment) map.get(str);
                if (fragment == null) {
                    throw new IllegalStateException("Restoring FragmentTransaction " + this.f37615h + " failed due to missing saved state for Fragment (" + str + ")");
                }
                ((FragmentTransaction.C2330Op) backStackRecord.f37860c.get(i3)).f37878b = fragment;
            }
        }
        return backStackRecord;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeIntArray(this.f37610b);
        parcel.writeStringList(this.f37611c);
        parcel.writeIntArray(this.f37612d);
        parcel.writeIntArray(this.f37613f);
        parcel.writeInt(this.f37614g);
        parcel.writeString(this.f37615h);
        parcel.writeInt(this.f37616i);
        parcel.writeInt(this.f37617j);
        TextUtils.writeToParcel(this.f37618k, parcel, 0);
        parcel.writeInt(this.f37619l);
        TextUtils.writeToParcel(this.f37620m, parcel, 0);
        parcel.writeStringList(this.f37621n);
        parcel.writeStringList(this.f37622o);
        parcel.writeInt(this.f37623p ? 1 : 0);
    }
}
