package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.CounterConfiguration;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o4 */
/* JADX INFO: loaded from: classes7.dex */
public class C20878o4 extends C20635f4 implements InterfaceC20110Kg, InterfaceC20085Jg {

    /* JADX INFO: renamed from: A */
    @NonNull
    private final C20384Vg f148318A;

    /* JADX INFO: renamed from: B */
    @NonNull
    private final C20146M2 f148319B;

    /* JADX INFO: renamed from: C */
    @NonNull
    private final InterfaceC20151M7<File> f148320C;

    /* JADX INFO: renamed from: D */
    @NonNull
    private final C21147y3 f148321D;

    /* JADX INFO: renamed from: z */
    @NonNull
    private final C20359Ug f148322z;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o4$a */
    class a implements InterfaceC20365Um<File> {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20365Um
        /* JADX INFO: renamed from: b */
        public void mo130081b(@NonNull File file) {
            C20878o4.m132723a(C20878o4.this, file);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o4$b */
    /* JADX INFO: loaded from: classes3.dex */
    public class b implements C20359Ug.a {
        public b() {
        }

        @Override // com.yandex.metrica.impl.p356ob.C20359Ug.a
        /* JADX INFO: renamed from: a */
        public void mo131455a(@Nullable C19985Fg c19985Fg) {
            if (c19985Fg == null) {
                return;
            }
            C20878o4.this.mo131345a(new C20766k0().mo131273a(c19985Fg.m130309a()).m132408a(EnumC20767k1.EVENT_TYPE_SEND_REFERRER.m132437b()));
        }
    }

    public C20878o4(@NonNull Context context, @NonNull C20262Qi c20262Qi, @NonNull C20553c4 c20553c4, @NonNull C20421X3.a aVar, @NonNull C20359Ug c20359Ug, @NonNull C20146M2 c20146m2, @NonNull AbstractC20411Wi abstractC20411Wi) {
        this(context, c20553c4, c20262Qi, aVar, new C20371V3(), new C20270R2(), new C20119L0(), new C20905p4(context, c20553c4, aVar, abstractC20411Wi, c20262Qi, new C20851n4(c20146m2), C20219P0.m130902i().m130922s().m133553e(), C20345U2.m131422b(context, c20553c4.m131879b()), C20219P0.m130902i().m130922s(), C20219P0.m130902i().m130913j()), c20359Ug, c20146m2);
    }

    @VisibleForTesting
    C20878o4(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20262Qi c20262Qi, @NonNull C20421X3.a aVar, @NonNull C20371V3 c20371v3, @NonNull C20270R2 c20270r2, @NonNull C20119L0 c20119l0, @NonNull C20905p4 c20905p4, @NonNull C20359Ug c20359Ug, @NonNull C20146M2 c20146m2) {
        super(context, c20553c4, c20371v3, c20270r2, c20905p4);
        this.f148322z = c20359Ug;
        C20582d5 c20582d5M132094k = m132094k();
        c20582d5M132094k.m131921a(EnumC20767k1.EVENT_TYPE_REGULAR, new C20398W5(c20582d5M132094k.m131922b()));
        this.f148318A = c20905p4.m132749c(this);
        this.f148319B = c20146m2;
        C20375V7 c20375v7M132746a = c20905p4.m132746a(c20905p4.m132750e(), c20905p4.m132748b(this), m132089f());
        this.f148320C = c20375v7M132746a;
        c20375v7M132746a.mo130779a();
        m132722a(context, c20119l0);
        C21147y3 c21147y3M132747a = c20905p4.m132747a(this);
        this.f148321D = c21147y3M132747a;
        c21147y3M132747a.m133413a(c20262Qi, aVar.f146725q);
    }

    /* JADX INFO: renamed from: a */
    private void m132722a(@NonNull Context context, @NonNull C20119L0 c20119l0) {
        File fileM130675a = c20119l0.m130675a(context, "YandexMetricaNativeCrashes");
        if (fileM130675a != null) {
            new C20001G7(fileM130675a, new a()).m130336a();
        }
    }

    /* JADX INFO: renamed from: a */
    static void m132723a(C20878o4 c20878o4, File file) {
        c20878o4.f148320C.mo130780a(file);
    }

    @Override // com.yandex.metrica.impl.p356ob.C20635f4
    /* JADX INFO: renamed from: F */
    public void mo132081F() {
        this.f148322z.m131453a(this.f148318A);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20085Jg
    /* JADX INFO: renamed from: a */
    public void mo130618a() {
        m132105w().m130466c(true);
    }

    @Override // com.yandex.metrica.impl.p356ob.C20635f4, com.yandex.metrica.impl.p356ob.InterfaceC20137Li
    /* JADX INFO: renamed from: a */
    public void mo130719a(@NonNull C20262Qi c20262Qi) {
        super.mo130719a(c20262Qi);
        this.f148321D.m133412a(c20262Qi);
    }

    @Override // com.yandex.metrica.impl.p356ob.C20635f4, com.yandex.metrica.impl.p356ob.InterfaceC20824m4
    /* JADX INFO: renamed from: a */
    public synchronized void mo131344a(@NonNull C20421X3.a aVar) {
        super.mo131344a(aVar);
        this.f148319B.m130768a(aVar.f146720l);
    }

    @Override // com.yandex.metrica.impl.p356ob.C20635f4
    @NonNull
    /* JADX INFO: renamed from: s */
    public CounterConfiguration.EnumC19767b mo131556s() {
        return CounterConfiguration.EnumC19767b.MAIN;
    }
}
