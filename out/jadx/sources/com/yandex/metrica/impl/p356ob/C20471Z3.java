package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Z3 */
/* JADX INFO: loaded from: classes13.dex */
public class C20471Z3 implements InterfaceC20743j4, InterfaceC20137Li, InterfaceC20797l4 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f146872a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20553c4 f146873b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C19987Fi f146874c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20311Si f146875d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C21094w4 f146876e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20616ec f146877f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C20717i5<AbstractC20690h5, C20471Z3> f146878g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C20246Q2<C20471Z3> f146879h;

    /* JADX INFO: renamed from: j */
    @NonNull
    private final C20581d4 f146881j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private C20809lg f146882k;

    /* JADX INFO: renamed from: l */
    @NonNull
    private final C20367V f146883l;

    /* JADX INFO: renamed from: m */
    @NonNull
    private final C20409Wg f146884m;

    /* JADX INFO: renamed from: i */
    @NonNull
    private List<C20632f1> f146880i = new ArrayList();

    /* JADX INFO: renamed from: n */
    private final Object f146885n = new Object();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Z3$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a implements InterfaceC19960Eg {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ResultReceiver f146886a;

        a(C20471Z3 c20471z3, ResultReceiver resultReceiver) {
            this.f146886a = resultReceiver;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC19960Eg
        /* JADX INFO: renamed from: a */
        public void mo130177a(@Nullable C19985Fg c19985Fg) {
            ResultReceiver resultReceiver = this.f146886a;
            int i3 = ResultReceiverC20010Gg.f145273b;
            if (resultReceiver != null) {
                Bundle bundle = new Bundle();
                bundle.putByteArray("referrer", c19985Fg == null ? null : c19985Fg.m130309a());
                resultReceiver.send(1, bundle);
            }
        }
    }

    @VisibleForTesting
    C20471Z3(@NonNull Context context, @NonNull C19987Fi c19987Fi, @NonNull C20553c4 c20553c4, @NonNull C20421X3 c20421x3, @NonNull C21094w4 c21094w4, @NonNull C20359Ug c20359Ug, @NonNull C20581d4 c20581d4, @NonNull C20525b4 c20525b4, @NonNull C20392W c20392w, @NonNull C20616ec c20616ec, @NonNull C20409Wg c20409Wg) {
        Context applicationContext = context.getApplicationContext();
        this.f146872a = applicationContext;
        this.f146873b = c20553c4;
        this.f146874c = c19987Fi;
        this.f146876e = c21094w4;
        this.f146881j = c20581d4;
        this.f146878g = c20525b4.m131854a(this);
        C20311Si c20311SiM130314a = c19987Fi.m130314a(applicationContext, c20553c4, c20421x3.f146706a);
        this.f146875d = c20311SiM130314a;
        this.f146877f = c20616ec;
        c20616ec.m132021a(applicationContext, c20311SiM130314a.m131309c());
        this.f146883l = c20392w.m131555a(c20311SiM130314a, c20616ec, applicationContext);
        this.f146879h = c20525b4.m131853a(this, c20311SiM130314a);
        this.f146884m = c20409Wg;
        c19987Fi.m130315a(c20553c4, this);
    }

    /* JADX INFO: renamed from: a */
    private void m131700a(@Nullable ResultReceiver resultReceiver, @Nullable Map<String, String> map) {
        C20342U c20342uM131465a = this.f146883l.m131465a(map);
        int i3 = ResultReceiverC20847n0.f148230b;
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            c20342uM131465a.m131386c(bundle);
            resultReceiver.send(1, bundle);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20421X3.a m131701a() {
        return this.f146876e.m133313a();
    }

    /* JADX INFO: renamed from: a */
    public void m131702a(@Nullable ResultReceiver resultReceiver) {
        this.f146884m.m131566a(new a(this, resultReceiver));
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m131703a(@NonNull C20023H4 c20023h4) {
        this.f146881j.m131918a(c20023h4);
        c20023h4.mo130393a(this.f146883l.m131465a(C21166ym.m133473a(this.f146875d.m131309c().m131071w())));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20137Li
    /* JADX INFO: renamed from: a */
    public void mo130718a(@NonNull EnumC20037Hi enumC20037Hi, @Nullable C20262Qi c20262Qi) {
        synchronized (this.f146885n) {
            try {
                for (C20632f1 c20632f1 : this.f146880i) {
                    ResultReceiver resultReceiverM132052c = c20632f1.m132052c();
                    C20342U c20342uM131465a = this.f146883l.m131465a(c20632f1.m132049a());
                    int i3 = ResultReceiverC20847n0.f148230b;
                    if (resultReceiverM132052c != null) {
                        Bundle bundle = new Bundle();
                        enumC20037Hi.m130440a(bundle);
                        c20342uM131465a.m131386c(bundle);
                        resultReceiverM132052c.send(2, bundle);
                    }
                }
                this.f146880i.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20137Li
    /* JADX INFO: renamed from: a */
    public void mo130719a(@NonNull C20262Qi c20262Qi) {
        this.f146877f.m132022a(c20262Qi);
        synchronized (this.f146885n) {
            try {
                Iterator<InterfaceC19948E4> it = this.f146881j.m131917a().iterator();
                while (it.hasNext()) {
                    ((InterfaceC20317T) it.next()).mo130393a(this.f146883l.m131465a(C21166ym.m133473a(c20262Qi.m131071w())));
                }
                ArrayList arrayList = new ArrayList();
                for (C20632f1 c20632f1 : this.f146880i) {
                    if (c20632f1.m132050a(c20262Qi)) {
                        m131700a(c20632f1.m132052c(), c20632f1.m132049a());
                    } else {
                        arrayList.add(c20632f1);
                    }
                }
                this.f146880i = new ArrayList(arrayList);
                if (!arrayList.isEmpty()) {
                    this.f146879h.m130983d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f146882k == null) {
            this.f146882k = C20219P0.m130902i().m130917n();
        }
        this.f146882k.m132588a(c20262Qi);
    }

    /* JADX INFO: renamed from: a */
    public void m131704a(@NonNull C20421X3.a aVar) {
        this.f146876e.m133314a(aVar);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20797l4
    /* JADX INFO: renamed from: a */
    public void mo131705a(@NonNull C20421X3 c20421x3) {
        this.f146875d.m131305a(c20421x3.f146706a);
        this.f146876e.m133314a(c20421x3.f146707b);
    }

    /* JADX INFO: renamed from: a */
    public void m131706a(@Nullable C20632f1 c20632f1) {
        ResultReceiver resultReceiverM132052c;
        Map<String, String> mapM132049a;
        List<String> listM132051b;
        HashMap map = new HashMap();
        if (c20632f1 != null) {
            listM132051b = c20632f1.m132051b();
            resultReceiverM132052c = c20632f1.m132052c();
            mapM132049a = c20632f1.m132049a();
        } else {
            resultReceiverM132052c = null;
            mapM132049a = map;
            listM132051b = null;
        }
        boolean zM131307a = this.f146875d.m131307a(listM132051b, mapM132049a);
        if (!zM131307a) {
            m131700a(resultReceiverM132052c, mapM132049a);
        }
        if (!this.f146875d.m131310d()) {
            if (zM131307a) {
                m131700a(resultReceiverM132052c, mapM132049a);
                return;
            }
            return;
        }
        synchronized (this.f146885n) {
            if (zM131307a && c20632f1 != null) {
                try {
                    this.f146880i.add(c20632f1);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f146879h.m130983d();
    }

    /* JADX INFO: renamed from: a */
    public void m131707a(@NonNull C20766k0 c20766k0, @NonNull C20023H4 c20023h4) {
        this.f146878g.m132267a(c20766k0, c20023h4);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public Context m131708b() {
        return this.f146872a;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m131709b(@NonNull C20023H4 c20023h4) {
        this.f146881j.m131919b(c20023h4);
    }
}
