package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.C19817i;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qg */
/* JADX INFO: loaded from: classes12.dex */
public class C20944qg {

    /* JADX INFO: renamed from: a */
    private final Map<String, C20917pg> f148504a = new HashMap();

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C21025tg f148505b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceExecutorC21005sn f148506c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qg$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f148507a;

        a(Context context) {
            this.f148507a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21025tg c21025tg = C20944qg.this.f148505b;
            Context context = this.f148507a;
            c21025tg.getClass();
            C20796l3.m132537a(context);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qg$b */
    /* JADX INFO: loaded from: classes10.dex */
    private static class b {

        /* JADX INFO: renamed from: a */
        private static final C20944qg f148509a = new C20944qg(C20442Y.m131616g().m131619c(), new C21025tg());
    }

    @VisibleForTesting
    C20944qg(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C21025tg c21025tg) {
        this.f148506c = interfaceExecutorC21005sn;
        this.f148505b = c21025tg;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C20944qg m132813a() {
        return b.f148509a;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    private C20917pg m132815b(@NonNull Context context, @NonNull String str) {
        this.f148505b.getClass();
        if (C20796l3.m132551k() == null) {
            ((C20978rn) this.f148506c).execute(new a(context));
        }
        C20917pg c20917pg = new C20917pg(this.f148506c, context, str);
        this.f148504a.put(str, c20917pg);
        return c20917pg;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20917pg m132816a(@NonNull Context context, @NonNull C19817i c19817i) {
        C20917pg c20917pg = this.f148504a.get(c19817i.apiKey);
        if (c20917pg == null) {
            synchronized (this.f148504a) {
                try {
                    c20917pg = this.f148504a.get(c19817i.apiKey);
                    if (c20917pg == null) {
                        C20917pg c20917pgM132815b = m132815b(context, c19817i.apiKey);
                        c20917pgM132815b.m132778a(c19817i);
                        c20917pg = c20917pgM132815b;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c20917pg;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20917pg m132817a(@NonNull Context context, @NonNull String str) {
        C20917pg c20917pg = this.f148504a.get(str);
        if (c20917pg == null) {
            synchronized (this.f148504a) {
                try {
                    c20917pg = this.f148504a.get(str);
                    if (c20917pg == null) {
                        C20917pg c20917pgM132815b = m132815b(context, str);
                        c20917pgM132815b.m132779d(str);
                        c20917pg = c20917pgM132815b;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c20917pg;
    }
}
