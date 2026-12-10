package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G6 */
/* JADX INFO: loaded from: classes7.dex */
public class C20000G6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final c f145240a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G6$a */
    /* JADX INFO: loaded from: classes8.dex */
    @TargetApi(26)
    static class a implements c {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final C19925D6 f145241a;

        public a(@NonNull Context context) {
            this.f145241a = new C19925D6(context);
        }

        @Override // com.yandex.metrica.impl.p356ob.C20000G6.c
        @NonNull
        /* JADX INFO: renamed from: a */
        public InterfaceC19950E6 mo130335a() {
            return this.f145241a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G6$b */
    static class b implements c {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final C19975F6 f145242a;

        public b(@NonNull Context context) {
            this.f145242a = new C19975F6(context);
        }

        @Override // com.yandex.metrica.impl.p356ob.C20000G6.c
        @NonNull
        /* JADX INFO: renamed from: a */
        public InterfaceC19950E6 mo130335a() {
            return this.f145242a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G6$c */
    interface c {
        @NonNull
        /* JADX INFO: renamed from: a */
        InterfaceC19950E6 mo130335a();
    }

    public C20000G6(@NonNull Context context) {
        this(Build.VERSION.SDK_INT >= 26 ? new a(context) : new b(context));
    }

    C20000G6(@NonNull c cVar) {
        this.f145240a = cVar;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC19950E6 m130334a() {
        return this.f145240a.mo130335a();
    }
}
