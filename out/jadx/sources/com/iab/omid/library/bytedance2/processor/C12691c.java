package com.iab.omid.library.bytedance2.processor;

import android.view.View;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.C12673a;
import com.iab.omid.library.bytedance2.internal.C12683c;
import com.iab.omid.library.bytedance2.utils.C12698c;
import com.iab.omid.library.bytedance2.utils.C12700e;
import com.iab.omid.library.bytedance2.utils.C12703h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.processor.c */
/* JADX INFO: loaded from: classes7.dex */
public class C12691c implements InterfaceC12689a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC12689a f94723a;

    public C12691c(InterfaceC12689a interfaceC12689a) {
        this.f94723a = interfaceC12689a;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    ArrayList<View> m89544a() {
        View rootView;
        ArrayList<View> arrayList = new ArrayList<>();
        C12683c c12683cM89493c = C12683c.m89493c();
        if (c12683cM89493c != null) {
            Collection<C12673a> collectionM89494a = c12683cM89493c.m89494a();
            IdentityHashMap identityHashMap = new IdentityHashMap((collectionM89494a.size() * 2) + 3);
            Iterator<C12673a> it = collectionM89494a.iterator();
            while (it.hasNext()) {
                View viewM89452c = it.next().m89452c();
                if (viewM89452c != null && C12703h.m89624e(viewM89452c) && (rootView = viewM89452c.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float fM89622c = C12703h.m89622c(rootView);
                    int size = arrayList.size();
                    while (size > 0 && C12703h.m89622c(arrayList.get(size - 1)) > fM89622c) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // com.iab.omid.library.bytedance2.processor.InterfaceC12689a
    /* JADX INFO: renamed from: a */
    public JSONObject mo89539a(View view) {
        JSONObject jSONObjectM89581a = C12698c.m89581a(0, 0, 0, 0);
        C12698c.m89583a(jSONObjectM89581a, C12700e.m89602a());
        return jSONObjectM89581a;
    }

    @Override // com.iab.omid.library.bytedance2.processor.InterfaceC12689a
    /* JADX INFO: renamed from: a */
    public void mo89540a(View view, JSONObject jSONObject, InterfaceC12689a.a aVar, boolean z2, boolean z3) {
        Iterator<View> it = m89544a().iterator();
        while (it.hasNext()) {
            aVar.mo89541a(it.next(), this.f94723a, jSONObject, z3);
        }
    }
}
