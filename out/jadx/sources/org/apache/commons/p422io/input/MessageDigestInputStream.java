package org.apache.commons.p422io.input;

import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Objects;
import org.apache.commons.p422io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes9.dex */
public final class MessageDigestInputStream extends ObservableInputStream {

    /* JADX INFO: renamed from: c */
    private final MessageDigest f184943c;

    /* JADX INFO: loaded from: classes4.dex */
    public static class Builder extends AbstractStreamBuilder<MessageDigestInputStream, Builder> {

        /* JADX INFO: renamed from: k */
        private MessageDigest f184944k;

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public MessageDigestInputStream get() {
            return new MessageDigestInputStream(m162312m(), this.f184944k);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static class MessageDigestMaintainingObserver extends ObservableInputStream.Observer {

        /* JADX INFO: renamed from: a */
        private final MessageDigest f184945a;

        public MessageDigestMaintainingObserver(MessageDigest messageDigest) {
            Objects.requireNonNull(messageDigest, "messageDigest");
            this.f184945a = messageDigest;
        }

        @Override // org.apache.commons.io.input.ObservableInputStream.Observer
        /* JADX INFO: renamed from: b */
        public void mo162653b(int i3) {
            this.f184945a.update((byte) i3);
        }

        @Override // org.apache.commons.io.input.ObservableInputStream.Observer
        /* JADX INFO: renamed from: c */
        public void mo162654c(byte[] bArr, int i3, int i4) {
            this.f184945a.update(bArr, i3, i4);
        }
    }

    private MessageDigestInputStream(InputStream inputStream, MessageDigest messageDigest) {
        super(inputStream, new MessageDigestMaintainingObserver(messageDigest));
        this.f184943c = messageDigest;
    }
}
