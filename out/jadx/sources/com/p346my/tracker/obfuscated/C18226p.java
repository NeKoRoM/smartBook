package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;
import com.p346my.tracker.MyTracker;
import com.p346my.tracker.ads.AdEvent;
import com.p346my.tracker.miniapps.MiniAppEvent;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.p */
/* JADX INFO: loaded from: classes4.dex */
public final class C18226p {

    /* JADX INFO: renamed from: b */
    final C18153a1 f130022b;

    /* JADX INFO: renamed from: c */
    final Context f130023c;

    /* JADX INFO: renamed from: d */
    final b f130024d;

    /* JADX INFO: renamed from: e */
    C18202k0 f130025e;

    /* JADX INFO: renamed from: a */
    final Map<Integer, Long> f130021a = new HashMap();

    /* JADX INFO: renamed from: f */
    long f130026f = 0;

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.p$a */
    /* JADX INFO: loaded from: classes8.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo118528a(List<C18166d> list);
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.p$b */
    /* JADX INFO: loaded from: classes12.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo118605a();

        /* JADX INFO: renamed from: a */
        void mo118606a(String str);
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.p$c */
    /* JADX INFO: loaded from: classes14.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo118851a(List<C18256v> list);
    }

    private C18226p(C18153a1 c18153a1, b bVar, Context context) {
        this.f130022b = c18153a1;
        this.f130024d = bVar;
        this.f130023c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C18226p m118752a(C18153a1 c18153a1, b bVar, Context context) {
        return new C18226p(c18153a1, bVar, context);
    }

    /* JADX INFO: renamed from: a */
    private static Map<String, String> m118753a(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        return new HashMap(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118754a(int i3, byte[] bArr, boolean z2, boolean z3, long j3, Runnable runnable) {
        if (!m118777a(this.f130025e) && this.f130025e.m118684a(i3, bArr, z2, z3, j3)) {
            m118837b();
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118755a(long j3) {
        if (m118777a(this.f130025e)) {
            return;
        }
        boolean zM118713d = this.f130025e.m118713d(j3, C18237r0.m118877a(this.f130023c).m118910m());
        if (this.f130025e.m118685a(j3)) {
            zM118713d = true;
        }
        if (zM118713d) {
            m118840b((MyTracker.FlushListener) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118756a(long j3, float f3) {
        if (m118777a(this.f130025e) || m118776a(25, j3)) {
            return;
        }
        long j4 = (long) (f3 * 1000.0f);
        this.f130025e.m118686a(j4, C18272y0.m119106b(j3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118757a(long j3, float f3, float f4, float f5) {
        if (m118777a(this.f130025e) || m118776a(27, j3)) {
            return;
        }
        long jM119106b = C18272y0.m119106b(j3);
        this.f130025e.m118687a((long) (f3 * 1000.0f), (long) (f4 * 1000.0f), (long) (f5 * 1000.0f), jM119106b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118758a(long j3, String str, C18232q0.a aVar, long j4) {
        if (!m118777a(this.f130025e) && this.f130025e.m118688a(j3, str, aVar, j4)) {
            C18237r0.m118877a(this.f130023c).m118890c(j4);
            this.f130026f = j4;
            m118837b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118759a(AdEvent adEvent, long j3) {
        if (!m118777a(this.f130025e) && this.f130025e.m118689a(adEvent, j3)) {
            m118837b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118760a(MiniAppEvent miniAppEvent, long j3) {
        if (m118777a(this.f130025e) || m118778a(miniAppEvent.name) || m118788b(miniAppEvent.eventParams) || !this.f130025e.m118690a(miniAppEvent, j3)) {
            return;
        }
        m118837b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118761a(a aVar, List list) {
        if (m118777a(this.f130025e)) {
            aVar.mo118528a(Collections.EMPTY_LIST);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f130025e.m118679a((C18166d) it.next());
        }
        aVar.mo118528a(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118762a(c cVar, List list) {
        if (m118777a(this.f130025e)) {
            cVar.mo118851a(Collections.EMPTY_LIST);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f130025e.m118680a((C18256v) it.next());
        }
        cVar.mo118851a(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118764a(String str, long j3) {
        if (!m118777a(this.f130025e) && this.f130025e.m118693a(str, j3)) {
            m118837b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118765a(String str, String str2, long j3) {
        if (!m118777a(this.f130025e) && this.f130025e.m118694a(str, str2, j3)) {
            m118837b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118766a(String str, String str2, long j3, long j4, long j5) {
        if (!m118777a(this.f130025e) && this.f130025e.m118695a(str, str2, j3, j4, j5)) {
            m118837b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118767a(String str, String str2, long j3, Runnable runnable) {
        if (m118777a(this.f130025e)) {
            return;
        }
        if (this.f130025e.m118707b(str, str2, j3)) {
            m118837b();
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118768a(String str, String str2, String str3, String str4, String str5, long j3) {
        if (!m118777a(this.f130025e) && this.f130025e.m118696a(str, str2, str3, str4, str5, j3)) {
            C18237r0.m118877a(this.f130023c).m118890c(j3);
            this.f130026f = j3;
            m118837b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118769a(List list) {
        if (m118777a(this.f130025e)) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C18166d c18166d = (C18166d) it.next();
            this.f130025e.m118691a(c18166d, (Map<String, String>) null);
            this.f130025e.m118703b(c18166d);
        }
        m118837b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118770a(Map map, int i3, long j3) {
        if (m118777a(this.f130025e) || m118788b((Map<String, String>) map) || !this.f130025e.m118682a(i3, (Map<String, String>) map, j3)) {
            return;
        }
        m118837b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118771a(Map map, long j3) {
        if (m118777a(this.f130025e) || m118788b((Map<String, String>) map) || !this.f130025e.m118699a((Map<String, String>) map, j3)) {
            return;
        }
        m118837b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118772a(Map map, String str, long j3) {
        if (m118777a(this.f130025e) || m118788b((Map<String, String>) map) || m118778a(str) || !this.f130025e.m118698a(str, (Map<String, String>) map, j3)) {
            return;
        }
        m118837b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118773a(Map map, String str, String str2, long j3) {
        if (m118777a(this.f130025e) || m118788b((Map<String, String>) map) || !this.f130025e.m118697a(str, str2, (Map<String, String>) map, j3)) {
            return;
        }
        m118837b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118774a(Map map, String str, String str2, String str3, long j3, JSONObject jSONObject, Map map2) {
        C18166d c18166dM118534a;
        if (m118777a(this.f130025e) || m118788b((Map<String, String>) map) || (c18166dM118534a = C18166d.m118534a(str, str2, str3, 0, j3)) == null) {
            return;
        }
        c18166dM118534a.m118536a(jSONObject);
        if (this.f130025e.m118691a(c18166dM118534a, (Map<String, String>) map2)) {
            m118837b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118775a(Map map, JSONObject jSONObject, String str, long j3, JSONObject jSONObject2, Map map2) {
        if (m118777a(this.f130025e) || m118788b((Map<String, String>) map)) {
            return;
        }
        if (this.f130025e.m118692a(C18256v.m119059a(jSONObject, str, j3).m119061a(jSONObject2), (Map<String, String>) map2)) {
            m118837b();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m118776a(int i3, long j3) {
        Long l2 = this.f130021a.get(Integer.valueOf(i3));
        if (l2 == null || j3 - l2.longValue() >= 800) {
            this.f130021a.put(Integer.valueOf(i3), Long.valueOf(j3));
            return false;
        }
        C18276z0.m119114a(String.format(Locale.ENGLISH, "EventTracker: event with type %d was throttled", Integer.valueOf(i3)));
        return true;
    }

    /* JADX INFO: renamed from: a */
    static boolean m118777a(C18202k0 c18202k0) {
        if (c18202k0 != null) {
            return false;
        }
        C18276z0.m119118b("EventTracker error: repository is null");
        return true;
    }

    /* JADX INFO: renamed from: a */
    static boolean m118778a(String str) {
        if (str == null || str.length() <= 255) {
            return false;
        }
        C18276z0.m119118b("EventTracker error: length of the string " + str + " is more than 255, event ignored");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m118779b(long j3, float f3) {
        if (m118777a(this.f130025e) || m118776a(28, j3)) {
            return;
        }
        long j4 = (long) (f3 * 1000.0f);
        this.f130025e.m118705b(j4, C18272y0.m119106b(j3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m118780b(long j3, float f3, float f4, float f5) {
        if (m118777a(this.f130025e) || m118776a(26, j3)) {
            return;
        }
        long jM119106b = C18272y0.m119106b(j3);
        this.f130025e.m118706b((long) (f3 * 1000.0f), (long) (f4 * 1000.0f), (long) (f5 * 1000.0f), jM119106b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m118781b(a aVar) {
        aVar.mo118528a(m118777a(this.f130025e) ? Collections.EMPTY_LIST : this.f130025e.m118678a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m118782b(c cVar) {
        cVar.mo118851a(m118777a(this.f130025e) ? Collections.EMPTY_LIST : this.f130025e.m118700b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m118784b(String str, String str2, long j3, long j4, long j5) {
        if (!m118777a(this.f130025e) && this.f130025e.m118708b(str, str2, j3, j4, j5)) {
            m118837b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m118785b(List list) {
        if (m118777a(this.f130025e)) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C18256v c18256v = (C18256v) it.next();
            this.f130025e.m118692a(c18256v, (Map<String, String>) null);
            this.f130025e.m118704b(c18256v);
        }
        m118837b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m118786b(Map map, long j3) {
        if (m118777a(this.f130025e) || m118788b((Map<String, String>) map) || !this.f130025e.m118710b((Map<String, String>) map, j3)) {
            return;
        }
        m118837b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m118787b(Map map, String str, String str2, long j3) {
        if (m118777a(this.f130025e) || m118788b((Map<String, String>) map) || !this.f130025e.m118709b(str, str2, (Map<String, String>) map, j3)) {
            return;
        }
        m118837b();
    }

    /* JADX INFO: renamed from: b */
    static boolean m118788b(Map<String, String> map) {
        if (map == null) {
            return false;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (m118778a(entry.getKey()) || m118778a(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m118789c(long j3, float f3) {
        if (m118777a(this.f130025e) || m118776a(29, j3)) {
            return;
        }
        long j4 = (long) (f3 * 1000.0f);
        this.f130025e.m118712c(j4, C18272y0.m119106b(j3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m118790c(MyTracker.FlushListener flushListener) {
        if (m118777a(this.f130025e)) {
            return;
        }
        m118840b(flushListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void m118792d() {
        if (this.f130025e != null) {
            C18276z0.m119118b("EventTracker error: tracker has already been initialized");
            return;
        }
        C18202k0 c18202k0M118674a = C18202k0.m118674a(this.f130022b, this.f130023c);
        this.f130025e = c18202k0M118674a;
        if (m118777a(c18202k0M118674a)) {
            return;
        }
        this.f130026f = C18237r0.m118877a(this.f130023c).m118906k();
        m118837b();
    }

    /* JADX INFO: renamed from: a */
    public void m118816a() {
        m118822a((MyTracker.FlushListener) null);
    }

    /* JADX INFO: renamed from: a */
    public void m118817a(final float f3) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.c3
            @Override // java.lang.Runnable
            public final void run() {
                this.f129781b.m118756a(jCurrentTimeMillis, f3);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118818a(final float f3, final float f4, final float f5) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.g2
            @Override // java.lang.Runnable
            public final void run() {
                this.f129847b.m118757a(jCurrentTimeMillis, f3, f4, f5);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118819a(final int i3, Map<String, String> map) {
        final long jM119104a = C18272y0.m119104a();
        final Map<String, String> mapM118753a = m118753a(map);
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.x2
            @Override // java.lang.Runnable
            public final void run() {
                this.f130338b.m118770a(mapM118753a, i3, jM119104a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118820a(final int i3, final byte[] bArr, final boolean z2, final boolean z3, final Runnable runnable) {
        final long jM119104a = C18272y0.m119104a();
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.o2
            @Override // java.lang.Runnable
            public final void run() {
                this.f130012b.m118754a(i3, bArr, z2, z3, jM119104a, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118821a(final long j3, final String str, final C18232q0.a aVar) {
        final long jM119104a = C18272y0.m119104a();
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.f3
            @Override // java.lang.Runnable
            public final void run() {
                this.f129829b.m118758a(j3, str, aVar, jM119104a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118822a(final MyTracker.FlushListener flushListener) {
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.z2
            @Override // java.lang.Runnable
            public final void run() {
                this.f130355b.m118790c(flushListener);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118823a(final AdEvent adEvent) {
        final long jM119104a = C18272y0.m119104a();
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.s2
            @Override // java.lang.Runnable
            public final void run() {
                this.f130230b.m118759a(adEvent, jM119104a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118824a(final MiniAppEvent miniAppEvent) {
        final long jM119104a = C18272y0.m119104a();
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.m2
            @Override // java.lang.Runnable
            public final void run() {
                this.f129986b.m118760a(miniAppEvent, jM119104a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118825a(final a aVar) {
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.h3
            @Override // java.lang.Runnable
            public final void run() {
                this.f129876b.m118781b(aVar);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118826a(final c cVar) {
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.e3
            @Override // java.lang.Runnable
            public final void run() {
                this.f129811b.m118782b(cVar);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118827a(final String str, final String str2) {
        final long jM119104a = C18272y0.m119104a();
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.u2
            @Override // java.lang.Runnable
            public final void run() {
                this.f130286b.m118765a(str, str2, jM119104a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118828a(final String str, final String str2, final long j3, final long j4) {
        final long jM119104a = C18272y0.m119104a();
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.f2
            @Override // java.lang.Runnable
            public final void run() {
                this.f129823b.m118766a(str, str2, j3, j4, jM119104a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118829a(final String str, final String str2, final Runnable runnable) {
        final long jM119104a = C18272y0.m119104a();
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.y2
            @Override // java.lang.Runnable
            public final void run() {
                this.f130346b.m118767a(str, str2, jM119104a, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118830a(final String str, final String str2, final String str3, final String str4, final String str5) {
        final long jM119104a = C18272y0.m119104a();
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.t2
            @Override // java.lang.Runnable
            public final void run() {
                this.f130270b.m118768a(str, str2, str3, str4, str5, jM119104a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118831a(final String str, final String str2, Map<String, String> map) {
        final long jM119104a = C18272y0.m119104a();
        final Map<String, String> mapM118753a = m118753a(map);
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.l2
            @Override // java.lang.Runnable
            public final void run() {
                this.f129946b.m118773a(mapM118753a, str, str2, jM119104a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118832a(final String str, Map<String, String> map) {
        final long jM119104a = C18272y0.m119104a();
        final Map<String, String> mapM118753a = m118753a(map);
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.v2
            @Override // java.lang.Runnable
            public final void run() {
                this.f130302b.m118772a(mapM118753a, str, jM119104a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118833a(final List<C18166d> list, final a aVar) {
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.g3
            @Override // java.lang.Runnable
            public final void run() {
                this.f129852b.m118761a(aVar, list);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118834a(final List<C18256v> list, final c cVar) {
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.c2
            @Override // java.lang.Runnable
            public final void run() {
                this.f129778b.m118762a(cVar, list);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118835a(final JSONObject jSONObject, final String str, final String str2, final String str3, final Map<String, String> map) {
        final long jM119104a = C18272y0.m119104a();
        final Map<String, String> mapM118753a = m118753a(map);
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.n2
            @Override // java.lang.Runnable
            public final void run() {
                this.f129997b.m118774a(mapM118753a, str, str2, str3, jM119104a, jSONObject, map);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m118836a(final JSONObject jSONObject, final JSONObject jSONObject2, final String str, final Map<String, String> map) {
        final long jM119104a = C18272y0.m119104a();
        final Map<String, String> mapM118753a = m118753a(map);
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.r2
            @Override // java.lang.Runnable
            public final void run() {
                this.f130073b.m118775a(mapM118753a, jSONObject2, str, jM119104a, jSONObject, map);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    void m118837b() {
        int iM118468f;
        C18202k0 c18202k0 = this.f130025e;
        if (c18202k0 == null) {
            return;
        }
        if (c18202k0.m118711c() != 0 || ((iM118468f = this.f130022b.m118468f()) > 0 && C18272y0.m119104a() - this.f130026f <= iM118468f)) {
            m118840b((MyTracker.FlushListener) null);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m118838b(final float f3) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.q2
            @Override // java.lang.Runnable
            public final void run() {
                this.f130054b.m118779b(jCurrentTimeMillis, f3);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void m118839b(final float f3, final float f4, final float f5) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.h2
            @Override // java.lang.Runnable
            public final void run() {
                this.f129871b.m118780b(jCurrentTimeMillis, f3, f4, f5);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    void m118840b(MyTracker.FlushListener flushListener) {
        if (this.f130025e == null) {
            return;
        }
        this.f130024d.mo118605a();
        AbstractC18275z.b<String> bVarM118677a = this.f130025e.m118677a(flushListener);
        if (bVarM118677a == null) {
            return;
        }
        String strM119112a = bVarM118677a.m119112a();
        if (TextUtils.isEmpty(strM119112a)) {
            return;
        }
        this.f130024d.mo118606a(strM119112a);
    }

    /* JADX INFO: renamed from: b */
    public void m118841b(final String str) {
        final long jM119104a = C18272y0.m119104a();
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.k2
            @Override // java.lang.Runnable
            public final void run() {
                this.f129937b.m118764a(str, jM119104a);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void m118842b(final String str, final String str2, final long j3, final long j4) {
        final long jM119104a = C18272y0.m119104a();
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.w2
            @Override // java.lang.Runnable
            public final void run() {
                this.f130329b.m118784b(str, str2, j3, j4, jM119104a);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void m118843b(final String str, final String str2, Map<String, String> map) {
        final long jM119104a = C18272y0.m119104a();
        final Map<String, String> mapM118753a = m118753a(map);
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.e2
            @Override // java.lang.Runnable
            public final void run() {
                this.f129806b.m118787b(mapM118753a, str, str2, jM119104a);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public void m118844c() {
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.d2
            @Override // java.lang.Runnable
            public final void run() {
                this.f129798b.m118792d();
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public void m118845c(final float f3) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.p2
            @Override // java.lang.Runnable
            public final void run() {
                this.f130032b.m118789c(jCurrentTimeMillis, f3);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public void m118846c(final List<C18166d> list) {
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.d3
            @Override // java.lang.Runnable
            public final void run() {
                this.f129799b.m118769a(list);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public void m118847c(Map<String, String> map) {
        final long jM119104a = C18272y0.m119104a();
        final Map<String, String> mapM118753a = m118753a(map);
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.b3
            @Override // java.lang.Runnable
            public final void run() {
                this.f129770b.m118771a(mapM118753a, jM119104a);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public void m118848d(final List<C18256v> list) {
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.j2
            @Override // java.lang.Runnable
            public final void run() {
                this.f129918b.m118785b(list);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public void m118849d(Map<String, String> map) {
        final long jM119104a = C18272y0.m119104a();
        final Map<String, String> mapM118753a = m118753a(map);
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.a3
            @Override // java.lang.Runnable
            public final void run() {
                this.f129746b.m118786b(mapM118753a, jM119104a);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public void m118850e() {
        final long jM119104a = C18272y0.m119104a();
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.i2
            @Override // java.lang.Runnable
            public final void run() {
                this.f129910b.m118755a(jM119104a);
            }
        });
    }
}
