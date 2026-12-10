package androidx.constraintlayout.compose;

import android.util.Log;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.parser.CLObject;
import androidx.constraintlayout.core.parser.CLParser;
import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.state.ConstraintSetParser;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@ExperimentalMotionApi
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R0\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001aj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR0\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001aj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001dR\u0016\u0010\"\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, m150671d2 = {"Landroidx/constraintlayout/compose/JSONMotionScene;", "Landroidx/constraintlayout/compose/EditableJSONLayout;", "Landroidx/constraintlayout/compose/MotionScene;", "", "name", "content", "", "e", "(Ljava/lang/String;Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "o", "(Ljava/lang/String;)Ljava/lang/String;", "x", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", TtmlNode.TAG_P, "()V", "Landroidx/constraintlayout/compose/ConstraintSet;", "g", "(Ljava/lang/String;)Landroidx/constraintlayout/compose/ConstraintSet;", "Landroidx/constraintlayout/compose/Transition;", "m", "(Ljava/lang/String;)Landroidx/constraintlayout/compose/Transition;", "v", "(Ljava/lang/String;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "l", "Ljava/util/HashMap;", "constraintSetsContent", "transitionsContent", C13832nb.f102296q, "F", "forcedProgress", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class JSONMotionScene extends EditableJSONLayout implements MotionScene {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final HashMap constraintSetsContent;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final HashMap transitionsContent;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private float forcedProgress;

    @Override // androidx.constraintlayout.compose.LayoutInformationReceiver
    /* JADX INFO: renamed from: b, reason: from getter */
    public float getForcedProgress() {
        return this.forcedProgress;
    }

    @Override // androidx.constraintlayout.core.state.CoreMotionScene
    /* JADX INFO: renamed from: d */
    public void mo24094d(String name, String content) {
        this.transitionsContent.put(name, content);
    }

    @Override // androidx.constraintlayout.core.state.CoreMotionScene
    /* JADX INFO: renamed from: e */
    public void mo24095e(String name, String content) {
        this.constraintSetsContent.put(name, content);
    }

    @Override // androidx.constraintlayout.compose.MotionScene
    /* JADX INFO: renamed from: g */
    public ConstraintSet mo24096g(String name) {
        String strMo24098o = mo24098o(name);
        if (strMo24098o != null) {
            return ConstraintLayoutKt.m23994e(strMo24098o);
        }
        return null;
    }

    @Override // androidx.constraintlayout.compose.MotionScene
    /* JADX INFO: renamed from: m */
    public Transition mo24097m(String name) {
        CLObject cLObjectM24799d;
        String strM24099x = m24099x(name);
        if (strM24099x == null) {
            return null;
        }
        try {
            cLObjectM24799d = CLParser.m24799d(strM24099x);
        } catch (CLParsingException e3) {
            Log.e("CML", "Error parsing JSON " + e3);
            cLObjectM24799d = null;
        }
        if (cLObjectM24799d == null) {
            return null;
        }
        return new TransitionImpl(cLObjectM24799d);
    }

    @Override // androidx.constraintlayout.core.state.CoreMotionScene
    /* JADX INFO: renamed from: o */
    public String mo24098o(String name) {
        return (String) this.constraintSetsContent.get(name);
    }

    @Override // androidx.constraintlayout.compose.LayoutInformationReceiver
    /* JADX INFO: renamed from: p */
    public void mo24093p() {
        this.forcedProgress = Float.NaN;
    }

    @Override // androidx.constraintlayout.compose.EditableJSONLayout
    /* JADX INFO: renamed from: v */
    protected void mo24074v(String content) {
        super.mo24074v(content);
        try {
            ConstraintSetParser.m24905x(this, content);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: x */
    public String m24099x(String name) {
        return (String) this.transitionsContent.get(name);
    }
}
