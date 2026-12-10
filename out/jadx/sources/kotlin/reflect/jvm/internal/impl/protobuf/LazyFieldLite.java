package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public class LazyFieldLite {

    /* JADX INFO: renamed from: a */
    private ByteString f178948a;

    /* JADX INFO: renamed from: b */
    private ExtensionRegistryLite f178949b;

    /* JADX INFO: renamed from: c */
    private volatile boolean f178950c;

    /* JADX INFO: renamed from: d */
    protected volatile MessageLite f178951d;

    /* JADX INFO: renamed from: a */
    protected void m155961a(MessageLite messageLite) {
        if (this.f178951d != null) {
            return;
        }
        synchronized (this) {
            if (this.f178951d != null) {
                return;
            }
            try {
                if (this.f178948a != null) {
                    this.f178951d = (MessageLite) messageLite.getParserForType().mo155722c(this.f178948a, this.f178949b);
                } else {
                    this.f178951d = messageLite;
                }
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m155962b() {
        return this.f178950c ? this.f178951d.getSerializedSize() : this.f178948a.size();
    }

    /* JADX INFO: renamed from: c */
    public MessageLite m155963c(MessageLite messageLite) {
        m155961a(messageLite);
        return this.f178951d;
    }

    /* JADX INFO: renamed from: d */
    public MessageLite m155964d(MessageLite messageLite) {
        MessageLite messageLite2 = this.f178951d;
        this.f178951d = messageLite;
        this.f178948a = null;
        this.f178950c = true;
        return messageLite2;
    }
}
