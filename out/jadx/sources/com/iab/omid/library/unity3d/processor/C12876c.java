package com.iab.omid.library.unity3d.processor;

import android.view.View;
import androidx.annotation.NonNull;
import com.iab.omid.library.unity3d.adsession.C12858a;
import com.iab.omid.library.unity3d.internal.C12868c;
import com.iab.omid.library.unity3d.utils.C12883c;
import com.iab.omid.library.unity3d.utils.C12885e;
import com.iab.omid.library.unity3d.utils.C12888h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.processor.c */
/* JADX INFO: loaded from: classes14.dex */
public class C12876c implements InterfaceC12874a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC12874a f95222a;

    public C12876c(InterfaceC12874a interfaceC12874a) {
        this.f95222a = interfaceC12874a;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    ArrayList<View> m90475a() {
        View rootView;
        ArrayList<View> arrayList = new ArrayList<>();
        C12868c c12868cM90425c = C12868c.m90425c();
        if (c12868cM90425c != null) {
            Collection<C12858a> collectionM90426a = c12868cM90425c.m90426a();
            IdentityHashMap identityHashMap = new IdentityHashMap((collectionM90426a.size() * 2) + 3);
            Iterator<C12858a> it = collectionM90426a.iterator();
            while (it.hasNext()) {
                View viewM90384c = it.next().m90384c();
                if (viewM90384c != null && C12888h.m90555e(viewM90384c) && (rootView = viewM90384c.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float fM90553c = C12888h.m90553c(rootView);
                    int size = arrayList.size();
                    while (size > 0 && C12888h.m90553c(arrayList.get(size - 1)) > fM90553c) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // com.iab.omid.library.unity3d.processor.InterfaceC12874a
    /* JADX INFO: renamed from: a */
    public JSONObject mo90470a(View view) {
        JSONObject jSONObjectM90512a = C12883c.m90512a(0, 0, 0, 0);
        C12883c.m90514a(jSONObjectM90512a, C12885e.m90533a());
        return jSONObjectM90512a;
    }

    @Override // com.iab.omid.library.unity3d.processor.InterfaceC12874a
    /* JADX INFO: renamed from: a */
    public void mo90471a(View view, JSONObject jSONObject, InterfaceC12874a.a aVar, boolean z2, boolean z3) {
        Iterator<View> it = m90475a().iterator();
        while (it.hasNext()) {
            aVar.mo90472a(it.next(), this.f95222a, jSONObject, z3);
        }
    }
}
