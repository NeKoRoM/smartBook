package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.applovin.impl.ek */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4329ek extends AbstractC4217bk implements InterfaceC4800ol {

    /* JADX INFO: renamed from: n */
    private final String f54275n;

    protected AbstractC4329ek(String str) {
        super(new C4917rl[2], new AbstractC5099sl[2]);
        this.f54275n = str;
        m46650a(1024);
    }

    /* JADX INFO: renamed from: a */
    protected abstract InterfaceC4763nl mo47658a(byte[] bArr, int i3, boolean z2);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applovin.impl.AbstractC4217bk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C4837pl mo46648a(C4917rl c4917rl, AbstractC5099sl abstractC5099sl, boolean z2) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) AbstractC4198b1.m46363a(c4917rl.f57078c);
            abstractC5099sl.m52520a(c4917rl.f57080f, mo47658a(byteBuffer.array(), byteBuffer.limit(), z2), c4917rl.f57846j);
            abstractC5099sl.m49366c(Integer.MIN_VALUE);
            return null;
        } catch (C4837pl e3) {
            return e3;
        }
    }

    @Override // com.applovin.impl.InterfaceC4800ol
    /* JADX INFO: renamed from: a */
    public void mo45741a(long j3) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applovin.impl.AbstractC4217bk
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C4837pl mo46649a(Throwable th) {
        return new C4837pl("Unexpected decode error", th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applovin.impl.AbstractC4217bk
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final C4917rl mo46653f() {
        return new C4917rl();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applovin.impl.AbstractC4217bk
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final AbstractC5099sl mo46654g() {
        return new C4366fk(new AbstractC5316yg.a() { // from class: com.applovin.impl.fv
            @Override // com.applovin.impl.AbstractC5316yg.a
            /* JADX INFO: renamed from: a */
            public final void mo48148a(AbstractC5316yg abstractC5316yg) {
                this.f54581a.m46652a(abstractC5316yg);
            }
        });
    }
}
