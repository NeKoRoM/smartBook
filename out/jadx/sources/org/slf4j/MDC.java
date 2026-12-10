package org.slf4j;

import java.io.Closeable;
import java.util.Map;
import org.slf4j.helpers.NOPMDCAdapter;
import org.slf4j.helpers.Util;
import org.slf4j.impl.StaticMDCBinder;
import org.slf4j.spi.MDCAdapter;

/* JADX INFO: loaded from: classes14.dex */
public class MDC {

    /* JADX INFO: renamed from: a */
    static MDCAdapter f187519a;

    /* JADX INFO: loaded from: classes12.dex */
    public static class MDCCloseable implements Closeable {

        /* JADX INFO: renamed from: b */
        private final String f187520b;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            MDC.m165275d(this.f187520b);
        }
    }

    static {
        try {
            f187519a = m165272a();
        } catch (Exception e3) {
            Util.m165331d("MDC binding unsuccessful.", e3);
        } catch (NoClassDefFoundError e4) {
            f187519a = new NOPMDCAdapter();
            String message = e4.getMessage();
            if (message == null || !message.contains("StaticMDCBinder")) {
                throw e4;
            }
            Util.m165330c("Failed to load class \"org.slf4j.impl.StaticMDCBinder\".");
            Util.m165330c("Defaulting to no-operation MDCAdapter implementation.");
            Util.m165330c("See http://www.slf4j.org/codes.html#no_static_mdc_binder for further details.");
        }
    }

    /* JADX INFO: renamed from: a */
    private static MDCAdapter m165272a() {
        try {
            return StaticMDCBinder.m165344b().m165345a();
        } catch (NoSuchMethodError unused) {
            return StaticMDCBinder.f187572a.m165345a();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m165273b() {
        MDCAdapter mDCAdapter = f187519a;
        if (mDCAdapter == null) {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        mDCAdapter.clear();
    }

    /* JADX INFO: renamed from: c */
    public static Map m165274c() {
        MDCAdapter mDCAdapter = f187519a;
        if (mDCAdapter != null) {
            return mDCAdapter.mo165293a();
        }
        throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
    }

    /* JADX INFO: renamed from: d */
    public static void m165275d(String str) {
        if (str == null) {
            throw new IllegalArgumentException("key parameter cannot be null");
        }
        MDCAdapter mDCAdapter = f187519a;
        if (mDCAdapter == null) {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        mDCAdapter.remove(str);
    }

    /* JADX INFO: renamed from: e */
    public static void m165276e(Map map) {
        MDCAdapter mDCAdapter = f187519a;
        if (mDCAdapter == null) {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        mDCAdapter.mo165294b(map);
    }
}
