package androidx.core.app;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
class NotificationCompatJellybean {

    /* JADX INFO: renamed from: a */
    private static final Object f35312a = new Object();

    /* JADX INFO: renamed from: b */
    private static final Object f35313b = new Object();

    /* JADX INFO: renamed from: a */
    private static RemoteInput m26760a(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("allowedDataTypes");
        HashSet hashSet = new HashSet();
        if (stringArrayList != null) {
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next());
            }
        }
        return new RemoteInput(bundle.getString("resultKey"), bundle.getCharSequence("label"), bundle.getCharSequenceArray("choices"), bundle.getBoolean("allowFreeFormInput"), 0, bundle.getBundle("extras"), hashSet);
    }

    /* JADX INFO: renamed from: b */
    private static RemoteInput[] m26761b(Bundle[] bundleArr) {
        if (bundleArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[bundleArr.length];
        for (int i3 = 0; i3 < bundleArr.length; i3++) {
            remoteInputArr[i3] = m26760a(bundleArr[i3]);
        }
        return remoteInputArr;
    }

    /* JADX INFO: renamed from: c */
    static NotificationCompat.Action m26762c(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("extras");
        return new NotificationCompat.Action(bundle.getInt("icon"), bundle.getCharSequence("title"), (PendingIntent) bundle.getParcelable("actionIntent"), bundle.getBundle("extras"), m26761b(m26763d(bundle, "remoteInputs")), m26761b(m26763d(bundle, "dataOnlyRemoteInputs")), bundle2 != null ? bundle2.getBoolean("android.support.allowGeneratedReplies", false) : false, bundle.getInt("semanticAction"), bundle.getBoolean("showsUserInterface"), false, false);
    }

    /* JADX INFO: renamed from: d */
    private static Bundle[] m26763d(Bundle bundle, String str) {
        Parcelable[] parcelableArray = bundle.getParcelableArray(str);
        if ((parcelableArray instanceof Bundle[]) || parcelableArray == null) {
            return (Bundle[]) parcelableArray;
        }
        Bundle[] bundleArr = (Bundle[]) Arrays.copyOf(parcelableArray, parcelableArray.length, Bundle[].class);
        bundle.putParcelableArray(str, bundleArr);
        return bundleArr;
    }

    /* JADX INFO: renamed from: e */
    static Bundle m26764e(NotificationCompat.Action action) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatM26503e = action.m26503e();
        bundle.putInt("icon", iconCompatM26503e != null ? iconCompatM26503e.m27228n() : 0);
        bundle.putCharSequence("title", action.m26507i());
        bundle.putParcelable("actionIntent", action.m26499a());
        Bundle bundle2 = action.m26501c() != null ? new Bundle(action.m26501c()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", action.m26500b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", m26766g(action.m26504f()));
        bundle.putBoolean("showsUserInterface", action.m26506h());
        bundle.putInt("semanticAction", action.m26505g());
        return bundle;
    }

    /* JADX INFO: renamed from: f */
    private static Bundle m26765f(RemoteInput remoteInput) {
        Bundle bundle = new Bundle();
        bundle.putString("resultKey", remoteInput.m26846i());
        bundle.putCharSequence("label", remoteInput.m26845h());
        bundle.putCharSequenceArray("choices", remoteInput.m26842e());
        bundle.putBoolean("allowFreeFormInput", remoteInput.m26840c());
        bundle.putBundle("extras", remoteInput.m26844g());
        Set setM26841d = remoteInput.m26841d();
        if (setM26841d != null && !setM26841d.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(setM26841d.size());
            Iterator it = setM26841d.iterator();
            while (it.hasNext()) {
                arrayList.add((String) it.next());
            }
            bundle.putStringArrayList("allowedDataTypes", arrayList);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: g */
    private static Bundle[] m26766g(RemoteInput[] remoteInputArr) {
        if (remoteInputArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[remoteInputArr.length];
        for (int i3 = 0; i3 < remoteInputArr.length; i3++) {
            bundleArr[i3] = m26765f(remoteInputArr[i3]);
        }
        return bundleArr;
    }
}
