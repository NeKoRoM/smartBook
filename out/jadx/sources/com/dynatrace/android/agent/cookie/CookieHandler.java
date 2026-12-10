package com.dynatrace.android.agent.cookie;

import com.dynatrace.android.agent.conf.AgentMode;
import com.dynatrace.android.agent.data.Session;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class CookieHandler {

    /* JADX INFO: renamed from: a */
    private CookieProducer f68721a = new CookieProducer();

    /* JADX INFO: renamed from: b */
    private CookieWriter f68722b;

    /* JADX INFO: renamed from: c */
    private AgentMode f68723c;

    /* JADX INFO: renamed from: d */
    private Set f68724d;

    /* JADX INFO: renamed from: e */
    private Set f68725e;

    /* JADX INFO: renamed from: f */
    private Map f68726f;

    public CookieHandler(Set set, Set set2, AgentMode agentMode) {
        this.f68724d = set;
        this.f68725e = set2;
        this.f68723c = agentMode;
    }

    /* JADX INFO: renamed from: a */
    public void m61284a() {
        this.f68722b = new CookieWriter();
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m61285b(Session session, String str) {
        try {
            HashMap map = new HashMap();
            this.f68726f = map;
            if (this.f68723c == AgentMode.SAAS) {
                map.put("dtAdkSettings", "dtAdkSettings=" + this.f68721a.m61288b(session));
            }
            if (session.m61325f().m61142b()) {
                this.f68726f.put("dtAdk", "dtAdk=" + this.f68721a.m61287a(session, str));
                if (this.f68723c == AgentMode.APP_MON) {
                    this.f68726f.put("dtCookie", "dtCookie=" + this.f68721a.m61289c(session.f68765b, session.f68766c));
                }
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add("dtAdk");
                if (this.f68723c == AgentMode.APP_MON) {
                    arrayList.add("dtCookie");
                }
                this.f68722b.m61291b(this.f68724d, arrayList);
                this.f68722b.m61291b(this.f68725e, arrayList);
            }
            if (!this.f68726f.isEmpty()) {
                this.f68722b.m61292c(this.f68724d, this.f68726f.values(), false);
                this.f68722b.m61292c(this.f68725e, this.f68726f.values(), true);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m61286c(Session session) {
        if (this.f68723c == AgentMode.SAAS) {
            String str = "dtAdkSettings=" + this.f68721a.m61288b(session);
            this.f68726f.put("dtAdkSettings", str);
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            this.f68722b.m61292c(this.f68724d, arrayList, false);
            this.f68722b.m61292c(this.f68725e, arrayList, true);
        }
    }
}
