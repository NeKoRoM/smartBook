package org.slf4j.event;

import org.slf4j.Marker;
import org.slf4j.helpers.SubstituteLogger;

/* JADX INFO: loaded from: classes10.dex */
public class SubstituteLoggingEvent implements LoggingEvent {

    /* JADX INFO: renamed from: a */
    Level f187533a;

    /* JADX INFO: renamed from: b */
    Marker f187534b;

    /* JADX INFO: renamed from: c */
    String f187535c;

    /* JADX INFO: renamed from: d */
    SubstituteLogger f187536d;

    /* JADX INFO: renamed from: e */
    String f187537e;

    /* JADX INFO: renamed from: f */
    String f187538f;

    /* JADX INFO: renamed from: g */
    Object[] f187539g;

    /* JADX INFO: renamed from: h */
    long f187540h;

    /* JADX INFO: renamed from: i */
    Throwable f187541i;

    /* JADX INFO: renamed from: a */
    public SubstituteLogger m165283a() {
        return this.f187536d;
    }

    /* JADX INFO: renamed from: b */
    public void m165284b(Object[] objArr) {
        this.f187539g = objArr;
    }

    /* JADX INFO: renamed from: c */
    public void m165285c(Level level) {
        this.f187533a = level;
    }

    /* JADX INFO: renamed from: d */
    public void m165286d(SubstituteLogger substituteLogger) {
        this.f187536d = substituteLogger;
    }

    /* JADX INFO: renamed from: e */
    public void m165287e(String str) {
        this.f187535c = str;
    }

    /* JADX INFO: renamed from: f */
    public void m165288f(Marker marker) {
        this.f187534b = marker;
    }

    /* JADX INFO: renamed from: g */
    public void m165289g(String str) {
        this.f187538f = str;
    }

    /* JADX INFO: renamed from: h */
    public void m165290h(String str) {
        this.f187537e = str;
    }

    /* JADX INFO: renamed from: i */
    public void m165291i(Throwable th) {
        this.f187541i = th;
    }

    /* JADX INFO: renamed from: j */
    public void m165292j(long j3) {
        this.f187540h = j3;
    }
}
