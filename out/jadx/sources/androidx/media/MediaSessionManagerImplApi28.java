package androidx.media;

import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes12.dex */
@RequiresApi
class MediaSessionManagerImplApi28 extends MediaSessionManagerImplApi21 {

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    static final class RemoteUserInfoImplApi28 extends MediaSessionManagerImplBase.RemoteUserInfoImplBase {

        /* JADX INFO: renamed from: d */
        final android.media.session.MediaSessionManager.RemoteUserInfo f38744d;

        RemoteUserInfoImplApi28(android.media.session.MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            super(remoteUserInfo.getPackageName(), remoteUserInfo.getPid(), remoteUserInfo.getUid());
            this.f38744d = remoteUserInfo;
        }

        RemoteUserInfoImplApi28(String str, int i3, int i4) {
            super(str, i3, i4);
            this.f38744d = AbstractC2427a.m31710a(str, i3, i4);
        }

        /* JADX INFO: renamed from: a */
        static String m31701a(android.media.session.MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            return remoteUserInfo.getPackageName();
        }
    }
}
