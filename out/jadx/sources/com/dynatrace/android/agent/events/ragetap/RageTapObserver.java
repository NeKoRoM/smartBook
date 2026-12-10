package com.dynatrace.android.agent.events.ragetap;

import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Core;
import com.dynatrace.android.agent.Dynatrace;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.metrics.AndroidMetrics;
import com.dynatrace.android.lifecycle.SimpleClassNameGenerator;
import com.dynatrace.android.ragetap.detection.RageTap;
import com.dynatrace.android.ragetap.detection.RageTapListener;
import com.dynatrace.android.useraction.ActionNameCustomizer;

/* JADX INFO: loaded from: classes6.dex */
public class RageTapObserver implements RageTapListener {

    /* JADX INFO: renamed from: a */
    private final RageTapSegmentFactory f68867a = new RageTapSegmentFactory();

    /* JADX INFO: renamed from: b */
    private final ActionNameCustomizer f68868b = new SimpleClassNameGenerator();

    @Override // com.dynatrace.android.ragetap.detection.RageTapListener
    /* JADX INFO: renamed from: a */
    public void mo61435a(Session session, RageTap rageTap, boolean z2) {
        if (Dynatrace.m61039d()) {
            String strM61471e = AndroidMetrics.m61461g().m61471e();
            RageTapSegment rageTapSegmentM61455a = this.f68867a.m61455a(rageTap, strM61471e == null ? null : this.f68868b.mo61554a(strM61471e), Session.m61318d(!z2, rageTap.m61621a().m61637a().m61639a()), AdkSettings.m60857e().f68353c);
            Core.m60946e().m60884b();
            Core.m60956o(rageTapSegmentM61455a);
        }
    }
}
