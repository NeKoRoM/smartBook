package androidx.core.util;

import android.util.Log;
import androidx.annotation.RestrictTo;
import java.io.Writer;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo
@Deprecated
public class LogWriter extends Writer {

    /* JADX INFO: renamed from: b */
    private final String f35857b;

    /* JADX INFO: renamed from: c */
    private StringBuilder f35858c;

    /* JADX INFO: renamed from: a */
    private void m27650a() {
        if (this.f35858c.length() > 0) {
            Log.d(this.f35857b, this.f35858c.toString());
            StringBuilder sb = this.f35858c;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m27650a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m27650a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i3, int i4) {
        for (int i5 = 0; i5 < i4; i5++) {
            char c3 = cArr[i3 + i5];
            if (c3 == '\n') {
                m27650a();
            } else {
                this.f35858c.append(c3);
            }
        }
    }
}
