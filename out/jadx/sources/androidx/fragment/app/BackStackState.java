package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"BanParcelableUsage"})
class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new Parcelable.Creator<BackStackState>() { // from class: androidx.fragment.app.BackStackState.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackState createFromParcel(Parcel parcel) {
            return new BackStackState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackStackState[] newArray(int i3) {
            return new BackStackState[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    final List f37624b;

    /* JADX INFO: renamed from: c */
    final List f37625c;

    BackStackState(Parcel parcel) {
        this.f37624b = parcel.createStringArrayList();
        this.f37625c = parcel.createTypedArrayList(BackStackRecordState.CREATOR);
    }

    BackStackState(List list, List list2) {
        this.f37624b = list;
        this.f37625c = list2;
    }

    /* JADX INFO: renamed from: a */
    List m30775a(FragmentManager fragmentManager, Map map) {
        HashMap map2 = new HashMap(this.f37624b.size());
        for (String str : this.f37624b) {
            Fragment fragment = (Fragment) map.get(str);
            if (fragment != null) {
                map2.put(fragment.mWho, fragment);
            } else {
                Bundle bundleM31101B = fragmentManager.m30940A0().m31101B(str, null);
                if (bundleM31101B != null) {
                    ClassLoader classLoader = fragmentManager.m30946C0().m30869f().getClassLoader();
                    Fragment fragmentM31074a = ((FragmentState) bundleM31101B.getParcelable("state")).m31074a(fragmentManager.m31040z0(), classLoader);
                    fragmentM31074a.mSavedFragmentState = bundleM31101B;
                    if (bundleM31101B.getBundle("savedInstanceState") == null) {
                        fragmentM31074a.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
                    }
                    Bundle bundle = bundleM31101B.getBundle("arguments");
                    if (bundle != null) {
                        bundle.setClassLoader(classLoader);
                    }
                    fragmentM31074a.setArguments(bundle);
                    map2.put(fragmentM31074a.mWho, fragmentM31074a);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f37625c.iterator();
        while (it.hasNext()) {
            arrayList.add(((BackStackRecordState) it.next()).m30772c(fragmentManager, map2));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeStringList(this.f37624b);
        parcel.writeTypedList(this.f37625c);
    }
}
