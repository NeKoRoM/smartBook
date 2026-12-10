package com.group_ib.sdk;

import android.app.backup.BackupManager;
import android.support.v4.media.session.PlaybackStateCompat;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* JADX INFO: renamed from: com.group_ib.sdk.r0 */
/* JADX INFO: loaded from: classes13.dex */
public final class C12587r0 implements InterfaceC12576o1 {

    /* JADX INFO: renamed from: b */
    public final MobileSdkService f94409b;

    /* JADX INFO: renamed from: c */
    public final File f94410c;

    /* JADX INFO: renamed from: d */
    public boolean f94411d = false;

    /* JADX INFO: renamed from: f */
    public boolean f94412f = false;

    /* JADX INFO: renamed from: g */
    public String f94413g = null;

    public C12587r0(MobileSdkService mobileSdkService) {
        this.f94409b = mobileSdkService;
        this.f94410c = new File(mobileSdkService.getFilesDir() + File.separator + "com.group_ib.sdk.cloud");
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88987a() {
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    @Override // com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88988a(int i3) {
        String str;
        if (i3 == 1 || this.f94412f) {
            return;
        }
        String str2 = null;
        if (!this.f94411d) {
            try {
                if (this.f94410c.exists() && this.f94410c.isFile()) {
                    long length = this.f94410c.length();
                    if (length == 0 || length > PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        str = null;
                    } else {
                        byte[] bArr = new byte[(int) length];
                        FileInputStream fileInputStream = new FileInputStream(this.f94410c);
                        try {
                            fileInputStream.read(bArr);
                            str = new String(bArr, C16907C.ASCII_NAME);
                            try {
                                fileInputStream.close();
                            } catch (Exception e3) {
                                e = e3;
                                C12572n1.m89095i("CloudIdProvider", "Failed to read cloud id", e);
                            }
                        } catch (Throwable th) {
                            fileInputStream.close();
                            throw th;
                        }
                    }
                } else {
                    str = null;
                }
            } catch (Exception e4) {
                e = e4;
                str = null;
            }
            this.f94413g = str;
            this.f94411d = true;
            if (str != null) {
                C12572n1.m89100n("CloudIdProvider", "Current cloud id: " + this.f94413g);
            }
        }
        if (this.f94413g == null) {
            MobileSdkService mobileSdkService = this.f94409b;
            String str3 = "cfids" + C12610x.f94479a;
            C12603v0 c12603v0 = mobileSdkService.f94152n;
            if (c12603v0 != null) {
                synchronized (c12603v0) {
                    str2 = (String) c12603v0.f94469b.get(str3);
                }
            }
            this.f94413g = str2;
            if (str2 != null) {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f94410c, false);
                    try {
                        fileOutputStream.write(str2.getBytes(C16907C.ASCII_NAME), 0, str2.length());
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        fileOutputStream.close();
                        throw th2;
                    }
                } catch (Exception e5) {
                    C12572n1.m89095i("CloudIdProvider", "failed to store cloud id", e5);
                }
                C12572n1.m89100n("CloudIdProvider", "New cloud id: " + this.f94413g);
            }
        }
        if (this.f94413g != null) {
            new BackupManager(this.f94409b).dataChanged();
            this.f94409b.f94138L = this.f94413g;
            this.f94412f = true;
        }
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    public final void run() {
    }
}
