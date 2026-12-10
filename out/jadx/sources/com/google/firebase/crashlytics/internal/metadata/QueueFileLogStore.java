package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
class QueueFileLogStore implements FileLogStore {

    /* JADX INFO: renamed from: d */
    private static final Charset f89368d = Charset.forName(C16907C.UTF8_NAME);

    /* JADX INFO: renamed from: a */
    private final File f89369a;

    /* JADX INFO: renamed from: b */
    private final int f89370b;

    /* JADX INFO: renamed from: c */
    private QueueFile f89371c;

    /* JADX INFO: loaded from: classes4.dex */
    private static class LogBytes {

        /* JADX INFO: renamed from: a */
        public final byte[] f89375a;

        /* JADX INFO: renamed from: b */
        public final int f89376b;

        LogBytes(byte[] bArr, int i3) {
            this.f89375a = bArr;
            this.f89376b = i3;
        }
    }

    QueueFileLogStore(File file, int i3) {
        this.f89369a = file;
        this.f89370b = i3;
    }

    /* JADX INFO: renamed from: f */
    private void m83104f(long j3, String str) {
        if (this.f89371c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            int i3 = this.f89370b / 4;
            if (str.length() > i3) {
                str = "..." + str.substring(str.length() - i3);
            }
            this.f89371c.m83096e(String.format(Locale.US, "%d %s%n", Long.valueOf(j3), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f89368d));
            while (!this.f89371c.m83100l() && this.f89371c.m83102x() > this.f89370b) {
                this.f89371c.m83101t();
            }
        } catch (IOException e3) {
            Logger.m82701f().m82705e("There was a problem writing to the Crashlytics log.", e3);
        }
    }

    /* JADX INFO: renamed from: g */
    private LogBytes m83105g() {
        if (!this.f89369a.exists()) {
            return null;
        }
        m83106h();
        QueueFile queueFile = this.f89371c;
        if (queueFile == null) {
            return null;
        }
        final int[] iArr = {0};
        final byte[] bArr = new byte[queueFile.m83102x()];
        try {
            this.f89371c.m83099j(new QueueFile.ElementReader() { // from class: com.google.firebase.crashlytics.internal.metadata.QueueFileLogStore.1
                @Override // com.google.firebase.crashlytics.internal.metadata.QueueFile.ElementReader
                /* JADX INFO: renamed from: a */
                public void mo83103a(InputStream inputStream, int i3) throws IOException {
                    try {
                        inputStream.read(bArr, iArr[0], i3);
                        int[] iArr2 = iArr;
                        iArr2[0] = iArr2[0] + i3;
                    } finally {
                        inputStream.close();
                    }
                }
            });
        } catch (IOException e3) {
            Logger.m82701f().m82705e("A problem occurred while reading the Crashlytics log file.", e3);
        }
        return new LogBytes(bArr, iArr[0]);
    }

    /* JADX INFO: renamed from: h */
    private void m83106h() {
        if (this.f89371c == null) {
            try {
                this.f89371c = new QueueFile(this.f89369a);
            } catch (IOException e3) {
                Logger.m82701f().m82705e("Could not open log file: " + this.f89369a, e3);
            }
        }
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
    /* JADX INFO: renamed from: a */
    public byte[] mo83041a() {
        LogBytes logBytesM83105g = m83105g();
        if (logBytesM83105g == null) {
            return null;
        }
        int i3 = logBytesM83105g.f89376b;
        byte[] bArr = new byte[i3];
        System.arraycopy(logBytesM83105g.f89375a, 0, bArr, 0, i3);
        return bArr;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
    /* JADX INFO: renamed from: b */
    public void mo83042b() {
        mo83044d();
        this.f89369a.delete();
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
    /* JADX INFO: renamed from: c */
    public void mo83043c(long j3, String str) {
        m83106h();
        m83104f(j3, str);
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
    /* JADX INFO: renamed from: d */
    public void mo83044d() {
        CommonUtils.m82757f(this.f89371c, "There was a problem closing the Crashlytics log file.");
        this.f89371c = null;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
    /* JADX INFO: renamed from: e */
    public String mo83045e() {
        byte[] bArrMo83041a = mo83041a();
        if (bArrMo83041a != null) {
            return new String(bArrMo83041a, f89368d);
        }
        return null;
    }
}
