package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashSet;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M2 */
/* JADX INFO: loaded from: classes7.dex */
public class C20146M2 {

    /* JADX INFO: renamed from: a */
    private final a f145658a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private Boolean f145659b;

    /* JADX INFO: renamed from: c */
    private final HashSet<String> f145660c = new HashSet<>();

    /* JADX INFO: renamed from: d */
    private final HashSet<String> f145661d = new HashSet<>();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M2$a */
    public interface a {
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M2$b */
    public static class b implements a {

        /* JADX INFO: renamed from: a */
        private final C20053I9 f145662a;

        public b(@NonNull C20053I9 c20053i9) {
            this.f145662a = c20053i9;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public Boolean m130774a() {
            return this.f145662a.m130499e();
        }

        /* JADX INFO: renamed from: a */
        public void m130775a(boolean z2) {
            this.f145662a.m130492b(z2).m130433c();
        }
    }

    public C20146M2(@NonNull a aVar) {
        this.f145658a = aVar;
        this.f145659b = ((b) aVar).m130774a();
    }

    /* JADX INFO: renamed from: b */
    private boolean m130767b() {
        Boolean bool = this.f145659b;
        if (bool == null) {
            return !this.f145660c.isEmpty() || this.f145661d.isEmpty();
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m130768a(@Nullable Boolean bool) {
        try {
            if (C20345U2.m131418a(bool) || this.f145659b == null) {
                boolean zEquals = Boolean.FALSE.equals(bool);
                this.f145659b = Boolean.valueOf(zEquals);
                ((b) this.f145658a).m130775a(zEquals);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m130769a(@NonNull String str, @Nullable Boolean bool) {
        try {
            if (C20345U2.m131418a(bool) || (!this.f145661d.contains(str) && !this.f145660c.contains(str))) {
                Boolean bool2 = Boolean.TRUE;
                if (bool == null) {
                    bool = bool2;
                }
                if (bool.booleanValue()) {
                    this.f145661d.add(str);
                    this.f145660c.remove(str);
                } else {
                    this.f145660c.add(str);
                    this.f145661d.remove(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m130770a() {
        Boolean bool;
        try {
            bool = this.f145659b;
        } catch (Throwable th) {
            throw th;
        }
        return bool == null ? this.f145661d.isEmpty() : bool.booleanValue();
    }

    /* JADX INFO: renamed from: c */
    public synchronized boolean m130771c() {
        boolean zBooleanValue;
        try {
            Boolean bool = this.f145659b;
            if (bool == null) {
                zBooleanValue = this.f145661d.isEmpty() && this.f145660c.isEmpty();
            } else {
                zBooleanValue = bool.booleanValue();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: d */
    public synchronized boolean m130772d() {
        return m130767b();
    }

    /* JADX INFO: renamed from: e */
    public synchronized boolean m130773e() {
        return m130767b();
    }
}
