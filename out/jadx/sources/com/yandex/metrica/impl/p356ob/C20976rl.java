package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rl */
/* JADX INFO: loaded from: classes11.dex */
public class C20976rl {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final List<C20976rl> f148577a = new ArrayList();

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20414Wl f148578b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rl$a */
    /* JADX INFO: loaded from: classes7.dex */
    static class a {

        /* JADX INFO: renamed from: a */
        final int f148579a;

        /* JADX INFO: renamed from: b */
        final int f148580b;

        /* JADX INFO: renamed from: c */
        @Nullable
        final JSONObject f148581c;

        a(int i3, int i4, @Nullable JSONObject jSONObject) {
            this.f148579a = i3;
            this.f148580b = i4;
            this.f148581c = jSONObject;
        }
    }

    public C20976rl(@NonNull C20414Wl c20414Wl) {
        this.f148578b = c20414Wl;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20414Wl m132891a() {
        return this.f148578b;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public a m132892a(@NonNull C20115Kl c20115Kl, @NonNull C20542bl c20542bl, int i3, int i4) {
        int length;
        JSONObject jSONObject = new JSONObject();
        int i5 = i4 + 1;
        try {
            C20414Wl.b bVarMo130222a = this.f148578b.mo130222a(c20542bl);
            boolean z2 = true;
            boolean z3 = c20115Kl.f145555f || this.f148578b.mo130224a();
            if (bVarMo130222a != null && c20115Kl.f145558i) {
                z2 = false;
            }
            if (z3 && z2) {
                jSONObject = this.f148578b.m131573a(c20115Kl, bVarMo130222a);
            }
            length = jSONObject.toString().getBytes().length + i3;
            try {
                JSONArray jSONArray = new JSONArray();
                jSONObject.put("ch", jSONArray);
                length += 8;
                if (length <= c20115Kl.f145563n && i5 <= c20115Kl.f145562m) {
                    Iterator<C20976rl> it = this.f148577a.iterator();
                    while (it.hasNext()) {
                        a aVarM132892a = it.next().m132892a(c20115Kl, c20542bl, length + 1, i5);
                        JSONObject jSONObject2 = aVarM132892a.f148581c;
                        if (jSONObject2 != null) {
                            jSONArray.put(jSONObject2);
                        }
                        int i6 = aVarM132892a.f148579a;
                        if (i6 == 0) {
                            break;
                        }
                        i5 += aVarM132892a.f148580b;
                        length += i6;
                    }
                    return new a(length - i3, i5 - i4, jSONObject);
                }
                return new a(0, 0, null);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            length = i3;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m132893a(@NonNull C20976rl c20976rl) {
        this.f148577a.add(c20976rl);
    }
}
