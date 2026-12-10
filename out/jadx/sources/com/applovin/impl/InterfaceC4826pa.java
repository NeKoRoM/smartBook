package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.pa */
/* JADX INFO: loaded from: classes13.dex */
public interface InterfaceC4826pa extends InterfaceC4425h5 {

    /* JADX INFO: renamed from: com.applovin.impl.pa$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class a extends c {
        public a(IOException iOException, C4535k5 c4535k5) {
            super("Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted", iOException, c4535k5, 2007, 1);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.pa$b */
    /* JADX INFO: loaded from: classes12.dex */
    public interface b extends InterfaceC4425h5.a {
        @Override // com.applovin.impl.InterfaceC4425h5.a
        /* JADX INFO: renamed from: a */
        InterfaceC4826pa mo46791a();
    }

    /* JADX INFO: renamed from: com.applovin.impl.pa$c */
    /* JADX INFO: loaded from: classes12.dex */
    public static class c extends C4462i5 {

        /* JADX INFO: renamed from: b */
        public final C4535k5 f57358b;

        /* JADX INFO: renamed from: c */
        public final int f57359c;

        public c(C4535k5 c4535k5, int i3, int i4) {
            super(m50657a(i3, i4));
            this.f57358b = c4535k5;
            this.f57359c = i4;
        }

        public c(IOException iOException, C4535k5 c4535k5, int i3, int i4) {
            super(iOException, m50657a(i3, i4));
            this.f57358b = c4535k5;
            this.f57359c = i4;
        }

        public c(String str, C4535k5 c4535k5, int i3, int i4) {
            super(str, m50657a(i3, i4));
            this.f57358b = c4535k5;
            this.f57359c = i4;
        }

        public c(String str, IOException iOException, C4535k5 c4535k5, int i3, int i4) {
            super(str, iOException, m50657a(i3, i4));
            this.f57358b = c4535k5;
            this.f57359c = i4;
        }

        /* JADX INFO: renamed from: a */
        private static int m50657a(int i3, int i4) {
            if (i3 == 2000 && i4 == 1) {
                return 2001;
            }
            return i3;
        }

        /* JADX INFO: renamed from: a */
        public static c m50658a(IOException iOException, C4535k5 c4535k5, int i3) {
            int i4;
            String message = iOException.getMessage();
            if (iOException instanceof SocketTimeoutException) {
                i4 = 2002;
            } else if (iOException instanceof InterruptedIOException) {
                i4 = 1004;
            } else {
                i4 = (message == null || !Ascii.toLowerCase(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
            }
            return i4 == 2007 ? new a(iOException, c4535k5) : new c(iOException, c4535k5, i4, i3);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.pa$d */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class d extends c {

        /* JADX INFO: renamed from: d */
        public final String f57360d;

        public d(String str, C4535k5 c4535k5) {
            super("Invalid content type: " + str, c4535k5, 2003, 1);
            this.f57360d = str;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.pa$e */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class e extends c {

        /* JADX INFO: renamed from: d */
        public final int f57361d;

        /* JADX INFO: renamed from: f */
        public final String f57362f;

        /* JADX INFO: renamed from: g */
        public final Map f57363g;

        /* JADX INFO: renamed from: h */
        public final byte[] f57364h;

        public e(int i3, String str, IOException iOException, Map map, C4535k5 c4535k5, byte[] bArr) {
            super("Response code: " + i3, iOException, c4535k5, 2004, 1);
            this.f57361d = i3;
            this.f57362f = str;
            this.f57363g = map;
            this.f57364h = bArr;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.pa$f */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class f {

        /* JADX INFO: renamed from: a */
        private final Map f57365a = new HashMap();

        /* JADX INFO: renamed from: b */
        private Map f57366b;

        /* JADX INFO: renamed from: a */
        public synchronized Map m50659a() {
            try {
                if (this.f57366b == null) {
                    this.f57366b = Collections.unmodifiableMap(new HashMap(this.f57365a));
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.f57366b;
        }
    }
}
