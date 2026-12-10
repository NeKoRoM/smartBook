package org.slf4j.helpers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;

/* JADX INFO: loaded from: classes8.dex */
public class SubstituteLoggerFactory implements ILoggerFactory {

    /* JADX INFO: renamed from: a */
    boolean f187562a = false;

    /* JADX INFO: renamed from: b */
    final Map f187563b = new HashMap();

    /* JADX INFO: renamed from: c */
    final LinkedBlockingQueue f187564c = new LinkedBlockingQueue();

    @Override // org.slf4j.ILoggerFactory
    /* JADX INFO: renamed from: a */
    public synchronized Logger mo165238a(String str) {
        SubstituteLogger substituteLogger;
        substituteLogger = (SubstituteLogger) this.f187563b.get(str);
        if (substituteLogger == null) {
            substituteLogger = new SubstituteLogger(str, this.f187564c, this.f187562a);
            this.f187563b.put(str, substituteLogger);
        }
        return substituteLogger;
    }

    /* JADX INFO: renamed from: b */
    public void m165324b() {
        this.f187563b.clear();
        this.f187564c.clear();
    }

    /* JADX INFO: renamed from: c */
    public LinkedBlockingQueue m165325c() {
        return this.f187564c;
    }

    /* JADX INFO: renamed from: d */
    public List m165326d() {
        return new ArrayList(this.f187563b.values());
    }

    /* JADX INFO: renamed from: e */
    public void m165327e() {
        this.f187562a = true;
    }
}
