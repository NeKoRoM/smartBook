package com.google.android.exoplayer2.source.rtsp;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
final class RtspMessageChannel implements Closeable {

    /* JADX INFO: renamed from: i */
    public static final Charset f78410i = Charsets.f85968c;

    /* JADX INFO: renamed from: b */
    private final MessageListener f78411b;

    /* JADX INFO: renamed from: c */
    private final Loader f78412c = new Loader("ExoPlayer:RtspMessageChannel:ReceiverLoader");

    /* JADX INFO: renamed from: d */
    private final Map f78413d = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: f */
    private Sender f78414f;

    /* JADX INFO: renamed from: g */
    private Socket f78415g;

    /* JADX INFO: renamed from: h */
    private volatile boolean f78416h;

    /* JADX INFO: loaded from: classes.dex */
    public interface InterleavedBinaryDataListener {
        /* JADX INFO: renamed from: g */
        void mo72048g(byte[] bArr);
    }

    /* JADX INFO: loaded from: classes7.dex */
    private final class LoaderCallbackImpl implements Loader.Callback<Receiver> {
        private LoaderCallbackImpl() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo70894F(Receiver receiver, long j3, long j4, boolean z2) {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo70895I(Receiver receiver, long j3, long j4) {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Loader.LoadErrorAction mo70901P(Receiver receiver, long j3, long j4, IOException iOException, int i3) {
            if (!RtspMessageChannel.this.f78416h) {
                RtspMessageChannel.this.f78411b.mo71930c(iOException);
            }
            return Loader.f80150f;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface MessageListener {
        /* JADX INFO: renamed from: a */
        void mo71928a(List list, Exception exc);

        /* JADX INFO: renamed from: b */
        void mo71929b(List list);

        /* JADX INFO: renamed from: c */
        void mo71930c(Exception exc);
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class MessageParser {

        /* JADX INFO: renamed from: a */
        private final List f78418a = new ArrayList();

        /* JADX INFO: renamed from: b */
        private int f78419b = 1;

        /* JADX INFO: renamed from: c */
        private long f78420c;

        /* JADX INFO: renamed from: a */
        private ImmutableList m72052a(byte[] bArr) {
            Assertions.m73588g(this.f78419b == 3);
            if (bArr.length <= 0 || bArr[bArr.length - 1] != 10) {
                throw new IllegalArgumentException("Message body is empty or does not end with a LF.");
            }
            this.f78418a.add((bArr.length <= 1 || bArr[bArr.length + (-2)] != 13) ? new String(bArr, 0, bArr.length - 1, RtspMessageChannel.f78410i) : new String(bArr, 0, bArr.length - 2, RtspMessageChannel.f78410i));
            ImmutableList immutableListM80205u = ImmutableList.m80205u(this.f78418a);
            m72055e();
            return immutableListM80205u;
        }

        /* JADX INFO: renamed from: b */
        private ImmutableList m72053b(byte[] bArr) {
            Assertions.m73582a(bArr.length >= 2 && bArr[bArr.length - 2] == 13 && bArr[bArr.length - 1] == 10);
            String str = new String(bArr, 0, bArr.length - 2, RtspMessageChannel.f78410i);
            this.f78418a.add(str);
            int i3 = this.f78419b;
            if (i3 == 1) {
                if (!RtspMessageUtil.m72067f(str)) {
                    return null;
                }
                this.f78419b = 2;
                return null;
            }
            if (i3 != 2) {
                throw new IllegalStateException();
            }
            long jM72068g = RtspMessageUtil.m72068g(str);
            if (jM72068g != -1) {
                this.f78420c = jM72068g;
            }
            if (!str.isEmpty()) {
                return null;
            }
            if (this.f78420c > 0) {
                this.f78419b = 3;
                return null;
            }
            ImmutableList immutableListM80205u = ImmutableList.m80205u(this.f78418a);
            m72055e();
            return immutableListM80205u;
        }

        /* JADX INFO: renamed from: d */
        private static byte[] m72054d(byte b3, DataInputStream dataInputStream) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = {b3, dataInputStream.readByte()};
            byteArrayOutputStream.write(bArr);
            while (true) {
                if (bArr[0] == 13 && bArr[1] == 10) {
                    return byteArrayOutputStream.toByteArray();
                }
                bArr[0] = bArr[1];
                byte b4 = dataInputStream.readByte();
                bArr[1] = b4;
                byteArrayOutputStream.write(b4);
            }
        }

        /* JADX INFO: renamed from: e */
        private void m72055e() {
            this.f78418a.clear();
            this.f78419b = 1;
            this.f78420c = 0L;
        }

        /* JADX INFO: renamed from: c */
        public ImmutableList m72056c(byte b3, DataInputStream dataInputStream) throws IOException {
            ImmutableList immutableListM72053b = m72053b(m72054d(b3, dataInputStream));
            while (immutableListM72053b == null) {
                if (this.f78419b == 3) {
                    long j3 = this.f78420c;
                    if (j3 <= 0) {
                        throw new IllegalStateException("Expects a greater than zero Content-Length.");
                    }
                    int iM81710d = Ints.m81710d(j3);
                    Assertions.m73588g(iM81710d != -1);
                    byte[] bArr = new byte[iM81710d];
                    dataInputStream.readFully(bArr, 0, iM81710d);
                    immutableListM72053b = m72052a(bArr);
                } else {
                    immutableListM72053b = m72053b(m72054d(dataInputStream.readByte(), dataInputStream));
                }
            }
            return immutableListM72053b;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private final class Receiver implements Loader.Loadable {

        /* JADX INFO: renamed from: a */
        private final DataInputStream f78421a;

        /* JADX INFO: renamed from: b */
        private final MessageParser f78422b = new MessageParser();

        /* JADX INFO: renamed from: c */
        private volatile boolean f78423c;

        public Receiver(InputStream inputStream) {
            this.f78421a = new DataInputStream(inputStream);
        }

        /* JADX INFO: renamed from: a */
        private void m72057a() throws IOException {
            int unsignedByte = this.f78421a.readUnsignedByte();
            int unsignedShort = this.f78421a.readUnsignedShort();
            byte[] bArr = new byte[unsignedShort];
            this.f78421a.readFully(bArr, 0, unsignedShort);
            InterleavedBinaryDataListener interleavedBinaryDataListener = (InterleavedBinaryDataListener) RtspMessageChannel.this.f78413d.get(Integer.valueOf(unsignedByte));
            if (interleavedBinaryDataListener == null || RtspMessageChannel.this.f78416h) {
                return;
            }
            interleavedBinaryDataListener.mo72048g(bArr);
        }

        /* JADX INFO: renamed from: b */
        private void m72058b(byte b3) {
            if (RtspMessageChannel.this.f78416h) {
                return;
            }
            RtspMessageChannel.this.f78411b.mo71929b(this.f78422b.m72056c(b3, this.f78421a));
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        public void cancelLoad() {
            this.f78423c = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        public void load() throws IOException {
            while (!this.f78423c) {
                byte b3 = this.f78421a.readByte();
                if (b3 == 36) {
                    m72057a();
                } else {
                    m72058b(b3);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes7.dex */
    final class Sender implements Closeable {

        /* JADX INFO: renamed from: b */
        private final OutputStream f78425b;

        /* JADX INFO: renamed from: c */
        private final HandlerThread f78426c;

        /* JADX INFO: renamed from: d */
        private final Handler f78427d;

        public Sender(OutputStream outputStream) {
            this.f78425b = outputStream;
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:RtspMessageChannel:Sender");
            this.f78426c = handlerThread;
            handlerThread.start();
            this.f78427d = new Handler(handlerThread.getLooper());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m72060b(byte[] bArr, List list) {
            try {
                this.f78425b.write(bArr);
            } catch (Exception e3) {
                if (RtspMessageChannel.this.f78416h) {
                    return;
                }
                RtspMessageChannel.this.f78411b.mo71928a(list, e3);
            }
        }

        /* JADX INFO: renamed from: c */
        public void m72061c(final List list) {
            final byte[] bArrM72063b = RtspMessageUtil.m72063b(list);
            this.f78427d.post(new Runnable() { // from class: com.google.android.exoplayer2.source.rtsp.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f78506b.m72060b(bArrM72063b, list);
                }
            });
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Handler handler = this.f78427d;
            final HandlerThread handlerThread = this.f78426c;
            Objects.requireNonNull(handlerThread);
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.source.rtsp.j
                @Override // java.lang.Runnable
                public final void run() {
                    handlerThread.quit();
                }
            });
            try {
                this.f78426c.join();
            } catch (InterruptedException unused) {
                this.f78426c.interrupt();
            }
        }
    }

    public RtspMessageChannel(MessageListener messageListener) {
        this.f78411b = messageListener;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f78416h) {
            return;
        }
        try {
            Sender sender = this.f78414f;
            if (sender != null) {
                sender.close();
            }
            this.f78412c.m73368k();
            Socket socket = this.f78415g;
            if (socket != null) {
                socket.close();
            }
        } finally {
            this.f78416h = true;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m72045d(Socket socket) {
        this.f78415g = socket;
        this.f78414f = new Sender(socket.getOutputStream());
        this.f78412c.m73370m(new Receiver(socket.getInputStream()), new LoaderCallbackImpl(), 0);
    }

    /* JADX INFO: renamed from: e */
    public void m72046e(int i3, InterleavedBinaryDataListener interleavedBinaryDataListener) {
        this.f78413d.put(Integer.valueOf(i3), interleavedBinaryDataListener);
    }

    /* JADX INFO: renamed from: g */
    public void m72047g(List list) {
        Assertions.m73590i(this.f78414f);
        this.f78414f.m72061c(list);
    }
}
