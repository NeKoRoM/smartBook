package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.SpanStyle;
import androidx.compose.p005ui.text.TextLayoutInput;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextMeasurer;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.style.TextDecoration;
import androidx.compose.p005ui.text.style.TextOverflow;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.AbstractC1406i;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.StateObject;
import androidx.compose.runtime.snapshots.StateRecord;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003:\u0003HIJB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ0\u0010%\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J'\u0010.\u001a\u00020'2\u0006\u0010+\u001a\u00020'2\u0006\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020'H\u0016¢\u0006\u0004\b.\u0010/R/\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u00100\u001a\u0004\u0018\u00010\u00068B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R/\u0010\t\u001a\u0004\u0018\u00010\b2\b\u00100\u001a\u0004\u0018\u00010\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b7\u00102\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010(\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006K"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache;", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/text/TextLayoutResult;", "Landroidx/compose/runtime/snapshots/StateObject;", "<init>", "()V", "Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$NonMeasureInputs;", "nonMeasureInputs", "Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$MeasureInputs;", "measureInputs", "s", "(Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$NonMeasureInputs;Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$MeasureInputs;)Landroidx/compose/ui/text/TextLayoutResult;", "Landroidx/compose/ui/text/TextMeasurer;", "w", "(Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$MeasureInputs;)Landroidx/compose/ui/text/TextMeasurer;", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "visualText", "m", "(Landroidx/compose/foundation/text/input/TextFieldCharSequence;Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$NonMeasureInputs;Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$MeasureInputs;)Landroidx/compose/ui/text/TextLayoutResult;", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/ui/text/TextStyle;", "textStyle", "", "singleLine", "softWrap", "", "z", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/ui/text/TextStyle;ZZ)V", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "fontFamilyResolver", "Landroidx/compose/ui/unit/Constraints;", "constraints", "v", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/font/FontFamily$Resolver;J)Landroidx/compose/ui/text/TextLayoutResult;", "Landroidx/compose/runtime/snapshots/StateRecord;", "value", "h", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", "previous", "current", "applied", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateRecord;)Landroidx/compose/runtime/snapshots/StateRecord;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/MutableState;", TtmlNode.TAG_P, "()Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$NonMeasureInputs;", "y", "(Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$NonMeasureInputs;)V", "c", C13832nb.f102296q, "()Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$MeasureInputs;", "x", "(Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$MeasureInputs;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/text/TextMeasurer;", "textMeasurer", "Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$CacheRecord;", "f", "Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$CacheRecord;", "record", "u", "()Landroidx/compose/ui/text/TextLayoutResult;", "l", "()Landroidx/compose/runtime/snapshots/StateRecord;", "firstStateRecord", "CacheRecord", "MeasureInputs", "NonMeasureInputs", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextFieldLayoutStateCache implements State<TextLayoutResult>, StateObject {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private TextMeasurer textMeasurer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableState nonMeasureInputs = SnapshotStateKt.m15826i(null, NonMeasureInputs.INSTANCE.m8015a());

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableState measureInputs = SnapshotStateKt.m15826i(null, MeasureInputs.INSTANCE.m8006a());

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private CacheRecord record = new CacheRecord();

    @Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0004\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u0013\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R*\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010.\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00109\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u00101\u001a\u0004\b7\u00103\"\u0004\b8\u00105R$\u0010A\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010H\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR(\u0010N\u001a\u00020I8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bD\u0010J\u001a\u0004\b;\u0010K\"\u0004\bL\u0010MR$\u0010U\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010T\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006V"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$CacheRecord;", "Landroidx/compose/runtime/snapshots/StateRecord;", "<init>", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/runtime/snapshots/StateRecord;", "value", "", "c", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", "", "toString", "()Ljava/lang/String;", "", "Ljava/lang/CharSequence;", "s", "()Ljava/lang/CharSequence;", "D", "(Ljava/lang/CharSequence;)V", "visualText", "Landroidx/compose/ui/text/TextRange;", "Landroidx/compose/ui/text/TextRange;", "i", "()Landroidx/compose/ui/text/TextRange;", "t", "(Landroidx/compose/ui/text/TextRange;)V", "composition", "Landroidx/compose/ui/text/TextStyle;", "e", "Landroidx/compose/ui/text/TextStyle;", "r", "()Landroidx/compose/ui/text/TextStyle;", "C", "(Landroidx/compose/ui/text/TextStyle;)V", "textStyle", "", "f", "Z", TtmlNode.TAG_P, "()Z", "A", "(Z)V", "singleLine", "g", CampaignEx.JSON_KEY_AD_Q, "B", "softWrap", "", "h", "F", CampaignEx.JSON_KEY_AD_K, "()F", "v", "(F)V", "densityValue", "m", "x", "fontScale", "Landroidx/compose/ui/unit/LayoutDirection;", "j", "Landroidx/compose/ui/unit/LayoutDirection;", C13832nb.f102296q, "()Landroidx/compose/ui/unit/LayoutDirection;", "y", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "layoutDirection", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "l", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "w", "(Landroidx/compose/ui/text/font/FontFamily$Resolver;)V", "fontFamilyResolver", "Landroidx/compose/ui/unit/Constraints;", "J", "()J", "u", "(J)V", "constraints", "Landroidx/compose/ui/text/TextLayoutResult;", "Landroidx/compose/ui/text/TextLayoutResult;", "o", "()Landroidx/compose/ui/text/TextLayoutResult;", "z", "(Landroidx/compose/ui/text/TextLayoutResult;)V", "layoutResult", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class CacheRecord extends StateRecord {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private CharSequence visualText;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private TextRange composition;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private TextStyle textStyle;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        private boolean singleLine;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        private boolean softWrap;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        private LayoutDirection layoutDirection;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        private FontFamily.Resolver fontFamilyResolver;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        private TextLayoutResult layoutResult;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        private float densityValue = Float.NaN;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        private float fontScale = Float.NaN;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        private long constraints = ConstraintsKt.m23531b(0, 0, 0, 0, 15, null);

        /* JADX INFO: renamed from: A */
        public final void m7975A(boolean z2) {
            this.singleLine = z2;
        }

        /* JADX INFO: renamed from: B */
        public final void m7976B(boolean z2) {
            this.softWrap = z2;
        }

        /* JADX INFO: renamed from: C */
        public final void m7977C(TextStyle textStyle) {
            this.textStyle = textStyle;
        }

        /* JADX INFO: renamed from: D */
        public final void m7978D(CharSequence charSequence) {
            this.visualText = charSequence;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        /* JADX INFO: renamed from: c */
        public void mo7979c(StateRecord value) {
            Intrinsics.m151742h(value, "null cannot be cast to non-null type androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord");
            CacheRecord cacheRecord = (CacheRecord) value;
            this.visualText = cacheRecord.visualText;
            this.composition = cacheRecord.composition;
            this.textStyle = cacheRecord.textStyle;
            this.singleLine = cacheRecord.singleLine;
            this.softWrap = cacheRecord.softWrap;
            this.densityValue = cacheRecord.densityValue;
            this.fontScale = cacheRecord.fontScale;
            this.layoutDirection = cacheRecord.layoutDirection;
            this.fontFamilyResolver = cacheRecord.fontFamilyResolver;
            this.constraints = cacheRecord.constraints;
            this.layoutResult = cacheRecord.layoutResult;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        /* JADX INFO: renamed from: d */
        public StateRecord mo7980d() {
            return new CacheRecord();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final TextRange getComposition() {
            return this.composition;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final long getConstraints() {
            return this.constraints;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final float getDensityValue() {
            return this.densityValue;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final FontFamily.Resolver getFontFamilyResolver() {
            return this.fontFamilyResolver;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final float getFontScale() {
            return this.fontScale;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final LayoutDirection getLayoutDirection() {
            return this.layoutDirection;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final TextLayoutResult getLayoutResult() {
            return this.layoutResult;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final boolean getSingleLine() {
            return this.singleLine;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final boolean getSoftWrap() {
            return this.softWrap;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final TextStyle getTextStyle() {
            return this.textStyle;
        }

        /* JADX INFO: renamed from: s, reason: from getter */
        public final CharSequence getVisualText() {
            return this.visualText;
        }

        /* JADX INFO: renamed from: t */
        public final void m7992t(TextRange textRange) {
            this.composition = textRange;
        }

        public String toString() {
            return "CacheRecord(visualText=" + ((Object) this.visualText) + ", composition=" + this.composition + ", textStyle=" + this.textStyle + ", singleLine=" + this.singleLine + ", softWrap=" + this.softWrap + ", densityValue=" + this.densityValue + ", fontScale=" + this.fontScale + ", layoutDirection=" + this.layoutDirection + ", fontFamilyResolver=" + this.fontFamilyResolver + ", constraints=" + ((Object) Constraints.m23523q(this.constraints)) + ", layoutResult=" + this.layoutResult + ')';
        }

        /* JADX INFO: renamed from: u */
        public final void m7993u(long j3) {
            this.constraints = j3;
        }

        /* JADX INFO: renamed from: v */
        public final void m7994v(float f3) {
            this.densityValue = f3;
        }

        /* JADX INFO: renamed from: w */
        public final void m7995w(FontFamily.Resolver resolver) {
            this.fontFamilyResolver = resolver;
        }

        /* JADX INFO: renamed from: x */
        public final void m7996x(float f3) {
            this.fontScale = f3;
        }

        /* JADX INFO: renamed from: y */
        public final void m7997y(LayoutDirection layoutDirection) {
            this.layoutDirection = layoutDirection;
        }

        /* JADX INFO: renamed from: z */
        public final void m7998z(TextLayoutResult textLayoutResult) {
            this.layoutResult = textLayoutResult;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001#B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\t\u001a\u00020\b8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0013\u0010\u001cR\u0017\u0010 \u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0017\u0010\"\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b!\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$MeasureInputs;", "", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "fontFamilyResolver", "Landroidx/compose/ui/unit/Constraints;", "constraints", "<init>", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/font/FontFamily$Resolver;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/unit/Density;", "c", "()Landroidx/compose/ui/unit/Density;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/unit/LayoutDirection;", "g", "()Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "e", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "()J", "", "F", "()F", "densityValue", "f", "fontScale", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    static final class MeasureInputs {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: h */
        private static final SnapshotMutationPolicy f11005h = new SnapshotMutationPolicy<MeasureInputs>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$MeasureInputs$Companion$mutationPolicy$1
            @Override // androidx.compose.runtime.SnapshotMutationPolicy
            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object mo8008b(Object obj, Object obj2, Object obj3) {
                return AbstractC1406i.m16457a(this, obj, obj2, obj3);
            }

            @Override // androidx.compose.runtime.SnapshotMutationPolicy
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public boolean mo8007a(TextFieldLayoutStateCache.MeasureInputs a3, TextFieldLayoutStateCache.MeasureInputs b3) {
                if (a3 == null || b3 == null) {
                    if ((a3 == null) ^ (b3 == null)) {
                        return false;
                    }
                } else if (a3.getDensityValue() != b3.getDensityValue() || a3.getFontScale() != b3.getFontScale() || a3.getLayoutDirection() != b3.getLayoutDirection() || !Intrinsics.m151739e(a3.getFontFamilyResolver(), b3.getFontFamilyResolver()) || !Constraints.m23512f(a3.getConstraints(), b3.getConstraints())) {
                    return false;
                }
                return true;
            }
        };

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Density density;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final LayoutDirection layoutDirection;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final FontFamily.Resolver fontFamilyResolver;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final long constraints;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private final float densityValue;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        private final float fontScale;

        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$MeasureInputs$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$MeasureInputs;", "mutationPolicy", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "a", "()Landroidx/compose/runtime/SnapshotMutationPolicy;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final SnapshotMutationPolicy m8006a() {
                return MeasureInputs.f11005h;
            }
        }

        private MeasureInputs(Density density, LayoutDirection layoutDirection, FontFamily.Resolver resolver, long j3) {
            this.density = density;
            this.layoutDirection = layoutDirection;
            this.fontFamilyResolver = resolver;
            this.constraints = j3;
            this.densityValue = density.getDensity();
            this.fontScale = density.getFontScale();
        }

        public /* synthetic */ MeasureInputs(Density density, LayoutDirection layoutDirection, FontFamily.Resolver resolver, long j3, DefaultConstructorMarker defaultConstructorMarker) {
            this(density, layoutDirection, resolver, j3);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getConstraints() {
            return this.constraints;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Density getDensity() {
            return this.density;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final float getDensityValue() {
            return this.densityValue;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final FontFamily.Resolver getFontFamilyResolver() {
            return this.fontFamilyResolver;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final float getFontScale() {
            return this.fontScale;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final LayoutDirection getLayoutDirection() {
            return this.layoutDirection;
        }

        public String toString() {
            return "MeasureInputs(density=" + this.density + ", densityValue=" + this.densityValue + ", fontScale=" + this.fontScale + ", layoutDirection=" + this.layoutDirection + ", fontFamilyResolver=" + this.fontFamilyResolver + ", constraints=" + ((Object) Constraints.m23523q(this.constraints)) + ')';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0019B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$NonMeasureInputs;", "", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/ui/text/TextStyle;", "textStyle", "", "singleLine", "softWrap", "<init>", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/ui/text/TextStyle;ZZ)V", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/text/TextStyle;", "e", "()Landroidx/compose/ui/text/TextStyle;", "c", "Z", "()Z", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    static final class NonMeasureInputs {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: f */
        private static final SnapshotMutationPolicy f11013f = new SnapshotMutationPolicy<NonMeasureInputs>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$NonMeasureInputs$Companion$mutationPolicy$1
            @Override // androidx.compose.runtime.SnapshotMutationPolicy
            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object mo8008b(Object obj, Object obj2, Object obj3) {
                return AbstractC1406i.m16457a(this, obj, obj2, obj3);
            }

            @Override // androidx.compose.runtime.SnapshotMutationPolicy
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public boolean mo8007a(TextFieldLayoutStateCache.NonMeasureInputs a3, TextFieldLayoutStateCache.NonMeasureInputs b3) {
                if (a3 == null || b3 == null) {
                    if ((a3 == null) ^ (b3 == null)) {
                        return false;
                    }
                } else if (a3.getTextFieldState() != b3.getTextFieldState() || !Intrinsics.m151739e(a3.getTextStyle(), b3.getTextStyle()) || a3.getSingleLine() != b3.getSingleLine() || a3.getSoftWrap() != b3.getSoftWrap()) {
                    return false;
                }
                return true;
            }
        };

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final TransformedTextFieldState textFieldState;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final TextStyle textStyle;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final boolean singleLine;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final boolean softWrap;

        /* JADX INFO: loaded from: classes10.dex */
        @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$NonMeasureInputs$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$NonMeasureInputs;", "mutationPolicy", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "a", "()Landroidx/compose/runtime/SnapshotMutationPolicy;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final SnapshotMutationPolicy m8015a() {
                return NonMeasureInputs.f11013f;
            }
        }

        public NonMeasureInputs(TransformedTextFieldState transformedTextFieldState, TextStyle textStyle, boolean z2, boolean z3) {
            this.textFieldState = transformedTextFieldState;
            this.textStyle = textStyle;
            this.singleLine = z2;
            this.softWrap = z3;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getSingleLine() {
            return this.singleLine;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getSoftWrap() {
            return this.softWrap;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final TransformedTextFieldState getTextFieldState() {
            return this.textFieldState;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final TextStyle getTextStyle() {
            return this.textStyle;
        }

        public String toString() {
            return "NonMeasureInputs(textFieldState=" + this.textFieldState + ", textStyle=" + this.textStyle + ", singleLine=" + this.singleLine + ", softWrap=" + this.softWrap + ')';
        }
    }

    /* JADX INFO: renamed from: m */
    private final TextLayoutResult m7962m(TextFieldCharSequence visualText, NonMeasureInputs nonMeasureInputs, MeasureInputs measureInputs) {
        TextMeasurer textMeasurerM7966w = m7966w(measureInputs);
        AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
        builder.m22014h(visualText.toString());
        if (visualText.getComposition() != null) {
            builder.m22008b(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, TextDecoration.INSTANCE.m23436d(), null, null, null, 61439, null), TextRange.m22393l(visualText.getComposition().getPackedValue()), TextRange.m22392k(visualText.getComposition().getPackedValue()));
        }
        return textMeasurerM7966w.m22378a(builder.m22015i(), (1060 & 2) != 0 ? TextStyle.INSTANCE.m22446a() : nonMeasureInputs.getTextStyle(), (1060 & 4) != 0 ? TextOverflow.INSTANCE.m23501a() : 0, (1060 & 8) != 0 ? true : nonMeasureInputs.getSoftWrap(), (1060 & 16) != 0 ? Integer.MAX_VALUE : nonMeasureInputs.getSingleLine() ? 1 : Integer.MAX_VALUE, (1060 & 32) != 0 ? CollectionsKt.m151042n() : null, (1060 & 64) != 0 ? ConstraintsKt.m23531b(0, 0, 0, 0, 15, null) : measureInputs.getConstraints(), (1060 & 128) != 0 ? textMeasurerM7966w.defaultLayoutDirection : measureInputs.getLayoutDirection(), (1060 & 256) != 0 ? textMeasurerM7966w.defaultDensity : measureInputs.getDensity(), (1060 & 512) != 0 ? textMeasurerM7966w.defaultFontFamilyResolver : measureInputs.getFontFamilyResolver(), (1060 & 1024) != 0 ? false : false);
    }

    /* JADX INFO: renamed from: n */
    private final MeasureInputs m7963n() {
        return (MeasureInputs) this.measureInputs.getValue();
    }

    /* JADX INFO: renamed from: p */
    private final NonMeasureInputs m7964p() {
        return (NonMeasureInputs) this.nonMeasureInputs.getValue();
    }

    /* JADX INFO: renamed from: s */
    private final TextLayoutResult m7965s(NonMeasureInputs nonMeasureInputs, MeasureInputs measureInputs) {
        CharSequence visualText;
        TextFieldCharSequence textFieldCharSequenceM8061l = nonMeasureInputs.getTextFieldState().m8061l();
        CacheRecord cacheRecord = (CacheRecord) SnapshotKt.m16710F(this.record);
        TextLayoutResult layoutResult = cacheRecord.getLayoutResult();
        if (layoutResult != null && (visualText = cacheRecord.getVisualText()) != null && StringsKt.m157976v(visualText, textFieldCharSequenceM8061l) && Intrinsics.m151739e(cacheRecord.getComposition(), textFieldCharSequenceM8061l.getComposition()) && cacheRecord.getSingleLine() == nonMeasureInputs.getSingleLine() && cacheRecord.getSoftWrap() == nonMeasureInputs.getSoftWrap() && cacheRecord.getLayoutDirection() == measureInputs.getLayoutDirection() && cacheRecord.getDensityValue() == measureInputs.getDensity().getDensity() && cacheRecord.getFontScale() == measureInputs.getDensity().getFontScale() && Constraints.m23512f(cacheRecord.getConstraints(), measureInputs.getConstraints()) && Intrinsics.m151739e(cacheRecord.getFontFamilyResolver(), measureInputs.getFontFamilyResolver()) && !layoutResult.getMultiParagraph().getIntrinsics().mo22106b()) {
            TextStyle textStyle = cacheRecord.getTextStyle();
            boolean zM22415G = textStyle != null ? textStyle.m22415G(nonMeasureInputs.getTextStyle()) : false;
            TextStyle textStyle2 = cacheRecord.getTextStyle();
            boolean zM22414F = textStyle2 != null ? textStyle2.m22414F(nonMeasureInputs.getTextStyle()) : false;
            if (zM22415G && zM22414F) {
                return layoutResult;
            }
            if (zM22415G) {
                return TextLayoutResult.m22344b(layoutResult, new TextLayoutInput(layoutResult.getLayoutInput().getText(), nonMeasureInputs.getTextStyle(), layoutResult.getLayoutInput().getPlaceholders(), layoutResult.getLayoutInput().getMaxLines(), layoutResult.getLayoutInput().getSoftWrap(), layoutResult.getLayoutInput().getOverflow(), layoutResult.getLayoutInput().getDensity(), layoutResult.getLayoutInput().getLayoutDirection(), layoutResult.getLayoutInput().getFontFamilyResolver(), layoutResult.getLayoutInput().getConstraints(), (DefaultConstructorMarker) null), 0L, 2, null);
            }
        }
        TextLayoutResult textLayoutResultM7962m = m7962m(textFieldCharSequenceM8061l, nonMeasureInputs, measureInputs);
        if (!Intrinsics.m151739e(textLayoutResultM7962m, layoutResult)) {
            Snapshot snapshotM16667c = Snapshot.INSTANCE.m16667c();
            if (!snapshotM16667c.mo16629i()) {
                CacheRecord cacheRecord2 = this.record;
                synchronized (SnapshotKt.m16713I()) {
                    CacheRecord cacheRecord3 = (CacheRecord) SnapshotKt.m16746h0(cacheRecord2, this, snapshotM16667c);
                    cacheRecord3.m7978D(textFieldCharSequenceM8061l);
                    cacheRecord3.m7992t(textFieldCharSequenceM8061l.getComposition());
                    cacheRecord3.m7975A(nonMeasureInputs.getSingleLine());
                    cacheRecord3.m7976B(nonMeasureInputs.getSoftWrap());
                    cacheRecord3.m7977C(nonMeasureInputs.getTextStyle());
                    cacheRecord3.m7997y(measureInputs.getLayoutDirection());
                    cacheRecord3.m7994v(measureInputs.getDensityValue());
                    cacheRecord3.m7996x(measureInputs.getFontScale());
                    cacheRecord3.m7993u(measureInputs.getConstraints());
                    cacheRecord3.m7995w(measureInputs.getFontFamilyResolver());
                    cacheRecord3.m7998z(textLayoutResultM7962m);
                    Unit unit = Unit.f175455a;
                }
                SnapshotKt.m16721Q(snapshotM16667c, this);
            }
        }
        return textLayoutResultM7962m;
    }

    /* JADX INFO: renamed from: w */
    private final TextMeasurer m7966w(MeasureInputs measureInputs) {
        TextMeasurer textMeasurer = this.textMeasurer;
        if (textMeasurer != null) {
            return textMeasurer;
        }
        TextMeasurer textMeasurer2 = new TextMeasurer(measureInputs.getFontFamilyResolver(), measureInputs.getDensity(), measureInputs.getLayoutDirection(), 1);
        this.textMeasurer = textMeasurer2;
        return textMeasurer2;
    }

    /* JADX INFO: renamed from: x */
    private final void m7967x(MeasureInputs measureInputs) {
        this.measureInputs.setValue(measureInputs);
    }

    /* JADX INFO: renamed from: y */
    private final void m7968y(NonMeasureInputs nonMeasureInputs) {
        this.nonMeasureInputs.setValue(nonMeasureInputs);
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: h */
    public void mo7969h(StateRecord value) {
        Intrinsics.m151742h(value, "null cannot be cast to non-null type androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord");
        this.record = (CacheRecord) value;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: k */
    public StateRecord mo7970k(StateRecord previous, StateRecord current, StateRecord applied) {
        return applied;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: l */
    public StateRecord getFirstStateRecord() {
        return this.record;
    }

    @Override // androidx.compose.runtime.State
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public TextLayoutResult getValue() {
        MeasureInputs measureInputsM7963n;
        NonMeasureInputs nonMeasureInputsM7964p = m7964p();
        if (nonMeasureInputsM7964p == null || (measureInputsM7963n = m7963n()) == null) {
            return null;
        }
        return m7965s(nonMeasureInputsM7964p, measureInputsM7963n);
    }

    /* JADX INFO: renamed from: v */
    public final TextLayoutResult m7973v(Density density, LayoutDirection layoutDirection, FontFamily.Resolver fontFamilyResolver, long constraints) {
        MeasureInputs measureInputs = new MeasureInputs(density, layoutDirection, fontFamilyResolver, constraints, null);
        m7967x(measureInputs);
        NonMeasureInputs nonMeasureInputsM7964p = m7964p();
        if (nonMeasureInputsM7964p != null) {
            return m7965s(nonMeasureInputsM7964p, measureInputs);
        }
        throw new IllegalStateException("Called layoutWithNewMeasureInputs before updateNonMeasureInputs");
    }

    /* JADX INFO: renamed from: z */
    public final void m7974z(TransformedTextFieldState textFieldState, TextStyle textStyle, boolean singleLine, boolean softWrap) {
        m7968y(new NonMeasureInputs(textFieldState, textStyle, singleLine, softWrap));
    }
}
