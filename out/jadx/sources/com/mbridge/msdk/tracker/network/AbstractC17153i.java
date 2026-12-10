package com.mbridge.msdk.tracker.network;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.C16410d;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.i */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC17153i<T> extends AbstractC17179u<T> {

    /* JADX INFO: renamed from: a */
    protected static final String f125577a = "i";

    /* JADX INFO: renamed from: b */
    private final long f125578b;

    /* JADX INFO: renamed from: c */
    private Map<String, String> f125579c;

    /* JADX INFO: renamed from: d */
    private Map<String, String> f125580d;

    /* JADX INFO: renamed from: e */
    private InterfaceC17184z f125581e;

    /* JADX INFO: renamed from: f */
    private boolean f125582f;

    public AbstractC17153i(int i3, String str, int i4, String str2, long j3) {
        super(i3, str, i4, str2);
        this.f125582f = false;
        if (j3 > 0) {
            this.f125578b = j3;
        } else {
            this.f125578b = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        }
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: a */
    protected final Map<String, String> mo113923a() {
        if (this.f125579c == null) {
            this.f125579c = new HashMap();
        }
        return this.f125579c;
    }

    /* JADX INFO: renamed from: a */
    public final void m114674a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f125580d == null) {
            this.f125580d = new HashMap();
        }
        try {
            this.f125580d.put(str, str2);
        } catch (Exception e3) {
            C16489af.m112967b(f125577a, "addHeader error: " + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114675a(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        if (this.f125579c == null) {
            this.f125579c = new HashMap();
        }
        try {
            this.f125579c.putAll(map);
        } catch (Exception e3) {
            C16489af.m112967b(f125577a, "addParams error: " + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114676a(boolean z2) {
        this.f125582f = z2;
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: b */
    public final InterfaceC17184z mo113930b() {
        if (this.f125581e == null) {
            this.f125581e = new C17149e(30000, this.f125578b, 3);
        }
        return this.f125581e;
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: c */
    public final Map<String, String> mo113933c() {
        if (this.f125580d == null) {
            this.f125580d = new HashMap();
        }
        this.f125580d.put("Charset", C16907C.UTF8_NAME);
        return this.f125580d;
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: d */
    public final boolean mo113934d() {
        return this.f125582f && C16410d.m112541a(m114772f(), m114777k());
    }
}
