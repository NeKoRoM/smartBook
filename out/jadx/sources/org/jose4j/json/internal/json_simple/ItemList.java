package org.jose4j.json.internal.json_simple;

import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class ItemList {

    /* JADX INFO: renamed from: a */
    private String f186298a;

    /* JADX INFO: renamed from: b */
    List f186299b;

    /* JADX INFO: renamed from: a */
    public String m163848a(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < this.f186299b.size(); i3++) {
            if (i3 == 0) {
                sb.append(this.f186299b.get(i3));
            } else {
                sb.append(str);
                sb.append(this.f186299b.get(i3));
            }
        }
        return sb.toString();
    }

    public String toString() {
        return m163848a(this.f186298a);
    }
}
