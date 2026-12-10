package org.slf4j.event;

import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.Marker;
import org.slf4j.helpers.MessageFormatter;
import org.slf4j.helpers.SubstituteLogger;

/* JADX INFO: loaded from: classes6.dex */
public class EventRecodingLogger implements Logger {

    /* JADX INFO: renamed from: b */
    String f187522b;

    /* JADX INFO: renamed from: c */
    SubstituteLogger f187523c;

    /* JADX INFO: renamed from: d */
    Queue f187524d;

    public EventRecodingLogger(SubstituteLogger substituteLogger, Queue queue) {
        this.f187523c = substituteLogger;
        this.f187522b = substituteLogger.getName();
        this.f187524d = queue;
    }

    /* JADX INFO: renamed from: h */
    private void m165278h(Level level, Marker marker, String str, Object[] objArr, Throwable th) {
        SubstituteLoggingEvent substituteLoggingEvent = new SubstituteLoggingEvent();
        substituteLoggingEvent.m165292j(System.currentTimeMillis());
        substituteLoggingEvent.m165285c(level);
        substituteLoggingEvent.m165286d(this.f187523c);
        substituteLoggingEvent.m165287e(this.f187522b);
        substituteLoggingEvent.m165288f(marker);
        substituteLoggingEvent.m165289g(str);
        substituteLoggingEvent.m165290h(Thread.currentThread().getName());
        substituteLoggingEvent.m165284b(objArr);
        substituteLoggingEvent.m165291i(th);
        this.f187524d.add(substituteLoggingEvent);
    }

    /* JADX INFO: renamed from: l */
    private void m165279l(Level level, Marker marker, String str, Object obj, Object obj2) {
        if (obj2 instanceof Throwable) {
            m165278h(level, marker, str, new Object[]{obj}, (Throwable) obj2);
        } else {
            m165278h(level, marker, str, new Object[]{obj, obj2}, null);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m165280o(Level level, Marker marker, String str, Object[] objArr) {
        Throwable thM165308i = MessageFormatter.m165308i(objArr);
        if (thM165308i != null) {
            m165278h(level, marker, str, MessageFormatter.m165316q(objArr), thM165308i);
        } else {
            m165278h(level, marker, str, objArr, null);
        }
    }

    /* JADX INFO: renamed from: p */
    private void m165281p(Level level, Marker marker, String str, Throwable th) {
        m165278h(level, marker, str, null, th);
    }

    /* JADX INFO: renamed from: q */
    private void m165282q(Level level, Marker marker, String str, Object obj) {
        m165278h(level, marker, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: a */
    public void mo165239a(String str, Throwable th) {
        m165281p(Level.ERROR, null, str, th);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: b */
    public void mo165240b(String str) {
        m165281p(Level.DEBUG, null, str, null);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: c */
    public void mo165241c(String str, Object obj, Object obj2) {
        m165279l(Level.DEBUG, null, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: d */
    public void mo165242d(String str) {
        m165281p(Level.ERROR, null, str, null);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: e */
    public void mo165243e(String str, Object obj, Object obj2) {
        m165279l(Level.TRACE, null, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: f */
    public void mo165244f(String str, Object obj) {
        m165282q(Level.DEBUG, null, str, obj);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: g */
    public void mo165245g(String str, Throwable th) {
        m165281p(Level.DEBUG, null, str, th);
    }

    @Override // org.slf4j.Logger
    public String getName() {
        return this.f187522b;
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: i */
    public void mo165246i(String str) {
        m165281p(Level.TRACE, null, str, null);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: j */
    public boolean mo165247j() {
        return true;
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: k */
    public void mo165248k(String str, Object... objArr) {
        m165280o(Level.DEBUG, null, str, objArr);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: m */
    public void mo165249m(String str, Object obj) {
        m165282q(Level.TRACE, null, str, obj);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: n */
    public void mo165250n(String str) {
        m165281p(Level.WARN, null, str, null);
    }
}
