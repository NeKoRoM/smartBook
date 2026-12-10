package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: loaded from: classes2.dex */
final class LogWriter extends Writer {

    /* JADX INFO: renamed from: b */
    private final String f37953b;

    /* JADX INFO: renamed from: c */
    private StringBuilder f37954c = new StringBuilder(128);

    LogWriter(String str) {
        this.f37953b = str;
    }

    /* JADX INFO: renamed from: a */
    private void m31189a() {
        if (this.f37954c.length() > 0) {
            Log.d(this.f37953b, this.f37954c.toString());
            StringBuilder sb = this.f37954c;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m31189a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m31189a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i3, int i4) {
        for (int i5 = 0; i5 < i4; i5++) {
            char c3 = cArr[i3 + i5];
            if (c3 == '\n') {
                m31189a();
            } else {
                this.f37954c.append(c3);
            }
        }
    }
}
