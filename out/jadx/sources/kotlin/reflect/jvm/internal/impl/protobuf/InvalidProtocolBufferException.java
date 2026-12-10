package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
public class InvalidProtocolBufferException extends IOException {

    /* JADX INFO: renamed from: b */
    private MessageLite f178944b;

    public InvalidProtocolBufferException(String str) {
        super(str);
        this.f178944b = null;
    }

    /* JADX INFO: renamed from: b */
    static InvalidProtocolBufferException m155948b() {
        return new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
    }

    /* JADX INFO: renamed from: c */
    static InvalidProtocolBufferException m155949c() {
        return new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: d */
    static InvalidProtocolBufferException m155950d() {
        return new InvalidProtocolBufferException("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: e */
    static InvalidProtocolBufferException m155951e() {
        return new InvalidProtocolBufferException("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: f */
    static InvalidProtocolBufferException m155952f() {
        return new InvalidProtocolBufferException("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: g */
    static InvalidProtocolBufferException m155953g() {
        return new InvalidProtocolBufferException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: i */
    static InvalidProtocolBufferException m155954i() {
        return new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    /* JADX INFO: renamed from: k */
    static InvalidProtocolBufferException m155955k() {
        return new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* JADX INFO: renamed from: m */
    static InvalidProtocolBufferException m155956m() {
        return new InvalidProtocolBufferException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: a */
    public MessageLite m155957a() {
        return this.f178944b;
    }

    /* JADX INFO: renamed from: j */
    public InvalidProtocolBufferException m155958j(MessageLite messageLite) {
        this.f178944b = messageLite;
        return this;
    }
}
