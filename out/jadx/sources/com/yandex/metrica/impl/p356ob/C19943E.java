package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.impl.C23480G2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.E */
/* JADX INFO: loaded from: classes8.dex */
public class C19943E implements InterfaceC19971F2 {

    /* JADX INFO: renamed from: a */
    private final Set<Integer> f145014a = new HashSet();

    /* JADX INFO: renamed from: b */
    private final Set<Integer> f145015b = new HashSet();

    /* JADX INFO: renamed from: c */
    @NonNull
    private volatile a f145016c = a.UNKNOWN;

    /* JADX INFO: renamed from: d */
    private final Set<b> f145017d = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.E$a */
    /* JADX INFO: loaded from: classes7.dex */
    public enum a {
        UNKNOWN("unknown"),
        BACKGROUND(C23480G2.f163257g),
        VISIBLE("visible");

        a(String str) {
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.E$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo130200a(@NonNull a aVar);
    }

    /* JADX INFO: renamed from: d */
    private void m130192d() {
        a aVar = a.UNKNOWN;
        if (!this.f145014a.isEmpty()) {
            aVar = a.VISIBLE;
        } else if (!this.f145015b.isEmpty()) {
            aVar = a.BACKGROUND;
        }
        if (this.f145016c != aVar) {
            this.f145016c = aVar;
            Iterator<b> it = this.f145017d.iterator();
            while (it.hasNext()) {
                it.next().mo130200a(this.f145016c);
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public a m130193a(@Nullable b bVar) {
        this.f145017d.add(bVar);
        return this.f145016c;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19971F2
    /* JADX INFO: renamed from: a */
    public void mo130194a() {
        m130192d();
    }

    /* JADX INFO: renamed from: a */
    public void m130195a(int i3) {
        this.f145014a.remove(Integer.valueOf(i3));
        m130192d();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19971F2
    /* JADX INFO: renamed from: b */
    public void mo130196b() {
        if (this.f145016c == a.VISIBLE) {
            this.f145016c = a.BACKGROUND;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m130197b(int i3) {
        this.f145015b.add(Integer.valueOf(i3));
        this.f145014a.remove(Integer.valueOf(i3));
        m130192d();
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public a m130198c() {
        return this.f145016c;
    }

    /* JADX INFO: renamed from: c */
    public void m130199c(int i3) {
        this.f145014a.add(Integer.valueOf(i3));
        this.f145015b.remove(Integer.valueOf(i3));
        m130192d();
    }
}
