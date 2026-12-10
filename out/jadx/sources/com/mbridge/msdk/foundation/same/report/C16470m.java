package com.mbridge.msdk.foundation.same.report;

import com.mbridge.msdk.tracker.AbstractC17192v;
import com.mbridge.msdk.tracker.network.C17162r;
import com.mbridge.msdk.tracker.network.C17181w;
import com.mbridge.msdk.tracker.network.toolbox.C17170f;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C16470m extends AbstractC17192v {
    @Override // com.mbridge.msdk.tracker.AbstractC17192v
    /* JADX INFO: renamed from: a */
    protected final C17181w<String> mo112846a(C17162r c17162r) {
        String str;
        try {
            str = new String(c17162r.f125640b, C17170f.m114739a(c17162r.f125641c));
        } catch (UnsupportedEncodingException unused) {
            str = new String(c17162r.f125640b);
        }
        return C17181w.m114807a(str, C17170f.m114737a(c17162r));
    }
}
