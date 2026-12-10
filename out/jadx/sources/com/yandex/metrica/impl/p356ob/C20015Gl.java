package com.yandex.metrica.impl.p356ob;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Gl */
/* JADX INFO: loaded from: classes9.dex */
class C20015Gl {

    /* JADX INFO: renamed from: a */
    @Nullable
    private C20976rl f145281a;

    C20015Gl() {
    }

    /* JADX INFO: renamed from: a */
    private void m130382a(@NonNull C21030tl c21030tl, @NonNull C20976rl c20976rl, @NonNull View view, int i3, @NonNull InterfaceC20733il interfaceC20733il) {
        ArrayList<View> arrayList = (ArrayList) c21030tl.m133071a(view, i3);
        if (arrayList.size() == 0) {
            interfaceC20733il.mo131132a(c20976rl.m132891a());
            return;
        }
        for (View view2 : arrayList) {
            C20976rl c20976rlM133073b = c21030tl.m133073b(c20976rl.m132891a(), view2, i3);
            if (c20976rlM133073b != null) {
                c20976rl.m132893a(c20976rlM133073b);
                m130382a(c21030tl, c20976rlM133073b, view2, i3 + 1, interfaceC20733il);
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    JSONObject m130383a(@NonNull C20115Kl c20115Kl, @NonNull C20542bl c20542bl, int i3) {
        C20976rl c20976rl = this.f145281a;
        JSONObject jSONObject = c20976rl != null ? c20976rl.m132892a(c20115Kl, c20542bl, i3, 0).f148581c : null;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    /* JADX INFO: renamed from: a */
    void m130384a(@NonNull C21030tl c21030tl, @NonNull View view, @NonNull InterfaceC20733il interfaceC20733il) {
        C20976rl c20976rlM133073b = c21030tl.m133073b(null, view, 0);
        this.f145281a = c20976rlM133073b;
        if (c20976rlM133073b != null) {
            m130382a(c21030tl, c20976rlM133073b, view, 1, interfaceC20733il);
        }
    }
}
