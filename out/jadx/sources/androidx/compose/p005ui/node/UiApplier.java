package androidx.compose.p005ui.node;

import androidx.compose.runtime.AbstractApplier;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13467f5;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/ui/node/UiApplier;", "Landroidx/compose/runtime/AbstractApplier;", "Landroidx/compose/ui/node/LayoutNode;", "root", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "", "index", C13467f5.f100128o, "", C13832nb.f102296q, "(ILandroidx/compose/ui/node/LayoutNode;)V", "m", "count", "a", "(II)V", "from", "to", "e", "(III)V", CampaignEx.JSON_KEY_AD_K, "()V", "c", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class UiApplier extends AbstractApplier<LayoutNode> {
    public UiApplier(LayoutNode layoutNode) {
        super(layoutNode);
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: a */
    public void mo14860a(int index, int count) {
        ((LayoutNode) getCurrent()).m20223o1(index, count);
    }

    @Override // androidx.compose.runtime.AbstractApplier, androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: c */
    public void mo14837c() {
        super.mo14837c();
        Owner owner = ((LayoutNode) getRoot()).getOwner();
        if (owner != null) {
            owner.mo20690o();
        }
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: e */
    public void mo14861e(int from, int to, int count) {
        ((LayoutNode) getCurrent()).m20211f1(from, to, count);
    }

    @Override // androidx.compose.runtime.AbstractApplier
    /* JADX INFO: renamed from: k */
    protected void mo14842k() {
        ((LayoutNode) getRoot()).m20221n1();
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo14863g(int index, LayoutNode instance) {
        ((LayoutNode) getCurrent()).m20147C0(index, instance);
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo14862f(int index, LayoutNode instance) {
    }
}
