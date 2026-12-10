package com.iab.omid.library.ironsrc.processor;

import android.view.View;
import androidx.annotation.NonNull;
import com.iab.omid.library.ironsrc.adsession.C12761a;
import com.iab.omid.library.ironsrc.internal.C12771c;
import com.iab.omid.library.ironsrc.utils.C12786c;
import com.iab.omid.library.ironsrc.utils.C12788e;
import com.iab.omid.library.ironsrc.utils.C12791h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.processor.c */
/* JADX INFO: loaded from: classes14.dex */
public class C12779c implements InterfaceC12777a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC12777a f94961a;

    public C12779c(InterfaceC12777a interfaceC12777a) {
        this.f94961a = interfaceC12777a;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    ArrayList<View> m89988a() {
        View rootView;
        ArrayList<View> arrayList = new ArrayList<>();
        C12771c c12771cM89937c = C12771c.m89937c();
        if (c12771cM89937c != null) {
            Collection<C12761a> collectionM89938a = c12771cM89937c.m89938a();
            IdentityHashMap identityHashMap = new IdentityHashMap((collectionM89938a.size() * 2) + 3);
            Iterator<C12761a> it = collectionM89938a.iterator();
            while (it.hasNext()) {
                View viewM89896c = it.next().m89896c();
                if (viewM89896c != null && C12791h.m90068e(viewM89896c) && (rootView = viewM89896c.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float fM90066c = C12791h.m90066c(rootView);
                    int size = arrayList.size();
                    while (size > 0 && C12791h.m90066c(arrayList.get(size - 1)) > fM90066c) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // com.iab.omid.library.ironsrc.processor.InterfaceC12777a
    /* JADX INFO: renamed from: a */
    public JSONObject mo89983a(View view) {
        JSONObject jSONObjectM90025a = C12786c.m90025a(0, 0, 0, 0);
        C12786c.m90027a(jSONObjectM90025a, C12788e.m90046a());
        return jSONObjectM90025a;
    }

    @Override // com.iab.omid.library.ironsrc.processor.InterfaceC12777a
    /* JADX INFO: renamed from: a */
    public void mo89984a(View view, JSONObject jSONObject, InterfaceC12777a.a aVar, boolean z2, boolean z3) {
        Iterator<View> it = m89988a().iterator();
        while (it.hasNext()) {
            aVar.mo89985a(it.next(), this.f94961a, jSONObject, z3);
        }
    }
}
