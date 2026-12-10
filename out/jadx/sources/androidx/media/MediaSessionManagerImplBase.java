package androidx.media;

import android.text.TextUtils;
import androidx.core.util.ObjectsCompat;

/* JADX INFO: loaded from: classes10.dex */
class MediaSessionManagerImplBase implements MediaSessionManager.MediaSessionManagerImpl {

    /* JADX INFO: renamed from: a */
    private static final boolean f38745a = MediaSessionManager.f38741a;

    /* JADX INFO: loaded from: classes4.dex */
    static class RemoteUserInfoImplBase implements MediaSessionManager.RemoteUserInfoImpl {

        /* JADX INFO: renamed from: a */
        private String f38746a;

        /* JADX INFO: renamed from: b */
        private int f38747b;

        /* JADX INFO: renamed from: c */
        private int f38748c;

        RemoteUserInfoImplBase(String str, int i3, int i4) {
            this.f38746a = str;
            this.f38747b = i3;
            this.f38748c = i4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RemoteUserInfoImplBase)) {
                return false;
            }
            RemoteUserInfoImplBase remoteUserInfoImplBase = (RemoteUserInfoImplBase) obj;
            if (this.f38747b < 0 || remoteUserInfoImplBase.f38747b < 0) {
                return TextUtils.equals(this.f38746a, remoteUserInfoImplBase.f38746a) && this.f38748c == remoteUserInfoImplBase.f38748c;
            }
            return TextUtils.equals(this.f38746a, remoteUserInfoImplBase.f38746a) && this.f38747b == remoteUserInfoImplBase.f38747b && this.f38748c == remoteUserInfoImplBase.f38748c;
        }

        public int hashCode() {
            return ObjectsCompat.m27655b(this.f38746a, Integer.valueOf(this.f38748c));
        }
    }
}
