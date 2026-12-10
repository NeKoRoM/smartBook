package org.chromium.net;

import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes13.dex */
public final class UploadDataProviders {

    /* JADX INFO: loaded from: classes6.dex */
    private static final class ByteBufferUploadProvider extends UploadDataProvider {

        /* JADX INFO: renamed from: b */
        private final ByteBuffer f186032b;

        private ByteBufferUploadProvider(ByteBuffer byteBuffer) {
            this.f186032b = byteBuffer;
        }

        @Override // org.chromium.net.UploadDataProvider
        public long getLength() {
            return this.f186032b.limit();
        }

        @Override // org.chromium.net.UploadDataProvider
        public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) {
            if (!byteBuffer.hasRemaining()) {
                throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
            }
            if (byteBuffer.remaining() >= this.f186032b.remaining()) {
                byteBuffer.put(this.f186032b);
            } else {
                int iLimit = this.f186032b.limit();
                ByteBuffer byteBuffer2 = this.f186032b;
                byteBuffer2.limit(byteBuffer2.position() + byteBuffer.remaining());
                byteBuffer.put(this.f186032b);
                this.f186032b.limit(iLimit);
            }
            uploadDataSink.onReadSucceeded(false);
        }

        @Override // org.chromium.net.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink) {
            this.f186032b.position(0);
            uploadDataSink.onRewindSucceeded();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private interface FileChannelProvider {
        /* JADX INFO: renamed from: y */
        FileChannel mo163600y();
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class FileUploadProvider extends UploadDataProvider {

        /* JADX INFO: renamed from: b */
        private volatile FileChannel f186033b;

        /* JADX INFO: renamed from: c */
        private final FileChannelProvider f186034c;

        /* JADX INFO: renamed from: d */
        private final Object f186035d;

        private FileUploadProvider(FileChannelProvider fileChannelProvider) {
            this.f186035d = new Object();
            this.f186034c = fileChannelProvider;
        }

        /* JADX INFO: renamed from: a */
        private FileChannel m163601a() {
            if (this.f186033b == null) {
                synchronized (this.f186035d) {
                    try {
                        if (this.f186033b == null) {
                            this.f186033b = this.f186034c.mo163600y();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f186033b;
        }

        @Override // org.chromium.net.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            FileChannel fileChannel = this.f186033b;
            if (fileChannel != null) {
                fileChannel.close();
            }
        }

        @Override // org.chromium.net.UploadDataProvider
        public long getLength() {
            return m163601a().size();
        }

        @Override // org.chromium.net.UploadDataProvider
        public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
            if (!byteBuffer.hasRemaining()) {
                throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
            }
            FileChannel fileChannelM163601a = m163601a();
            int i3 = 0;
            while (i3 == 0) {
                int i4 = fileChannelM163601a.read(byteBuffer);
                if (i4 == -1) {
                    break;
                } else {
                    i3 += i4;
                }
            }
            uploadDataSink.onReadSucceeded(false);
        }

        @Override // org.chromium.net.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink) throws IOException {
            m163601a().position(0L);
            uploadDataSink.onRewindSucceeded();
        }
    }

    private UploadDataProviders() {
    }

    public static UploadDataProvider create(final ParcelFileDescriptor parcelFileDescriptor) {
        return new FileUploadProvider(new FileChannelProvider() { // from class: org.chromium.net.UploadDataProviders.2
            @Override // org.chromium.net.UploadDataProviders.FileChannelProvider
            /* JADX INFO: renamed from: y */
            public FileChannel mo163600y() throws IOException {
                if (parcelFileDescriptor.getStatSize() != -1) {
                    return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor).getChannel();
                }
                parcelFileDescriptor.close();
                throw new IllegalArgumentException("Not a file: " + parcelFileDescriptor);
            }
        });
    }

    public static UploadDataProvider create(final File file) {
        return new FileUploadProvider(new FileChannelProvider() { // from class: org.chromium.net.UploadDataProviders.1
            @Override // org.chromium.net.UploadDataProviders.FileChannelProvider
            /* JADX INFO: renamed from: y */
            public FileChannel mo163600y() {
                return new FileInputStream(file).getChannel();
            }
        });
    }

    public static UploadDataProvider create(ByteBuffer byteBuffer) {
        return new ByteBufferUploadProvider(byteBuffer.slice());
    }

    public static UploadDataProvider create(byte[] bArr) {
        return create(bArr, 0, bArr.length);
    }

    public static UploadDataProvider create(byte[] bArr, int i3, int i4) {
        return new ByteBufferUploadProvider(ByteBuffer.wrap(bArr, i3, i4).slice());
    }
}
