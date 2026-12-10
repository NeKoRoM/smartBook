package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.ProtoEnum;

/* JADX INFO: loaded from: classes3.dex */
public final class LogEventDropped {

    /* JADX INFO: renamed from: c */
    private static final LogEventDropped f73098c = new Builder().m66880a();

    /* JADX INFO: renamed from: a */
    private final long f73099a;

    /* JADX INFO: renamed from: b */
    private final Reason f73100b;

    /* JADX INFO: loaded from: classes12.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private long f73101a = 0;

        /* JADX INFO: renamed from: b */
        private Reason f73102b = Reason.REASON_UNKNOWN;

        Builder() {
        }

        /* JADX INFO: renamed from: a */
        public LogEventDropped m66880a() {
            return new LogEventDropped(this.f73101a, this.f73102b);
        }

        /* JADX INFO: renamed from: b */
        public Builder m66881b(long j3) {
            this.f73101a = j3;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m66882c(Reason reason) {
            this.f73102b = reason;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public enum Reason implements ProtoEnum {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);


        /* JADX INFO: renamed from: b */
        private final int f73111b;

        Reason(int i3) {
            this.f73111b = i3;
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.f73111b;
        }
    }

    LogEventDropped(long j3, Reason reason) {
        this.f73099a = j3;
        this.f73100b = reason;
    }

    /* JADX INFO: renamed from: c */
    public static Builder m66877c() {
        return new Builder();
    }

    /* JADX INFO: renamed from: a */
    public long m66878a() {
        return this.f73099a;
    }

    /* JADX INFO: renamed from: b */
    public Reason m66879b() {
        return this.f73100b;
    }
}
