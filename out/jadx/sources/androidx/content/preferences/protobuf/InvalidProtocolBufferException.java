package androidx.content.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class InvalidProtocolBufferException extends IOException {

    /* JADX INFO: renamed from: b */
    private MessageLite f36913b;

    /* JADX INFO: loaded from: classes.dex */
    public static class InvalidWireTypeException extends InvalidProtocolBufferException {
        public InvalidWireTypeException(String str) {
            super(str);
        }
    }

    public InvalidProtocolBufferException(String str) {
        super(str);
        this.f36913b = null;
    }

    /* JADX INFO: renamed from: a */
    static InvalidProtocolBufferException m29762a() {
        return new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
    }

    /* JADX INFO: renamed from: b */
    static InvalidProtocolBufferException m29763b() {
        return new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: c */
    static InvalidProtocolBufferException m29764c() {
        return new InvalidProtocolBufferException("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: d */
    static InvalidWireTypeException m29765d() {
        return new InvalidWireTypeException("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: e */
    static InvalidProtocolBufferException m29766e() {
        return new InvalidProtocolBufferException("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: f */
    static InvalidProtocolBufferException m29767f() {
        return new InvalidProtocolBufferException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: g */
    static InvalidProtocolBufferException m29768g() {
        return new InvalidProtocolBufferException("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: i */
    static InvalidProtocolBufferException m29769i() {
        return new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    /* JADX INFO: renamed from: k */
    static InvalidProtocolBufferException m29770k() {
        return new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* JADX INFO: renamed from: m */
    static InvalidProtocolBufferException m29771m() {
        return new InvalidProtocolBufferException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: j */
    public InvalidProtocolBufferException m29772j(MessageLite messageLite) {
        this.f36913b = messageLite;
        return this;
    }
}
