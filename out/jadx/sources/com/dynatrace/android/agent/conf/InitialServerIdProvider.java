package com.dynatrace.android.agent.conf;

import com.dynatrace.android.agent.data.RandomFactory;

/* JADX INFO: loaded from: classes5.dex */
public class InitialServerIdProvider {

    /* JADX INFO: renamed from: a */
    static RandomFactory f68642a = new RandomFactory();

    /* JADX INFO: renamed from: a */
    public int m61123a(Configuration configuration) {
        if (configuration == null || !configuration.f68603w) {
            return 1;
        }
        return (-f68642a.m61315a().nextInt(32767)) - 2;
    }
}
