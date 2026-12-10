package org.apache.commons.p422io.input;

import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Objects;
import org.apache.commons.p422io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class MessageDigestCalculatingInputStream extends ObservableInputStream {

    /* JADX INFO: renamed from: c */
    private final MessageDigest f184940c;

    public static class Builder extends AbstractStreamBuilder<MessageDigestCalculatingInputStream, Builder> {

        /* JADX INFO: renamed from: k */
        private MessageDigest f184941k;

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public MessageDigestCalculatingInputStream get() {
            return new MessageDigestCalculatingInputStream(m162312m(), this.f184941k);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class MessageDigestMaintainingObserver extends ObservableInputStream.Observer {

        /* JADX INFO: renamed from: a */
        private final MessageDigest f184942a;

        public MessageDigestMaintainingObserver(MessageDigest messageDigest) {
            Objects.requireNonNull(messageDigest, "messageDigest");
            this.f184942a = messageDigest;
        }

        @Override // org.apache.commons.io.input.ObservableInputStream.Observer
        /* JADX INFO: renamed from: b */
        public void mo162653b(int i3) {
            this.f184942a.update((byte) i3);
        }

        @Override // org.apache.commons.io.input.ObservableInputStream.Observer
        /* JADX INFO: renamed from: c */
        public void mo162654c(byte[] bArr, int i3, int i4) {
            this.f184942a.update(bArr, i3, i4);
        }
    }

    public MessageDigestCalculatingInputStream(InputStream inputStream, MessageDigest messageDigest) {
        super(inputStream, new MessageDigestMaintainingObserver(messageDigest));
        this.f184940c = messageDigest;
    }
}
