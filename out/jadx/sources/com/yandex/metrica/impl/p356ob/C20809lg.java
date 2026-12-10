package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lg */
/* JADX INFO: loaded from: classes7.dex */
public class C20809lg {

    /* JADX INFO: renamed from: i */
    private static final Map<C19887Bi.a, C20523b2.d> f148150i = Collections.unmodifiableMap(new a());

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f148151a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20253Q9 f148152b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceExecutorC21005sn f148153c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20111Kh f148154d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20146M2 f148155e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final InterfaceC21112wm f148156f;

    /* JADX INFO: renamed from: g */
    private e f148157g;

    /* JADX INFO: renamed from: h */
    private boolean f148158h = false;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lg$a */
    class a extends HashMap<C19887Bi.a, C20523b2.d> {
        a() {
            put(C19887Bi.a.CELL, C20523b2.d.CELL);
            put(C19887Bi.a.WIFI, C20523b2.d.WIFI);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lg$b */
    /* JADX INFO: loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C20809lg.m132578a(C20809lg.this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lg$c */
    class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f148160a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C20262Qi f148161b;

        c(List list, C20262Qi c20262Qi) {
            this.f148160a = list;
            this.f148161b = c20262Qi;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20809lg.m132580a(C20809lg.this, this.f148160a, this.f148161b.m131028C());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lg$d */
    /* JADX INFO: loaded from: classes8.dex */
    class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ e.a f148163a;

        d(e.a aVar) {
            this.f148163a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C20809lg.this.f148155e.m130773e()) {
                return;
            }
            C20809lg.this.f148154d.m130656b(this.f148163a);
            e.b bVar = new e.b(this.f148163a);
            InterfaceC21112wm interfaceC21112wm = C20809lg.this.f148156f;
            Context context = C20809lg.this.f148151a;
            ((C20977rm) interfaceC21112wm).getClass();
            C20523b2.d dVarM131838a = C20523b2.m131838a(context);
            bVar.m132595a(dVarM131838a);
            if (dVarM131838a == C20523b2.d.OFFLINE) {
                bVar.m132596a(e.b.a.OFFLINE);
            } else if (this.f148163a.f148172f.contains(dVarM131838a)) {
                bVar.m132596a(e.b.a.ERROR);
                try {
                    HttpsURLConnection httpsURLConnectionM131714a = C20219P0.m130902i().m130927x().m131714a(this.f148163a.f148168b);
                    for (Map.Entry<String, ? extends Collection<String>> entry : this.f148163a.f148170d.m131742a()) {
                        httpsURLConnectionM131714a.setRequestProperty(entry.getKey(), TextUtils.join(StringUtils.COMMA, entry.getValue()));
                    }
                    httpsURLConnectionM131714a.setInstanceFollowRedirects(true);
                    httpsURLConnectionM131714a.setRequestMethod(this.f148163a.f148169c);
                    int i3 = AbstractC20381Vd.a.f146494a;
                    httpsURLConnectionM131714a.setConnectTimeout(i3);
                    httpsURLConnectionM131714a.setReadTimeout(i3);
                    httpsURLConnectionM131714a.connect();
                    int responseCode = httpsURLConnectionM131714a.getResponseCode();
                    bVar.m132596a(e.b.a.COMPLETE);
                    bVar.m132597a(Integer.valueOf(responseCode));
                    try {
                        bVar.f148177e = C20368V0.m131471a(httpsURLConnectionM131714a.getInputStream(), 102400);
                    } catch (IOException unused) {
                    }
                    try {
                        bVar.f148178f = C20368V0.m131471a(httpsURLConnectionM131714a.getErrorStream(), 102400);
                    } catch (IOException unused2) {
                    }
                    bVar.m132599a(httpsURLConnectionM131714a.getHeaderFields());
                } catch (Throwable th) {
                    bVar.m132598a(th);
                }
            } else {
                bVar.m132596a(e.b.a.INCOMPATIBLE_NETWORK_TYPE);
            }
            C20809lg.m132579a(C20809lg.this, bVar);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lg$e */
    /* JADX INFO: loaded from: classes2.dex */
    public static class e {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final List<a> f148165a;

        /* JADX INFO: renamed from: b */
        @NonNull
        private final LinkedHashMap<String, Object> f148166b = new LinkedHashMap<>();

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lg$e$a */
        /* JADX INFO: loaded from: classes9.dex */
        public static class a {

            /* JADX INFO: renamed from: a */
            @NonNull
            public final String f148167a;

            /* JADX INFO: renamed from: b */
            @NonNull
            public final String f148168b;

            /* JADX INFO: renamed from: c */
            @NonNull
            public final String f148169c;

            /* JADX INFO: renamed from: d */
            @NonNull
            public final C20490Zm<String, String> f148170d;

            /* JADX INFO: renamed from: e */
            public final long f148171e;

            /* JADX INFO: renamed from: f */
            @NonNull
            public final List<C20523b2.d> f148172f;

            public a(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull C20490Zm<String, String> c20490Zm, long j3, @NonNull List<C20523b2.d> list) {
                this.f148167a = str;
                this.f148168b = str2;
                this.f148169c = str3;
                this.f148171e = j3;
                this.f148172f = list;
                this.f148170d = c20490Zm;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || a.class != obj.getClass()) {
                    return false;
                }
                return this.f148167a.equals(((a) obj).f148167a);
            }

            public int hashCode() {
                return this.f148167a.hashCode();
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lg$e$b */
        /* JADX INFO: loaded from: classes5.dex */
        public static class b {

            /* JADX INFO: renamed from: a */
            @NonNull
            private final a f148173a;

            /* JADX INFO: renamed from: b */
            @Nullable
            private a f148174b;

            /* JADX INFO: renamed from: c */
            @Nullable
            private C20523b2.d f148175c;

            /* JADX INFO: renamed from: d */
            @Nullable
            private Integer f148176d;

            /* JADX INFO: renamed from: e */
            @Nullable
            byte[] f148177e;

            /* JADX INFO: renamed from: f */
            @Nullable
            byte[] f148178f;

            /* JADX INFO: renamed from: g */
            @Nullable
            private Map<String, List<String>> f148179g;

            /* JADX INFO: renamed from: h */
            @Nullable
            private Throwable f148180h;

            /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lg$e$b$a */
            /* JADX INFO: loaded from: classes.dex */
            public enum a {
                OFFLINE,
                INCOMPATIBLE_NETWORK_TYPE,
                COMPLETE,
                ERROR
            }

            public b(@NonNull a aVar) {
                this.f148173a = aVar;
            }

            @Nullable
            /* JADX INFO: renamed from: a */
            public C20523b2.d m132594a() {
                return this.f148175c;
            }

            /* JADX INFO: renamed from: a */
            public void m132595a(@Nullable C20523b2.d dVar) {
                this.f148175c = dVar;
            }

            /* JADX INFO: renamed from: a */
            public void m132596a(@NonNull a aVar) {
                this.f148174b = aVar;
            }

            /* JADX INFO: renamed from: a */
            public void m132597a(@Nullable Integer num) {
                this.f148176d = num;
            }

            /* JADX INFO: renamed from: a */
            public void m132598a(@Nullable Throwable th) {
                this.f148180h = th;
            }

            /* JADX INFO: renamed from: a */
            public void m132599a(@Nullable Map<String, List<String>> map) {
                this.f148179g = map;
            }

            @Nullable
            /* JADX INFO: renamed from: b */
            public byte[] m132600b() {
                return this.f148178f;
            }

            @Nullable
            /* JADX INFO: renamed from: c */
            public Throwable m132601c() {
                return this.f148180h;
            }

            @NonNull
            /* JADX INFO: renamed from: d */
            public a m132602d() {
                return this.f148173a;
            }

            @Nullable
            /* JADX INFO: renamed from: e */
            public byte[] m132603e() {
                return this.f148177e;
            }

            @Nullable
            /* JADX INFO: renamed from: f */
            public Integer m132604f() {
                return this.f148176d;
            }

            @Nullable
            /* JADX INFO: renamed from: g */
            public Map<String, List<String>> m132605g() {
                return this.f148179g;
            }

            @Nullable
            /* JADX INFO: renamed from: h */
            public a m132606h() {
                return this.f148174b;
            }
        }

        public e(@NonNull List<a> list, @NonNull List<String> list2) {
            this.f148165a = list;
            if (C20345U2.m131423b(list2)) {
                return;
            }
            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                this.f148166b.put(it.next(), new Object());
            }
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public Set<String> m132589a() {
            HashSet hashSet = new HashSet();
            Iterator<String> it = this.f148166b.keySet().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                hashSet.add(it.next());
                i3++;
                if (i3 > 1000) {
                    break;
                }
            }
            return hashSet;
        }

        /* JADX INFO: renamed from: a */
        public boolean m132590a(@NonNull a aVar) {
            if (this.f148166b.get(aVar.f148167a) != null || this.f148165a.contains(aVar)) {
                return false;
            }
            this.f148165a.add(aVar);
            return true;
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public List<a> m132591b() {
            return this.f148165a;
        }

        /* JADX INFO: renamed from: b */
        public void m132592b(@NonNull a aVar) {
            this.f148166b.put(aVar.f148167a, new Object());
            this.f148165a.remove(aVar);
        }
    }

    @VisibleForTesting
    public C20809lg(@NonNull Context context, @NonNull C20253Q9 c20253q9, @NonNull C20146M2 c20146m2, @NonNull C20111Kh c20111Kh, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull InterfaceC21112wm interfaceC21112wm) {
        this.f148151a = context;
        this.f148152b = c20253q9;
        this.f148155e = c20146m2;
        this.f148154d = c20111Kh;
        this.f148157g = (e) c20253q9.m130988b();
        this.f148153c = interfaceExecutorC21005sn;
        this.f148156f = interfaceC21112wm;
    }

    /* JADX INFO: renamed from: a */
    static void m132578a(C20809lg c20809lg) {
        if (c20809lg.f148158h) {
            return;
        }
        e eVar = (e) c20809lg.f148152b.m130988b();
        c20809lg.f148157g = eVar;
        Iterator<e.a> it = eVar.m132591b().iterator();
        while (it.hasNext()) {
            c20809lg.m132583b(it.next());
        }
        c20809lg.f148158h = true;
    }

    /* JADX INFO: renamed from: a */
    static void m132579a(C20809lg c20809lg, e.b bVar) {
        synchronized (c20809lg) {
            c20809lg.f148157g.m132592b(bVar.f148173a);
            c20809lg.f148152b.m130987a(c20809lg.f148157g);
            c20809lg.f148154d.m130655a(bVar);
        }
    }

    /* JADX INFO: renamed from: a */
    static void m132580a(C20809lg c20809lg, List list, long j3) {
        Long l2;
        c20809lg.getClass();
        if (C20345U2.m131423b(list)) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C19887Bi c19887Bi = (C19887Bi) it.next();
            if (c19887Bi.f144894a != null && c19887Bi.f144895b != null && c19887Bi.f144896c != null && (l2 = c19887Bi.f144898e) != null && l2.longValue() >= 0 && !C20345U2.m131423b(c19887Bi.f144899f)) {
                String str = c19887Bi.f144894a;
                String str2 = c19887Bi.f144895b;
                String str3 = c19887Bi.f144896c;
                List<Pair<String, String>> list2 = c19887Bi.f144897d;
                C20490Zm c20490Zm = new C20490Zm(false);
                for (Pair<String, String> pair : list2) {
                    c20490Zm.m131741a(pair.first, pair.second);
                }
                long millis = TimeUnit.SECONDS.toMillis(c19887Bi.f144898e.longValue() + j3);
                List<C19887Bi.a> list3 = c19887Bi.f144899f;
                ArrayList arrayList = new ArrayList(list3.size());
                Iterator<C19887Bi.a> it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList.add(f148150i.get(it2.next()));
                }
                c20809lg.m132581a(new e.a(str, str2, str3, c20490Zm, millis, arrayList));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m132581a(@NonNull e.a aVar) {
        boolean zM132590a = this.f148157g.m132590a(aVar);
        if (zM132590a) {
            m132583b(aVar);
            this.f148154d.m130654a(aVar);
        }
        this.f148152b.m130987a(this.f148157g);
        return zM132590a;
    }

    /* JADX INFO: renamed from: b */
    private void m132583b(@NonNull e.a aVar) {
        long jMax = Math.max(aVar.f148171e - System.currentTimeMillis(), 0L);
        ((C20978rn) this.f148153c).m132898a(new d(aVar), Math.max(C21089w.f149096c, jMax));
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m132587a() {
        ((C20978rn) this.f148153c).execute(new b());
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m132588a(@NonNull C20262Qi c20262Qi) {
        List<C19887Bi> listM131034I = c20262Qi.m131034I();
        ((C20978rn) this.f148153c).execute(new c(listM131034I, c20262Qi));
    }
}
