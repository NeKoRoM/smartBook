package com.p346my.target;

import android.content.Context;
import com.p346my.target.common.models.ImageData;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.my.target.b3 */
/* JADX INFO: loaded from: classes3.dex */
public class C17719b3 extends AbstractC17968p {
    /* JADX INFO: renamed from: a */
    public static C17719b3 m116487a() {
        return new C17719b3();
    }

    @Override // com.p346my.target.AbstractC17968p
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C17736c3 mo116489a(C17736c3 c17736c3, C17853j c17853j, C17921n c17921n, Context context) {
        ArrayList arrayListM116567c = c17736c3.m116567c();
        Iterator it = arrayListM116567c.iterator();
        while (it.hasNext()) {
            ((C17808g5) it.next()).m116842c();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = arrayListM116567c.iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((C17808g5) it2.next()).m116843d().iterator();
            while (it3.hasNext()) {
                C17732c adChoices = ((C17757d5) it3.next()).getAdChoices();
                if (adChoices != null) {
                    ImageData imageDataM116544c = adChoices.m116544c();
                    imageDataM116544c.useCache(true);
                    arrayList.add(imageDataM116544c);
                }
            }
        }
        if (arrayList.size() > 0) {
            C17954o2.m117508a(arrayList).m117518a(context);
        }
        return c17736c3;
    }
}
