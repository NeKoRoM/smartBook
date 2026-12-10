package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public class nz0 implements u21 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<C22061me<?>> f156057a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final q21 f156058b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private String f156059c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private a21 f156060d;

    /* JADX WARN: Multi-variable type inference failed */
    public nz0(@NotNull List<? extends C22061me<?>> assets, @NotNull q21 nativeAdsConfiguration) {
        Intrinsics.m151744j(assets, "assets");
        Intrinsics.m151744j(nativeAdsConfiguration, "nativeAdsConfiguration");
        this.f156057a = assets;
        this.f156058b = nativeAdsConfiguration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final boolean m139278a(nz0 this$0, List assets) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(assets, "assets");
        ArrayList<C22061me<?>> arrayList = new ArrayList();
        for (Object obj : assets) {
            if (((C22061me) obj).m138849f()) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            for (C22061me<?> c22061me : arrayList) {
                a21 a21Var = this$0.f156060d;
                InterfaceC22126ne<?> interfaceC22126neM133692a = a21Var != null ? a21Var.m133692a(c22061me) : null;
                if (interfaceC22126neM133692a != null && interfaceC22126neM133692a.mo137576d()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private final boolean m139279a(u21.InterfaceC22538a interfaceC22538a) {
        return this.f156060d != null && mo135563a(interfaceC22538a, this.f156057a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final boolean m139280b(nz0 this$0, List assets) {
        Object next;
        C22061me<?> c22061me;
        InterfaceC22126ne<?> interfaceC22126neM133692a;
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(assets, "assets");
        ArrayList arrayList = new ArrayList();
        for (Object obj : assets) {
            if (((C22061me) obj).m138849f()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            c22061me = (C22061me) next;
            a21 a21Var = this$0.f156060d;
            interfaceC22126neM133692a = a21Var != null ? a21Var.m133692a(c22061me) : null;
            if (!(interfaceC22126neM133692a instanceof InterfaceC22126ne)) {
                interfaceC22126neM133692a = null;
            }
            if (interfaceC22126neM133692a == null) {
                break;
            }
        } while (interfaceC22126neM133692a.mo137572a(c22061me.m138847d()));
        C22061me c22061me2 = (C22061me) next;
        this$0.f156059c = c22061me2 != null ? c22061me2.m138845b() : null;
        return c22061me2 == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final boolean m139281c(nz0 this$0, List assets) {
        Object next;
        InterfaceC22126ne<?> interfaceC22126neM133692a;
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(assets, "assets");
        ArrayList arrayList = new ArrayList();
        for (Object obj : assets) {
            if (((C22061me) obj).m138849f()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C22061me<?> c22061me = (C22061me) next;
            a21 a21Var = this$0.f156060d;
            interfaceC22126neM133692a = a21Var != null ? a21Var.m133692a(c22061me) : null;
            if (interfaceC22126neM133692a == null) {
                break;
            }
        } while (interfaceC22126neM133692a.mo137577e());
        C22061me c22061me2 = (C22061me) next;
        this$0.f156059c = c22061me2 != null ? c22061me2.m138845b() : null;
        return c22061me2 == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final boolean m139282d(nz0 this$0, List assets) {
        Object next;
        InterfaceC22126ne<?> interfaceC22126neM133692a;
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(assets, "assets");
        ArrayList arrayList = new ArrayList();
        for (Object obj : assets) {
            if (((C22061me) obj).m138849f()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C22061me<?> c22061me = (C22061me) next;
            a21 a21Var = this$0.f156060d;
            interfaceC22126neM133692a = a21Var != null ? a21Var.m133692a(c22061me) : null;
            if (interfaceC22126neM133692a == null) {
                break;
            }
        } while (interfaceC22126neM133692a.mo137573b());
        C22061me c22061me2 = (C22061me) next;
        this$0.f156059c = c22061me2 != null ? c22061me2.m138845b() : null;
        return c22061me2 == null;
    }

    @Override // com.yandex.mobile.ads.impl.u21
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ek1 mo139287a() {
        return new ek1(this.f156059c, m139279a(new u21.InterfaceC22538a() { // from class: com.yandex.mobile.ads.impl.vo2
            @Override // com.yandex.mobile.ads.impl.u21.InterfaceC22538a
            public final boolean isValid(List list) {
                return nz0.m139282d(this.f160031a, list);
            }
        }));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    @Override // com.yandex.mobile.ads.impl.u21
    @NotNull
    /* JADX INFO: renamed from: a */
    public final t21 mo139288a(boolean z2) {
        c22.EnumC21385a enumC21385a;
        List<C22061me<?>> list = this.f156057a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                if (((C22061me) it.next()).m138849f() && (i3 = i3 + 1) < 0) {
                    CollectionsKt.m151051w();
                }
            }
            if (i3 >= 2 && m139291c() && !z2) {
                enumC21385a = c22.EnumC21385a.f150747h;
            } else if (m139293e()) {
                enumC21385a = c22.EnumC21385a.f150750k;
            } else if (m139292d()) {
                enumC21385a = c22.EnumC21385a.f150744e;
            } else {
                enumC21385a = c22.EnumC21385a.f150742c;
            }
        } else if (m139293e()) {
            enumC21385a = c22.EnumC21385a.f150750k;
        } else if (m139292d()) {
            enumC21385a = c22.EnumC21385a.f150744e;
        } else {
            enumC21385a = c22.EnumC21385a.f150742c;
        }
        return new t21(enumC21385a, this.f156059c);
    }

    @Override // com.yandex.mobile.ads.impl.u21
    /* JADX INFO: renamed from: a */
    public final void mo139289a(@Nullable a21 a21Var) {
        this.f156060d = a21Var;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo135563a(@NotNull u21.InterfaceC22538a validator, @NotNull List<? extends C22061me<?>> assets) {
        Intrinsics.m151744j(validator, "validator");
        Intrinsics.m151744j(assets, "assets");
        this.f156058b.m139940c();
        return validator.isValid(assets);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final q21 m139290b() {
        return this.f156058b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m139291c() {
        return !m139279a(new u21.InterfaceC22538a() { // from class: com.yandex.mobile.ads.impl.uo2
            @Override // com.yandex.mobile.ads.impl.u21.InterfaceC22538a
            public final boolean isValid(List list) {
                return nz0.m139278a(this.f159467a, list);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final boolean m139292d() {
        return !m139279a(new u21.InterfaceC22538a() { // from class: com.yandex.mobile.ads.impl.to2
            @Override // com.yandex.mobile.ads.impl.u21.InterfaceC22538a
            public final boolean isValid(List list) {
                return nz0.m139280b(this.f158860a, list);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final boolean m139293e() {
        return !m139279a(new u21.InterfaceC22538a() { // from class: com.yandex.mobile.ads.impl.so2
            @Override // com.yandex.mobile.ads.impl.u21.InterfaceC22538a
            public final boolean isValid(List list) {
                return nz0.m139281c(this.f158415a, list);
            }
        });
    }
}
