package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0003*\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/foundation/text/input/MaxLengthFilter;", "Landroidx/compose/foundation/text/input/InputTransformation;", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "", "M", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "Landroidx/compose/foundation/text/input/TextFieldBuffer;", "N", "(Landroidx/compose/foundation/text/input/TextFieldBuffer;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "maxLength", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final /* data */ class MaxLengthFilter implements InputTransformation {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int maxLength;

    @Override // androidx.compose.foundation.text.input.InputTransformation
    /* JADX INFO: renamed from: M */
    public void mo7203M(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsPropertiesKt.m21889h0(semanticsPropertyReceiver, this.maxLength);
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    /* JADX INFO: renamed from: N */
    public void mo7204N(TextFieldBuffer textFieldBuffer) {
        if (textFieldBuffer.m7457e() > this.maxLength) {
            textFieldBuffer.m7463m();
        }
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    /* JADX INFO: renamed from: O */
    public /* synthetic */ KeyboardOptions getKeyboardOptions() {
        return AbstractC0843a.m7550b(this);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MaxLengthFilter) && this.maxLength == ((MaxLengthFilter) other).maxLength;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public int getMaxLength() {
        return this.maxLength;
    }

    public String toString() {
        return "InputTransformation.maxLength(" + this.maxLength + ')';
    }
}
