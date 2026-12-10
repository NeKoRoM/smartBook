package com.mbridge.msdk.foundation.same.p255b;

import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16492ai;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.b.e */
/* JADX INFO: loaded from: classes7.dex */
public final class C16401e {

    /* JADX INFO: renamed from: a */
    private static volatile C16401e f123141a;

    /* JADX INFO: renamed from: b */
    private final AbstractC16398b f123142b;

    /* JADX INFO: renamed from: c */
    private final ArrayList<a> f123143c = new ArrayList<>();

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.b.e$a */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public File f123144a;

        /* JADX INFO: renamed from: b */
        public EnumC16399c f123145b;

        public a(EnumC16399c enumC16399c, File file) {
            this.f123145b = enumC16399c;
            this.f123144a = file;
        }
    }

    private C16401e(AbstractC16398b abstractC16398b) {
        this.f123142b = abstractC16398b;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C16401e m112502a() {
        try {
            if (f123141a == null && C16315c.m112030m().m111984c() != null) {
                C16492ai.m112993a(C16315c.m112030m().m111984c());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f123141a;
    }

    /* JADX INFO: renamed from: a */
    public static String m112503a(EnumC16399c enumC16399c) {
        File fileM112506b = m112506b(enumC16399c);
        if (fileM112506b != null) {
            return fileM112506b.getAbsolutePath();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m112504a(AbstractC16398b abstractC16398b) {
        if (f123141a == null) {
            f123141a = new C16401e(abstractC16398b);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m112505a(C16397a c16397a) {
        String strM112496b;
        C16397a c16397aM112497c = c16397a.m112497c();
        if (c16397aM112497c == null) {
            strM112496b = c16397a.m112496b();
        } else {
            File fileM112506b = m112506b(c16397aM112497c.m112498d());
            if (fileM112506b == null) {
                return false;
            }
            strM112496b = fileM112506b.getAbsolutePath() + File.separator + c16397a.m112496b();
        }
        File file = new File(strM112496b);
        if (!(!file.exists() ? file.mkdirs() : true)) {
            return false;
        }
        this.f123143c.add(new a(c16397a.m112498d(), file));
        List<C16397a> listM112491a = c16397a.m112491a();
        if (listM112491a != null) {
            Iterator<C16397a> it = listM112491a.iterator();
            while (it.hasNext()) {
                if (!m112505a(it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static File m112506b(EnumC16399c enumC16399c) {
        try {
            if (m112502a() == null || m112502a().f123143c == null || m112502a().f123143c.isEmpty()) {
                return null;
            }
            for (a aVar : m112502a().f123143c) {
                if (aVar.f123145b.equals(enumC16399c)) {
                    return aVar.f123144a;
                }
            }
            return null;
        } catch (Throwable th) {
            C16489af.m112968b("MBridgeDirManager", th.getMessage(), th);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m112507b() {
        return m112505a(this.f123142b.m112501b());
    }
}
