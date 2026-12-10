package com.google.firebase.perf.util;

import android.os.Bundle;
import com.google.firebase.perf.logging.AndroidLogger;

/* JADX INFO: loaded from: classes12.dex */
public final class ImmutableBundle {

    /* JADX INFO: renamed from: b */
    private static final AndroidLogger f91700b = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: a */
    private final Bundle f91701a;

    public ImmutableBundle() {
        this(new Bundle());
    }

    public ImmutableBundle(Bundle bundle) {
        this.f91701a = (Bundle) bundle.clone();
    }

    /* JADX INFO: renamed from: d */
    private Optional m86068d(String str) {
        if (!m86069a(str)) {
            return Optional.m86073a();
        }
        try {
            return Optional.m86074b((Integer) this.f91701a.get(str));
        } catch (ClassCastException e3) {
            f91700b.m85772b("Metadata key %s contains type other than int: %s", str, e3.getMessage());
            return Optional.m86073a();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m86069a(String str) {
        return str != null && this.f91701a.containsKey(str);
    }

    /* JADX INFO: renamed from: b */
    public Optional m86070b(String str) {
        if (!m86069a(str)) {
            return Optional.m86073a();
        }
        try {
            return Optional.m86074b((Boolean) this.f91701a.get(str));
        } catch (ClassCastException e3) {
            f91700b.m85772b("Metadata key %s contains type other than boolean: %s", str, e3.getMessage());
            return Optional.m86073a();
        }
    }

    /* JADX INFO: renamed from: c */
    public Optional m86071c(String str) {
        Object obj;
        if (m86069a(str) && (obj = this.f91701a.get(str)) != null) {
            if (obj instanceof Float) {
                return Optional.m86075e(Double.valueOf(((Float) obj).doubleValue()));
            }
            if (obj instanceof Double) {
                return Optional.m86075e((Double) obj);
            }
            f91700b.m85772b("Metadata key %s contains type other than double: %s", str);
            return Optional.m86073a();
        }
        return Optional.m86073a();
    }

    /* JADX INFO: renamed from: e */
    public Optional m86072e(String str) {
        Optional optionalM86068d = m86068d(str);
        return optionalM86068d.m86077d() ? Optional.m86075e(Long.valueOf(((Integer) optionalM86068d.m86076c()).intValue())) : Optional.m86073a();
    }
}
