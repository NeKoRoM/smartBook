package androidx.compose.p005ui.graphics.vector;

import androidx.compose.runtime.AbstractApplier;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13467f5;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/ui/graphics/vector/VectorApplier;", "Landroidx/compose/runtime/AbstractApplier;", "Landroidx/compose/ui/graphics/vector/VNode;", "Landroidx/compose/ui/graphics/vector/GroupComponent;", "m", "(Landroidx/compose/ui/graphics/vector/VNode;)Landroidx/compose/ui/graphics/vector/GroupComponent;", "", "index", C13467f5.f100128o, "", "o", "(ILandroidx/compose/ui/graphics/vector/VNode;)V", C13832nb.f102296q, "count", "a", "(II)V", CampaignEx.JSON_KEY_AD_K, "()V", "from", "to", "e", "(III)V", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class VectorApplier extends AbstractApplier<VNode> {
    /* JADX INFO: renamed from: m */
    private final GroupComponent m18952m(VNode vNode) {
        if (vNode instanceof GroupComponent) {
            return (GroupComponent) vNode;
        }
        throw new IllegalStateException("Cannot only insert VNode into Group");
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: a */
    public void mo14860a(int index, int count) {
        m18952m((VNode) getCurrent()).m18803p(index, count);
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: e */
    public void mo14861e(int from, int to, int count) {
        m18952m((VNode) getCurrent()).m18802o(from, to, count);
    }

    @Override // androidx.compose.runtime.AbstractApplier
    /* JADX INFO: renamed from: k */
    protected void mo14842k() {
        GroupComponent groupComponentM18952m = m18952m((VNode) getRoot());
        groupComponentM18952m.m18803p(0, groupComponentM18952m.m18798f());
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo14863g(int index, VNode instance) {
        m18952m((VNode) getCurrent()).m18800i(index, instance);
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void mo14862f(int index, VNode instance) {
    }
}
