package com.yandex.metrica.impl.p356ob;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ja */
/* JADX INFO: loaded from: classes4.dex */
public final class C20749ja implements InterfaceC20614ea<C21054ui, C20782kg.h> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20782kg.h mo130024b(@NotNull C21054ui c21054ui) {
        C20782kg.h hVar = new C20782kg.h();
        hVar.f147951b = c21054ui.m133122c();
        hVar.f147952c = c21054ui.m133121b();
        hVar.f147953d = c21054ui.m133120a();
        hVar.f147955f = c21054ui.m133124e();
        hVar.f147954e = c21054ui.m133123d();
        return hVar;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NotNull
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C21054ui mo130023a(@NotNull C20782kg.h hVar) {
        String str = hVar.f147951b;
        Intrinsics.m151743i(str, "nano.url");
        return new C21054ui(str, hVar.f147952c, hVar.f147953d, hVar.f147954e, hVar.f147955f);
    }
}
