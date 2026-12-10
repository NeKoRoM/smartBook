package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ze */
/* JADX INFO: loaded from: classes12.dex */
public class C21185ze implements InterfaceC20614ea<C19883Be.a, C20674gg.b> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20108Ke f149381a;

    public C21185ze() {
        this(new C20108Ke());
    }

    @VisibleForTesting
    C21185ze(@NonNull C20108Ke c20108Ke) {
        this.f149381a = c20108Ke;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C19883Be.a mo130023a(@NonNull C20674gg.b bVar) {
        JSONObject jSONObject;
        String str = bVar.f147481b;
        String str2 = bVar.f147482c;
        if (TextUtils.isEmpty(str2)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Throwable unused) {
                jSONObject = new JSONObject();
            }
        }
        return new C19883Be.a(str, jSONObject, this.f149381a.mo130023a(Integer.valueOf(bVar.f147483d)));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20674gg.b mo130024b(@NonNull C19883Be.a aVar) {
        C20674gg.b bVar = new C20674gg.b();
        if (!TextUtils.isEmpty(aVar.f144890a)) {
            bVar.f147481b = aVar.f144890a;
        }
        bVar.f147482c = aVar.f144891b.toString();
        bVar.f147483d = this.f149381a.mo130024b(aVar.f144892c).intValue();
        return bVar;
    }
}
