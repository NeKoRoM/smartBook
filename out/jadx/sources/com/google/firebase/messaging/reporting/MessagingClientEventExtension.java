package com.google.firebase.messaging.reporting;

import com.google.firebase.messaging.ProtoEncoderDoNotUse;

/* JADX INFO: loaded from: classes10.dex */
public final class MessagingClientEventExtension {

    /* JADX INFO: renamed from: b */
    private static final MessagingClientEventExtension f91358b = new Builder().m85587a();

    /* JADX INFO: renamed from: a */
    private final MessagingClientEvent f91359a;

    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private MessagingClientEvent f91360a = null;

        Builder() {
        }

        /* JADX INFO: renamed from: a */
        public MessagingClientEventExtension m85587a() {
            return new MessagingClientEventExtension(this.f91360a);
        }

        /* JADX INFO: renamed from: b */
        public Builder m85588b(MessagingClientEvent messagingClientEvent) {
            this.f91360a = messagingClientEvent;
            return this;
        }
    }

    MessagingClientEventExtension(MessagingClientEvent messagingClientEvent) {
        this.f91359a = messagingClientEvent;
    }

    /* JADX INFO: renamed from: b */
    public static Builder m85584b() {
        return new Builder();
    }

    /* JADX INFO: renamed from: a */
    public MessagingClientEvent m85585a() {
        return this.f91359a;
    }

    /* JADX INFO: renamed from: c */
    public byte[] m85586c() {
        return ProtoEncoderDoNotUse.m85435a(this);
    }
}
