package com.bykv.p040vk.openvk.preload.falconx.loader;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.geckox.p066a.C5597c;
import com.bykv.p040vk.openvk.preload.geckox.p079f.C5639a;
import com.bykv.p040vk.openvk.preload.geckox.p079f.C5643b;
import com.bykv.p040vk.openvk.preload.geckox.p081g.C5645b;
import com.bykv.p040vk.openvk.preload.geckox.p081g.C5646c;
import java.io.File;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.falconx.loader.a */
/* JADX INFO: loaded from: classes12.dex */
public final class C5585a implements ILoader {

    /* JADX INFO: renamed from: a */
    public C5643b f62676a;

    /* JADX INFO: renamed from: b */
    public AtomicBoolean f62677b = new AtomicBoolean(false);

    public C5585a(Context context, String str, File file) {
        if (context == null) {
            throw new RuntimeException("context == null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("access key empty");
        }
        if (file == null) {
            throw new RuntimeException("resRootDir == null");
        }
        this.f62676a = new C5643b(context, str, file);
    }

    @Override // com.bykv.p040vk.openvk.preload.falconx.loader.ILoader
    public final boolean exist(String str) throws Exception {
        if (this.f62677b.get()) {
            throw new RuntimeException("released!");
        }
        C5643b c5643b = this.f62676a;
        if (c5643b.f62803b.get()) {
            throw new RuntimeException("released");
        }
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("relativePath empty");
        }
        C5639a c5639aM56069a = c5643b.m56069a(str.trim());
        return c5639aM56069a.m56063a(c5639aM56069a.f62796b).m56068b(C5639a.m56061a(c5639aM56069a.f62796b, str));
    }

    @Override // com.bykv.p040vk.openvk.preload.falconx.loader.ILoader
    public final Map<String, Long> getChannelVersion() {
        return this.f62676a.m56070a();
    }

    @Override // com.bykv.p040vk.openvk.preload.falconx.loader.ILoader
    public final InputStream getInputStream(String str) throws Exception {
        if (this.f62677b.get()) {
            throw new RuntimeException("released!");
        }
        GeckoLogger.m56087d("WebOffline-falcon", "GeckoResLoader ready to load, file:", str);
        C5643b c5643b = this.f62676a;
        if (c5643b.f62803b.get()) {
            throw new RuntimeException("released");
        }
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("relativePath empty");
        }
        C5639a c5639aM56069a = c5643b.m56069a(str.trim());
        return c5639aM56069a.m56063a(c5639aM56069a.f62796b).m56066a(C5639a.m56061a(c5639aM56069a.f62796b, str));
    }

    @Override // com.bykv.p040vk.openvk.preload.falconx.loader.ILoader
    public final String getResRootDir() {
        return this.f62676a.f62804c;
    }

    @Override // com.bykv.p040vk.openvk.preload.falconx.loader.ILoader
    public final void release() throws Exception {
        if (this.f62677b.getAndSet(true)) {
            return;
        }
        C5643b c5643b = this.f62676a;
        if (c5643b.f62803b.getAndSet(true)) {
            return;
        }
        GeckoLogger.m56087d("Loader", "release version res loader");
        synchronized (c5643b.f62802a) {
            for (C5639a c5639a : c5643b.f62802a.values()) {
                if (!c5639a.f62799e.getAndSet(true)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(c5639a.f62795a);
                    String str = File.separator;
                    sb.append(str);
                    sb.append(c5639a.f62796b);
                    sb.append(str);
                    sb.append("select.lock");
                    C5645b c5645bM56073a = C5645b.m56073a(sb.toString());
                    GeckoLogger.m56087d("gecko-file-lock", "channel version loader clean");
                    try {
                        if (c5639a.f62797c == null) {
                            c5645bM56073a.m56074a();
                        } else {
                            C5646c.m56076b(c5639a.f62797c.getAbsolutePath() + str + "using.lock");
                            c5645bM56073a.m56074a();
                            C5597c.m56016a(c5639a.f62795a + str + c5639a.f62796b);
                        }
                    } catch (Throwable th) {
                        c5645bM56073a.m56074a();
                        throw th;
                    }
                }
            }
            c5643b.f62802a.clear();
        }
    }
}
