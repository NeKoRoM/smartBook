package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.p1 */
/* JADX INFO: loaded from: classes.dex */
public final class C20902p1 {

    /* JADX INFO: renamed from: c */
    private static volatile C20902p1 f148358c;

    /* JADX INFO: renamed from: d */
    private static final Object f148359d = new Object();

    /* JADX INFO: renamed from: a */
    @NonNull
    private List<String> f148360a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final List<a> f148361b = new ArrayList();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.p1$a */
    /* JADX INFO: loaded from: classes14.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo132120a();
    }

    @VisibleForTesting
    C20902p1(Context context) {
        synchronized (this) {
            this.f148360a = m132741a(context.getResources().getConfiguration());
        }
    }

    /* JADX INFO: renamed from: a */
    public static C20902p1 m132740a(@NonNull Context context) {
        if (f148358c == null) {
            synchronized (f148359d) {
                try {
                    if (f148358c == null) {
                        f148358c = new C20902p1(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f148358c;
    }

    /* JADX INFO: renamed from: a */
    private List<String> m132741a(@NonNull Configuration configuration) {
        if (!C20345U2.m131417a(24)) {
            return Collections.singletonList(C20523b2.m131840a(configuration.locale));
        }
        ArrayList arrayList = new ArrayList();
        LocaleList locales = configuration.getLocales();
        if (locales != null) {
            Intrinsics.m151743i(locales, "configuration.locales ?: return result");
            int size = locales.size();
            for (int i3 = 0; i3 < size; i3++) {
                Locale locale = locales.get(i3);
                if (locale != null) {
                    String strM131840a = C20523b2.m131840a(locale);
                    Intrinsics.m151743i(strM131840a, "PhoneUtils.normalizedLocale(it)");
                    arrayList.add(strM131840a);
                }
            }
        }
        return arrayList;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public List<String> m132742a() {
        return this.f148360a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m132743a(@NonNull a aVar) {
        this.f148361b.add(aVar);
    }

    /* JADX INFO: renamed from: b */
    public void m132744b(@NonNull Configuration configuration) {
        ArrayList arrayList;
        synchronized (this) {
            this.f148360a = m132741a(configuration);
            arrayList = new ArrayList(this.f148361b);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a) it.next()).mo132120a();
        }
    }
}
