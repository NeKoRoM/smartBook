package org.slf4j.impl;

import android.util.Log;
import org.slf4j.helpers.FormattingTuple;
import org.slf4j.helpers.MarkerIgnoringBase;
import org.slf4j.helpers.MessageFormatter;

/* JADX INFO: loaded from: classes5.dex */
class AndroidLoggerAdapter extends MarkerIgnoringBase {
    AndroidLoggerAdapter(String str) {
        this.f187554b = str;
    }

    /* JADX INFO: renamed from: o */
    private void m165335o(int i3, String str, Object... objArr) {
        if (m165336p(i3)) {
            FormattingTuple formattingTupleM165300a = MessageFormatter.m165300a(str, objArr);
            m165338r(i3, formattingTupleM165300a.m165298a(), formattingTupleM165300a.m165299b());
        }
    }

    /* JADX INFO: renamed from: p */
    private boolean m165336p(int i3) {
        return Log.isLoggable(this.f187554b, i3);
    }

    /* JADX INFO: renamed from: q */
    private void m165337q(int i3, String str, Throwable th) {
        if (m165336p(i3)) {
            m165338r(i3, str, th);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m165338r(int i3, String str, Throwable th) {
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        Log.println(i3, this.f187554b, str);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: a */
    public void mo165239a(String str, Throwable th) {
        m165337q(6, str, th);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: b */
    public void mo165240b(String str) {
        m165337q(3, str, null);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: c */
    public void mo165241c(String str, Object obj, Object obj2) {
        m165335o(3, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: d */
    public void mo165242d(String str) {
        m165337q(6, str, null);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: e */
    public void mo165243e(String str, Object obj, Object obj2) {
        m165335o(2, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: f */
    public void mo165244f(String str, Object obj) {
        m165335o(3, str, obj);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: g */
    public void mo165245g(String str, Throwable th) {
        m165337q(2, str, th);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: i */
    public void mo165246i(String str) {
        m165337q(2, str, null);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: j */
    public boolean mo165247j() {
        return m165336p(3);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: k */
    public void mo165248k(String str, Object... objArr) {
        m165335o(3, str, objArr);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: m */
    public void mo165249m(String str, Object obj) {
        m165335o(2, str, obj);
    }

    @Override // org.slf4j.Logger
    /* JADX INFO: renamed from: n */
    public void mo165250n(String str) {
        m165337q(5, str, null);
    }
}
