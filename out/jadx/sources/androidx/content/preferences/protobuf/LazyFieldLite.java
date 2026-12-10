package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes10.dex */
public class LazyFieldLite {

    /* JADX INFO: renamed from: e */
    private static final ExtensionRegistryLite f36940e = ExtensionRegistryLite.m29622b();

    /* JADX INFO: renamed from: a */
    private ByteString f36941a;

    /* JADX INFO: renamed from: b */
    private ExtensionRegistryLite f36942b;

    /* JADX INFO: renamed from: c */
    protected volatile MessageLite f36943c;

    /* JADX INFO: renamed from: d */
    private volatile ByteString f36944d;

    /* JADX INFO: renamed from: a */
    protected void m29779a(MessageLite messageLite) {
        if (this.f36943c != null) {
            return;
        }
        synchronized (this) {
            if (this.f36943c != null) {
                return;
            }
            try {
                if (this.f36941a != null) {
                    this.f36943c = (MessageLite) messageLite.getParserForType().mo29129b(this.f36941a, this.f36942b);
                    this.f36944d = this.f36941a;
                } else {
                    this.f36943c = messageLite;
                    this.f36944d = ByteString.f36625c;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.f36943c = messageLite;
                this.f36944d = ByteString.f36625c;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m29780b() {
        if (this.f36944d != null) {
            return this.f36944d.size();
        }
        ByteString byteString = this.f36941a;
        if (byteString != null) {
            return byteString.size();
        }
        if (this.f36943c != null) {
            return this.f36943c.getSerializedSize();
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public MessageLite m29781c(MessageLite messageLite) {
        m29779a(messageLite);
        return this.f36943c;
    }

    /* JADX INFO: renamed from: d */
    public MessageLite m29782d(MessageLite messageLite) {
        MessageLite messageLite2 = this.f36943c;
        this.f36941a = null;
        this.f36944d = null;
        this.f36943c = messageLite;
        return messageLite2;
    }

    /* JADX INFO: renamed from: e */
    public ByteString m29783e() {
        if (this.f36944d != null) {
            return this.f36944d;
        }
        ByteString byteString = this.f36941a;
        if (byteString != null) {
            return byteString;
        }
        synchronized (this) {
            try {
                if (this.f36944d != null) {
                    return this.f36944d;
                }
                if (this.f36943c == null) {
                    this.f36944d = ByteString.f36625c;
                } else {
                    this.f36944d = this.f36943c.toByteString();
                }
                return this.f36944d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyFieldLite)) {
            return false;
        }
        LazyFieldLite lazyFieldLite = (LazyFieldLite) obj;
        MessageLite messageLite = this.f36943c;
        MessageLite messageLite2 = lazyFieldLite.f36943c;
        if (messageLite == null && messageLite2 == null) {
            return m29783e().equals(lazyFieldLite.m29783e());
        }
        if (messageLite == null || messageLite2 == null) {
            return messageLite != null ? messageLite.equals(lazyFieldLite.m29781c(messageLite.getDefaultInstanceForType())) : m29781c(messageLite2.getDefaultInstanceForType()).equals(messageLite2);
        }
        return messageLite.equals(messageLite2);
    }

    public int hashCode() {
        return 1;
    }
}
