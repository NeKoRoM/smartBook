package com.google.android.exoplayer2.upstream;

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

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public interface HttpDataSource extends DataSource {

    /* JADX INFO: loaded from: classes9.dex */
    public static abstract class BaseFactory implements Factory {

        /* JADX INFO: renamed from: a */
        private final RequestProperties f80126a;

        @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HttpDataSource createDataSource() {
            return m73350b(this.f80126a);
        }

        /* JADX INFO: renamed from: b */
        protected abstract HttpDataSource m73350b(RequestProperties requestProperties);
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class CleartextNotPermittedException extends HttpDataSourceException {
        public CleartextNotPermittedException(IOException iOException, DataSpec dataSpec) {
            super("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", iOException, dataSpec, 2007, 1);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface Factory extends DataSource.Factory {
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class HttpDataSourceException extends DataSourceException {

        /* JADX INFO: renamed from: c */
        public final DataSpec f80127c;

        /* JADX INFO: renamed from: d */
        public final int f80128d;

        /* JADX INFO: loaded from: classes9.dex */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Type {
        }

        public HttpDataSourceException(DataSpec dataSpec, int i3, int i4) {
            super(m73351b(i3, i4));
            this.f80127c = dataSpec;
            this.f80128d = i4;
        }

        public HttpDataSourceException(IOException iOException, DataSpec dataSpec, int i3, int i4) {
            super(iOException, m73351b(i3, i4));
            this.f80127c = dataSpec;
            this.f80128d = i4;
        }

        public HttpDataSourceException(String str, DataSpec dataSpec, int i3, int i4) {
            super(str, m73351b(i3, i4));
            this.f80127c = dataSpec;
            this.f80128d = i4;
        }

        public HttpDataSourceException(String str, IOException iOException, DataSpec dataSpec, int i3, int i4) {
            super(str, iOException, m73351b(i3, i4));
            this.f80127c = dataSpec;
            this.f80128d = i4;
        }

        /* JADX INFO: renamed from: b */
        private static int m73351b(int i3, int i4) {
            if (i3 == 2000 && i4 == 1) {
                return 2001;
            }
            return i3;
        }

        /* JADX INFO: renamed from: c */
        public static HttpDataSourceException m73352c(IOException iOException, DataSpec dataSpec, int i3) {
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

    /* JADX INFO: loaded from: classes9.dex */
    public static final class InvalidContentTypeException extends HttpDataSourceException {

        /* JADX INFO: renamed from: f */
        public final String f80129f;

        public InvalidContentTypeException(String str, DataSpec dataSpec) {
            super("Invalid content type: " + str, dataSpec, 2003, 1);
            this.f80129f = str;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class InvalidResponseCodeException extends HttpDataSourceException {

        /* JADX INFO: renamed from: f */
        public final int f80130f;

        /* JADX INFO: renamed from: g */
        public final String f80131g;

        /* JADX INFO: renamed from: h */
        public final Map f80132h;

        /* JADX INFO: renamed from: i */
        public final byte[] f80133i;

        public InvalidResponseCodeException(int i3, String str, IOException iOException, Map map, DataSpec dataSpec, byte[] bArr) {
            super("Response code: " + i3, iOException, dataSpec, 2004, 1);
            this.f80130f = i3;
            this.f80131g = str;
            this.f80132h = map;
            this.f80133i = bArr;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class RequestProperties {

        /* JADX INFO: renamed from: a */
        private final Map f80134a = new HashMap();

        /* JADX INFO: renamed from: b */
        private Map f80135b;

        /* JADX INFO: renamed from: a */
        public synchronized Map m73353a() {
            try {
                if (this.f80135b == null) {
                    this.f80135b = Collections.unmodifiableMap(new HashMap(this.f80134a));
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.f80135b;
        }
    }
}
