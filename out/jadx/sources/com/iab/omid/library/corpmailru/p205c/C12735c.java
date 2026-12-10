package com.iab.omid.library.corpmailru.p205c;

import android.support.annotation.NonNull;
import android.view.View;
import com.iab.omid.library.corpmailru.adsession.C12724a;
import com.iab.omid.library.corpmailru.p204b.C12726a;
import com.iab.omid.library.corpmailru.p206d.C12738b;
import com.iab.omid.library.corpmailru.p206d.C12742f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.c.c */
/* JADX INFO: loaded from: classes11.dex */
public class C12735c implements InterfaceC12733a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC12733a f94842a;

    public C12735c(InterfaceC12733a interfaceC12733a) {
        this.f94842a = interfaceC12733a;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public ArrayList<View> m89767a() {
        View rootView;
        ArrayList<View> arrayList = new ArrayList<>();
        C12726a c12726aM89710a = C12726a.m89710a();
        if (c12726aM89710a != null) {
            Collection<C12724a> collectionM89714c = c12726aM89710a.m89714c();
            IdentityHashMap identityHashMap = new IdentityHashMap((collectionM89714c.size() * 2) + 3);
            Iterator<C12724a> it = collectionM89714c.iterator();
            while (it.hasNext()) {
                View viewM89698d = it.next().m89698d();
                if (viewM89698d != null && C12742f.m89808c(viewM89698d) && (rootView = viewM89698d.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float fM89806a = C12742f.m89806a(rootView);
                    int size = arrayList.size();
                    while (size > 0 && C12742f.m89806a(arrayList.get(size - 1)) > fM89806a) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // com.iab.omid.library.corpmailru.p205c.InterfaceC12733a
    /* JADX INFO: renamed from: a */
    public JSONObject mo89762a(View view) {
        return C12738b.m89775a(0, 0, 0, 0);
    }

    @Override // com.iab.omid.library.corpmailru.p205c.InterfaceC12733a
    /* JADX INFO: renamed from: a */
    public void mo89763a(View view, JSONObject jSONObject, InterfaceC12733a.a aVar, boolean z2) {
        Iterator<View> it = m89767a().iterator();
        while (it.hasNext()) {
            aVar.mo89764a(it.next(), this.f94842a, jSONObject);
        }
    }
}
