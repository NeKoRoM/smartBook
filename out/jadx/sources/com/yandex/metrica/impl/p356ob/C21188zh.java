package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zh */
/* JADX INFO: loaded from: classes7.dex */
public class C21188zh {

    /* JADX INFO: renamed from: a */
    @NonNull
    private InterfaceExecutorC21005sn f149385a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20253Q9 f149386b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private b f149387c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private C20531ba f149388d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20257Qd f149389e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20191Nm f149390f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C20281Rd f149391g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private String f149392h;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zh$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C21161yh f149393a;

        a(C21161yh c21161yh) {
            this.f149393a = c21161yh;
        }

        @Override // java.lang.Runnable
        public void run() {
            C21188zh c21188zh = C21188zh.this;
            C21188zh.m133531a(c21188zh, this.f149393a, c21188zh.f149392h);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zh$b */
    /* JADX INFO: loaded from: classes5.dex */
    public static class b {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final C20061Ih f149395a;

        public b() {
            this(new C20061Ih());
        }

        @VisibleForTesting
        b(@NonNull C20061Ih c20061Ih) {
            this.f149395a = c20061Ih;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public List<C20036Hh> m133538a(@Nullable byte[] bArr) {
            ArrayList arrayList = new ArrayList();
            if (C20345U2.m131420a(bArr)) {
                return arrayList;
            }
            try {
                return this.f149395a.m130524a(new String(bArr, C16907C.UTF8_NAME));
            } catch (UnsupportedEncodingException unused) {
                return arrayList;
            }
        }
    }

    public C21188zh(@NonNull Context context, @Nullable String str, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this(null, InterfaceC20154Ma.b.m130783a(C19961Eh.class).mo130781a(context), new b(), new C20257Qd(), interfaceExecutorC21005sn, new C20531ba(), new C20191Nm(), new C20281Rd(context));
    }

    @VisibleForTesting
    C21188zh(@Nullable String str, @NonNull C20253Q9 c20253q9, @NonNull b bVar, @NonNull C20257Qd c20257Qd, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C20531ba c20531ba, @NonNull C20191Nm c20191Nm, @NonNull C20281Rd c20281Rd) {
        this.f149392h = str;
        this.f149386b = c20253q9;
        this.f149387c = bVar;
        this.f149389e = c20257Qd;
        this.f149385a = interfaceExecutorC21005sn;
        this.f149388d = c20531ba;
        this.f149390f = c20191Nm;
        this.f149391g = c20281Rd;
    }

    /* JADX INFO: renamed from: a */
    static void m133531a(C21188zh c21188zh, C21161yh c21161yh, String str) {
        if (!c21188zh.f149391g.mo131171a() || str == null) {
            return;
        }
        c21188zh.f149389e.m131021a(str, new C19861Ah(c21188zh, (C19961Eh) c21188zh.f149386b.m130988b(), c21161yh));
    }

    /* JADX INFO: renamed from: a */
    public void m133535a(@Nullable C20262Qi c20262Qi) {
        if (c20262Qi != null) {
            this.f149392h = c20262Qi.m131037L();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m133536a(@NonNull C21161yh c21161yh) {
        ((C20978rn) this.f149385a).execute(new a(c21161yh));
    }

    /* JADX INFO: renamed from: b */
    public boolean m133537b(@NonNull C20262Qi c20262Qi) {
        String str = this.f149392h;
        if (str == null) {
            return c20262Qi.m131037L() != null;
        }
        return !str.equals(c20262Qi.m131037L());
    }
}
