package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.OutputTransformation;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextRangeKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(m150670d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000 #2\u00020\u0001:\u0002bcB3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0016J \u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\f¢\u0006\u0004\b#\u0010\"J4\u0010)\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u00132\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'ø\u0001\u0000¢\u0006\u0004\b)\u0010*J)\u0010,\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010+\u001a\u00020'2\b\b\u0002\u0010&\u001a\u00020%¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\f¢\u0006\u0004\b.\u0010\"J\r\u0010/\u001a\u00020\f¢\u0006\u0004\b/\u0010\"J\r\u00100\u001a\u00020\f¢\u0006\u0004\b0\u0010\"J\r\u00101\u001a\u00020\f¢\u0006\u0004\b1\u0010\"J\u0018\u00102\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b2\u00103J\u001b\u00105\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u000fø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b5\u00106J\u0018\u00107\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b7\u00103J\u0018\u0010;\u001a\u00020:2\u0006\u00109\u001a\u000208H\u0086@¢\u0006\u0004\b;\u0010<J\u001a\u0010>\u001a\u00020'2\b\u0010=\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u000fH\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001e\u0010P\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010N\u0018\u00010M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010OR\u001e\u0010Q\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010N\u0018\u00010M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010OR+\u0010Y\u001a\u00020R2\u0006\u0010S\u001a\u00020R8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0011\u0010]\u001a\u00020Z8F¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u0011\u0010_\u001a\u00020Z8F¢\u0006\u0006\u001a\u0004\b^\u0010\\R\u0011\u0010a\u001a\u00020Z8F¢\u0006\u0006\u001a\u0004\b`\u0010\\\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006d"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "", "Landroidx/compose/foundation/text/input/TextFieldState;", "textFieldState", "Landroidx/compose/foundation/text/input/InputTransformation;", "inputTransformation", "Landroidx/compose/foundation/text/input/internal/CodepointTransformation;", "codepointTransformation", "Landroidx/compose/foundation/text/input/OutputTransformation;", "outputTransformation", "<init>", "(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/foundation/text/input/internal/CodepointTransformation;Landroidx/compose/foundation/text/input/OutputTransformation;)V", "", "C", "(Landroidx/compose/foundation/text/input/InputTransformation;)V", "", "transformedOffset", CampaignEx.JSON_KEY_AD_Q, "(I)V", "Landroidx/compose/ui/text/TextRange;", "transformedRange", "y", "(J)V", "untransformedRange", "z", "Landroidx/compose/foundation/text/input/TextHighlightType;", "type", "m", "(IJ)V", "", "newText", "s", "(Ljava/lang/CharSequence;)V", "x", "()V", "h", "range", "Landroidx/compose/foundation/text/input/internal/undo/TextFieldEditUndoBehavior;", "undoBehavior", "", "restartImeIfContentChanges", "v", "(Ljava/lang/CharSequence;JLandroidx/compose/foundation/text/input/internal/undo/TextFieldEditUndoBehavior;Z)V", "clearComposition", "t", "(Ljava/lang/CharSequence;ZLandroidx/compose/foundation/text/input/internal/undo/TextFieldEditUndoBehavior;)V", "f", "e", "B", "r", TtmlNode.TAG_P, "(J)J", "offset", C13832nb.f102296q, "(I)J", "o", "Landroidx/compose/foundation/text/input/TextFieldState$NotifyImeListener;", "notifyImeListener", "", "g", "(Landroidx/compose/foundation/text/input/TextFieldState$NotifyImeListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/foundation/text/input/TextFieldState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/text/input/InputTransformation;", "c", "Landroidx/compose/foundation/text/input/internal/CodepointTransformation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/text/input/OutputTransformation;", "Landroidx/compose/runtime/State;", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState$TransformedText;", "Landroidx/compose/runtime/State;", "outputTransformedText", "codepointTransformedText", "Landroidx/compose/foundation/text/input/internal/SelectionWedgeAffinity;", "<set-?>", "Landroidx/compose/runtime/MutableState;", "j", "()Landroidx/compose/foundation/text/input/internal/SelectionWedgeAffinity;", "A", "(Landroidx/compose/foundation/text/input/internal/SelectionWedgeAffinity;)V", "selectionWedgeAffinity", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", CampaignEx.JSON_KEY_AD_K, "()Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "untransformedText", "i", "outputText", "l", "visualText", "Companion", "TransformedText", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TransformedTextFieldState {

    /* JADX INFO: renamed from: h */
    private static final Companion f11036h = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final TextFieldState textFieldState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private InputTransformation inputTransformation;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final CodepointTransformation codepointTransformation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final OutputTransformation outputTransformation;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final State outputTransformedText;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final State codepointTransformedText;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableState selectionWedgeAffinity;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010J.\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "untransformedValue", "Landroidx/compose/foundation/text/input/OutputTransformation;", "outputTransformation", "Landroidx/compose/foundation/text/input/internal/SelectionWedgeAffinity;", "wedgeAffinity", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState$TransformedText;", "e", "(Landroidx/compose/foundation/text/input/TextFieldCharSequence;Landroidx/compose/foundation/text/input/OutputTransformation;Landroidx/compose/foundation/text/input/internal/SelectionWedgeAffinity;)Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState$TransformedText;", "Landroidx/compose/foundation/text/input/internal/CodepointTransformation;", "codepointTransformation", "f", "(Landroidx/compose/foundation/text/input/TextFieldCharSequence;Landroidx/compose/foundation/text/input/internal/CodepointTransformation;Landroidx/compose/foundation/text/input/internal/SelectionWedgeAffinity;)Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState$TransformedText;", "Landroidx/compose/ui/text/TextRange;", "range", "Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;", "mapping", "h", "(JLandroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;Landroidx/compose/foundation/text/input/internal/SelectionWedgeAffinity;)J", "g", "(JLandroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;)J", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    static final class Companion {

        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f11044a;

            static {
                int[] iArr = new int[WedgeAffinity.values().length];
                try {
                    iArr[WedgeAffinity.Start.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WedgeAffinity.End.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f11044a = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public final TransformedText m8078e(TextFieldCharSequence untransformedValue, OutputTransformation outputTransformation, SelectionWedgeAffinity wedgeAffinity) {
            OffsetMappingCalculator offsetMappingCalculator = new OffsetMappingCalculator();
            TextFieldBuffer textFieldBuffer = new TextFieldBuffer(untransformedValue, null, null, offsetMappingCalculator, 6, null);
            outputTransformation.m7449a(textFieldBuffer);
            TextRange textRangeM22383b = null;
            if (textFieldBuffer.m7456d().mo7469c() == 0) {
                return null;
            }
            long jM8081h = m8081h(untransformedValue.getSelection(), offsetMappingCalculator, wedgeAffinity);
            TextRange composition = untransformedValue.getComposition();
            if (composition != null) {
                textRangeM22383b = TextRange.m22383b(TransformedTextFieldState.f11036h.m8081h(composition.getPackedValue(), offsetMappingCalculator, wedgeAffinity));
            }
            return new TransformedText(textFieldBuffer.m7466p(jM8081h, textRangeM22383b), offsetMappingCalculator);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public final TransformedText m8079f(TextFieldCharSequence untransformedValue, CodepointTransformation codepointTransformation, SelectionWedgeAffinity wedgeAffinity) {
            TextRange textRangeM22383b;
            OffsetMappingCalculator offsetMappingCalculator = new OffsetMappingCalculator();
            CharSequence charSequenceM7612a = CodepointTransformationKt.m7612a(untransformedValue, codepointTransformation, offsetMappingCalculator);
            if (charSequenceM7612a == untransformedValue) {
                return null;
            }
            long jM8081h = m8081h(untransformedValue.getSelection(), offsetMappingCalculator, wedgeAffinity);
            TextRange composition = untransformedValue.getComposition();
            if (composition != null) {
                textRangeM22383b = TextRange.m22383b(TransformedTextFieldState.f11036h.m8081h(composition.getPackedValue(), offsetMappingCalculator, wedgeAffinity));
            } else {
                textRangeM22383b = null;
            }
            return new TransformedText(new TextFieldCharSequence(charSequenceM7612a, jM8081h, textRangeM22383b, null, 8, null), offsetMappingCalculator);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public final long m8080g(long range, OffsetMappingCalculator mapping) {
            long jM7824b = mapping.m7824b(TextRange.m22395n(range));
            long jM7824b2 = TextRange.m22389h(range) ? jM7824b : mapping.m7824b(TextRange.m22390i(range));
            int iMin = Math.min(TextRange.m22393l(jM7824b), TextRange.m22393l(jM7824b2));
            int iMax = Math.max(TextRange.m22392k(jM7824b), TextRange.m22392k(jM7824b2));
            return TextRange.m22394m(range) ? TextRangeKt.m22402b(iMax, iMin) : TextRangeKt.m22402b(iMin, iMax);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public final long m8081h(long range, OffsetMappingCalculator mapping, SelectionWedgeAffinity wedgeAffinity) {
            long jM7825c = mapping.m7825c(TextRange.m22395n(range));
            long jM7825c2 = TextRange.m22389h(range) ? jM7825c : mapping.m7825c(TextRange.m22390i(range));
            int iMin = Math.min(TextRange.m22393l(jM7825c), TextRange.m22393l(jM7825c2));
            int iMax = Math.max(TextRange.m22392k(jM7825c), TextRange.m22392k(jM7825c2));
            long jM22402b = TextRange.m22394m(range) ? TextRangeKt.m22402b(iMax, iMin) : TextRangeKt.m22402b(iMin, iMax);
            if (!TextRange.m22389h(range) || TextRange.m22389h(jM22402b)) {
                return jM22402b;
            }
            WedgeAffinity startAffinity = wedgeAffinity != null ? wedgeAffinity.getStartAffinity() : null;
            int i3 = startAffinity == null ? -1 : WhenMappings.f11044a[startAffinity.ordinal()];
            if (i3 == -1) {
                return jM22402b;
            }
            if (i3 == 1) {
                return TextRangeKt.m22401a(TextRange.m22395n(jM22402b));
            }
            if (i3 == 2) {
                return TextRangeKt.m22401a(TextRange.m22390i(jM22402b));
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: i */
        static /* synthetic */ long m8082i(Companion companion, long j3, OffsetMappingCalculator offsetMappingCalculator, SelectionWedgeAffinity selectionWedgeAffinity, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                selectionWedgeAffinity = null;
            }
            return companion.m8081h(j3, offsetMappingCalculator, selectionWedgeAffinity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState$TransformedText;", "", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "text", "Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;", "offsetMapping", "<init>", "(Landroidx/compose/foundation/text/input/TextFieldCharSequence;Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;", "()Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    static final /* data */ class TransformedText {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final TextFieldCharSequence text;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final OffsetMappingCalculator offsetMapping;

        public TransformedText(TextFieldCharSequence textFieldCharSequence, OffsetMappingCalculator offsetMappingCalculator) {
            this.text = textFieldCharSequence;
            this.offsetMapping = offsetMappingCalculator;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final OffsetMappingCalculator getOffsetMapping() {
            return this.offsetMapping;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextFieldCharSequence getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TransformedText)) {
                return false;
            }
            TransformedText transformedText = (TransformedText) other;
            return Intrinsics.m151739e(this.text, transformedText.text) && Intrinsics.m151739e(this.offsetMapping, transformedText.offsetMapping);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.offsetMapping.hashCode();
        }

        public String toString() {
            return "TransformedText(text=" + ((Object) this.text) + ", offsetMapping=" + this.offsetMapping + ')';
        }
    }

    public TransformedTextFieldState(TextFieldState textFieldState, InputTransformation inputTransformation, final CodepointTransformation codepointTransformation, final OutputTransformation outputTransformation) {
        this.textFieldState = textFieldState;
        this.inputTransformation = inputTransformation;
        this.codepointTransformation = codepointTransformation;
        this.outputTransformation = outputTransformation;
        this.outputTransformedText = outputTransformation != null ? SnapshotStateKt.m15822e(new Function0<TransformedText>() { // from class: androidx.compose.foundation.text.input.internal.TransformedTextFieldState$outputTransformedText$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TransformedTextFieldState.TransformedText invoke() {
                return TransformedTextFieldState.f11036h.m8078e(this.f11056g.textFieldState.m7499k(), outputTransformation, this.f11056g.m8059j());
            }
        }) : null;
        this.codepointTransformedText = codepointTransformation != null ? SnapshotStateKt.m15822e(new Function0<TransformedText>() { // from class: androidx.compose.foundation.text.input.internal.TransformedTextFieldState$codepointTransformedText$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TransformedTextFieldState.TransformedText invoke() {
                TextFieldCharSequence textFieldCharSequenceM7499k;
                TransformedTextFieldState.TransformedText transformedText;
                TransformedTextFieldState.Companion companion = TransformedTextFieldState.f11036h;
                State state = this.f11047g.outputTransformedText;
                if (state == null || (transformedText = (TransformedTextFieldState.TransformedText) state.getValue()) == null || (textFieldCharSequenceM7499k = transformedText.getText()) == null) {
                    textFieldCharSequenceM7499k = this.f11047g.textFieldState.m7499k();
                }
                return companion.m8079f(textFieldCharSequenceM7499k, codepointTransformation, this.f11047g.m8059j());
            }
        }) : null;
        this.selectionWedgeAffinity = SnapshotStateKt__SnapshotStateKt.m15856e(new SelectionWedgeAffinity(WedgeAffinity.Start), null, 2, null);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m8049u(TransformedTextFieldState transformedTextFieldState, CharSequence charSequence, boolean z2, TextFieldEditUndoBehavior textFieldEditUndoBehavior, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        if ((i3 & 4) != 0) {
            textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        }
        transformedTextFieldState.m8069t(charSequence, z2, textFieldEditUndoBehavior);
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m8050w(TransformedTextFieldState transformedTextFieldState, CharSequence charSequence, long j3, TextFieldEditUndoBehavior textFieldEditUndoBehavior, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        }
        transformedTextFieldState.m8070v(charSequence, j3, textFieldEditUndoBehavior, (i3 & 8) != 0 ? true : z2);
    }

    /* JADX INFO: renamed from: A */
    public final void m8051A(SelectionWedgeAffinity selectionWedgeAffinity) {
        this.selectionWedgeAffinity.setValue(selectionWedgeAffinity);
    }

    /* JADX INFO: renamed from: B */
    public final void m8052B() {
        this.textFieldState.getUndoState().m7548b();
    }

    /* JADX INFO: renamed from: C */
    public final void m8053C(InputTransformation inputTransformation) {
        this.inputTransformation = inputTransformation;
    }

    /* JADX INFO: renamed from: e */
    public final void m8054e() {
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer().getChangeTracker().m7599e();
        EditingBuffer mainBuffer = textFieldState.getMainBuffer();
        mainBuffer.m7673u(TextRange.m22390i(mainBuffer.m7665m()), TextRange.m22390i(mainBuffer.m7665m()));
        textFieldState.m7487d(inputTransformation, true, textFieldEditUndoBehavior);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransformedTextFieldState)) {
            return false;
        }
        TransformedTextFieldState transformedTextFieldState = (TransformedTextFieldState) other;
        if (Intrinsics.m151739e(this.textFieldState, transformedTextFieldState.textFieldState) && Intrinsics.m151739e(this.codepointTransformation, transformedTextFieldState.codepointTransformation)) {
            return Intrinsics.m151739e(this.outputTransformation, transformedTextFieldState.outputTransformation);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m8055f() {
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer().getChangeTracker().m7599e();
        EditingBuffer mainBuffer = textFieldState.getMainBuffer();
        mainBuffer.m7673u(TextRange.m22392k(mainBuffer.m7665m()), TextRange.m22392k(mainBuffer.m7665m()));
        textFieldState.m7487d(inputTransformation, true, textFieldEditUndoBehavior);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m8056g(final TextFieldState.NotifyImeListener notifyImeListener, Continuation continuation) {
        TransformedTextFieldState$collectImeNotifications$1 transformedTextFieldState$collectImeNotifications$1;
        if (continuation instanceof TransformedTextFieldState$collectImeNotifications$1) {
            transformedTextFieldState$collectImeNotifications$1 = (TransformedTextFieldState$collectImeNotifications$1) continuation;
            int i3 = transformedTextFieldState$collectImeNotifications$1.f11053p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                transformedTextFieldState$collectImeNotifications$1.f11053p = i3 - Integer.MIN_VALUE;
            } else {
                transformedTextFieldState$collectImeNotifications$1 = new TransformedTextFieldState$collectImeNotifications$1(this, continuation);
            }
        } else {
            transformedTextFieldState$collectImeNotifications$1 = new TransformedTextFieldState$collectImeNotifications$1(this, continuation);
        }
        Object obj = transformedTextFieldState$collectImeNotifications$1.f11051n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = transformedTextFieldState$collectImeNotifications$1.f11053p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            transformedTextFieldState$collectImeNotifications$1.f11049l = this;
            transformedTextFieldState$collectImeNotifications$1.f11050m = notifyImeListener;
            transformedTextFieldState$collectImeNotifications$1.f11053p = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(transformedTextFieldState$collectImeNotifications$1), 1);
            cancellableContinuationImpl.m158328C();
            this.textFieldState.m7492c(notifyImeListener);
            cancellableContinuationImpl.mo158298O(new Function1<Throwable, Unit>() { // from class: androidx.compose.foundation.text.input.internal.TransformedTextFieldState$collectImeNotifications$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((Throwable) obj2);
                    return Unit.f175455a;
                }

                public final void invoke(Throwable th) {
                    this.f11054g.textFieldState.m7500m(notifyImeListener);
                }
            });
            Object objM158345v = cancellableContinuationImpl.m158345v();
            if (objM158345v == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(transformedTextFieldState$collectImeNotifications$1);
            }
            if (objM158345v == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: h */
    public final void m8057h() {
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.NeverMerge;
        textFieldState.getMainBuffer().getChangeTracker().m7599e();
        EditingBuffer mainBuffer = textFieldState.getMainBuffer();
        mainBuffer.m7656d(TextRange.m22393l(mainBuffer.m7665m()), TextRange.m22392k(mainBuffer.m7665m()));
        mainBuffer.m7673u(TextRange.m22393l(mainBuffer.m7665m()), TextRange.m22393l(mainBuffer.m7665m()));
        textFieldState.m7487d(inputTransformation, true, textFieldEditUndoBehavior);
    }

    public int hashCode() {
        int iHashCode = this.textFieldState.hashCode() * 31;
        CodepointTransformation codepointTransformation = this.codepointTransformation;
        int iHashCode2 = (iHashCode + (codepointTransformation != null ? codepointTransformation.hashCode() : 0)) * 31;
        OutputTransformation outputTransformation = this.outputTransformation;
        return iHashCode2 + (outputTransformation != null ? outputTransformation.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public final TextFieldCharSequence m8058i() {
        TransformedText transformedText;
        TextFieldCharSequence text;
        State state = this.outputTransformedText;
        return (state == null || (transformedText = (TransformedText) state.getValue()) == null || (text = transformedText.getText()) == null) ? m8060k() : text;
    }

    /* JADX INFO: renamed from: j */
    public final SelectionWedgeAffinity m8059j() {
        return (SelectionWedgeAffinity) this.selectionWedgeAffinity.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final TextFieldCharSequence m8060k() {
        return this.textFieldState.m7499k();
    }

    /* JADX INFO: renamed from: l */
    public final TextFieldCharSequence m8061l() {
        TransformedText transformedText;
        TextFieldCharSequence text;
        State state = this.codepointTransformedText;
        return (state == null || (transformedText = (TransformedText) state.getValue()) == null || (text = transformedText.getText()) == null) ? m8058i() : text;
    }

    /* JADX INFO: renamed from: m */
    public final void m8062m(int type, long transformedRange) {
        long jM8064o = m8064o(transformedRange);
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer().getChangeTracker().m7599e();
        textFieldState.getMainBuffer().m7672t(type, TextRange.m22395n(jM8064o), TextRange.m22390i(jM8064o));
        textFieldState.m7487d(inputTransformation, true, textFieldEditUndoBehavior);
    }

    /* JADX INFO: renamed from: n */
    public final long m8063n(int offset) {
        TransformedText transformedText;
        TransformedText transformedText2;
        State state = this.outputTransformedText;
        OffsetMappingCalculator offsetMapping = null;
        OffsetMappingCalculator offsetMapping2 = (state == null || (transformedText2 = (TransformedText) state.getValue()) == null) ? null : transformedText2.getOffsetMapping();
        State state2 = this.codepointTransformedText;
        if (state2 != null && (transformedText = (TransformedText) state2.getValue()) != null) {
            offsetMapping = transformedText.getOffsetMapping();
        }
        long jM7824b = offsetMapping != null ? offsetMapping.m7824b(offset) : TextRangeKt.m22401a(offset);
        return offsetMapping2 != null ? f11036h.m8080g(jM7824b, offsetMapping2) : jM7824b;
    }

    /* JADX INFO: renamed from: o */
    public final long m8064o(long range) {
        TransformedText transformedText;
        TransformedText transformedText2;
        State state = this.outputTransformedText;
        OffsetMappingCalculator offsetMapping = null;
        OffsetMappingCalculator offsetMapping2 = (state == null || (transformedText2 = (TransformedText) state.getValue()) == null) ? null : transformedText2.getOffsetMapping();
        State state2 = this.codepointTransformedText;
        if (state2 != null && (transformedText = (TransformedText) state2.getValue()) != null) {
            offsetMapping = transformedText.getOffsetMapping();
        }
        if (offsetMapping != null) {
            range = f11036h.m8080g(range, offsetMapping);
        }
        return offsetMapping2 != null ? f11036h.m8080g(range, offsetMapping2) : range;
    }

    /* JADX INFO: renamed from: p */
    public final long m8065p(long range) {
        TransformedText transformedText;
        TransformedText transformedText2;
        State state = this.outputTransformedText;
        OffsetMappingCalculator offsetMapping = null;
        OffsetMappingCalculator offsetMapping2 = (state == null || (transformedText2 = (TransformedText) state.getValue()) == null) ? null : transformedText2.getOffsetMapping();
        State state2 = this.codepointTransformedText;
        if (state2 != null && (transformedText = (TransformedText) state2.getValue()) != null) {
            offsetMapping = transformedText.getOffsetMapping();
        }
        if (offsetMapping2 != null) {
            range = Companion.m8082i(f11036h, range, offsetMapping2, null, 4, null);
        }
        return offsetMapping != null ? f11036h.m8081h(range, offsetMapping, m8059j()) : range;
    }

    /* JADX INFO: renamed from: q */
    public final void m8066q(int transformedOffset) {
        m8072y(TextRangeKt.m22401a(transformedOffset));
    }

    /* JADX INFO: renamed from: r */
    public final void m8067r() {
        this.textFieldState.getUndoState().m7547a();
    }

    /* JADX INFO: renamed from: s */
    public final void m8068s(CharSequence newText) {
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer().getChangeTracker().m7599e();
        EditingBuffer mainBuffer = textFieldState.getMainBuffer();
        EditCommandKt.m7644b(mainBuffer);
        EditCommandKt.m7643a(mainBuffer, newText.toString(), 1);
        textFieldState.m7487d(inputTransformation, true, textFieldEditUndoBehavior);
    }

    /* JADX INFO: renamed from: t */
    public final void m8069t(CharSequence newText, boolean clearComposition, TextFieldEditUndoBehavior undoBehavior) {
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        textFieldState.getMainBuffer().getChangeTracker().m7599e();
        EditingBuffer mainBuffer = textFieldState.getMainBuffer();
        if (clearComposition) {
            mainBuffer.m7655c();
        }
        long jM7665m = mainBuffer.m7665m();
        mainBuffer.m7669q(TextRange.m22393l(jM7665m), TextRange.m22392k(jM7665m), newText);
        int iM22393l = TextRange.m22393l(jM7665m) + newText.length();
        mainBuffer.m7673u(iM22393l, iM22393l);
        textFieldState.m7487d(inputTransformation, true, undoBehavior);
    }

    public String toString() {
        return "TransformedTextFieldState(textFieldState=" + this.textFieldState + ", outputTransformation=" + this.outputTransformation + ", outputTransformedText=" + this.outputTransformedText + ", codepointTransformation=" + this.codepointTransformation + ", codepointTransformedText=" + this.codepointTransformedText + ", outputText=\"" + ((Object) m8058i()) + "\", visualText=\"" + ((Object) m8061l()) + "\")";
    }

    /* JADX INFO: renamed from: v */
    public final void m8070v(CharSequence newText, long range, TextFieldEditUndoBehavior undoBehavior, boolean restartImeIfContentChanges) {
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        textFieldState.getMainBuffer().getChangeTracker().m7599e();
        EditingBuffer mainBuffer = textFieldState.getMainBuffer();
        long jM8064o = m8064o(range);
        mainBuffer.m7669q(TextRange.m22393l(jM8064o), TextRange.m22392k(jM8064o), newText);
        int iM22393l = TextRange.m22393l(jM8064o) + newText.length();
        mainBuffer.m7673u(iM22393l, iM22393l);
        textFieldState.m7487d(inputTransformation, restartImeIfContentChanges, undoBehavior);
    }

    /* JADX INFO: renamed from: x */
    public final void m8071x() {
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer().getChangeTracker().m7599e();
        EditingBuffer mainBuffer = textFieldState.getMainBuffer();
        mainBuffer.m7673u(0, mainBuffer.m7664l());
        textFieldState.m7487d(inputTransformation, true, textFieldEditUndoBehavior);
    }

    /* JADX INFO: renamed from: y */
    public final void m8072y(long transformedRange) {
        m8073z(m8064o(transformedRange));
    }

    /* JADX INFO: renamed from: z */
    public final void m8073z(long untransformedRange) {
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer().getChangeTracker().m7599e();
        textFieldState.getMainBuffer().m7673u(TextRange.m22395n(untransformedRange), TextRange.m22390i(untransformedRange));
        textFieldState.m7487d(inputTransformation, true, textFieldEditUndoBehavior);
    }
}
