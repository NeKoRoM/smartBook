package org.slf4j.helpers;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.event.EventRecodingLogger;
import org.slf4j.event.LoggingEvent;

/* JADX INFO: loaded from: classes3.dex */
public class SubstituteLogger implements Logger {

    /* JADX INFO: renamed from: b */
    private final String f187555b;

    /* JADX INFO: renamed from: c */
    private volatile Logger f187556c;

    /* JADX INFO: renamed from: d */
    private Boolean f187557d;

    /* JADX INFO: renamed from: f */
    private Method f187558f;

    /* JADX INFO: renamed from: g */
    private EventRecodingLogger f187559g;

    /* JADX INFO: renamed from: h */
    private Queue f187560h;

    /* JADX INFO: renamed from: i */
    private final boolean f187561i;

    public SubstituteLogger(String str, Queue queue, boolean z2) {
        this.f187555b = str;
        this.f187560h = queue;
        this.f187561i = z2;
    }

    /* JADX INFO: renamed from: l */
    private Logger m165317l() {
        if (this.f187559g == null) {
            this.f187559g = new EventRecodingLogger(this, this.f187560h);
        }
        return this.f187559g;
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: a */
    public void mo165239a(String str, Throwable th) {
        m165318h().mo165239a(str, th);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: b */
    public void mo165240b(String str) {
        m165318h().mo165240b(str);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: c */
    public void mo165241c(String str, Object obj, Object obj2) {
        m165318h().mo165241c(str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: d */
    public void mo165242d(String str) {
        m165318h().mo165242d(str);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: e */
    public void mo165243e(String str, Object obj, Object obj2) {
        m165318h().mo165243e(str, obj, obj2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f187555b.equals(((SubstituteLogger) obj).f187555b);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: f */
    public void mo165244f(String str, Object obj) {
        m165318h().mo165244f(str, obj);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: g */
    public void mo165245g(String str, Throwable th) {
        m165318h().mo165245g(str, th);
    }

    @Override // org.slf4j.Logger
    public String getName() {
        return this.f187555b;
    }

    /* JADX INFO: renamed from: h */
    Logger m165318h() {
        if (this.f187556c != null) {
            return this.f187556c;
        }
        return this.f187561i ? NOPLogger.f187553c : m165317l();
    }

    public int hashCode() {
        return this.f187555b.hashCode();
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: i */
    public void mo165246i(String str) {
        m165318h().mo165246i(str);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: j */
    public boolean mo165247j() {
        return m165318h().mo165247j();
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: k */
    public void mo165248k(String str, Object... objArr) {
        m165318h().mo165248k(str, objArr);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: m */
    public void mo165249m(String str, Object obj) {
        m165318h().mo165249m(str, obj);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: n */
    public void mo165250n(String str) {
        m165318h().mo165250n(str);
    }

    /* JADX INFO: renamed from: o */
    public boolean m165319o() {
        Boolean bool = this.f187557d;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.f187558f = this.f187556c.getClass().getMethod("log", LoggingEvent.class);
            this.f187557d = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.f187557d = Boolean.FALSE;
        }
        return this.f187557d.booleanValue();
    }

    /* JADX INFO: renamed from: p */
    public boolean m165320p() {
        return this.f187556c instanceof NOPLogger;
    }

    /* JADX INFO: renamed from: q */
    public boolean m165321q() {
        return this.f187556c == null;
    }

    /* JADX INFO: renamed from: r */
    public void m165322r(LoggingEvent loggingEvent) {
        if (m165319o()) {
            try {
                this.f187558f.invoke(this.f187556c, loggingEvent);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public void m165323s(Logger logger) {
        this.f187556c = logger;
    }
}
