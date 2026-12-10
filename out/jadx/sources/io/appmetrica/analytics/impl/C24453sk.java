package io.appmetrica.analytics.impl;

import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.sk */
/* JADX INFO: loaded from: classes2.dex */
public final class C24453sk {

    /* JADX INFO: renamed from: a */
    public final C24315nc f165713a;

    /* JADX INFO: renamed from: b */
    public final C24289mc f165714b;

    public C24453sk(C24315nc c24315nc, C24289mc c24289mc) {
        this.f165713a = c24315nc;
        this.f165714b = c24289mc;
    }

    public C24453sk(PublicLogger publicLogger, String str) {
        this(new C24315nc(str, publicLogger), new C24289mc(str, publicLogger));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final synchronized boolean m145804a(C24393qc c24393qc, String str, String str2) {
        try {
            int size = c24393qc.size();
            int i3 = this.f165713a.f165401c.f162941a;
            if (size < i3 || (i3 == c24393qc.size() && c24393qc.containsKey(str))) {
                this.f165714b.getClass();
                int length = c24393qc.f165577a;
                if (str2 != null) {
                    length += str2.length();
                }
                if (c24393qc.containsKey(str)) {
                    String str3 = (String) c24393qc.get(str);
                    if (str3 != null) {
                        length -= str3.length();
                    }
                } else {
                    length += str.length();
                }
                if (length <= 4500) {
                    c24393qc.put(str, str2);
                    return true;
                }
                C24289mc c24289mc = this.f165714b;
                c24289mc.f165327b.warning("The %s has reached the total size limit that equals %d symbols. Item with key %s will be ignored", c24289mc.f165326a, Integer.valueOf(IronSourceConstants.NT_AUCTION_REQUEST), str);
            } else {
                C24315nc c24315nc = this.f165713a;
                c24315nc.f165402d.warning("The %s has reached the limit of %d items. Item with key %s will be ignored", c24315nc.f165403e, Integer.valueOf(c24315nc.f165401c.f162941a), str);
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m145805b(C24393qc c24393qc, String str, String str2) {
        if (c24393qc == null) {
            return false;
        }
        String strMo144229a = this.f165713a.f165399a.mo144229a(str);
        String strMo144229a2 = this.f165713a.f165400b.mo144229a(str2);
        if (!c24393qc.containsKey(strMo144229a)) {
            if (strMo144229a2 != null) {
                return m145804a(c24393qc, strMo144229a, strMo144229a2);
            }
            return false;
        }
        String str3 = (String) c24393qc.get(strMo144229a);
        if (strMo144229a2 == null || !strMo144229a2.equals(str3)) {
            return m145804a(c24393qc, strMo144229a, strMo144229a2);
        }
        return false;
    }
}
