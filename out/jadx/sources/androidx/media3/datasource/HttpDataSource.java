package androidx.media3.datasource;

import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public interface HttpDataSource extends DataSource {

    /* JADX INFO: loaded from: classes6.dex */
    @UnstableApi
    public static abstract class BaseFactory implements Factory {

        /* JADX INFO: renamed from: a */
        private final RequestProperties f40141a;

        @Override // androidx.media3.datasource.DataSource.Factory
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HttpDataSource createDataSource() {
            return m33174b(this.f40141a);
        }

        /* JADX INFO: renamed from: b */
        protected abstract HttpDataSource m33174b(RequestProperties requestProperties);
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class CleartextNotPermittedException extends HttpDataSourceException {
        public CleartextNotPermittedException(IOException iOException, DataSpec dataSpec) {
            super("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", iOException, dataSpec, 2007, 1);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface Factory extends DataSource.Factory {
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class HttpDataSourceException extends DataSourceException {

        /* JADX INFO: renamed from: c */
        public final DataSpec f40142c;

        /* JADX INFO: renamed from: d */
        public final int f40143d;

        /* JADX INFO: loaded from: classes14.dex */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Type {
        }

        public HttpDataSourceException(DataSpec dataSpec, int i3, int i4) {
            super(m33175b(i3, i4));
            this.f40142c = dataSpec;
            this.f40143d = i4;
        }

        public HttpDataSourceException(IOException iOException, DataSpec dataSpec, int i3, int i4) {
            super(iOException, m33175b(i3, i4));
            this.f40142c = dataSpec;
            this.f40143d = i4;
        }

        public HttpDataSourceException(String str, DataSpec dataSpec, int i3, int i4) {
            super(str, m33175b(i3, i4));
            this.f40142c = dataSpec;
            this.f40143d = i4;
        }

        public HttpDataSourceException(String str, IOException iOException, DataSpec dataSpec, int i3, int i4) {
            super(str, iOException, m33175b(i3, i4));
            this.f40142c = dataSpec;
            this.f40143d = i4;
        }

        /* JADX INFO: renamed from: b */
        private static int m33175b(int i3, int i4) {
            if (i3 == 2000 && i4 == 1) {
                return 2001;
            }
            return i3;
        }

        /* JADX INFO: renamed from: c */
        public static HttpDataSourceException m33176c(IOException iOException, DataSpec dataSpec, int i3) {
            int i4;
            String message = iOException.getMessage();
            if (iOException instanceof SocketTimeoutException) {
                i4 = 2002;
            } else if (iOException instanceof InterruptedIOException) {
                i4 = 1004;
            } else {
                i4 = (message == null || !Ascii.m79169e(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
            }
            return i4 == 2007 ? new CleartextNotPermittedException(iOException, dataSpec) : new HttpDataSourceException(iOException, dataSpec, i4, i3);
        }
    }

    public static final class InvalidContentTypeException extends HttpDataSourceException {

        /* JADX INFO: renamed from: f */
        public final String f40144f;

        public InvalidContentTypeException(String str, DataSpec dataSpec) {
            super("Invalid content type: " + str, dataSpec, 2003, 1);
            this.f40144f = str;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class InvalidResponseCodeException extends HttpDataSourceException {

        /* JADX INFO: renamed from: f */
        public final int f40145f;

        /* JADX INFO: renamed from: g */
        public final String f40146g;

        /* JADX INFO: renamed from: h */
        public final Map f40147h;

        /* JADX INFO: renamed from: i */
        public final byte[] f40148i;

        public InvalidResponseCodeException(int i3, String str, IOException iOException, Map map, DataSpec dataSpec, byte[] bArr) {
            super("Response code: " + i3, iOException, dataSpec, 2004, 1);
            this.f40145f = i3;
            this.f40146g = str;
            this.f40147h = map;
            this.f40148i = bArr;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @UnstableApi
    public static final class RequestProperties {

        /* JADX INFO: renamed from: a */
        private final Map f40149a = new HashMap();

        /* JADX INFO: renamed from: b */
        private Map f40150b;

        /* JADX INFO: renamed from: a */
        public synchronized Map m33177a() {
            try {
                if (this.f40150b == null) {
                    this.f40150b = Collections.unmodifiableMap(new HashMap(this.f40149a));
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.f40150b;
        }
    }
}
