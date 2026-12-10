package com.p346my.target;

import android.content.Context;
import com.p346my.target.common.models.ImageData;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.my.target.t2 */
/* JADX INFO: loaded from: classes11.dex */
public class C18038t2 extends AbstractC17968p {
    /* JADX INFO: renamed from: a */
    public static C18038t2 m117951a() {
        return new C18038t2();
    }

    @Override // com.p346my.target.AbstractC17968p
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C18054u2 mo116489a(C18054u2 c18054u2, C17853j c17853j, C17921n c17921n, Context context) {
        Iterator it = c18054u2.m117999c().iterator();
        while (it.hasNext()) {
            ((C17857j3) it.next()).m117042c();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = c18054u2.m117999c().iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((C17857j3) it2.next()).m117043d().iterator();
            while (it3.hasNext()) {
                C17732c adChoices = ((AbstractC17786f0) it3.next()).getAdChoices();
                if (adChoices != null) {
                    ImageData imageDataM116544c = adChoices.m116544c();
                    imageDataM116544c.useCache(true);
                    arrayList.add(imageDataM116544c);
                }
            }
        }
        if (arrayList.size() > 0) {
            C17954o2.m117508a(arrayList).m117515a(c17853j.getSlotId(), (String) null).m117518a(context);
        }
        return c18054u2;
    }
}
