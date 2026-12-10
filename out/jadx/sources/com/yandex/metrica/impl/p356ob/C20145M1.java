package com.yandex.metrica.impl.p356ob;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M1 */
/* JADX INFO: loaded from: classes.dex */
public class C20145M1 implements InterfaceC20195O1 {

    /* JADX INFO: renamed from: a */
    private final C20490Zm<String, Integer> f145652a = new C20490Zm<>();

    /* JADX INFO: renamed from: b */
    private final Map<e, d> f145653b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    private final Map<e, d> f145654c = new LinkedHashMap();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M1$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a implements d {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.C20145M1.d
        /* JADX INFO: renamed from: a */
        public boolean mo130766a(@NonNull Intent intent, @NonNull C20145M1 c20145m1) {
            return C20145M1.m130756a(C20145M1.this, intent);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M1$b */
    class b implements d {
        b() {
        }

        @Override // com.yandex.metrica.impl.p356ob.C20145M1.d
        /* JADX INFO: renamed from: a */
        public boolean mo130766a(@NonNull Intent intent, @NonNull C20145M1 c20145m1) {
            return C20145M1.this.m130760e(intent);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M1$c */
    /* JADX INFO: loaded from: classes5.dex */
    class c implements d {
        c() {
        }

        @Override // com.yandex.metrica.impl.p356ob.C20145M1.d
        /* JADX INFO: renamed from: a */
        public boolean mo130766a(@NonNull Intent intent, @NonNull C20145M1 c20145m1) {
            return C20145M1.this.m130760e(intent) && C20145M1.m130755a(C20145M1.this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M1$d */
    /* JADX INFO: loaded from: classes13.dex */
    interface d {
        /* JADX INFO: renamed from: a */
        boolean mo130766a(@NonNull Intent intent, @NonNull C20145M1 c20145m1);
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M1$e */
    /* JADX INFO: loaded from: classes2.dex */
    interface e {
        /* JADX INFO: renamed from: a */
        void mo130229a(@NonNull Intent intent);
    }

    /* JADX INFO: renamed from: a */
    private void m130754a(@NonNull Intent intent, @NonNull Map<e, d> map) {
        for (Map.Entry<e, d> entry : map.entrySet()) {
            if (entry.getValue().mo130766a(intent, this)) {
                entry.getKey().mo130229a(intent);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    static boolean m130755a(C20145M1 c20145m1) {
        return c20145m1.m130758c() == 0;
    }

    /* JADX INFO: renamed from: a */
    static boolean m130756a(C20145M1 c20145m1, Intent intent) {
        return c20145m1.m130760e(intent) && c20145m1.m130758c() == 1;
    }

    /* JADX INFO: renamed from: c */
    private int m130758c() {
        Collection<Integer> collectionM131740a = this.f145652a.m131740a("com.yandex.metrica.IMetricaService");
        int i3 = 0;
        if (!C20345U2.m131423b(collectionM131740a)) {
            Iterator<Integer> it = collectionM131740a.iterator();
            while (it.hasNext()) {
                if (it.next().intValue() != Process.myPid()) {
                    i3++;
                }
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: d */
    private int m130759d(@NonNull Intent intent) {
        Uri data = intent.getData();
        if (data != null && data.getPath().equals("/client")) {
            try {
                return Integer.parseInt(data.getQueryParameter("pid"));
            } catch (Throwable unused) {
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public boolean m130760e(@NonNull Intent intent) {
        if ("com.yandex.metrica.IMetricaService".equals(intent.getAction())) {
            return !(m130759d(intent) == Process.myPid());
        }
        return false;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    /* JADX INFO: renamed from: a */
    public void mo130070a(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                this.f145652a.m131741a(action, Integer.valueOf(m130759d(intent)));
            }
            m130754a(intent, this.f145653b);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m130761a(@NonNull e eVar) {
        this.f145654c.put(eVar, new c());
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    /* JADX INFO: renamed from: b */
    public void mo130078b(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                this.f145652a.m131744b(action, Integer.valueOf(m130759d(intent)));
            }
            m130754a(intent, this.f145654c);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m130762b(@NonNull e eVar) {
        this.f145653b.put(eVar, new C20170N1(this));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    /* JADX INFO: renamed from: c */
    public void mo130080c(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                this.f145652a.m131741a(action, Integer.valueOf(m130759d(intent)));
            }
            m130754a(intent, this.f145653b);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m130763c(@NonNull e eVar) {
        this.f145654c.put(eVar, new C20170N1(this));
    }

    /* JADX INFO: renamed from: d */
    public void m130764d(@NonNull e eVar) {
        this.f145653b.put(eVar, new a());
    }

    /* JADX INFO: renamed from: e */
    public void m130765e(@NonNull e eVar) {
        this.f145653b.put(eVar, new b());
    }
}
