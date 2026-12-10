package com.apm.insight.p034l;

import androidx.annotation.NonNull;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.apm.insight.l.e */
/* JADX INFO: loaded from: classes12.dex */
public class C3970e extends PrintWriter {

    /* JADX INFO: renamed from: a */
    private MessageDigest f52247a;

    /* JADX INFO: renamed from: b */
    private Charset f52248b;

    /* JADX INFO: renamed from: c */
    private a f52249c;

    /* JADX INFO: renamed from: com.apm.insight.l.e$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static class a {
        /* JADX INFO: renamed from: a */
        public boolean mo44688a(String str) {
            return true;
        }
    }

    public C3970e(@NonNull OutputStream outputStream, MessageDigest messageDigest, a aVar) {
        super(outputStream);
        this.f52248b = null;
        this.f52247a = messageDigest;
        this.f52249c = aVar;
        if (messageDigest != null) {
            this.f52248b = Charset.defaultCharset();
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(int i3) {
        super.write(i3);
        MessageDigest messageDigest = this.f52247a;
        if (messageDigest != null) {
            messageDigest.update((byte) i3);
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(@NonNull String str, int i3, int i4) {
        super.write(str, i3, i4);
        if (this.f52247a != null) {
            a aVar = this.f52249c;
            if (aVar == null || aVar.mo44688a(str)) {
                this.f52247a.update(this.f52248b.encode(CharBuffer.wrap(str, i3, i4 + i3)).array());
            }
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(@NonNull char[] cArr, int i3, int i4) {
        super.write(cArr, i3, i4);
        MessageDigest messageDigest = this.f52247a;
        if (messageDigest != null) {
            messageDigest.update(this.f52248b.encode(CharBuffer.wrap(cArr)).array());
        }
    }
}
