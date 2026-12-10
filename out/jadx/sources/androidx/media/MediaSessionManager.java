package androidx.media;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class MediaSessionManager {

    /* JADX INFO: renamed from: a */
    static final boolean f38741a = Log.isLoggable("MediaSessionManager", 3);

    /* JADX INFO: renamed from: b */
    private static final Object f38742b = new Object();

    interface MediaSessionManagerImpl {
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class RemoteUserInfo {

        /* JADX INFO: renamed from: a */
        RemoteUserInfoImpl f38743a;

        public RemoteUserInfo(android.media.session.MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            String strM31701a = MediaSessionManagerImplApi28.RemoteUserInfoImplApi28.m31701a(remoteUserInfo);
            if (strM31701a == null) {
                throw new NullPointerException("package shouldn't be null");
            }
            if (TextUtils.isEmpty(strM31701a)) {
                throw new IllegalArgumentException("packageName should be nonempty");
            }
            this.f38743a = new MediaSessionManagerImplApi28.RemoteUserInfoImplApi28(remoteUserInfo);
        }

        public RemoteUserInfo(String str, int i3, int i4) {
            if (str == null) {
                throw new NullPointerException("package shouldn't be null");
            }
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("packageName should be nonempty");
            }
            if (Build.VERSION.SDK_INT >= 28) {
                this.f38743a = new MediaSessionManagerImplApi28.RemoteUserInfoImplApi28(str, i3, i4);
            } else {
                this.f38743a = new MediaSessionManagerImplBase.RemoteUserInfoImplBase(str, i3, i4);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof RemoteUserInfo) {
                return this.f38743a.equals(((RemoteUserInfo) obj).f38743a);
            }
            return false;
        }

        public int hashCode() {
            return this.f38743a.hashCode();
        }
    }

    interface RemoteUserInfoImpl {
    }
}
