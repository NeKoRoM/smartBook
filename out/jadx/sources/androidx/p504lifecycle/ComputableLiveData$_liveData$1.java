package androidx.p504lifecycle;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"androidx/lifecycle/ComputableLiveData$_liveData$1", "Landroidx/lifecycle/LiveData;", "", CampaignEx.JSON_KEY_AD_K, "()V", "lifecycle-livedata_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ComputableLiveData$_liveData$1 extends LiveData<Object> {

    /* JADX INFO: renamed from: l */
    final /* synthetic */ ComputableLiveData f38117l;

    @Override // androidx.p504lifecycle.LiveData
    /* JADX INFO: renamed from: k */
    protected void mo31300k() {
        this.f38117l.getExecutor().execute(this.f38117l.refreshRunnable);
    }
}
