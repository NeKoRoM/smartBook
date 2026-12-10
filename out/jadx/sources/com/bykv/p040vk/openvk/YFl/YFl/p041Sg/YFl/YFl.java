package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.YFl.C5488Sg;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.YFl.InterfaceC5490tN;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes13.dex */
public class YFl extends MediaDataSource {

    /* JADX INFO: renamed from: g */
    public static final ConcurrentHashMap f62239g = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    private final InterfaceC5490tN f62240b;

    /* JADX INFO: renamed from: c */
    private long f62241c = -2147483648L;

    /* JADX INFO: renamed from: d */
    private final Context f62242d;

    /* JADX INFO: renamed from: f */
    private final C5501tN f62243f;

    public YFl(Context context, C5501tN c5501tN) {
        this.f62242d = context;
        this.f62243f = c5501tN;
        this.f62240b = new C5488Sg(context, c5501tN);
    }

    /* JADX INFO: renamed from: a */
    public static YFl m55597a(Context context, C5501tN c5501tN) {
        YFl yFl = new YFl(context, c5501tN);
        f62239g.put(c5501tN.pDU(), yFl);
        return yFl;
    }

    /* JADX INFO: renamed from: b */
    public C5501tN m55598b() {
        return this.f62243f;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f62243f.m55751GA();
        InterfaceC5490tN interfaceC5490tN = this.f62240b;
        if (interfaceC5490tN != null) {
            interfaceC5490tN.mo55613Sg();
        }
        f62239g.remove(this.f62243f.pDU());
    }

    @Override // android.media.MediaDataSource
    public long getSize() {
        if (this.f62241c == -2147483648L) {
            if (this.f62242d == null || TextUtils.isEmpty(this.f62243f.m55751GA())) {
                return -1L;
            }
            this.f62241c = this.f62240b.mo55616tN();
        }
        return this.f62241c;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j3, byte[] bArr, int i3, int i4) {
        int iMo55614a = this.f62240b.mo55614a(j3, bArr, i3, i4);
        int length = bArr.length;
        Objects.toString(Thread.currentThread());
        return iMo55614a;
    }
}
