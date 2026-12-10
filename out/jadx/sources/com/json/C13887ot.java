package com.json;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ot */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\b\u0016\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0004\u001a\u00020\u0003H\u0014J\u0010\u0010\u0006\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u0007\u001a\u00020\u0003¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/ot;", "Lcom/ironsource/f;", "Lcom/ironsource/ot$a;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "timeoutListener", "a", "e", "", IronSourceConstants.EVENTS_DURATION, "<init>", "(J)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public class C13887ot extends AbstractC13461f<a> {

    /* JADX INFO: renamed from: com.ironsource.ot$a */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/ot$a;", "", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo97031a();
    }

    public C13887ot(long j3) {
        super(j3);
    }

    /* JADX INFO: renamed from: a */
    public final void m97336a(@Nullable a timeoutListener) {
        m94505a(timeoutListener);
    }

    @Override // com.json.AbstractC13461f
    /* JADX INFO: renamed from: b */
    protected void mo94380b() {
        a aVar = (a) this.f100086d;
        if (aVar != null) {
            aVar.mo97031a();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m97337e() {
        m94507c();
    }
}
