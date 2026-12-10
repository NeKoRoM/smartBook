package com.yandex.metrica.impl.p356ob;

import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M */
/* JADX INFO: loaded from: classes2.dex */
public class C20143M {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceExecutorC21005sn f145628a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private volatile b f145629b;

    /* JADX INFO: renamed from: c */
    private final List<c> f145630c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private final InterfaceC20365Um<Intent> f145631d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M$a */
    class a implements InterfaceC20365Um<Intent> {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20365Um
        /* JADX INFO: renamed from: b */
        public void mo130081b(@Nullable Intent intent) {
            Intent intent2 = intent;
            b bVar = C20143M.this.f145629b;
            b.a aVar = bVar == null ? null : bVar.f145634b;
            b bVarM130733a = C20143M.this.m130733a(intent2);
            C20143M.this.f145629b = bVarM130733a;
            if (aVar != bVarM130733a.f145634b) {
                ((C20978rn) C20143M.this.f145628a).execute(new C20118L(this, bVarM130733a));
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public final Integer f145633a;

        /* JADX INFO: renamed from: b */
        @NonNull
        public final a f145634b;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M$b$a */
        /* JADX INFO: loaded from: classes7.dex */
        public enum a {
            UNKNOWN(-1),
            NONE(0),
            USB(1),
            WIRELESS(2),
            AC(3);


            /* JADX INFO: renamed from: a */
            private final int f145641a;

            a(int i3) {
                this.f145641a = i3;
            }

            /* JADX INFO: renamed from: a */
            public static a m130742a(Integer num) {
                if (num != null) {
                    a[] aVarArrValues = values();
                    for (int i3 = 0; i3 < 5; i3++) {
                        a aVar = aVarArrValues[i3];
                        if (aVar.f145641a == num.intValue()) {
                            return aVar;
                        }
                    }
                }
                return UNKNOWN;
            }

            /* JADX INFO: renamed from: a */
            public int m130743a() {
                return this.f145641a;
            }
        }

        public b(@Nullable Integer num, @NonNull a aVar) {
            this.f145633a = num;
            this.f145634b = aVar;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M$c */
    /* JADX INFO: loaded from: classes13.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo130744a(@NonNull b.a aVar);
    }

    public C20143M(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C20093K c20093k) {
        a aVar = new a();
        this.f145631d = aVar;
        this.f145628a = interfaceExecutorC21005sn;
        this.f145629b = m130733a(c20093k.m130628c(aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    /* JADX INFO: renamed from: a */
    public b m130733a(@Nullable Intent intent) {
        b.a aVar = b.a.UNKNOWN;
        Integer numValueOf = null;
        if (intent != null) {
            int intExtra = intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
            int intExtra2 = intent.getIntExtra("scale", -1);
            if (intExtra > 0 && intExtra2 > 0) {
                numValueOf = Integer.valueOf((intExtra * 100) / intExtra2);
            }
            int intExtra3 = intent.getIntExtra("plugged", -1);
            aVar = b.a.NONE;
            if (intExtra3 == 1) {
                aVar = b.a.AC;
            } else if (intExtra3 == 2) {
                aVar = b.a.USB;
            } else if (intExtra3 == 4) {
                aVar = b.a.WIRELESS;
            }
        }
        return new b(numValueOf, aVar);
    }

    /* JADX INFO: renamed from: a */
    static void m130737a(C20143M c20143m, b.a aVar) {
        synchronized (c20143m) {
            Iterator<c> it = c20143m.f145630c.iterator();
            while (it.hasNext()) {
                it.next().mo130744a(aVar);
            }
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public Integer m130739a() {
        b bVar = this.f145629b;
        if (bVar == null) {
            return null;
        }
        return bVar.f145633a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m130740a(@NonNull c cVar) {
        this.f145630c.add(cVar);
        ((C20455Yc) cVar).mo130744a(m130741b());
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public b.a m130741b() {
        b bVar = this.f145629b;
        return bVar == null ? b.a.UNKNOWN : bVar.f145634b;
    }
}
