package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import com.yandex.metrica.impl.p356ob.InterfaceC19894C0;
import com.yandex.metrica.impl.p356ob.InterfaceC19969F0;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.B0 */
/* JADX INFO: loaded from: classes2.dex */
public class C19869B0<CANDIDATE, CHOSEN extends InterfaceC19969F0, STORAGE extends InterfaceC19894C0<CANDIDATE, CHOSEN>> {

    /* JADX INFO: renamed from: a */
    private final Context f144836a;

    /* JADX INFO: renamed from: b */
    private final C20253Q9 f144837b;

    /* JADX INFO: renamed from: c */
    private final AbstractC19919D0<CHOSEN> f144838c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC20320T2<CANDIDATE, CHOSEN> f144839d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC20121L2<CANDIDATE, CHOSEN, STORAGE> f144840e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC21065v2<CHOSEN> f144841f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC20984s2 f144842g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC20820m0 f144843h;

    /* JADX INFO: renamed from: i */
    private STORAGE f144844i;

    /* JADX WARN: Multi-variable type inference failed */
    public C19869B0(@NotNull Context context, @NotNull C20253Q9 c20253q9, @NotNull AbstractC19919D0 abstractC19919D0, @NotNull InterfaceC20320T2 interfaceC20320T2, @NotNull InterfaceC20121L2 interfaceC20121L2, @NotNull InterfaceC21065v2 interfaceC21065v2, @NotNull InterfaceC20984s2 interfaceC20984s2, @NotNull InterfaceC20820m0 interfaceC20820m0, @NotNull InterfaceC19894C0 interfaceC19894C0, @NotNull String str) {
        this.f144836a = context;
        this.f144837b = c20253q9;
        this.f144838c = abstractC19919D0;
        this.f144839d = interfaceC20320T2;
        this.f144840e = interfaceC20121L2;
        this.f144841f = interfaceC21065v2;
        this.f144842g = interfaceC20984s2;
        this.f144843h = interfaceC20820m0;
        this.f144844i = interfaceC19894C0;
    }

    /* JADX INFO: renamed from: b */
    private final synchronized CHOSEN m130050b() {
        try {
            if (!this.f144842g.mo130615a()) {
                InterfaceC19969F0 interfaceC19969F0 = (InterfaceC19969F0) this.f144841f.invoke();
                this.f144842g.mo130616b();
                if (interfaceC19969F0 != null) {
                    m130053b(interfaceC19969F0);
                }
            }
            C19871B2.m130083a("Choosing distribution data: %s", this.f144844i);
        } catch (Throwable th) {
            throw th;
        }
        return (CHOSEN) this.f144844i.mo130109b();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final CHOSEN m130051a() {
        this.f144843h.mo130143a(this.f144836a);
        return (CHOSEN) m130050b();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final CHOSEN m130052a(@NotNull CHOSEN chosen) {
        CHOSEN chosen2;
        this.f144843h.mo130143a(this.f144836a);
        synchronized (this) {
            m130053b(chosen);
            chosen2 = (CHOSEN) m130050b();
        }
        return chosen2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public final synchronized boolean m130053b(@NotNull CHOSEN chosen) {
        boolean z2 = false;
        if (chosen.mo130228a() == EnumC19944E0.UNDEFINED) {
            return false;
        }
        List<CANDIDATE> listMo130108a = (List) this.f144839d.invoke(this.f144844i.mo130108a(), chosen);
        boolean z3 = listMo130108a != null;
        if (listMo130108a == null) {
            listMo130108a = this.f144844i.mo130108a();
        }
        if (this.f144838c.mo130151a(chosen, this.f144844i.mo130109b())) {
            z2 = true;
        } else {
            chosen = (CHOSEN) this.f144844i.mo130109b();
        }
        if (z2 || z3) {
            STORAGE storage = (STORAGE) this.f144840e.invoke(chosen, listMo130108a);
            this.f144844i = storage;
            this.f144837b.m130987a(storage);
        }
        return z2;
    }
}
