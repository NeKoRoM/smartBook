package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Pd */
/* JADX INFO: loaded from: classes9.dex */
public class C20232Pd extends C20594dh {

    /* JADX INFO: renamed from: m */
    @Nullable
    private final C20355Uc f145906m;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Pd$b */
    /* JADX INFO: loaded from: classes2.dex */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final C20262Qi f145907a;

        /* JADX INFO: renamed from: b */
        public final C20355Uc f145908b;

        public b(C20262Qi c20262Qi, C20355Uc c20355Uc) {
            this.f145907a = c20262Qi;
            this.f145908b = c20355Uc;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Pd$c */
    /* JADX INFO: loaded from: classes2.dex */
    protected static class c implements C20594dh.d<C20232Pd, b> {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final Context f145909a;

        /* JADX INFO: renamed from: b */
        @NonNull
        private final C20538bh f145910b;

        c(@NonNull Context context, @NonNull C20538bh c20538bh) {
            this.f145909a = context;
            this.f145910b = c20538bh;
        }

        @Override // com.yandex.metrica.impl.p356ob.C20594dh.d
        @NonNull
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public C20232Pd mo130959a(b bVar) {
            C20232Pd c20232Pd = new C20232Pd(bVar.f145908b);
            C20538bh c20538bh = this.f145910b;
            Context context = this.f145909a;
            c20538bh.getClass();
            c20232Pd.m131955b(C20345U2.m131404a(context, context.getPackageName()));
            C20538bh c20538bh2 = this.f145910b;
            Context context2 = this.f145909a;
            c20538bh2.getClass();
            c20232Pd.m131953a(String.valueOf(C20345U2.m131422b(context2, context2.getPackageName())));
            c20232Pd.m131948a(bVar.f145907a);
            c20232Pd.m131949a(C20549c0.m131877a());
            c20232Pd.m131952a(C20219P0.m130902i().m130919p().m133409a());
            c20232Pd.m131961e(this.f145909a.getPackageName());
            c20232Pd.m131950a(C20219P0.m130902i().m130923t().m132018a(this.f145909a));
            c20232Pd.m131951a(C20219P0.m130902i().m130906b().m132272a());
            return c20232Pd;
        }
    }

    private C20232Pd(@Nullable C20355Uc c20355Uc) {
        this.f145906m = c20355Uc;
    }

    @Nullable
    /* JADX INFO: renamed from: A */
    public C20355Uc m130957A() {
        return this.f145906m;
    }

    @Nullable
    /* JADX INFO: renamed from: B */
    public List<String> m130958B() {
        return m131979w().m131073y();
    }
}
