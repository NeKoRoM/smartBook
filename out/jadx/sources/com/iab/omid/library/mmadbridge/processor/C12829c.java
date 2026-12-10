package com.iab.omid.library.mmadbridge.processor;

import android.view.View;
import androidx.annotation.NonNull;
import com.iab.omid.library.mmadbridge.adsession.C12809a;
import com.iab.omid.library.mmadbridge.internal.C12819c;
import com.iab.omid.library.mmadbridge.utils.C12836c;
import com.iab.omid.library.mmadbridge.utils.C12838e;
import com.iab.omid.library.mmadbridge.utils.C12841h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.processor.c */
/* JADX INFO: loaded from: classes7.dex */
public class C12829c implements InterfaceC12827a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC12827a f95093a;

    public C12829c(InterfaceC12827a interfaceC12827a) {
        this.f95093a = interfaceC12827a;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    ArrayList<View> m90233a() {
        View rootView;
        ArrayList<View> arrayList = new ArrayList<>();
        C12819c c12819cM90169c = C12819c.m90169c();
        if (c12819cM90169c != null) {
            Collection<C12809a> collectionM90170a = c12819cM90169c.m90170a();
            IdentityHashMap identityHashMap = new IdentityHashMap((collectionM90170a.size() * 2) + 3);
            Iterator<C12809a> it = collectionM90170a.iterator();
            while (it.hasNext()) {
                View viewM90128c = it.next().m90128c();
                if (viewM90128c != null && C12841h.m90318g(viewM90128c) && (rootView = viewM90128c.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float fM90315d = C12841h.m90315d(rootView);
                    int size = arrayList.size();
                    while (size > 0 && C12841h.m90315d(arrayList.get(size - 1)) > fM90315d) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // com.iab.omid.library.mmadbridge.processor.InterfaceC12827a
    /* JADX INFO: renamed from: a */
    public JSONObject mo90228a(View view) {
        JSONObject jSONObjectM90271a = C12836c.m90271a(0, 0, 0, 0);
        C12836c.m90273a(jSONObjectM90271a, C12838e.m90294a());
        return jSONObjectM90271a;
    }

    @Override // com.iab.omid.library.mmadbridge.processor.InterfaceC12827a
    /* JADX INFO: renamed from: a */
    public void mo90229a(View view, JSONObject jSONObject, InterfaceC12827a.a aVar, boolean z2, boolean z3) {
        Iterator<View> it = m90233a().iterator();
        while (it.hasNext()) {
            aVar.mo90230a(it.next(), this.f95093a, jSONObject, z3);
        }
    }
}
