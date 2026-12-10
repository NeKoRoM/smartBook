package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.D4 */
/* JADX INFO: loaded from: classes14.dex */
public class C19923D4 {

    /* JADX INFO: renamed from: a */
    private final Object f144954a;

    /* JADX INFO: renamed from: b */
    private final C20073J4 f144955b;

    /* JADX INFO: renamed from: c */
    private final HashMap<C19898C4, InterfaceC19948E4> f144956c;

    /* JADX INFO: renamed from: d */
    private final C20490Zm<a, C19898C4> f144957d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final Context f144958e;

    /* JADX INFO: renamed from: f */
    private volatile int f144959f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C19998G4 f144960g;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.D4$a */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final String f144961a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private final Integer f144962b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private final String f144963c;

        a(@NonNull String str, @Nullable Integer num, @Nullable String str2) {
            this.f144961a = str;
            this.f144962b = num;
            this.f144963c = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f144961a.equals(aVar.f144961a)) {
                return false;
            }
            Integer num = this.f144962b;
            if (num == null ? aVar.f144962b != null : !num.equals(aVar.f144962b)) {
                return false;
            }
            String str = this.f144963c;
            String str2 = aVar.f144963c;
            if (str != null) {
                return str.equals(str2);
            }
            return str2 == null;
        }

        public int hashCode() {
            int iHashCode = this.f144961a.hashCode() * 31;
            Integer num = this.f144962b;
            int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
            String str = this.f144963c;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }
    }

    public C19923D4(@NonNull Context context, @NonNull C20073J4 c20073j4) {
        this(context, c20073j4, new C19998G4());
    }

    @VisibleForTesting
    C19923D4(@NonNull Context context, @NonNull C20073J4 c20073j4, @NonNull C19998G4 c19998g4) {
        this.f144954a = new Object();
        this.f144956c = new HashMap<>();
        this.f144957d = new C20490Zm<>();
        this.f144959f = 0;
        this.f144958e = context.getApplicationContext();
        this.f144955b = c20073j4;
        this.f144960g = c19998g4;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC19948E4 m130155a(@NonNull C19898C4 c19898c4, @NonNull C20421X3 c20421x3) {
        InterfaceC19948E4 interfaceC19948E4Mo130237a;
        synchronized (this.f144954a) {
            try {
                interfaceC19948E4Mo130237a = this.f144956c.get(c19898c4);
                if (interfaceC19948E4Mo130237a == null) {
                    interfaceC19948E4Mo130237a = this.f144960g.m130332a(c19898c4).mo130237a(this.f144958e, this.f144955b, c19898c4, c20421x3);
                    this.f144956c.put(c19898c4, interfaceC19948E4Mo130237a);
                    this.f144957d.m131741a(new a(c19898c4.m130126b(), c19898c4.m130127c(), c19898c4.m130128d()), c19898c4);
                    this.f144959f++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC19948E4Mo130237a;
    }

    /* JADX INFO: renamed from: a */
    public void m130156a(@NonNull String str, int i3, String str2) {
        Integer numValueOf = Integer.valueOf(i3);
        synchronized (this.f144954a) {
            try {
                Collection<C19898C4> collectionM131743b = this.f144957d.m131743b(new a(str, numValueOf, str2));
                if (!C20345U2.m131423b(collectionM131743b)) {
                    this.f144959f -= collectionM131743b.size();
                    ArrayList arrayList = new ArrayList(collectionM131743b.size());
                    Iterator<C19898C4> it = collectionM131743b.iterator();
                    while (it.hasNext()) {
                        arrayList.add(this.f144956c.remove(it.next()));
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC19948E4) it2.next()).mo130016a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
