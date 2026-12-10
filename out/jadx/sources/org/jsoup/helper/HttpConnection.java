package org.jsoup.helper;

import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.jsoup.Connection;

/* JADX INFO: loaded from: classes4.dex */
public class HttpConnection implements Connection {

    /* JADX INFO: renamed from: a */
    private static final Charset f186505a = Charset.forName("ISO-8859-1");

    /* JADX INFO: loaded from: classes13.dex */
    private static abstract class Base<T extends Connection.Base<T>> implements Connection.Base<T> {

        /* JADX INFO: renamed from: a */
        private static final URL f186506a;

        static {
            try {
                f186506a = new URL("http://undefined/");
            } catch (MalformedURLException e3) {
                throw new IllegalStateException(e3);
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class KeyVal implements Connection.KeyVal {

        /* JADX INFO: renamed from: a */
        private String f186507a;

        /* JADX INFO: renamed from: b */
        private String f186508b;

        public String toString() {
            return this.f186507a + C14170v8.i.f104242b + this.f186508b;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class Request extends Base<Connection.Request> implements Connection.Request {
        static {
            System.setProperty("sun.net.http.allowRestrictedHeaders", C13781a.f101796g);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class Response extends Base<Connection.Response> implements Connection.Response {

        /* JADX INFO: renamed from: b */
        private static final Pattern f186509b = Pattern.compile("(\\w+)/\\w*\\+?xml.*");
    }
}
