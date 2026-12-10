package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Priority;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.runtime.logging.Logging;

/* JADX INFO: loaded from: classes4.dex */
public final class ForcedSender {
    /* JADX INFO: renamed from: a */
    public static void m66806a(Transport transport, Priority priority) {
        if (!(transport instanceof TransportImpl)) {
            Logging.m66907g("ForcedSender", "Expected instance of `TransportImpl`, got `%s`.", transport);
        } else {
            TransportRuntime.m66819c().m66822e().m66975u(((TransportImpl) transport).m66816d().m66813f(priority), 1);
        }
    }
}
