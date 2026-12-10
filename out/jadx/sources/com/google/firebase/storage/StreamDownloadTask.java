package com.google.firebase.storage;

import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.firebase.storage.internal.ExponentialBackoffSender;
import com.google.firebase.storage.network.GetNetworkRequest;
import com.google.firebase.storage.network.NetworkRequest;
import com.mbridge.msdk.foundation.download.Command;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes12.dex */
public class StreamDownloadTask extends StorageTask<TaskSnapshot> {

    /* JADX INFO: renamed from: l */
    private StorageReference f92469l;

    /* JADX INFO: renamed from: m */
    private ExponentialBackoffSender f92470m;

    /* JADX INFO: renamed from: n */
    private volatile Exception f92471n;

    /* JADX INFO: renamed from: o */
    private volatile int f92472o;

    /* JADX INFO: renamed from: p */
    private long f92473p;

    /* JADX INFO: renamed from: q */
    private long f92474q;

    /* JADX INFO: renamed from: r */
    private long f92475r;

    /* JADX INFO: renamed from: s */
    private NetworkRequest f92476s;

    /* JADX INFO: renamed from: t */
    private String f92477t;

    /* JADX INFO: renamed from: com.google.firebase.storage.StreamDownloadTask$1 */
    class CallableC122411 implements Callable<InputStream> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ StreamDownloadTask f92478b;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InputStream call() {
            return this.f92478b.m86971V();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface StreamProcessor {
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class StreamProgressWrapper extends InputStream {

        /* JADX INFO: renamed from: b */
        private StreamDownloadTask f92479b;

        /* JADX INFO: renamed from: c */
        private InputStream f92480c;

        /* JADX INFO: renamed from: d */
        private Callable f92481d;

        /* JADX INFO: renamed from: f */
        private IOException f92482f;

        /* JADX INFO: renamed from: g */
        private long f92483g;

        /* JADX INFO: renamed from: h */
        private long f92484h;

        /* JADX INFO: renamed from: i */
        private boolean f92485i;

        /* JADX INFO: renamed from: a */
        private void m86976a() throws CancelException {
            StreamDownloadTask streamDownloadTask = this.f92479b;
            if (streamDownloadTask != null && streamDownloadTask.m86958u() == 32) {
                throw new CancelException();
            }
        }

        /* JADX INFO: renamed from: b */
        private boolean m86977b() throws IOException {
            m86976a();
            if (this.f92482f != null) {
                try {
                    InputStream inputStream = this.f92480c;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (IOException unused) {
                }
                this.f92480c = null;
                if (this.f92484h == this.f92483g) {
                    Log.i("StreamDownloadTask", "Encountered exception during stream operation. Aborting.", this.f92482f);
                    return false;
                }
                Log.i("StreamDownloadTask", "Encountered exception during stream operation. Retrying at " + this.f92483g, this.f92482f);
                this.f92484h = this.f92483g;
                this.f92482f = null;
            }
            if (this.f92485i) {
                throw new IOException("Can't perform operation on closed stream");
            }
            if (this.f92480c != null) {
                return true;
            }
            try {
                this.f92480c = (InputStream) this.f92481d.call();
                return true;
            } catch (Exception e3) {
                if (e3 instanceof IOException) {
                    throw ((IOException) e3);
                }
                throw new IOException("Unable to open stream", e3);
            }
        }

        /* JADX INFO: renamed from: c */
        private void m86978c(long j3) {
            StreamDownloadTask streamDownloadTask = this.f92479b;
            if (streamDownloadTask != null) {
                streamDownloadTask.m86973X(j3);
            }
            this.f92483g += j3;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            while (m86977b()) {
                try {
                    return this.f92480c.available();
                } catch (IOException e3) {
                    this.f92482f = e3;
                }
            }
            throw this.f92482f;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            InputStream inputStream = this.f92480c;
            if (inputStream != null) {
                inputStream.close();
            }
            this.f92485i = true;
            StreamDownloadTask streamDownloadTask = this.f92479b;
            if (streamDownloadTask != null && streamDownloadTask.f92476s != null) {
                this.f92479b.f92476s.m87031C();
                this.f92479b.f92476s = null;
            }
            m86976a();
        }

        @Override // java.io.InputStream
        public void mark(int i3) {
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return false;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            while (m86977b()) {
                try {
                    int i3 = this.f92480c.read();
                    if (i3 != -1) {
                        m86978c(1L);
                    }
                    return i3;
                } catch (IOException e3) {
                    this.f92482f = e3;
                }
            }
            throw this.f92482f;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i3, int i4) throws IOException {
            int i5 = 0;
            while (m86977b()) {
                while (i4 > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                    try {
                        int i6 = this.f92480c.read(bArr, i3, 262144);
                        if (i6 == -1) {
                            if (i5 == 0) {
                                return -1;
                            }
                            return i5;
                        }
                        i5 += i6;
                        i3 += i6;
                        i4 -= i6;
                        m86978c(i6);
                        m86976a();
                    } catch (IOException e3) {
                        this.f92482f = e3;
                    }
                }
                if (i4 > 0) {
                    int i7 = this.f92480c.read(bArr, i3, i4);
                    if (i7 == -1) {
                        if (i5 == 0) {
                            return -1;
                        }
                        return i5;
                    }
                    i3 += i7;
                    i5 += i7;
                    i4 -= i7;
                    m86978c(i7);
                }
                if (i4 == 0) {
                    return i5;
                }
            }
            throw this.f92482f;
        }

        @Override // java.io.InputStream
        public long skip(long j3) throws IOException {
            long j4 = 0;
            while (m86977b()) {
                while (j3 > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                    try {
                        long jSkip = this.f92480c.skip(PlaybackStateCompat.ACTION_SET_REPEAT_MODE);
                        if (jSkip < 0) {
                            if (j4 == 0) {
                                return -1L;
                            }
                            return j4;
                        }
                        j4 += jSkip;
                        j3 -= jSkip;
                        m86978c(jSkip);
                        m86976a();
                    } catch (IOException e3) {
                        this.f92482f = e3;
                    }
                }
                if (j3 > 0) {
                    long jSkip2 = this.f92480c.skip(j3);
                    if (jSkip2 < 0) {
                        if (j4 == 0) {
                            return -1L;
                        }
                        return j4;
                    }
                    j4 += jSkip2;
                    j3 -= jSkip2;
                    m86978c(jSkip2);
                }
                if (j3 == 0) {
                    return j4;
                }
            }
            throw this.f92482f;
        }
    }

    public class TaskSnapshot extends StorageTask<TaskSnapshot>.SnapshotBase {

        /* JADX INFO: renamed from: c */
        private final long f92486c;

        TaskSnapshot(Exception exc, long j3) {
            super(exc);
            this.f92486c = j3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public InputStream m86971V() throws IOException {
        String str;
        this.f92470m.m87004c();
        NetworkRequest networkRequest = this.f92476s;
        if (networkRequest != null) {
            networkRequest.m87031C();
        }
        GetNetworkRequest getNetworkRequest = new GetNetworkRequest(this.f92469l.m86916g(), this.f92469l.m86914d(), this.f92474q);
        this.f92476s = getNetworkRequest;
        this.f92470m.m87006e(getNetworkRequest, false);
        this.f92472o = this.f92476s.m87043o();
        this.f92471n = this.f92476s.m87036f() != null ? this.f92476s.m87036f() : this.f92471n;
        if (!m86972W(this.f92472o) || this.f92471n != null || m86958u() != 4) {
            throw new IOException("Could not open resulting stream.");
        }
        String strM87045q = this.f92476s.m87045q(Command.HTTP_HEADER_ETAG);
        if (!TextUtils.isEmpty(strM87045q) && (str = this.f92477t) != null && !str.equals(strM87045q)) {
            this.f92472o = 409;
            throw new IOException("The ETag on the server changed.");
        }
        this.f92477t = strM87045q;
        this.f92473p = ((long) this.f92476s.m87046r()) + this.f92474q;
        return this.f92476s.m87048t();
    }

    /* JADX INFO: renamed from: W */
    private boolean m86972W(int i3) {
        return i3 == 308 || (i3 >= 200 && i3 < 300);
    }

    @Override // com.google.firebase.storage.StorageTask
    /* JADX INFO: renamed from: E */
    protected void mo86848E() {
        this.f92470m.m87002a();
        this.f92471n = StorageException.m86868c(Status.RESULT_CANCELED);
    }

    @Override // com.google.firebase.storage.StorageTask
    /* JADX INFO: renamed from: H */
    protected void mo86935H() {
        this.f92475r = this.f92474q;
    }

    /* JADX INFO: renamed from: X */
    void m86973X(long j3) {
        long j4 = this.f92474q + j3;
        this.f92474q = j4;
        if (this.f92475r + PlaybackStateCompat.ACTION_SET_REPEAT_MODE <= j4) {
            if (m86958u() == 4) {
                m86942Q(4, false);
            } else {
                this.f92475r = this.f92474q;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.storage.StorageTask
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public TaskSnapshot mo86849O() {
        return new TaskSnapshot(StorageException.m86870e(this.f92471n, this.f92472o), this.f92475r);
    }

    @Override // com.google.firebase.storage.StorageTask
    /* JADX INFO: renamed from: z */
    StorageReference mo86851z() {
        return this.f92469l;
    }
}
