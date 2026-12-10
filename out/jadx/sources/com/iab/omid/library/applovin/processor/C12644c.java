package com.iab.omid.library.applovin.processor;

import android.view.View;
import androidx.annotation.NonNull;
import com.iab.omid.library.applovin.adsession.C12625a;
import com.iab.omid.library.applovin.internal.C12635c;
import com.iab.omid.library.applovin.utils.C12651c;
import com.iab.omid.library.applovin.utils.C12653e;
import com.iab.omid.library.applovin.utils.C12656h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.processor.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12644c implements InterfaceC12642a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC12642a f94595a;

    public C12644c(InterfaceC12642a interfaceC12642a) {
        this.f94595a = interfaceC12642a;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    ArrayList<View> m89306a() {
        View rootView;
        ArrayList<View> arrayList = new ArrayList<>();
        C12635c c12635cM89249c = C12635c.m89249c();
        if (c12635cM89249c != null) {
            Collection<C12625a> collectionM89250a = c12635cM89249c.m89250a();
            IdentityHashMap identityHashMap = new IdentityHashMap((collectionM89250a.size() * 2) + 3);
            Iterator<C12625a> it = collectionM89250a.iterator();
            while (it.hasNext()) {
                View viewM89208c = it.next().m89208c();
                if (viewM89208c != null && C12656h.m89387e(viewM89208c) && (rootView = viewM89208c.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float fM89385c = C12656h.m89385c(rootView);
                    int size = arrayList.size();
                    while (size > 0 && C12656h.m89385c(arrayList.get(size - 1)) > fM89385c) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // com.iab.omid.library.applovin.processor.InterfaceC12642a
    /* JADX INFO: renamed from: a */
    public JSONObject mo89301a(View view) {
        JSONObject jSONObjectM89343a = C12651c.m89343a(0, 0, 0, 0);
        C12651c.m89345a(jSONObjectM89343a, C12653e.m89365a());
        return jSONObjectM89343a;
    }

    @Override // com.iab.omid.library.applovin.processor.InterfaceC12642a
    /* JADX INFO: renamed from: a */
    public void mo89302a(View view, JSONObject jSONObject, InterfaceC12642a.a aVar, boolean z2, boolean z3) {
        Iterator<View> it = m89306a().iterator();
        while (it.hasNext()) {
            aVar.mo89303a(it.next(), this.f94595a, jSONObject, z3);
        }
    }
}
