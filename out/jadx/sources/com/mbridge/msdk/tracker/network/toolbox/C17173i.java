package com.mbridge.msdk.tracker.network.toolbox;

import com.mbridge.msdk.tracker.network.AbstractC17144ad;
import com.mbridge.msdk.tracker.network.C17145ae;
import com.mbridge.msdk.tracker.network.C17161q;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.toolbox.i */
/* JADX INFO: loaded from: classes2.dex */
final class C17173i {

    /* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.toolbox.i$a */
    /* JADX INFO: loaded from: classes11.dex */
    static class a {

        /* JADX INFO: renamed from: a */
        final String f125660a;

        /* JADX INFO: renamed from: b */
        final AbstractC17144ad f125661b;

        private a(String str, AbstractC17144ad abstractC17144ad) {
            this.f125660a = str;
            this.f125661b = abstractC17144ad;
        }
    }

    /* JADX INFO: renamed from: a */
    static byte[] m114751a(InputStream inputStream, int i3, C17167c c17167c, C17161q c17161q) throws Throwable {
        byte[] bArrM114734a;
        C17176l c17176l = new C17176l(c17167c, i3);
        if (c17161q != null) {
            c17161q.m114724f(0L);
        }
        try {
            bArrM114734a = c17167c.m114734a(1024);
            while (true) {
                try {
                    int i4 = inputStream.read(bArrM114734a);
                    if (i4 == -1) {
                        break;
                    }
                    c17176l.write(bArrM114734a, 0, i4);
                    if (c17161q != null) {
                        c17161q.m114724f(c17161q.m114723f() + ((long) i4));
                    }
                } catch (Throwable th) {
                    th = th;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                            C17145ae.m114659a("Error occurred when closing InputStream", new Object[0]);
                        }
                    }
                    c17167c.m114733a(bArrM114734a);
                    c17176l.close();
                    throw th;
                }
            }
            byte[] byteArray = c17176l.toByteArray();
            try {
                inputStream.close();
            } catch (IOException unused2) {
                C17145ae.m114659a("Error occurred when closing InputStream", new Object[0]);
            }
            c17167c.m114733a(bArrM114734a);
            c17176l.close();
            return byteArray;
        } catch (Throwable th2) {
            th = th2;
            bArrM114734a = null;
        }
    }
}
