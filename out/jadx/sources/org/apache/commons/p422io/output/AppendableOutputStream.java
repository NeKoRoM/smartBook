package org.apache.commons.p422io.output;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.Appendable;

/* JADX INFO: loaded from: classes6.dex */
public class AppendableOutputStream<T extends Appendable> extends OutputStream {

    /* JADX INFO: renamed from: b */
    private final Appendable f185167b;

    @Override // java.io.OutputStream
    public void write(int i3) throws IOException {
        this.f185167b.append((char) i3);
    }
}
