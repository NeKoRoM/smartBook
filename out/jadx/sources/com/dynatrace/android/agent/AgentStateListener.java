package com.dynatrace.android.agent;

import android.app.Application;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.PrivacyRules;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.data.Session;

/* JADX INFO: loaded from: classes6.dex */
public interface AgentStateListener {
    /* JADX INFO: renamed from: a */
    void m60867a(int i3);

    /* JADX INFO: renamed from: b */
    void m60868b(ServerConfiguration serverConfiguration);

    /* JADX INFO: renamed from: c */
    void m60869c(Application application, Configuration configuration, ServerConfiguration serverConfiguration, PrivacyRules privacyRules);

    /* JADX INFO: renamed from: d */
    void m60870d(Session session, ServerConfiguration serverConfiguration);

    /* JADX INFO: renamed from: e */
    void m60871e(Session session, int i3);
}
