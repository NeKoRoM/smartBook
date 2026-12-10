package com.p346my.target;

import android.content.Context;

/* JADX INFO: renamed from: com.my.target.x9 */
/* JADX INFO: loaded from: classes.dex */
public class C18109x9 extends AbstractC17968p {
    /* JADX INFO: renamed from: a */
    public static C18109x9 m118252a() {
        return new C18109x9();
    }

    @Override // com.p346my.target.AbstractC17968p
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C18125y9 mo116489a(C18125y9 c18125y9, C17853j c17853j, C17921n c17921n, Context context) {
        C18011r9 c18011r9M118369c = c18125y9.m118369c();
        if (c18011r9M118369c != null) {
            C17732c adChoices = c18011r9M118369c.getAdChoices();
            if (adChoices == null) {
                return c18125y9;
            }
            C17954o2.m117507a(adChoices.m116544c()).m117515a(c17853j.getSlotId(), c18011r9M118369c.getId()).m117518a(context);
            return c18125y9;
        }
        C17842i5 c17842i5M117614b = c18125y9.m117614b();
        if (c17842i5M117614b != null && c17842i5M117614b.m116993b()) {
            return c18125y9;
        }
        c17921n.m117358a(C17904m.f128507r);
        return null;
    }
}
