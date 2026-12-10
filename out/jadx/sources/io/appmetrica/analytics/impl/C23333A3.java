package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.A3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C23333A3 implements Converter {

    /* JADX INFO: renamed from: a */
    public final C23803Te f162937a;

    /* JADX INFO: renamed from: b */
    public final C24544w7 f162938b;

    /* JADX INFO: renamed from: c */
    public final C23660Ne f162939c;

    /* JADX INFO: renamed from: d */
    public final C24526vf f162940d;

    public C23333A3() {
        this(new C23803Te(), new C24544w7(), new C23660Ne(), new C24526vf());
    }

    public C23333A3(C23803Te c23803Te, C24544w7 c24544w7, C23660Ne c23660Ne, C24526vf c24526vf) {
        this.f162937a = c23803Te;
        this.f162938b = c24544w7;
        this.f162939c = c23660Ne;
        this.f162940d = c24526vf;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23358B3 m143932a(@NonNull C23806Th c23806Th) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23806Th fromModel(@NonNull C23358B3 c23358b3) {
        C23806Th c23806ThM145914a;
        C24019c8 c24019c8 = new C24019c8();
        C23806Th c23806ThM144626a = this.f162937a.fromModel(c23358b3.f162986a);
        c24019c8.f164470a = (C24259l8) c23806ThM144626a.f163885a;
        c24019c8.f164472c = this.f162938b.fromModel(c23358b3.f162987b);
        C23806Th c23806ThM144407a = this.f162939c.fromModel(c23358b3.f162988c);
        c24019c8.f164473d = (C24233k8) c23806ThM144407a.f163885a;
        C23685Of c23685Of = c23358b3.f162989d;
        if (c23685Of != null) {
            c23806ThM145914a = this.f162940d.fromModel(c23685Of);
            c24019c8.f164471b = (C24311n8) c23806ThM145914a.f163885a;
        } else {
            c23806ThM145914a = null;
        }
        return new C23806Th(c24019c8, new C24410r3(C24410r3.m145761b(c23806ThM144626a, c23806ThM144407a, c23806ThM145914a)));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
