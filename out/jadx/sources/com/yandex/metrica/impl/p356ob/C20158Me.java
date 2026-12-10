package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Me */
/* JADX INFO: loaded from: classes2.dex */
public class C20158Me implements InterfaceC20614ea<C20133Le, C20674gg.a> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20108Ke f145694a = new C20108Ke();

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C20133Le mo130023a(@NonNull C20674gg.a aVar) {
        JSONObject jSONObject;
        String str = aVar.f147475b;
        String str2 = aVar.f147476c;
        if (TextUtils.isEmpty(str2)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Throwable unused) {
                jSONObject = new JSONObject();
            }
        }
        return new C20133Le(str, jSONObject, aVar.f147477d, aVar.f147478e, this.f145694a.mo130023a(Integer.valueOf(aVar.f147479f)));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20674gg.a mo130024b(@NonNull C20133Le c20133Le) {
        C20674gg.a aVar = new C20674gg.a();
        if (!TextUtils.isEmpty(c20133Le.f145596a)) {
            aVar.f147475b = c20133Le.f145596a;
        }
        aVar.f147476c = c20133Le.f145597b.toString();
        aVar.f147477d = c20133Le.f145598c;
        aVar.f147478e = c20133Le.f145599d;
        aVar.f147479f = this.f145694a.mo130024b(c20133Le.f145600e).intValue();
        return aVar;
    }
}
