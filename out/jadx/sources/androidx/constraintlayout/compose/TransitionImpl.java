package androidx.constraintlayout.compose;

import android.util.Log;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.parser.CLObject;
import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.state.TransitionParser;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@ExperimentalMotionApi
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Landroidx/constraintlayout/compose/TransitionImpl;", "Landroidx/constraintlayout/compose/Transition;", "Landroidx/constraintlayout/core/parser/CLObject;", "parsedTransition", "<init>", "(Landroidx/constraintlayout/core/parser/CLObject;)V", "Landroidx/constraintlayout/core/state/Transition;", "transition", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/constraintlayout/core/state/Transition;)V", "e", "", "a", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/constraintlayout/core/parser/CLObject;", "Companion", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TransitionImpl implements Transition {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final TransitionImpl f31637c = new TransitionImpl(new CLObject(new char[0]));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CLObject parsedTransition;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/constraintlayout/compose/TransitionImpl$Companion;", "", "<init>", "()V", "Landroidx/constraintlayout/compose/TransitionImpl;", "EMPTY", "Landroidx/constraintlayout/compose/TransitionImpl;", "a", "()Landroidx/constraintlayout/compose/TransitionImpl;", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final TransitionImpl m24281a() {
            return TransitionImpl.f31637c;
        }
    }

    public TransitionImpl(CLObject cLObject) {
        this.parsedTransition = cLObject;
    }

    @Override // androidx.constraintlayout.compose.Transition
    /* JADX INFO: renamed from: a */
    public String mo24266a() {
        String strM24765R = this.parsedTransition.m24765R("from");
        return strM24765R == null ? "start" : strM24765R;
    }

    @Override // androidx.constraintlayout.compose.Transition
    /* JADX INFO: renamed from: b */
    public String mo24267b() {
        String strM24765R = this.parsedTransition.m24765R("to");
        return strM24765R == null ? TtmlNode.END : strM24765R;
    }

    /* JADX INFO: renamed from: d */
    public final void m24279d(androidx.constraintlayout.core.state.Transition transition) {
        try {
            TransitionParser.m25052c(this.parsedTransition, transition);
        } catch (CLParsingException e3) {
            Log.e("CML", "Error parsing JSON " + e3);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m24280e(androidx.constraintlayout.core.state.Transition transition) {
        try {
            TransitionParser.m25055f(this.parsedTransition, transition);
        } catch (CLParsingException e3) {
            Log.e("CML", "Error parsing JSON " + e3);
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m151739e(TransitionImpl.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m151742h(other, "null cannot be cast to non-null type androidx.constraintlayout.compose.TransitionImpl");
        return Intrinsics.m151739e(this.parsedTransition, ((TransitionImpl) other).parsedTransition);
    }

    public int hashCode() {
        return this.parsedTransition.hashCode();
    }
}
