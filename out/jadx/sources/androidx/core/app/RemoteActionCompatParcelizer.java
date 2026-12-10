package androidx.core.app;

import android.app.PendingIntent;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f35357a = (IconCompat) versionedParcel.m41253v(remoteActionCompat.f35357a, 1);
        remoteActionCompat.f35358b = versionedParcel.m41243l(remoteActionCompat.f35358b, 2);
        remoteActionCompat.f35359c = versionedParcel.m41243l(remoteActionCompat.f35359c, 3);
        remoteActionCompat.f35360d = (PendingIntent) versionedParcel.m41249r(remoteActionCompat.f35360d, 4);
        remoteActionCompat.f35361e = versionedParcel.m41239h(remoteActionCompat.f35361e, 5);
        remoteActionCompat.f35362f = versionedParcel.m41239h(remoteActionCompat.f35362f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.mo41255x(false, false);
        versionedParcel.m41234M(remoteActionCompat.f35357a, 1);
        versionedParcel.m41225D(remoteActionCompat.f35358b, 2);
        versionedParcel.m41225D(remoteActionCompat.f35359c, 3);
        versionedParcel.m41229H(remoteActionCompat.f35360d, 4);
        versionedParcel.m41257z(remoteActionCompat.f35361e, 5);
        versionedParcel.m41257z(remoteActionCompat.f35362f, 6);
    }
}
