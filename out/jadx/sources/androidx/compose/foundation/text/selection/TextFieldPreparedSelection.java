package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.layout.AbstractC1623a;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.input.CommitTextCommand;
import androidx.compose.p005ui.text.input.EditCommand;
import androidx.compose.p005ui.text.input.OffsetMapping;
import androidx.compose.p005ui.text.input.SetSelectionCommand;
import androidx.compose.p005ui.text.input.TextFieldValue;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\f*\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00142\u0019\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\u0002\b\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0011\u0010#\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001d¨\u0006$"}, m150671d2 = {"Landroidx/compose/foundation/text/selection/TextFieldPreparedSelection;", "Landroidx/compose/foundation/text/selection/BaseTextPreparedSelection;", "Landroidx/compose/ui/text/input/TextFieldValue;", "currentValue", "Landroidx/compose/ui/text/input/OffsetMapping;", "offsetMapping", "Landroidx/compose/foundation/text/TextLayoutResultProxy;", "layoutResultProxy", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "state", "<init>", "(Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/foundation/text/TextLayoutResultProxy;Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;)V", "", "pagesAmount", "a0", "(Landroidx/compose/foundation/text/TextLayoutResultProxy;I)I", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/EditCommand;", "Lkotlin/ExtensionFunctionType;", "or", "", "Y", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "c0", "()Landroidx/compose/foundation/text/selection/TextFieldPreparedSelection;", "b0", "j", "Landroidx/compose/ui/text/input/TextFieldValue;", "getCurrentValue", "()Landroidx/compose/ui/text/input/TextFieldValue;", CampaignEx.JSON_KEY_AD_K, "Landroidx/compose/foundation/text/TextLayoutResultProxy;", "getLayoutResultProxy", "()Landroidx/compose/foundation/text/TextLayoutResultProxy;", "Z", "value", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextFieldPreparedSelection extends BaseTextPreparedSelection<TextFieldPreparedSelection> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final TextFieldValue currentValue;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final TextLayoutResultProxy layoutResultProxy;

    public TextFieldPreparedSelection(TextFieldValue textFieldValue, OffsetMapping offsetMapping, TextLayoutResultProxy textLayoutResultProxy, TextPreparedSelectionState textPreparedSelectionState) {
        super(textFieldValue.getText(), textFieldValue.getSelection(), textLayoutResultProxy != null ? textLayoutResultProxy.getValue() : null, offsetMapping, textPreparedSelectionState, null);
        this.currentValue = textFieldValue;
        this.layoutResultProxy = textLayoutResultProxy;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    /* JADX INFO: renamed from: a0 */
    private final int m8926a0(TextLayoutResultProxy textLayoutResultProxy, int i3) {
        Rect rectM17508a;
        LayoutCoordinates innerTextFieldCoordinates = textLayoutResultProxy.getInnerTextFieldCoordinates();
        if (innerTextFieldCoordinates != null) {
            LayoutCoordinates decorationBoxCoordinates = textLayoutResultProxy.getDecorationBoxCoordinates();
            rectM17508a = decorationBoxCoordinates != null ? AbstractC1623a.m19861a(decorationBoxCoordinates, innerTextFieldCoordinates, false, 2, null) : null;
            if (rectM17508a == null) {
                rectM17508a = Rect.INSTANCE.m17508a();
            }
        } else {
            rectM17508a = Rect.INSTANCE.m17508a();
        }
        Rect rectM22352e = textLayoutResultProxy.getValue().m22352e(getOffsetMapping().mo7407b(TextRange.m22390i(this.currentValue.getSelection())));
        return getOffsetMapping().mo7406a(textLayoutResultProxy.getValue().m22370x(OffsetKt.m17475a(rectM22352e.m17496o(), rectM22352e.m17499r() + (Size.m17535g(rectM17508a.m17498q()) * i3))));
    }

    /* JADX INFO: renamed from: Y */
    public final List m8927Y(Function1 or) {
        if (!TextRange.m22389h(getSelection())) {
            return CollectionsKt.m151045q(new CommitTextCommand("", 0), new SetSelectionCommand(TextRange.m22393l(getSelection()), TextRange.m22393l(getSelection())));
        }
        EditCommand editCommand = (EditCommand) or.invoke(this);
        if (editCommand != null) {
            return CollectionsKt.m151033e(editCommand);
        }
        return null;
    }

    /* JADX INFO: renamed from: Z */
    public final TextFieldValue m8928Z() {
        return TextFieldValue.m23107d(this.currentValue, getAnnotatedString(), getSelection(), null, 4, null);
    }

    /* JADX INFO: renamed from: b0 */
    public final TextFieldPreparedSelection m8929b0() {
        TextLayoutResultProxy textLayoutResultProxy;
        if (m8580w().length() > 0 && (textLayoutResultProxy = this.layoutResultProxy) != null) {
            m8565T(m8926a0(textLayoutResultProxy, 1));
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: c0 */
    public final TextFieldPreparedSelection m8930c0() {
        TextLayoutResultProxy textLayoutResultProxy;
        if (m8580w().length() > 0 && (textLayoutResultProxy = this.layoutResultProxy) != null) {
            m8565T(m8926a0(textLayoutResultProxy, -1));
        }
        Intrinsics.m151742h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }
}
