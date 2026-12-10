package androidx.constraintlayout.compose;

import androidx.compose.runtime.Immutable;
import androidx.constraintlayout.core.parser.CLElement;
import androidx.constraintlayout.core.parser.CLKey;
import androidx.constraintlayout.core.parser.CLObject;
import androidx.constraintlayout.core.parser.CLParser;
import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.state.ConstraintSetParser;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R0\u00102\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020'0.j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020'`/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00103R\u0016\u00106\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, m150671d2 = {"Landroidx/constraintlayout/compose/JSONConstraintSet;", "Landroidx/constraintlayout/compose/EditableJSONLayout;", "Landroidx/constraintlayout/compose/DerivedConstraintSet;", "", "content", "overrideVariables", "Landroidx/constraintlayout/compose/ConstraintSet;", "extendFrom", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroidx/constraintlayout/compose/ConstraintSet;)V", "Landroidx/constraintlayout/core/state/ConstraintSetParser$LayoutVariables;", "layoutVariables", "", "x", "(Landroidx/constraintlayout/core/state/ConstraintSetParser$LayoutVariables;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "Landroidx/compose/ui/layout/Measurable;", "measurables", "f", "(Ljava/util/List;)Z", "Landroidx/constraintlayout/core/state/Transition;", "transition", "", "type", CampaignEx.JSON_KEY_AD_K, "(Landroidx/constraintlayout/core/state/Transition;I)V", "Landroidx/constraintlayout/compose/State;", "state", C13832nb.f102296q, "(Landroidx/constraintlayout/compose/State;)V", "v", "(Ljava/lang/String;)V", TtmlNode.TAG_P, "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", "l", "Landroidx/constraintlayout/compose/ConstraintSet;", "h", "()Landroidx/constraintlayout/compose/ConstraintSet;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "m", "Ljava/util/HashMap;", "overridedVariables", "Ljava/lang/String;", "o", "Z", "_isDirty", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class JSONConstraintSet extends EditableJSONLayout implements DerivedConstraintSet {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ConstraintSet extendFrom;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final HashMap overridedVariables;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final String overrideVariables;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean _isDirty;

    public JSONConstraintSet(String str, String str2, ConstraintSet constraintSet) {
        super(str);
        this.extendFrom = constraintSet;
        this.overridedVariables = new HashMap();
        this.overrideVariables = str2;
        this._isDirty = true;
        m24073u();
    }

    public /* synthetic */ JSONConstraintSet(String str, String str2, ConstraintSet constraintSet, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : constraintSet);
    }

    /* JADX INFO: renamed from: x */
    private final void m24091x(ConstraintSetParser.LayoutVariables layoutVariables) {
        String str = this.overrideVariables;
        if (str != null) {
            try {
                CLObject cLObjectM24799d = CLParser.m24799d(str);
                int size = cLObjectM24799d.size();
                for (int i3 = 0; i3 < size; i3++) {
                    CLElement cLElementM24751A = cLObjectM24799d.m24751A(i3);
                    Intrinsics.m151742h(cLElementM24751A, "null cannot be cast to non-null type androidx.constraintlayout.core.parser.CLKey");
                    CLKey cLKey = (CLKey) cLElementM24751A;
                    layoutVariables.m24918g(cLKey.m24775d(), cLKey.m24791e0().mo24778h());
                }
            } catch (CLParsingException e3) {
                System.err.println("exception: " + e3);
            }
        }
        for (String str2 : this.overridedVariables.keySet()) {
            Object obj = this.overridedVariables.get(str2);
            Intrinsics.m151741g(obj);
            layoutVariables.m24918g(str2, ((Number) obj).floatValue());
        }
    }

    @Override // androidx.constraintlayout.compose.LayoutInformationReceiver
    /* JADX INFO: renamed from: b */
    public float getForcedProgress() {
        return 0.0f;
    }

    public boolean equals(Object other) {
        if (other instanceof JSONConstraintSet) {
            return Intrinsics.m151739e(getCurrentContent(), ((JSONConstraintSet) other).getCurrentContent());
        }
        return false;
    }

    @Override // androidx.constraintlayout.compose.ConstraintSet
    /* JADX INFO: renamed from: f */
    public boolean mo24035f(List measurables) {
        return this._isDirty;
    }

    @Override // androidx.constraintlayout.compose.DerivedConstraintSet
    /* JADX INFO: renamed from: h, reason: from getter */
    public ConstraintSet getExtendFrom() {
        return this.extendFrom;
    }

    @Override // androidx.constraintlayout.compose.ConstraintSet
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void mo24036j(State state, List list) {
        AbstractC1882c.m24287a(this, state, list);
    }

    @Override // androidx.constraintlayout.compose.ConstraintSet
    /* JADX INFO: renamed from: k */
    public void mo24037k(androidx.constraintlayout.core.state.Transition transition, int type) {
        m24091x(new ConstraintSetParser.LayoutVariables());
        ConstraintSetParser.m24903v(getCurrentContent(), transition, type);
    }

    @Override // androidx.constraintlayout.compose.DerivedConstraintSet
    /* JADX INFO: renamed from: n */
    public void mo24058n(State state) {
        ConstraintSetParser.LayoutVariables layoutVariables = new ConstraintSetParser.LayoutVariables();
        m24091x(layoutVariables);
        try {
            ConstraintSetParser.m24902u(getCurrentContent(), state, layoutVariables);
            this._isDirty = false;
        } catch (Exception unused) {
            this._isDirty = true;
        }
    }

    @Override // androidx.constraintlayout.compose.LayoutInformationReceiver
    /* JADX INFO: renamed from: p */
    public void mo24093p() {
    }

    @Override // androidx.constraintlayout.compose.EditableJSONLayout
    /* JADX INFO: renamed from: v */
    protected void mo24074v(String content) {
        super.mo24074v(content);
        this._isDirty = true;
    }
}
