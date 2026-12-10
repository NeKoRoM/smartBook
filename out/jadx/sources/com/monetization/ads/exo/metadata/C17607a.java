package com.monetization.ads.exo.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.yandex.mobile.ads.impl.AbstractC22319qi;
import com.yandex.mobile.ads.impl.C21988le;
import com.yandex.mobile.ads.impl.k80;
import com.yandex.mobile.ads.impl.kv0;
import com.yandex.mobile.ads.impl.l80;
import com.yandex.mobile.ads.impl.lv0;
import com.yandex.mobile.ads.impl.mv0;
import com.yandex.mobile.ads.impl.nv0;
import com.yandex.mobile.ads.impl.u12;
import com.yandex.mobile.ads.impl.yo2;
import com.yandex.mobile.ads.impl.yr1;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.monetization.ads.exo.metadata.a */
/* JADX INFO: loaded from: classes7.dex */
public final class C17607a extends AbstractC22319qi implements Handler.Callback {

    /* JADX INFO: renamed from: n */
    private final lv0 f127483n;

    /* JADX INFO: renamed from: o */
    private final nv0 f127484o;

    /* JADX INFO: renamed from: p */
    @Nullable
    private final Handler f127485p;

    /* JADX INFO: renamed from: q */
    private final mv0 f127486q;

    /* JADX INFO: renamed from: r */
    @Nullable
    private kv0 f127487r;

    /* JADX INFO: renamed from: s */
    private boolean f127488s;

    /* JADX INFO: renamed from: t */
    private boolean f127489t;

    /* JADX INFO: renamed from: u */
    private long f127490u;

    /* JADX INFO: renamed from: v */
    private long f127491v;

    /* JADX INFO: renamed from: w */
    @Nullable
    private Metadata f127492w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17607a(nv0 nv0Var, @Nullable Looper looper) {
        super(5);
        lv0 lv0Var = lv0.f155239a;
        this.f127484o = (nv0) C21988le.m138527a(nv0Var);
        this.f127485p = looper == null ? null : u12.m141290a(looper, (Handler.Callback) this);
        this.f127483n = (lv0) C21988le.m138527a(lv0Var);
        this.f127486q = new mv0();
        this.f127491v = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    private void m116250a(Metadata metadata, ArrayList arrayList) {
        for (int i3 = 0; i3 < metadata.m116246c(); i3++) {
            k80 k80VarMo116247a = metadata.m116243a(i3).mo116247a();
            if (k80VarMo116247a == null || !this.f127483n.mo138659a(k80VarMo116247a)) {
                arrayList.add(metadata.m116243a(i3));
            } else {
                yr1 yr1VarMo138660b = this.f127483n.mo138660b(k80VarMo116247a);
                byte[] bArrMo116249b = metadata.m116243a(i3).mo116249b();
                bArrMo116249b.getClass();
                this.f127486q.mo134512b();
                this.f127486q.m135087e(bArrMo116249b.length);
                ByteBuffer byteBuffer = this.f127486q.f151161d;
                int i4 = u12.f159069a;
                byteBuffer.put(bArrMo116249b);
                this.f127486q.m135088h();
                Metadata metadataMo138322a = yr1VarMo138660b.mo138322a(this.f127486q);
                if (metadataMo138322a != null) {
                    m116250a(metadataMo138322a, arrayList);
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.oi1
    /* JADX INFO: renamed from: a */
    public final int mo116251a(k80 k80Var) {
        if (this.f127483n.mo138659a(k80Var)) {
            return yo2.m143305b(k80Var.f154442F == 0 ? 4 : 2, 0, 0);
        }
        return yo2.m143305b(0, 0, 0);
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: a */
    public final void mo116252a(long j3, long j4) {
        boolean z2;
        do {
            z2 = false;
            if (!this.f127488s && this.f127492w == null) {
                this.f127486q.mo134512b();
                l80 l80VarM140076q = m140076q();
                int iM140071a = m140071a(l80VarM140076q, this.f127486q, 0);
                if (iM140071a == -4) {
                    if (this.f127486q.m134519f()) {
                        this.f127488s = true;
                    } else {
                        mv0 mv0Var = this.f127486q;
                        mv0Var.f155721j = this.f127490u;
                        mv0Var.m135088h();
                        kv0 kv0Var = this.f127487r;
                        int i3 = u12.f159069a;
                        Metadata metadataMo138322a = kv0Var.mo138322a(this.f127486q);
                        if (metadataMo138322a != null) {
                            ArrayList arrayList = new ArrayList(metadataMo138322a.m116246c());
                            m116250a(metadataMo138322a, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.f127492w = new Metadata(arrayList);
                                this.f127491v = this.f127486q.f151163f;
                            }
                        }
                    }
                } else if (iM140071a == -5) {
                    k80 k80Var = l80VarM140076q.f155015b;
                    k80Var.getClass();
                    this.f127490u = k80Var.f154459q;
                }
            }
            Metadata metadata = this.f127492w;
            if (metadata != null && this.f127491v <= j3) {
                Handler handler = this.f127485p;
                if (handler != null) {
                    handler.obtainMessage(0, metadata).sendToTarget();
                } else {
                    this.f127484o.mo139244a(metadata);
                }
                this.f127492w = null;
                this.f127491v = C16907C.TIME_UNSET;
                z2 = true;
            }
            if (this.f127488s && this.f127492w == null) {
                this.f127489t = true;
            }
        } while (z2);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: a */
    protected final void mo116253a(long j3, boolean z2) {
        this.f127492w = null;
        this.f127491v = C16907C.TIME_UNSET;
        this.f127488s = false;
        this.f127489t = false;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: a */
    protected final void mo116254a(k80[] k80VarArr, long j3, long j4) {
        this.f127487r = this.f127483n.mo138660b(k80VarArr[0]);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi, com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: a */
    public final boolean mo116255a() {
        return this.f127489t;
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: d */
    public final boolean mo116256d() {
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.ni1, com.yandex.mobile.ads.impl.oi1
    public final String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        this.f127484o.mo139244a((Metadata) message.obj);
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: u */
    protected final void mo116257u() {
        this.f127492w = null;
        this.f127491v = C16907C.TIME_UNSET;
        this.f127487r = null;
    }
}
