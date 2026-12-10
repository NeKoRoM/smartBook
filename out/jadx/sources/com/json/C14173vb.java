package com.json;

import android.util.Log;
import android.util.Pair;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.ironsource.vb */
/* JADX INFO: loaded from: classes.dex */
public class C14173vb {

    /* JADX INFO: renamed from: e */
    private static final String f104286e = "EventsTracker";

    /* JADX INFO: renamed from: a */
    private InterfaceC14101td f104287a;

    /* JADX INFO: renamed from: b */
    private C13906pb f104288b;

    /* JADX INFO: renamed from: c */
    private InterfaceC13660ke f104289c;

    /* JADX INFO: renamed from: d */
    private ExecutorService f104290d;

    /* JADX INFO: renamed from: com.ironsource.vb$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f104291a;

        a(String str) {
            this.f104291a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C14186vo c14186vo = new C14186vo();
                ArrayList<Pair<String, String>> arrayListM97402d = C14173vb.this.f104288b.m97402d();
                if (C13293am.f99295b.equals(C14173vb.this.f104288b.m97403e())) {
                    c14186vo = C13477ff.m94668b(C14173vb.this.f104288b.m97400b(), this.f104291a, arrayListM97402d);
                } else if (C13293am.f99294a.equals(C14173vb.this.f104288b.m97403e())) {
                    c14186vo = C13477ff.m94661a(C14173vb.this.f104288b.m97400b(), this.f104291a, arrayListM97402d);
                }
                C14173vb.this.m98637a("response status code: " + c14186vo.f104340a);
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
            }
        }
    }

    public C14173vb(C13906pb c13906pb, InterfaceC14101td interfaceC14101td) {
        if (c13906pb == null) {
            throw new InvalidParameterException("Null configuration not supported ");
        }
        if (c13906pb.m97401c() == null) {
            throw new InvalidParameterException("Null formatter not supported ");
        }
        this.f104288b = c13906pb;
        this.f104287a = interfaceC14101td;
        this.f104289c = c13906pb.m97401c();
        this.f104290d = Executors.newSingleThreadExecutor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m98637a(String str) {
        if (this.f104288b.m97404f()) {
            Log.d(f104286e, str);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m98638a(Map<String, Object> map, Map<String, Object> map2) {
        try {
            map.putAll(map2);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m98639b(String str) {
        this.f104290d.submit(new a(str));
    }

    /* JADX INFO: renamed from: a */
    public void m98640a(String str, Map<String, Object> map) {
        m98637a(String.format(Locale.ENGLISH, "%s %s", str, map.toString()));
        if (this.f104288b.m97399a() && !str.isEmpty()) {
            HashMap map2 = new HashMap();
            map2.put("eventname", str);
            m98638a(map2, this.f104287a.mo98379a());
            m98638a(map2, map);
            m98639b(this.f104289c.mo95702a(map2));
        }
    }
}
