package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class SharedPreferencesQueue {

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f91216a;

    /* JADX INFO: renamed from: b */
    private final String f91217b;

    /* JADX INFO: renamed from: c */
    private final String f91218c;

    /* JADX INFO: renamed from: e */
    private final Executor f91220e;

    /* JADX INFO: renamed from: d */
    final ArrayDeque f91219d = new ArrayDeque();

    /* JADX INFO: renamed from: f */
    private boolean f91221f = false;

    private SharedPreferencesQueue(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f91216a = sharedPreferences;
        this.f91217b = str;
        this.f91218c = str2;
        this.f91220e = executor;
    }

    /* JADX INFO: renamed from: b */
    private boolean m85467b(boolean z2) {
        if (z2 && !this.f91221f) {
            m85471i();
        }
        return z2;
    }

    /* JADX INFO: renamed from: c */
    static SharedPreferencesQueue m85468c(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        SharedPreferencesQueue sharedPreferencesQueue = new SharedPreferencesQueue(sharedPreferences, str, str2, executor);
        sharedPreferencesQueue.m85469d();
        return sharedPreferencesQueue;
    }

    /* JADX INFO: renamed from: d */
    private void m85469d() {
        synchronized (this.f91219d) {
            try {
                this.f91219d.clear();
                String string = this.f91216a.getString(this.f91217b, "");
                if (!TextUtils.isEmpty(string) && string.contains(this.f91218c)) {
                    String[] strArrSplit = string.split(this.f91218c, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f91219d.add(str);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m85470h() {
        synchronized (this.f91219d) {
            this.f91216a.edit().putString(this.f91217b, m85474g()).commit();
        }
    }

    /* JADX INFO: renamed from: i */
    private void m85471i() {
        this.f91220e.execute(new Runnable() { // from class: com.google.firebase.messaging.c0
            @Override // java.lang.Runnable
            public final void run() {
                this.f91280b.m85470h();
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public String m85472e() {
        String str;
        synchronized (this.f91219d) {
            str = (String) this.f91219d.peek();
        }
        return str;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85473f(Object obj) {
        boolean zM85467b;
        synchronized (this.f91219d) {
            zM85467b = m85467b(this.f91219d.remove(obj));
        }
        return zM85467b;
    }

    /* JADX INFO: renamed from: g */
    public String m85474g() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.f91219d.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(this.f91218c);
        }
        return sb.toString();
    }
}
