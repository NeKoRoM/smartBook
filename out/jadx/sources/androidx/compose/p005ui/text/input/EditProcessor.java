package androidx.compose.p005ui.text.input;

import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.AnnotatedStringKt;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextRangeKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.drive.MetadataChangeSet;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\b*\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0017R$\u0010!\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u001d8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m150671d2 = {"Landroidx/compose/ui/text/input/EditProcessor;", "", "<init>", "()V", "", "Landroidx/compose/ui/text/input/EditCommand;", "editCommands", "failedCommand", "", "c", "(Ljava/util/List;Landroidx/compose/ui/text/input/EditCommand;)Ljava/lang/String;", "e", "(Landroidx/compose/ui/text/input/EditCommand;)Ljava/lang/String;", "Landroidx/compose/ui/text/input/TextFieldValue;", "value", "Landroidx/compose/ui/text/input/TextInputSession;", "textInputSession", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/TextInputSession;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)Landroidx/compose/ui/text/input/TextFieldValue;", "f", "()Landroidx/compose/ui/text/input/TextFieldValue;", "<set-?>", "a", "Landroidx/compose/ui/text/input/TextFieldValue;", "getMBufferState$ui_text_release", "mBufferState", "Landroidx/compose/ui/text/input/EditingBuffer;", "Landroidx/compose/ui/text/input/EditingBuffer;", "getMBuffer$ui_text_release", "()Landroidx/compose/ui/text/input/EditingBuffer;", "mBuffer", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class EditProcessor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private TextFieldValue mBufferState = new TextFieldValue(AnnotatedStringKt.m22030g(), TextRange.INSTANCE.m22400a(), (TextRange) null, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private EditingBuffer mBuffer = new EditingBuffer(this.mBufferState.getText(), this.mBufferState.getSelection(), null);

    /* JADX INFO: renamed from: c */
    private final String m22960c(List editCommands, final EditCommand failedCommand) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("Error while applying EditCommand batch to buffer (length=" + this.mBuffer.m22975h() + ", composition=" + this.mBuffer.m22971d() + ", selection=" + ((Object) TextRange.m22398q(this.mBuffer.m22976i())) + "):");
        Intrinsics.m151743i(sb, "append(value)");
        sb.append('\n');
        Intrinsics.m151743i(sb, "append('\\n')");
        CollectionsKt___CollectionsKt.m151088B0(editCommands, sb, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 2) != 0 ? ", " : "\n", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 4) != 0 ? "" : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 8) == 0 ? null : "", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 16) != 0 ? -1 : 0, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 32) != 0 ? "..." : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 64) != 0 ? null : new Function1<EditCommand, CharSequence>() { // from class: androidx.compose.ui.text.input.EditProcessor$generateBatchErrorMessage$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(EditCommand editCommand) {
                return (failedCommand == editCommand ? " > " : "   ") + this.m22961e(editCommand);
            }
        });
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final String m22961e(EditCommand editCommand) {
        if (editCommand instanceof CommitTextCommand) {
            StringBuilder sb = new StringBuilder();
            sb.append("CommitTextCommand(text.length=");
            CommitTextCommand commitTextCommand = (CommitTextCommand) editCommand;
            sb.append(commitTextCommand.m22944c().length());
            sb.append(", newCursorPosition=");
            sb.append(commitTextCommand.getNewCursorPosition());
            sb.append(')');
            return sb.toString();
        }
        if (editCommand instanceof SetComposingTextCommand) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SetComposingTextCommand(text.length=");
            SetComposingTextCommand setComposingTextCommand = (SetComposingTextCommand) editCommand;
            sb2.append(setComposingTextCommand.m23105c().length());
            sb2.append(", newCursorPosition=");
            sb2.append(setComposingTextCommand.getNewCursorPosition());
            sb2.append(')');
            return sb2.toString();
        }
        if (!(editCommand instanceof SetComposingRegionCommand) && !(editCommand instanceof DeleteSurroundingTextCommand) && !(editCommand instanceof DeleteSurroundingTextInCodePointsCommand) && !(editCommand instanceof SetSelectionCommand) && !(editCommand instanceof FinishComposingTextCommand) && !(editCommand instanceof BackspaceCommand) && !(editCommand instanceof MoveCursorCommand) && !(editCommand instanceof DeleteAllCommand)) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Unknown EditCommand: ");
            String strMo151714I = Reflection.m151767b(editCommand.getClass()).mo151714I();
            if (strMo151714I == null) {
                strMo151714I = "{anonymous EditCommand}";
            }
            sb3.append(strMo151714I);
            return sb3.toString();
        }
        return editCommand.toString();
    }

    /* JADX INFO: renamed from: b */
    public final TextFieldValue m22962b(List editCommands) {
        EditCommand editCommand;
        Exception e3;
        try {
            int size = editCommands.size();
            int i3 = 0;
            editCommand = null;
            while (i3 < size) {
                try {
                    EditCommand editCommand2 = (EditCommand) editCommands.get(i3);
                    try {
                        editCommand2.mo7758a(this.mBuffer);
                        i3++;
                        editCommand = editCommand2;
                    } catch (Exception e4) {
                        e3 = e4;
                        editCommand = editCommand2;
                        throw new RuntimeException(m22960c(editCommands, editCommand), e3);
                    }
                } catch (Exception e5) {
                    e3 = e5;
                }
            }
            AnnotatedString annotatedStringM22984s = this.mBuffer.m22984s();
            long jM22976i = this.mBuffer.m22976i();
            TextRange textRangeM22383b = TextRange.m22383b(jM22976i);
            textRangeM22383b.getPackedValue();
            TextRange textRange = TextRange.m22394m(this.mBufferState.getSelection()) ? null : textRangeM22383b;
            TextFieldValue textFieldValue = new TextFieldValue(annotatedStringM22984s, textRange != null ? textRange.getPackedValue() : TextRangeKt.m22402b(TextRange.m22392k(jM22976i), TextRange.m22393l(jM22976i)), this.mBuffer.m22971d(), (DefaultConstructorMarker) null);
            this.mBufferState = textFieldValue;
            return textFieldValue;
        } catch (Exception e6) {
            editCommand = null;
            e3 = e6;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m22963d(TextFieldValue value, TextInputSession textInputSession) {
        boolean zM151739e = Intrinsics.m151739e(value.getComposition(), this.mBuffer.m22971d());
        boolean z2 = true;
        boolean z3 = false;
        if (!Intrinsics.m151739e(this.mBufferState.getText(), value.getText())) {
            this.mBuffer = new EditingBuffer(value.getText(), value.getSelection(), null);
        } else if (TextRange.m22388g(this.mBufferState.getSelection(), value.getSelection())) {
            z2 = false;
        } else {
            this.mBuffer.m22983p(TextRange.m22393l(value.getSelection()), TextRange.m22392k(value.getSelection()));
            z2 = false;
            z3 = true;
        }
        if (value.getComposition() == null) {
            this.mBuffer.m22968a();
        } else if (!TextRange.m22389h(value.getComposition().getPackedValue())) {
            this.mBuffer.m22981n(TextRange.m22393l(value.getComposition().getPackedValue()), TextRange.m22392k(value.getComposition().getPackedValue()));
        }
        if (z2 || (!z3 && !zM151739e)) {
            this.mBuffer.m22968a();
            value = TextFieldValue.m23107d(value, null, 0L, null, 3, null);
        }
        TextFieldValue textFieldValue = this.mBufferState;
        this.mBufferState = value;
        if (textInputSession != null) {
            textInputSession.m23162d(textFieldValue, value);
        }
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final TextFieldValue getMBufferState() {
        return this.mBufferState;
    }
}
