package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.AbstractC0843a;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\u00020\u0003*\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR+\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u0012\u001a\u0004\b\f\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/foundation/text/PasswordInputTransformation;", "Landroidx/compose/foundation/text/input/InputTransformation;", "Lkotlin/Function0;", "", "scheduleHide", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/text/input/TextFieldBuffer;", "N", "(Landroidx/compose/foundation/text/input/TextFieldBuffer;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "a", "Lkotlin/jvm/functions/Function0;", "getScheduleHide", "()Lkotlin/jvm/functions/Function0;", "", "<set-?>", "Landroidx/compose/runtime/MutableIntState;", "()I", "c", "(I)V", "revealCodepointIndex", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PasswordInputTransformation implements InputTransformation {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function0 scheduleHide;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableIntState revealCodepointIndex = SnapshotIntStateKt.m15798a(-1);

    public PasswordInputTransformation(Function0 function0) {
        this.scheduleHide = function0;
    }

    /* JADX INFO: renamed from: c */
    private final void m7202c(int i3) {
        this.revealCodepointIndex.mo15326a(i3);
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    /* JADX INFO: renamed from: M */
    public /* synthetic */ void mo7203M(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        AbstractC0843a.m7549a(this, semanticsPropertyReceiver);
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    /* JADX INFO: renamed from: N */
    public void mo7204N(TextFieldBuffer textFieldBuffer) {
        if (textFieldBuffer.m7456d().mo7469c() != 1 || TextRange.m22391j(textFieldBuffer.m7456d().mo7468b(0)) != 1 || TextRange.m22391j(textFieldBuffer.m7456d().mo7467a(0)) != 0 || textFieldBuffer.m7460h()) {
            m7202c(-1);
            return;
        }
        int iM22393l = TextRange.m22393l(textFieldBuffer.m7456d().mo7468b(0));
        if (m7206a() != iM22393l) {
            this.scheduleHide.invoke();
            m7202c(iM22393l);
        }
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    /* JADX INFO: renamed from: O */
    public /* synthetic */ KeyboardOptions mo7205O() {
        return AbstractC0843a.m7550b(this);
    }

    /* JADX INFO: renamed from: a */
    public final int m7206a() {
        return this.revealCodepointIndex.getIntValue();
    }

    /* JADX INFO: renamed from: b */
    public final void m7207b() {
        m7202c(-1);
    }
}
